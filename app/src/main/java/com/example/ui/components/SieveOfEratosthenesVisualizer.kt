package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.getScaledSp
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlin.math.sqrt

/**
 * State representing the status of a number cell in the Sieve.
 */
sealed class SieveCellState {
    object Unprocessed : SieveCellState()
    object UnitOne : SieveCellState() // 1 is special (neither prime nor composite)
    data class ActivePrime(val prime: Int) : SieveCellState() // Currently eliminating its multiples
    data class ConfirmedPrime(val prime: Int) : SieveCellState() // Fully confirmed prime
    data class EliminatedComposite(val eliminatedByPrime: Int, val stepIndex: Int) : SieveCellState() // Cross-eliminated
}

/**
 * Visual Sieve of Eratosthenes Interactive Learning Component.
 * Allows students to watch, step through, or interactively explore how prime numbers are filtered.
 */
@Composable
fun SieveOfEratosthenesVisualizer(
    fontSizePref: String,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()

    // Configurable Upper Limit (default 100, options: 50, 100, 120)
    var maxLimit by remember { mutableIntStateOf(100) }

    // Sieve step progress state
    // -1: Initial / Reset (only 1 is eliminated)
    // 0..primesList.size: Working through primes up to sqrt(maxLimit)
    var currentPrimeIndex by remember { mutableIntStateOf(-1) }
    var currentEliminatingMultiple by remember { mutableStateOf<Int?>(null) }
    var isAutoPlaying by remember { mutableStateOf(false) }
    var animationSpeedMs by remember { mutableLongStateOf(400L) }
    var selectedNumberForInspection by remember { mutableStateOf<Int?>(null) }

    // Color palette for prime elimination passes
    val primeColors = listOf(
        Color(0xFF3B82F6), // 2: Blue
        Color(0xFF10B981), // 3: Emerald
        Color(0xFFF59E0B), // 5: Amber
        Color(0xFF8B5CF6), // 7: Violet
        Color(0xFFEC4899), // 11: Pink
        Color(0xFF06B6D4), // 13: Cyan
        Color(0xFF14B8A6), // 17: Teal
        Color(0xFFF97316)  // 19+: Orange
    )

    fun getPrimeColor(prime: Int): Color {
        return when (prime) {
            2 -> primeColors[0]
            3 -> primeColors[1]
            5 -> primeColors[2]
            7 -> primeColors[3]
            11 -> primeColors[4]
            13 -> primeColors[5]
            17 -> primeColors[6]
            else -> primeColors[7]
        }
    }

    // Compute primes up to sqrt(maxLimit)
    val sqrtLimit = remember(maxLimit) { sqrt(maxLimit.toDouble()).toInt() }
    val basePrimes = remember(maxLimit) {
        val primes = mutableListOf<Int>()
        for (i in 2..sqrtLimit) {
            var isP = true
            for (p in primes) {
                if (i % p == 0) {
                    isP = false
                    break
                }
            }
            if (isP) primes.add(i)
        }
        primes
    }

    // Grid status state mapping: number (1..maxLimit) -> SieveCellState
    val cellStates = remember(maxLimit, currentPrimeIndex, currentEliminatingMultiple) {
        val states = mutableMapOf<Int, SieveCellState>()
        states[1] = SieveCellState.UnitOne

        // Initialize all 2..maxLimit as unprocessed
        for (i in 2..maxLimit) {
            states[i] = SieveCellState.Unprocessed
        }

        if (currentPrimeIndex >= 0) {
            // Apply completed prime passes
            for (pIdx in 0..currentPrimeIndex) {
                val p = basePrimes[pIdx]
                val isCurrent = (pIdx == currentPrimeIndex)

                if (isCurrent && currentEliminatingMultiple != null) {
                    states[p] = SieveCellState.ActivePrime(p)
                } else {
                    states[p] = SieveCellState.ConfirmedPrime(p)
                }

                // Eliminate multiples
                val maxMultiple = if (isCurrent && currentEliminatingMultiple != null) {
                    currentEliminatingMultiple!!
                } else {
                    maxLimit
                }

                var mult = p * 2
                while (mult <= maxMultiple) {
                    val existing = states[mult]
                    if (existing !is SieveCellState.EliminatedComposite) {
                        states[mult] = SieveCellState.EliminatedComposite(p, pIdx)
                    }
                    mult += p
                }
            }

            // If finished all base primes up to sqrt(N), mark all remaining unprocessed numbers as confirmed primes!
            if (currentPrimeIndex >= basePrimes.size - 1 && currentEliminatingMultiple == null) {
                for (i in 2..maxLimit) {
                    if (states[i] is SieveCellState.Unprocessed) {
                        states[i] = SieveCellState.ConfirmedPrime(i)
                    }
                }
            }
        }

        states
    }

    // Live Statistics
    val primesFound = cellStates.values.count { it is SieveCellState.ConfirmedPrime || it is SieveCellState.ActivePrime }
    val compositesEliminated = cellStates.values.count { it is SieveCellState.EliminatedComposite }
    val isCompleted = currentPrimeIndex >= basePrimes.size - 1 && currentEliminatingMultiple == null

    // Coroutine Auto-Player
    LaunchedEffect(isAutoPlaying, currentPrimeIndex, maxLimit) {
        if (!isAutoPlaying) return@LaunchedEffect

        while (isActive && isAutoPlaying) {
            if (currentPrimeIndex < basePrimes.size - 1) {
                val nextPIdx = currentPrimeIndex + 1
                val p = basePrimes[nextPIdx]
                currentPrimeIndex = nextPIdx

                // Walk multiples
                var m = p * 2
                while (m <= maxLimit && isAutoPlaying) {
                    currentEliminatingMultiple = m
                    delay(animationSpeedMs / 2)
                    m += p
                }
                currentEliminatingMultiple = null
                delay(animationSpeedMs)
            } else {
                // Completed!
                currentEliminatingMultiple = null
                isAutoPlaying = false
            }
        }
    }

    // Step Forward helper
    fun stepForward() {
        if (currentPrimeIndex < basePrimes.size - 1) {
            currentPrimeIndex++
            currentEliminatingMultiple = null
        } else {
            currentEliminatingMultiple = null
        }
    }

    // Step Back helper
    fun stepBack() {
        if (currentPrimeIndex > -1) {
            currentPrimeIndex--
            currentEliminatingMultiple = null
        }
    }

    // Reset helper
    fun resetSieve() {
        isAutoPlaying = false
        currentPrimeIndex = -1
        currentEliminatingMultiple = null
        selectedNumberForInspection = null
    }

    // Complete Instant helper
    fun completeSieve() {
        isAutoPlaying = false
        currentPrimeIndex = basePrimes.size - 1
        currentEliminatingMultiple = null
    }

    // Colors
    val cardBg = if (isDark) Color(0xFF131720) else Color(0xFFFFFFFF)
    val cardBorder = if (isDark) Color(0xFF232B3B) else Color(0xFFE2E8F0)
    val textColor = if (isDark) Color(0xFFF1F5F9) else Color(0xFF0F172A)
    val activeGold = if (isDark) Color(0xFFFFD54F) else Color(0xFFF59E0B)

    Card(
        colors = CardDefaults.cardColors(containerColor = cardBg),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.5.dp, cardBorder),
        modifier = modifier
            .fillMaxWidth()
            .testTag("sieve_of_eratosthenes_container")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Title Header & Range Selector
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = CircleShape,
                        color = Color(0xFF10B981).copy(alpha = 0.15f),
                        modifier = Modifier.size(38.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.FilterList,
                                contentDescription = null,
                                tint = Color(0xFF10B981),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Sieve of Eratosthenes",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = getScaledSp(16, fontSizePref),
                            color = textColor
                        )
                        Text(
                            text = "Ancient Prime Filtration (c. 200 BC)",
                            fontSize = getScaledSp(10, fontSizePref),
                            color = textColor.copy(alpha = 0.65f)
                        )
                    }
                }

                // Range Selector Chips (50, 100, 120)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    listOf(50, 100, 120).forEach { limit ->
                        val isSelected = (maxLimit == limit)
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isSelected) Color(0xFF10B981) else (if (isDark) Color(0xFF1E293B) else Color(0xFFF1F5F9)),
                            border = BorderStroke(1.dp, if (isSelected) Color(0xFF10B981) else cardBorder),
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable {
                                    if (maxLimit != limit) {
                                        maxLimit = limit
                                        resetSieve()
                                    }
                                }
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "1..$limit",
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(9, fontSizePref),
                                color = if (isSelected) Color.White else textColor
                            )
                        }
                    }
                }
            }

            // Current Step Educational Explanation Banner
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isDark) Color(0xFF1E293B) else Color(0xFFF8FAFC),
                border = BorderStroke(1.dp, cardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (isCompleted) Icons.Default.CheckCircle else Icons.Default.Lightbulb,
                            contentDescription = null,
                            tint = if (isCompleted) Color(0xFF10B981) else activeGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (currentPrimeIndex == -1) {
                                "Step 0: Initialize Grid (1 is crossed out)"
                            } else if (currentPrimeIndex < basePrimes.size) {
                                val p = basePrimes[currentPrimeIndex]
                                "Step ${currentPrimeIndex + 1}: Prime p = $p (Eliminating multiples)"
                            } else {
                                "✨ Sieve Complete: Primes Illuminated!"
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(11, fontSizePref),
                            color = if (isCompleted) Color(0xFF10B981) else textColor
                        )
                    }

                    Text(
                        text = if (currentPrimeIndex == -1) {
                            "Number 1 has only 1 positive divisor, so by definition it is neither prime nor composite. Press 'PLAY' or 'STEP' to begin sieving starting from prime p = 2."
                        } else if (currentPrimeIndex < basePrimes.size) {
                            val p = basePrimes[currentPrimeIndex]
                            val multText = if (currentEliminatingMultiple != null) " (Currently crossing out $currentEliminatingMultiple)" else ""
                            "Since $p has no previous divisors, it is PRIME. We now cross out all its composite multiples: ${p * 2}, ${p * 3}, ${p * 4}... up to $maxLimit$multText."
                        } else {
                            "We have checked all primes up to √$maxLimit ≈ $sqrtLimit. Every single uncrossed number remaining in the grid is guaranteed to be a prime number!"
                        },
                        fontSize = getScaledSp(10, fontSizePref),
                        color = textColor.copy(alpha = 0.8f),
                        lineHeight = 14.sp
                    )
                }
            }

            // ==========================================
            // INTERACTIVE NUMBER GRID (10 COLUMNS)
            // ==========================================
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (isDark) Color(0xFF0D1117) else Color(0xFFF1F5F9))
                    .border(1.dp, cardBorder, RoundedCornerShape(14.dp))
                    .padding(8.dp)
            ) {
                // Render rows in chunks of 10
                val totalRows = (maxLimit + 9) / 10
                for (row in 0 until totalRows) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        for (col in 0 until 10) {
                            val num = row * 10 + col + 1
                            if (num <= maxLimit) {
                                val state = cellStates[num] ?: SieveCellState.Unprocessed
                                val isSelected = (selectedNumberForInspection == num)
                                val isCurrentActivePrime = (state is SieveCellState.ActivePrime)
                                val isEliminatingTarget = (num == currentEliminatingMultiple)

                                val bgColor by animateColorAsState(
                                    targetValue = when {
                                        isEliminatingTarget -> Color(0xFFEF4444)
                                        isCurrentActivePrime -> activeGold
                                        state is SieveCellState.ConfirmedPrime -> Color(0xFF10B981)
                                        state is SieveCellState.EliminatedComposite -> getPrimeColor(state.eliminatedByPrime).copy(alpha = if (isDark) 0.22f else 0.15f)
                                        state is SieveCellState.UnitOne -> if (isDark) Color(0xFF1E293B) else Color(0xFFE2E8F0)
                                        else -> if (isDark) Color(0xFF161B22) else Color.White
                                    },
                                    label = "cellBg_$num"
                                )

                                val borderClr = when {
                                    isSelected -> Color(0xFF38BDF8)
                                    isEliminatingTarget -> Color(0xFFEF4444)
                                    isCurrentActivePrime -> activeGold
                                    state is SieveCellState.ConfirmedPrime -> Color(0xFF10B981)
                                    state is SieveCellState.EliminatedComposite -> getPrimeColor(state.eliminatedByPrime).copy(alpha = 0.5f)
                                    else -> cardBorder
                                }

                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = bgColor,
                                    border = BorderStroke(if (isSelected || isCurrentActivePrime || isEliminatingTarget) 1.5.dp else 0.8.dp, borderClr),
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .clip(RoundedCornerShape(6.dp))
                                        .clickable { selectedNumberForInspection = num }
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.fillMaxSize()
                                    ) {
                                        Text(
                                            text = num.toString(),
                                            fontWeight = if (state is SieveCellState.ConfirmedPrime || isCurrentActivePrime || state is SieveCellState.UnitOne) FontWeight.ExtraBold else FontWeight.Medium,
                                            fontSize = getScaledSp(8, fontSizePref),
                                            color = when {
                                                isEliminatingTarget || isCurrentActivePrime -> Color.Black
                                                state is SieveCellState.ConfirmedPrime -> Color.White
                                                state is SieveCellState.UnitOne -> if (isDark) Color.Gray else Color.DarkGray
                                                state is SieveCellState.EliminatedComposite -> if (isDark) Color.White.copy(alpha = 0.7f) else Color.Black.copy(alpha = 0.7f)
                                                else -> textColor
                                            }
                                        )

                                        // Strike indicator on composites
                                        if (state is SieveCellState.EliminatedComposite) {
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth(0.8f)
                                                    .height(1.dp)
                                                    .background(getPrimeColor(state.eliminatedByPrime).copy(alpha = 0.7f))
                                            )
                                        }

                                        // Unit One strike
                                        if (state is SieveCellState.UnitOne) {
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth(0.8f)
                                                    .height(1.dp)
                                                    .background(Color.Gray.copy(alpha = 0.8f))
                                            )
                                        }
                                    }
                                }
                            } else {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                }
            }

            // ==========================================
            // PLAYBACK CONTROLS
            // ==========================================
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Reset Button
                IconButton(
                    onClick = { resetSieve() },
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isDark) Color(0xFF1E293B) else Color(0xFFF1F5F9))
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = "Reset Sieve", tint = textColor, modifier = Modifier.size(18.dp))
                }

                // Step Back
                IconButton(
                    onClick = { stepBack() },
                    enabled = currentPrimeIndex >= 0,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isDark) Color(0xFF1E293B) else Color(0xFFF1F5F9))
                ) {
                    Icon(Icons.Default.SkipPrevious, contentDescription = "Previous Prime", tint = textColor, modifier = Modifier.size(18.dp))
                }

                // Play / Pause Main Button
                Button(
                    onClick = {
                        if (isCompleted) {
                            resetSieve()
                            isAutoPlaying = true
                        } else {
                            isAutoPlaying = !isAutoPlaying
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isAutoPlaying) Color(0xFFEF4444) else Color(0xFF10B981)
                    ),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                    modifier = Modifier.height(36.dp)
                ) {
                    Icon(
                        imageVector = if (isAutoPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isAutoPlaying) "PAUSE" else if (isCompleted) "REPLAY" else "AUTO SIEVE",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = Color.White
                    )
                }

                // Step Next
                IconButton(
                    onClick = { stepForward() },
                    enabled = !isCompleted,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isDark) Color(0xFF1E293B) else Color(0xFFF1F5F9))
                ) {
                    Icon(Icons.Default.SkipNext, contentDescription = "Next Prime", tint = textColor, modifier = Modifier.size(18.dp))
                }

                // Fast Forward / Complete
                IconButton(
                    onClick = { completeSieve() },
                    enabled = !isCompleted,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isDark) Color(0xFF1E293B) else Color(0xFFF1F5F9))
                ) {
                    Icon(Icons.Default.FastForward, contentDescription = "Complete Sieve", tint = textColor, modifier = Modifier.size(18.dp))
                }
            }

            // Speed Selector Chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Animation Speed:",
                    fontSize = getScaledSp(9, fontSizePref),
                    color = textColor.copy(alpha = 0.7f),
                    fontWeight = FontWeight.SemiBold
                )

                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    listOf(
                        "0.5x" to 600L,
                        "1x" to 350L,
                        "2x" to 150L,
                        "Fast" to 50L
                    ).forEach { (label, speedVal) ->
                        val isSpeedSel = (animationSpeedMs == speedVal)
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = if (isSpeedSel) (if (isDark) Color(0xFF334155) else Color(0xFFCBD5E1)) else Color.Transparent,
                            border = if (isSpeedSel) BorderStroke(1.dp, cardBorder) else null,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .clickable { animationSpeedMs = speedVal }
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = label,
                                fontSize = getScaledSp(9, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = if (isSpeedSel) textColor else textColor.copy(alpha = 0.5f)
                            )
                        }
                    }
                }
            }

            // ==========================================
            // COLOR CODED PRIME ELIMINATION LEGEND
            // ==========================================
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (isDark) Color(0xFF1E293B) else Color(0xFFF8FAFC),
                border = BorderStroke(1.dp, cardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "🎨 Prime Filter Legend (Multiples Eliminated By):",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = textColor.copy(alpha = 0.8f)
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        basePrimes.forEach { p ->
                            val color = getPrimeColor(p)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .clip(CircleShape)
                                        .background(color)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "p = $p",
                                    fontSize = getScaledSp(9, fontSizePref),
                                    fontWeight = FontWeight.Bold,
                                    color = textColor.copy(alpha = 0.9f)
                                )
                            }
                        }

                        // Confirmed Primes badge
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF10B981))
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Primes",
                                fontSize = getScaledSp(9, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF10B981)
                            )
                        }
                    }
                }
            }

            // ==========================================
            // LIVE NUMBER INSPECTION DIALOG / CARD
            // ==========================================
            selectedNumberForInspection?.let { num ->
                val state = cellStates[num] ?: SieveCellState.Unprocessed
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isDark) Color(0xFF1A2234) else Color(0xFFEFF6FF),
                    border = BorderStroke(1.5.dp, Color(0xFF3B82F6)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "🔍 Number $num Inspection",
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(11, fontSizePref),
                                color = Color(0xFF3B82F6)
                            )
                            IconButton(
                                onClick = { selectedNumberForInspection = null },
                                modifier = Modifier.size(20.dp)
                            ) {
                                Icon(Icons.Default.Close, contentDescription = "Close", tint = textColor, modifier = Modifier.size(14.dp))
                            }
                        }

                        Text(
                            text = when (state) {
                                is SieveCellState.UnitOne -> "1 is a special multiplicative identity. It only has 1 divisor (itself), so it cannot be prime (which requires exactly two distinct positive divisors)."
                                is SieveCellState.ConfirmedPrime, is SieveCellState.ActivePrime -> "$num is a PRIME NUMBER! It has no divisors other than 1 and $num."
                                is SieveCellState.EliminatedComposite -> "$num is a COMPOSITE NUMBER. It was filtered out because it is a multiple of prime ${state.eliminatedByPrime} ($num = ${state.eliminatedByPrime} × ${num / state.eliminatedByPrime})."
                                is SieveCellState.Unprocessed -> "$num has not been reached by the current sieve pass yet. Advance the sieve to inspect its fate!"
                            },
                            fontSize = getScaledSp(10, fontSizePref),
                            color = textColor,
                            lineHeight = 14.sp
                        )
                    }
                }
            }

            // ==========================================
            // LIVE STATISTICS SUMMARY
            // ==========================================
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isDark) Color(0xFF1E293B) else Color(0xFFF1F5F9),
                border = BorderStroke(1.dp, cardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Primes Discovered", fontSize = getScaledSp(9, fontSizePref), color = textColor.copy(alpha = 0.6f))
                        Text("$primesFound", fontWeight = FontWeight.ExtraBold, fontSize = getScaledSp(14, fontSizePref), color = Color(0xFF10B981))
                    }

                    Box(modifier = Modifier.width(1.dp).height(24.dp).background(cardBorder))

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Composites Crossed", fontSize = getScaledSp(9, fontSizePref), color = textColor.copy(alpha = 0.6f))
                        Text("$compositesEliminated", fontWeight = FontWeight.ExtraBold, fontSize = getScaledSp(14, fontSizePref), color = Color(0xFFEF4444))
                    }

                    Box(modifier = Modifier.width(1.dp).height(24.dp).background(cardBorder))

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        val density = if (maxLimit > 0) (primesFound.toDouble() / maxLimit * 100).toInt() else 0
                        Text("Prime Density", fontSize = getScaledSp(9, fontSizePref), color = textColor.copy(alpha = 0.6f))
                        Text("$density%", fontWeight = FontWeight.ExtraBold, fontSize = getScaledSp(14, fontSizePref), color = activeGold)
                    }
                }
            }

            // List of discovered primes ribbon
            val discoveredList = cellStates.filter { it.value is SieveCellState.ConfirmedPrime || it.value is SieveCellState.ActivePrime }.keys.sorted()
            if (discoveredList.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Discovered Primes π($maxLimit) = ${discoveredList.size}:",
                        fontSize = getScaledSp(9, fontSizePref),
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF10B981)
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        discoveredList.forEach { primeNum ->
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Color(0xFF10B981).copy(alpha = 0.15f),
                                border = BorderStroke(1.dp, Color(0xFF10B981).copy(alpha = 0.4f)),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .clickable { selectedNumberForInspection = primeNum }
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = primeNum.toString(),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(9, fontSizePref),
                                    color = if (isDark) Color(0xFFA7F3D0) else Color(0xFF065F46)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
