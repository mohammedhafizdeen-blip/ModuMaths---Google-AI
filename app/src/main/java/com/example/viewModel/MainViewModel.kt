package com.example.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.utils.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: UserProgressRepository
    
    private val _userProgress = MutableStateFlow<UserProgress?>(null)
    val userProgress: StateFlow<UserProgress?> = _userProgress.asStateFlow()

    // Practice UI States
    private val _currentPracticeSteps = MutableStateFlow<List<PracticeStepQuestion>>(emptyList())
    val currentPracticeSteps: StateFlow<List<PracticeStepQuestion>> = _currentPracticeSteps.asStateFlow()

    private val _currentPracticeStepIndex = MutableStateFlow(0) // 0 to 4
    val currentPracticeStepIndex: StateFlow<Int> = _currentPracticeStepIndex.asStateFlow()

    private val _practiceFeedback = MutableStateFlow<String?>(null) // Correct / Incorrect explanation
    val practiceFeedback: StateFlow<String?> = _practiceFeedback.asStateFlow()
    
    private val _practiceIsCorrect = MutableStateFlow<Boolean?>(null)
    val practiceIsCorrect: StateFlow<Boolean?> = _practiceIsCorrect.asStateFlow()

    private val _completedPracticeSteps = MutableStateFlow(mutableSetOf<Int>()) // steps correctly answered in this session
    val completedPracticeSteps: StateFlow<Set<Int>> = _completedPracticeSteps.map { it.toSet() }.stateIn(viewModelScope, SharingStarted.Eagerly, emptySet())

    // Challenge UI States
    private val _currentChallengeQuestions = MutableStateFlow<List<ChallengeQuestion>>(emptyList())
    val currentChallengeQuestions: StateFlow<List<ChallengeQuestion>> = _currentChallengeQuestions.asStateFlow()

    private val _challengeScore = MutableStateFlow(0) // counts of correctly answered
    val challengeScore: StateFlow<Int> = _challengeScore.asStateFlow()

    private val _challengeAnswersChecked = MutableStateFlow<Map<Int, Int>>(emptyMap()) // map of question id (1..3) to user selected option index
    val challengeAnswersChecked: StateFlow<Map<Int, Int>> = _challengeAnswersChecked.asStateFlow()

    private val _challengeFinished = MutableStateFlow(false)
    val challengeFinished: StateFlow<Boolean> = _challengeFinished.asStateFlow()

    private val _challengeEarnedBonus = MutableStateFlow(false)
    val challengeEarnedBonus: StateFlow<Boolean> = _challengeEarnedBonus.asStateFlow()

    // Prime Checker persistence tracking
    private val checkedPrimes = mutableSetOf<Long>()

    // Toast and Dialog Stream channels
    private val _badgeNotification = MutableSharedFlow<Pair<String, String>>(replay = 0)
    val badgeNotification: SharedFlow<Pair<String, String>> = _badgeNotification.asSharedFlow()

    init {
        val db = AppDatabase.getDatabase(application)
        repository = UserProgressRepository(db.userProgressDao())

        // Load progress or initialize
        viewModelScope.launch {
            repository.userProgress.collect { progress ->
                if (progress == null) {
                    val defaultVal = UserProgress()
                    repository.saveUserProgress(defaultVal)
                    _userProgress.value = defaultVal
                } else {
                    _userProgress.value = progress
                    SoundManager.isSoundEnabled = progress.soundEnabled
                }
            }
        }

        // Validate Streak once on VM construct
        viewModelScope.launch {
            repository.userProgress.filterNotNull().first().let { progress ->
                updateDailyStreak(progress)
            }
        }
    }

    // Streaks Logic
    private suspend fun updateDailyStreak(progress: UserProgress) {
        val today = getTodayStr()
        val yesterday = getYesterdayStr()
        val lastDate = progress.lastPracticeDate

        var currentStreak = progress.streakDays
        if (lastDate.isEmpty()) {
            currentStreak = 1
        } else if (lastDate == yesterday) {
            currentStreak += 1
        } else if (lastDate != today) {
            // older than yesterday
            currentStreak = 1
        } // if same day, do nothing.

        val updated = progress.copy(
            streakDays = currentStreak,
            lastPracticeDate = today
        )
        repository.saveUserProgress(updated)
        awardCheck(updated)
    }

    private fun getTodayStr(): String {
        val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return formatter.format(Calendar.getInstance().time)
    }

    private fun getYesterdayStr(): String {
        val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return formatter.format(cal.time)
    }

    // Award / Coin and XP engine
    fun applyXpAndCoins(xpGain: Int, coinGain: Int, skipChime: Boolean = false) {
        viewModelScope.launch {
            val progress = _userProgress.value ?: return@launch
            val newXp = progress.xp + xpGain
            val newCoins = progress.coins + coinGain

            val oldLevel = progress.level
            val newLevel = (newXp / 100) + 1

            var updated = progress.copy(xp = newXp, coins = newCoins)
            
            if (newLevel > oldLevel) {
                // Award Level Up Coins
                updated = updated.copy(coins = updated.coins + 20)
                if (!skipChime && progress.soundEnabled) {
                    SoundManager.playLevelUp()
                }
            } else {
                if (!skipChime && xpGain > 0 && progress.soundEnabled) {
                    SoundManager.playCorrect()
                }
            }

            repository.saveUserProgress(updated)
            awardCheck(updated)
        }
    }

    // Toolkit select helper
    fun selectToolkitOperation(index: Int) {
        viewModelScope.launch {
            val progress = _userProgress.value ?: return@launch
            if (index in 0..15) {
                if (!progress.toolkitUsageFlags[index]) {
                    val list = progress.toolkitUsageFlags.toMutableList()
                    list[index] = true
                    val updated = progress.copy(toolkitUsageFlags = list, coins = progress.coins + 2)
                    repository.saveUserProgress(updated)
                    // award coins
                    applyXpAndCoins(0, 0, skipChime = true)
                    awardCheck(updated)
                }
            }
        }
    }

    // Prime checking counter for "Prime Novice" badge
    fun recordPrimeCheckedInToolkit(num: Long) {
        if (MathUtils.isPrime(num)) {
            checkedPrimes.add(num)
            if (checkedPrimes.size >= 10) {
                awardBadgeDirectly("Prime Novice", "Correctly identified 10 distinct prime numbers.")
            }
        }
    }

    // Handles Badge Award triggers safely
    private fun awardBadgeDirectly(badgeName: String, desc: String) {
        viewModelScope.launch {
            val progress = _userProgress.value ?: return@launch
            if (!progress.badges.contains(badgeName)) {
                val newList = progress.badges.toMutableList()
                newList.add(badgeName)
                val updated = progress.copy(badges = newList)
                repository.saveUserProgress(updated)
                
                if (progress.soundEnabled) {
                    SoundManager.playBadge()
                }
                _badgeNotification.emit(badgeName to desc)
            }
        }
    }

    // Check of Badge Awards on progress updates
    private suspend fun awardCheck(progress: UserProgress) {
        // "Prime Novice" is checked separately via recordPrimeCheckedInToolkit
        
        // "Modular Master" - passed unit 4
        if (progress.passedUnit.size > 4 && progress.passedUnit[4]) {
            if (!progress.badges.contains("Modular Master")) {
                awardBadgeDirectly("Modular Master", "Successfully completed Modular Arithmetic quiz!")
            }
        }

        // "Data Protection Apprentice" - indices 9 & 11 true in toolkit usage
        if (progress.toolkitUsageFlags.size > 11 && progress.toolkitUsageFlags[9] && progress.toolkitUsageFlags[11]) {
            if (!progress.badges.contains("Data Protection Apprentice")) {
                awardBadgeDirectly("Data Protection Apprentice", "Discovered both RSA and Diffie-Hellman simulators!")
            }
        }

        // "Streak 7" - streak >= 7
        if (progress.streakDays >= 7) {
            if (!progress.badges.contains("Streak 7")) {
                awardBadgeDirectly("Streak 7", "Hustled modular math for 7 consecutive days!")
            }
        }

        // "Toolkit Explorer" - used all 12 operations
        if (progress.toolkitUsageFlags.all { it }) {
            if (!progress.badges.contains("Toolkit Explorer")) {
                awardBadgeDirectly("Toolkit Explorer", "Explored all 12 computational math calculators!")
            }
        }

        // "Level 10" - level >= 10
        if (progress.level >= 10) {
            if (!progress.badges.contains("Level 10")) {
                awardBadgeDirectly("Level 10", "Reached math Master status at level 10!")
            }
        }
    }

    // Game stats recording
    fun recordSensingGameAnswer(isCorrect: Boolean, xpEarned: Int, coinsEarned: Int) {
        viewModelScope.launch {
            val progress = _userProgress.value ?: return@launch
            val updated = progress.copy(
                gamesCorrectAnswers = progress.gamesCorrectAnswers + (if (isCorrect) 1 else 0),
                gamesXpEarned = progress.gamesXpEarned + xpEarned,
                gamesCoinsEarned = progress.gamesCoinsEarned + coinsEarned,
                xp = progress.xp + xpEarned,
                coins = progress.coins + coinsEarned
            )
            repository.saveUserProgress(updated)
            awardCheck(updated)
        }
    }

    fun recordSensingGameSessionFinished() {
        viewModelScope.launch {
            val progress = _userProgress.value ?: return@launch
            val updated = progress.copy(
                gamesPlayed = progress.gamesPlayed + 1
            )
            repository.saveUserProgress(updated)
            awardCheck(updated)
        }
    }

    // Settings adjustments
    fun setSoundEnabled(enabled: Boolean) {
        viewModelScope.launch {
            val progress = _userProgress.value ?: return@launch
            val updated = progress.copy(soundEnabled = enabled)
            repository.saveUserProgress(updated)
            SoundManager.isSoundEnabled = enabled
        }
    }

    fun setDarkModeEnabled(enabled: Boolean) {
        viewModelScope.launch {
            val progress = _userProgress.value ?: return@launch
            val updated = progress.copy(darkMode = enabled)
            repository.saveUserProgress(updated)
        }
    }

    fun setThemeName(themeName: String) {
        viewModelScope.launch {
            val progress = _userProgress.value ?: return@launch
            val updated = progress.copy(themeName = themeName)
            repository.saveUserProgress(updated)
        }
    }

    fun setFontSize(size: String) {
        viewModelScope.launch {
            val progress = _userProgress.value ?: return@launch
            val updated = progress.copy(fontSize = size)
            repository.saveUserProgress(updated)
        }
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            repository.clearAll()
            _userProgress.value = null
            checkedPrimes.clear()
            // Inserts default state in next collector cycle
        }
    }

    // Practice mode management
    fun startNewPracticeSession(unitNumber: Int) {
        val steps = PracticeAndChallengeGenerators.generatePracticeSteps(unitNumber)
        _currentPracticeSteps.value = steps
        _currentPracticeStepIndex.value = 0
        _practiceFeedback.value = null
        _practiceIsCorrect.value = null
        _completedPracticeSteps.value = mutableSetOf()
    }

    fun submitPracticeAnswer(stepIndex: Int, userAnswer: String) {
        val currentStep = _currentPracticeSteps.value.getOrNull(stepIndex) ?: return
        
        // Match string and verify formats
        val rawCorrect = currentStep.correctAnswer.trim().lowercase()
        val rawUser = userAnswer.trim().lowercase()
        
        var isCorrect = false
        if (rawCorrect == rawUser) {
            isCorrect = true
        } else if (MathUtils.EquivalenceChecker.isEquivalent(currentStep.correctAnswer, userAnswer)) {
            isCorrect = true
        } else if (currentStep.stepIndex == 3 && currentStep.questionText.contains("factorisation", ignoreCase = true)) {
            // Flexible formatting check: accept alternate character sets e.g. 2^2*3 = 2^2*3 or 2x2x3
            val simplifiedCorrect = rawCorrect.replace("×", "*").replace("x", "*").replace(" ", "")
            val simplifiedUser = rawUser.replace("×", "*").replace("x", "*").replace(" ", "")
            isCorrect = (simplifiedCorrect == simplifiedUser)
        } else if (currentStep.inputType == PracticeInputType.YES_NO) {
            isCorrect = (rawCorrect.firstOrNull() == rawUser.firstOrNull())
        }

        _practiceIsCorrect.value = isCorrect
        _practiceFeedback.value = currentStep.explanation

        if (isCorrect) {
            val wasAlreadyCounted = _completedPracticeSteps.value.contains(stepIndex)
            if (!wasAlreadyCounted) {
                // Award rewards for first correction in this session
                val newSet = _completedPracticeSteps.value.toMutableSet()
                newSet.add(stepIndex)
                _completedPracticeSteps.value = newSet
                
                // Award rewards
                applyXpAndCoins(5, 2)
            } else {
                if (currentPracticeSteps.value.size > 0 && _userProgress.value?.soundEnabled == true) {
                    SoundManager.playCorrect()
                }
            }
        }
    }

    fun nextPracticeStep() {
        if (_currentPracticeStepIndex.value < 4) {
            _currentPracticeStepIndex.value += 1
            _practiceFeedback.value = null
            _practiceIsCorrect.value = null
        }
    }

    fun selectPracticeStepDirectly(index: Int) {
        if (index in 0..4) {
            _currentPracticeStepIndex.value = index
            _practiceFeedback.value = null
            _practiceIsCorrect.value = null
        }
    }

    fun getCompletedSessionReward(unitNumber: Int) {
        // Complete practice bonus (+20 XP, +5 coins) - awarded first time per session
        viewModelScope.launch {
            val progress = _userProgress.value ?: return@launch
            // Increment progress if matching
            applyXpAndCoins(20, 5)
        }
    }

    // Challenge mode management
    fun startNewChallengeSession(unitNumber: Int) {
        val questions = PracticeAndChallengeGenerators.generateChallengeQuestions(unitNumber)
        _currentChallengeQuestions.value = questions
        _challengeScore.value = 0
        _challengeAnswersChecked.value = emptyMap()
        _challengeFinished.value = false
        _challengeEarnedBonus.value = false
    }

    fun selectChallengeOption(questionId: Int, optionIndex: Int) {
        if (_challengeFinished.value) return
        val currentAnswers = _challengeAnswersChecked.value.toMutableMap()
        currentAnswers[questionId] = optionIndex
        _challengeAnswersChecked.value = currentAnswers
    }

    fun submitChallengeSession(unitNumber: Int) {
        val questions = _currentChallengeQuestions.value
        val answers = _challengeAnswersChecked.value
        if (questions.size < 3 || answers.size < 3) return

        var score = 0
        for (q in questions) {
            val chosenIdx = answers[q.id] ?: -1
            if (chosenIdx >= 0 && chosenIdx < q.options.size) {
                val chosenOpt = q.options[chosenIdx]
                val correctOpt = q.options[q.correctIndex]
                if (chosenIdx == q.correctIndex || MathUtils.EquivalenceChecker.isEquivalent(chosenOpt, correctOpt)) {
                    score++
                }
            }
        }

        _challengeScore.value = score
        _challengeFinished.value = true

        val pct = ((score.toFloat() / 3f) * 100f).toInt()
        val passed = score >= 2

        // Save progress to database
        viewModelScope.launch {
            val progress = _userProgress.value ?: return@launch
            
            // Adjust maximum score
            val currentScores = progress.unitScores.toMutableList()
            while (currentScores.size <= unitNumber) {
                currentScores.add(0)
            }
            if (unitNumber in 1..11) {
                currentScores[unitNumber] = maxOf(currentScores[unitNumber], pct)
            }

            var passBonuses = progress.passedUnit.toMutableList()
            while (passBonuses.size <= unitNumber) {
                passBonuses.add(false)
            }
            var unlocks = progress.unlockedUnits.toMutableList()
            var earnedBonusThisTime = false

            if (passed && unitNumber in 1..11) {
                if (!passBonuses[unitNumber]) {
                    passBonuses[unitNumber] = true
                    earnedBonusThisTime = true
                    _challengeEarnedBonus.value = true
                    
                    // Award Pass Bonus
                    applyXpAndCoins(50, 10, skipChime = true)
                }

                // Unlock next unit
                val nextUnit = unitNumber + 1
                if (nextUnit <= 11 && !unlocks.contains(nextUnit)) {
                    unlocks.add(nextUnit)
                }
            }

            val updated = progress.copy(
                unitScores = currentScores,
                passedUnit = passBonuses,
                unlockedUnits = unlocks
            )
            repository.saveUserProgress(updated)

            // Dynamic XP / coin additions per correct answer
            val totalXpFromAnswers = score * 10
            val totalCoinsFromAnswers = score * 2
            applyXpAndCoins(totalXpFromAnswers, totalCoinsFromAnswers)
            
            // Re-evaluate trophies
            awardCheck(updated)
        }
    }

    fun submitCustomChallengeSession(unitNumber: Int, score: Int) {
        _challengeScore.value = score
        _challengeFinished.value = true
        
        val passed = score >= 2
        
        viewModelScope.launch {
            val progress = _userProgress.value ?: return@launch
            val pct = ((score.toFloat() / 3f) * 100f).toInt()
            
            val currentScores = progress.unitScores.toMutableList()
            while (currentScores.size <= unitNumber) {
                currentScores.add(0)
            }
            if (unitNumber in 1..11) {
                currentScores[unitNumber] = maxOf(currentScores[unitNumber], pct)
            }
            
            var passBonuses = progress.passedUnit.toMutableList()
            while (passBonuses.size <= unitNumber) {
                passBonuses.add(false)
            }
            var unlocks = progress.unlockedUnits.toMutableList()
            var earnedBonusThisTime = false
            _challengeEarnedBonus.value = false
            
            if (passed && unitNumber in 1..11) {
                if (!passBonuses[unitNumber]) {
                    passBonuses[unitNumber] = true
                    earnedBonusThisTime = true
                    _challengeEarnedBonus.value = true
                    applyXpAndCoins(50, 10, skipChime = true)
                }
                
                val nextUnit = unitNumber + 1
                if (nextUnit <= 11 && !unlocks.contains(nextUnit)) {
                    unlocks.add(nextUnit)
                }
            }
            
            val updated = progress.copy(
                unitScores = currentScores,
                passedUnit = passBonuses,
                unlockedUnits = unlocks
            )
            repository.saveUserProgress(updated)
            
            val totalXpFromAnswers = score * 10
            val totalCoinsFromAnswers = score * 2
            applyXpAndCoins(totalXpFromAnswers, totalCoinsFromAnswers)
            
            awardCheck(updated)
        }
    }
}
