package com.example.utils

import kotlin.random.Random

enum class PracticeInputType {
    TEXT, NUMBER, YES_NO, MULTIPLE_CHOICE
}

data class PracticeStepQuestion(
    val stepIndex: Int, // 1 to 5
    val questionText: String,
    val inputLabel: String,
    val hintText: String,
    val correctAnswer: String,
    val inputType: PracticeInputType,
    val multipleChoiceOptions: List<String> = emptyList(),
    val explanation: String
)

data class ChallengeQuestion(
    val id: Int,
    val questionText: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

object PracticeAndChallengeGenerators {

    private val random = Random(System.currentTimeMillis())

    // Helper for composites
    private fun getRandomComposite(min: Int, max: Int): Int {
        var c = random.nextInt(min, max + 1)
        while (MathUtils.isPrime(c.toLong()) || c <= 3) {
            c = random.nextInt(min, max + 1)
        }
        return c
    }

    // Helper for primes
    private fun getRandomPrime(min: Int, max: Int): Int {
        var p = random.nextInt(min, max + 1)
        while (!MathUtils.isPrime(p.toLong())) {
            p = random.nextInt(min, max + 1)
        }
        return p
    }

    // List of small primes for RSA/DH
    private val primesUnder25 = listOf(2, 3, 5, 7, 11, 13, 17, 19, 23)

    fun generatePracticeSteps(unitNumber: Int): List<PracticeStepQuestion> {
        val namePair = MathUtils.getRandomTwoNames()
        val pName = namePair.first
        val pName2 = namePair.second

        val steps = mutableListOf<PracticeStepQuestion>()

        when (unitNumber) {
            1 -> { // Number Sensing
                // Step 1: Is X prime?
                val x1 = if (random.nextBoolean()) getRandomPrime(10, 80) else getRandomComposite(10, 80)
                val isXPrime = MathUtils.isPrime(x1.toLong())
                steps.add(PracticeStepQuestion(
                    stepIndex = 1,
                    questionText = "Is the number $x1 to be considered a prime number?",
                    inputLabel = "Answer 'Yes' or 'No'",
                    hintText = "A prime number has exactly two factors (1 and itself).",
                    correctAnswer = if (isXPrime) "Yes" else "No",
                    inputType = PracticeInputType.YES_NO,
                    explanation = "$x1 ${if(isXPrime) "is a prime number because it is only divisible by 1 and $x1." else "is composite because it is divisible by ${MathUtils.getSmallestPrimeDivisor(x1.toLong())}."}"
                ))

                // Step 2: Smallest prime divisor
                val x2 = getRandomComposite(15, 99)
                val smallestDiv = MathUtils.getSmallestPrimeDivisor(x2.toLong())
                steps.add(PracticeStepQuestion(
                    stepIndex = 2,
                    questionText = "What is the smallest prime divisor of $x2?",
                    inputLabel = "Enter a prime number",
                    hintText = "Try dividing by 2, 3, 5, 7, etc.",
                    correctAnswer = smallestDiv.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "The prime factorization of $x2 starts with $smallestDiv. Thus, its smallest prime divisor is $smallestDiv."
                ))

                // Step 3: Prime factorisation
                val x3 = getRandomComposite(12, 60)
                val factorStr = MathUtils.getPrimeFactorization(x3.toLong())
                steps.add(PracticeStepQuestion(
                    stepIndex = 3,
                    questionText = "Give the prime factorisation of $x3.",
                    inputLabel = "Format like 2^2*3 or 2*2*3",
                    hintText = "Separate prime factors with * or ×. Use power ^ if needed.",
                    correctAnswer = factorStr, // We will accept multiple formats in ViewModel check
                    inputType = PracticeInputType.TEXT,
                    explanation = "The prime factors of $x3 are multiplied together to give $x3. Factorization: $factorStr"
                ))

                // Step 4: Multiplicity
                val x4 = getRandomComposite(20, 80)
                val count = MathUtils.getPrimeFactorsWithMultiplicity(x4.toLong())
                steps.add(PracticeStepQuestion(
                    stepIndex = 4,
                    questionText = "How many total prime factors (with multiplicity) does the number $x4 have?",
                    inputLabel = "Enter a count",
                    hintText = "Count every single prime number in its expanded prime factor list.",
                    correctAnswer = count.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "$x4 factors into ${MathUtils.getPrimeFactorization(x4.toLong())} which has $count prime factors in total."
                ))

                // Step 5: Next prime (fully dynamic)
                val p = random.nextInt(5, 90)
                val nextP = MathUtils.getNextPrime(p.toLong())
                steps.add(PracticeStepQuestion(
                    stepIndex = 5,
                    questionText = "What is the next prime number strictly after $p?",
                    inputLabel = "Enter the next prime",
                    hintText = "Count up from $p and find the very first prime number.",
                    correctAnswer = nextP.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "The integers right after $p are tested until we find $nextP, which is the immediate prime after $p."
                ))
            }
            2 -> { // HCF & LCM
                val a = random.nextInt(15, 60)
                val b = random.nextInt(15, 60)
                val hcfVal = MathUtils.gcd(a.toLong(), b.toLong())
                val lcmVal = MathUtils.lcm(a.toLong(), b.toLong())

                // Step 1: HCF MC
                val hcfOptions = listOf(hcfVal, hcfVal + 2, hcfVal + 4, 1L).distinct().map { it.toString() }.shuffled()
                steps.add(PracticeStepQuestion(
                    stepIndex = 1,
                    questionText = "What is the highest common factor, HCF($a, $b)?",
                    inputLabel = "Choose options",
                    hintText = "The largest number that divides both $a and $b.",
                    correctAnswer = hcfVal.toString(),
                    inputType = PracticeInputType.MULTIPLE_CHOICE,
                    multipleChoiceOptions = hcfOptions,
                    explanation = "The factors of $a and $b overlap. The greatest divisor shared by both is $hcfVal."
                ))

                // Step 2: LCM
                steps.add(PracticeStepQuestion(
                    stepIndex = 2,
                    questionText = "Find the lowest common multiple, LCM($a, $b).",
                    inputLabel = "Enter LCM value",
                    hintText = "LCM(a,b) = (a * b) / HCF(a,b).",
                    correctAnswer = lcmVal.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "LCM($a, $b) = ($a × $b) / HCF($a,$b) = ($a × $b) / $hcfVal = $lcmVal."
                ))

                // Step 3: Missing number
                val randNo = random.nextInt(2, 6)
                val otherNum = hcfVal * randNo
                val customLcm = MathUtils.lcm(a.toLong(), otherNum)
                steps.add(PracticeStepQuestion(
                    stepIndex = 3,
                    questionText = "The HCF of two numbers is $hcfVal. One of the numbers is $a, and their LCM is $customLcm. Find the other number.",
                    inputLabel = "Enter other number",
                    hintText = "Product of two numbers is equal to the product of their HCF and LCM.",
                    correctAnswer = otherNum.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "Using (Number1 × Number2) = HCF × LCM, other = ($hcfVal × $customLcm) / $a = $otherNum."
                ))

                // Step 4: Word problem LCM
                val t1 = random.nextInt(4, 9)
                val t2 = random.nextInt(5, 11)
                val combinedLcm = MathUtils.lcm(t1.toLong(), t2.toLong())
                val optionsWord = listOf(combinedLcm, combinedLcm + t1, combinedLcm + t2, t1.toLong() * t2.toLong()).distinct().map { "$it days" }.shuffled()
                steps.add(PracticeStepQuestion(
                    stepIndex = 4,
                    questionText = "$pName buys trotro tickets every $t1 days, and $pName2 buys them every $t2 days. If they both buy tickets today, in how many days will they first meet to buy tickets again?",
                    inputLabel = "Choose the correct schedule in days",
                    hintText = "This is a lowest common multiple (LCM) problem for $t1 and $t2.",
                    correctAnswer = "$combinedLcm days",
                    inputType = PracticeInputType.MULTIPLE_CHOICE,
                    multipleChoiceOptions = optionsWord,
                    explanation = "They meet again at intervals that are multiples of both $t1 and $t2. The LCM($t1, $t2) is $combinedLcm."
                ))

                // Step 5: Rectangular paving HCF
                val sideWidth = random.nextInt(12, 36)
                val multiplier1 = random.nextInt(2, 5)
                val multiplier2 = random.nextInt(5, 8)
                val fieldLen = sideWidth * multiplier1
                val fieldWid = sideWidth * multiplier2
                val realHcf = MathUtils.gcd(fieldLen.toLong(), fieldWid.toLong())
                steps.add(PracticeStepQuestion(
                    stepIndex = 5,
                    questionText = "A rectangular field has length $fieldLen meters and width $fieldWid meters. What is the side length (in meters) of the largest identical square tiles that can exactly pave this entire field?",
                    inputLabel = "Enter side length (m)",
                    hintText = "Find the HCF of the length and width.",
                    correctAnswer = realHcf.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "To tile without cutting, the tile size must divide both dimensions exactly. HCF($fieldLen, $fieldWid) is $realHcf."
                ))
            }
            3 -> { // Euclidean Algorithm
                val a = random.nextInt(100, 200)
                val b = random.nextInt(30, 99)
                val q = a / b
                val r = a % b
                val gcdVal = MathUtils.gcd(a.toLong(), b.toLong())

                // Step 1: Remainder
                steps.add(PracticeStepQuestion(
                    stepIndex = 1,
                    questionText = "What is the remainder when $a is divided by $b?",
                    inputLabel = "Enter remainder",
                    hintText = "Evaluate R = $a - ($b * Q).",
                    correctAnswer = r.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "$a = $q × $b + $r. The remainder is $r."
                ))

                // Step 2: GCD
                steps.add(PracticeStepQuestion(
                    stepIndex = 2,
                    questionText = "What is the GCD of $a and $b?",
                    inputLabel = "Enter GCD",
                    hintText = "Continue the division steps until remainder is 0.",
                    correctAnswer = gcdVal.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "Following the Euclidean steps, the final non-zero remainder leads to GCD = $gcdVal."
                ))

                // Step 3: s and t coefficients
                val (_, s, t) = MathUtils.extendedGCD(a.toLong(), b.toLong())
                val correctCoefsStr = "[s=$s, t=$t]"
                val opt1 = "[s=$s, t=$t]"
                val opt2 = "[s=${s+2}, t=${t-2}]"
                val opt3 = "[s=${-s}, t=${-t}]"
                val opt4 = "[s=${t}, t=${s}]"
                val stepsOptions = listOf(opt1, opt2, opt3, opt4).distinct().shuffled()
                steps.add(PracticeStepQuestion(
                    stepIndex = 3,
                    questionText = "Find integers s and t such that $a × s + $b × t = GCD($a, $b).",
                    inputLabel = "Set coefficients",
                    hintText = "Use the Extended Euclidean Algorithm by back-substitution.",
                    correctAnswer = correctCoefsStr,
                    inputType = PracticeInputType.MULTIPLE_CHOICE,
                    multipleChoiceOptions = stepsOptions,
                    explanation = "Substitute backwards: $a × ($s) + $b × ($t) = $gcdVal."
                ))

                // Step 4: Word problem GCD
                val mangoes = gcdVal * random.nextInt(4, 7)
                val oranges = gcdVal * random.nextInt(7, 10)
                val possibleGCD = MathUtils.gcd(mangoes, oranges)
                val wordOptions = listOf(possibleGCD, possibleGCD + 1, 2L, 1L).distinct().map { "$it baskets" }.shuffled()
                steps.add(PracticeStepQuestion(
                    stepIndex = 4,
                    questionText = "$pName wants to put $mangoes mangoes and $oranges oranges into baskets. Each basket must have the same amount of each fruit, and there should be no fruit left over. What is the maximum number of baskets $pName can pack?",
                    inputLabel = "Choose basket count",
                    hintText = "Find the GCD of $mangoes and $oranges.",
                    correctAnswer = "$possibleGCD baskets",
                    inputType = PracticeInputType.MULTIPLE_CHOICE,
                    multipleChoiceOptions = wordOptions,
                    explanation = "The maximum identical divisions we can make is bounded by the GCD of fruit counts. GCD($mangoes, $oranges) is $possibleGCD."
                ))

                // Step 5: Count division steps
                val (_, gcdSteps) = MathUtils.gcdWithSteps(a.toLong(), b.toLong())
                // Steps count matches divisions (the lines starting with number additions/factors, we can count division entries)
                val stepCount = gcdSteps.filter { it.contains("=") && !it.contains("To find") }.size
                steps.add(PracticeStepQuestion(
                    stepIndex = 5,
                    questionText = "How many exact division equations are involved in the Euclidean algorithm for GCD($a, $b)?",
                    inputLabel = "Enter steps count",
                    hintText = "Write down the equations a = q * b + r. Count them until remainder is 0.",
                    correctAnswer = stepCount.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "Writing equations: GCD($a, $b) takes $stepCount divisions in total."
                ))
            }
            4 -> { // Modular Arithmetic
                val n = random.nextInt(4, 15)
                val a = random.nextInt(15, 60)
                val b = random.nextInt(10, 45)

                // Step 1: Addition mod n
                val sumAns = (a + b) % n
                steps.add(PracticeStepQuestion(
                    stepIndex = 1,
                    questionText = "Compute ($a + $b) mod $n.",
                    inputLabel = "Enter remainder (0 to ${n-1})",
                    hintText = "Add them together, then find the remainder when divided by $n.",
                    correctAnswer = sumAns.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "$a + $b = ${a+b}. Divided by $n, the remainder is $sumAns."
                ))

                // Step 2: Subtraction mod n
                val diffAns = MathUtils.modNormalize((a - b).toLong(), n.toLong())
                steps.add(PracticeStepQuestion(
                    stepIndex = 2,
                    questionText = "Compute ($a - $b) mod $n.",
                    inputLabel = "Enter value (0 to ${n-1})",
                    hintText = "If negative, add $n repeatedly until positive.",
                    correctAnswer = diffAns.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "$a - $b = ${a-b}, which mod $n is congruent to $diffAns."
                ))

                // Step 3: Multiplication mod n
                val prodAns = (a * b) % n
                steps.add(PracticeStepQuestion(
                    stepIndex = 3,
                    questionText = "Compute ($a × $b) mod $n.",
                    inputLabel = "Enter product remainder",
                    hintText = "Multiply and divide by $n, or do ($a mod $n) * ($b mod $n) mod $n.",
                    correctAnswer = prodAns.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "$a × $b = ${a*b}. Divided by $n, the remainder is $prodAns."
                ))

                // Step 4: Congruency
                val offset = if (random.nextBoolean()) 0 else random.nextInt(1, n)
                val matchingB = b + offset
                val isCongruent = (a - matchingB) % n == 0
                steps.add(PracticeStepQuestion(
                    stepIndex = 4,
                    questionText = "Is $a ≡ $matchingB (mod $n) true?",
                    inputLabel = "Answer 'Yes' or 'No'",
                    hintText = "Are they congruent? Yes if $a - $matchingB is divisible by $n.",
                    correctAnswer = if (isCongruent) "Yes" else "No",
                    inputType = PracticeInputType.YES_NO,
                    explanation = "$a - $matchingB = ${a-matchingB}, which is ${if (isCongruent) "" else "not "}divisible by $n."
                ))

                // Step 5: Power expansion
                val powAns = (a * a) % n
                steps.add(PracticeStepQuestion(
                    stepIndex = 5,
                    questionText = "What is the remainder when $a^2 is divided by $n?",
                    inputLabel = "Enter remainder",
                    hintText = "Compute a squared, then mod with $n.",
                    correctAnswer = powAns.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "$a^2 = ${a*a}. ${a*a} mod $n = $powAns."
                ))
            }
            5 -> { // Linear Congruences
                // Let's generate: ax ≡ b (mod m)
                // Case where solution exists
                val m = random.nextInt(5, 20)
                val a = random.nextInt(2, m - 1)
                val x = random.nextInt(0, m)
                val b = (a * x) % m
                val g = MathUtils.gcd(a.toLong(), m.toLong())

                // Step 1: Does solution exist?
                steps.add(PracticeStepQuestion(
                    stepIndex = 1,
                    questionText = "Does the linear congruence $a x ≡ $b (mod $m) have any solutions?",
                    inputLabel = "Answer 'Yes' or 'No'",
                    hintText = "A solution exists if and only if GCD($a, $m) divides $b.",
                    correctAnswer = "Yes",
                    inputType = PracticeInputType.YES_NO,
                    explanation = "GCD($a, $m) is $g, which divides $b. Thus, solutions exist."
                ))

                // Step 2: Coprime case solution
                // Let's make sure it's coprime
                var coprimeA = random.nextInt(2, m)
                while (MathUtils.gcd(coprimeA.toLong(), m.toLong()) != 1L) {
                    coprimeA = random.nextInt(2, m)
                }
                val coprimeX = random.nextInt(1, m)
                val coprimeB = (coprimeA * coprimeX) % m
                steps.add(PracticeStepQuestion(
                    stepIndex = 2,
                    questionText = "Find the unique solution x (0 ≤ x < $m) for $coprimeA x ≡ $coprimeB (mod $m).",
                    inputLabel = "Enter value of x",
                    hintText = "Find the modular inverse of $coprimeA mod $m and multiply by $coprimeB.",
                    correctAnswer = coprimeX.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "The modular multiplicative inverse of $coprimeA mod $m is ${MathUtils.modInverse(coprimeA.toLong(), m.toLong())} (since ${coprimeA} × ${MathUtils.modInverse(coprimeA.toLong(), m.toLong())} ≡ 1 mod $m). Multiplying both sides by this inverse isolates x: x ≡ (${MathUtils.modInverse(coprimeA.toLong(), m.toLong())} × $coprimeB) mod $m = $coprimeX."
                ))

                // Step 3: Find all solutions
                // Let's create a case with multiple solutions, say gcd = 2
                val mEven = 6 * random.nextInt(1, 3)
                val aEven = 2
                val bEven = 4
                // solutions should be 2, 5 mod 6 (or similar)
                // Solutions for 2x ≡ 4 mod mEven
                // x ≡ 2 mod (mEven / 2) -> x = 2 or x = 2 + mEven/2
                val s1 = 2
                val s2 = 2 + mEven / 2
                val solText = "$s1,$s2"
                steps.add(PracticeStepQuestion(
                    stepIndex = 3,
                    questionText = "Find all solutions for $aEven x ≡ $bEven (mod $mEven) in the range 0 ≤ x < $mEven.",
                    inputLabel = "Separate answers with comma, e.g. 1,4",
                    hintText = "There are GCD($aEven, $mEven) solutions because GCD divides $bEven.",
                    correctAnswer = solText,
                    inputType = PracticeInputType.TEXT,
                    explanation = "Solving gives x ≡ $s1 (mod ${mEven/2}). The values mod $mEven are $s1 and $s2."
                ))

                // Step 4: Word problem
                val ticketCost = 4
                val change = 3
                val modV = 5
                val optWC = "4x ≡ 3 (mod 5)"
                val optionsWP = listOf("4x ≡ 3 (mod 5)", "3x ≡ 4 (mod 5)", "4x + 3 ≡ 0 (mod 5)", "4x ≡ 0 (mod 3)").shuffled()
                steps.add(PracticeStepQuestion(
                    stepIndex = 4,
                    questionText = "$pName buys multiple items costing $ticketCost cedis each. He offers a 5-cedi note and gets $change cedis in change. Which modular equation models this?",
                    inputLabel = "Choose modeling equation",
                    hintText = "Cost * count is congruent to change modulo payment base.",
                    correctAnswer = optWC,
                    inputType = PracticeInputType.MULTIPLE_CHOICE,
                    multipleChoiceOptions = optionsWP,
                    explanation = "The total cost of items $ticketCost x is equal to some multiples of 5 cedis plus change of $change. Hence, $ticketCost x ≡ $change (mod 5)."
                ))

                // Step 5: Smallest CRT
                val m1 = 3L
                val m2 = 5L
                val r1 = random.nextInt(1, 3).toLong()
                val r2 = random.nextInt(1, 5).toLong()
                val crtAns = MathUtils.solveCRT(listOf(r1 to m1, r2 to m2)) ?: 0
                steps.add(PracticeStepQuestion(
                    stepIndex = 5,
                    questionText = "Find the smallest positive integer x that satisfies both: x ≡ $r1 (mod $m1) and x ≡ $r2 (mod $m2).",
                    inputLabel = "Enter value of x",
                    hintText = "Use the Chinese Remainder Theorem or manual testing of remainders.",
                    correctAnswer = crtAns.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "Testing numbers congruent to $r2 mod $m2 (e.g. $r2, ${r2+5}, ${r2+10}), we find $crtAns is the first that is congruent to $r1 mod $m1."
                ))
            }
            6 -> { // CRT
                val coprimePairs = listOf(
                    3L to 5L, 3L to 7L, 3L to 8L, 3L to 10L, 3L to 11L,
                    4L to 5L, 4L to 7L, 4L to 9L, 4L to 11L,
                    5L to 7L, 5L to 8L, 5L to 9L, 5L to 11L, 5L to 12L,
                    7L to 8L, 7L to 9L, 7L to 10L, 7L to 11L, 7L to 12L
                )
                val pair = coprimePairs.random()
                val m1 = pair.first
                val m2 = pair.second
                val r1 = random.nextInt(0, m1.toInt()).toLong()
                val r2 = random.nextInt(0, m2.toInt()).toLong()
                val crtAns = MathUtils.solveCRT(listOf(r1 to m1, r2 to m2)) ?: 0

                // Step 1: Solve two congruences
                steps.add(PracticeStepQuestion(
                    stepIndex = 1,
                    questionText = "Solve for x: x ≡ $r1 (mod $m1) and x ≡ $r2 (mod $m2). What is the smallest positive x?",
                    inputLabel = "Enter value",
                    hintText = "Check numbers congruent to $r2 mod $m2.",
                    correctAnswer = crtAns.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "The smallest positive x satisfying $crtAns ≡ $r1 (mod $m1) and $crtAns ≡ $r2 (mod $m2) is $crtAns."
                ))

                // Step 2: Does candidate fit?
                val cand = crtAns + (if (random.nextBoolean()) 0 else m1 * m2)
                val testMatch = (cand % m1 == r1) && (cand % m2 == r2)
                steps.add(PracticeStepQuestion(
                    stepIndex = 2,
                    questionText = "Does the number $cand satisfy both x ≡ $r1 (mod $m1) and x ≡ $r2 (mod $m2)?",
                    inputLabel = "Answer 'Yes' or 'No'",
                    hintText = "Test if $cand divided by $m1 leaves remainder $r1, and divided by $m2 leaves $r2.",
                    correctAnswer = if (testMatch) "Yes" else "No",
                    inputType = PracticeInputType.YES_NO,
                    explanation = "$cand mod $m1 is ${cand % m1} and $cand mod $m2 is ${cand % m2}."
                ))

                // Step 3: 3 Mod moduli (3, 5, 7)
                val rA = random.nextInt(0, 3).toLong()
                val rB = random.nextInt(0, 5).toLong()
                val rC = random.nextInt(0, 7).toLong()
                val crtBig = MathUtils.solveCRT(listOf(rA to 3L, rB to 5L, rC to 7L)) ?: 0
                steps.add(PracticeStepQuestion(
                    stepIndex = 3,
                    questionText = "Solve x ≡ $rA (mod 3), x ≡ $rB (mod 5), and x ≡ $rC (mod 7). Find the unique solution x < 105.",
                    inputLabel = "Enter value of x",
                    hintText = "Use the CRT formula or test steps. Smallest solution is unique mod 105.",
                    correctAnswer = crtBig.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "x = ($rA × 70 + $rB × 21 + $rC × 15) mod 105 = $crtBig."
                ))

                // Step 4: Word problem (egg count)
                val modE1 = listOf(3L, 4L, 5L).random()
                var modE2 = listOf(4L, 5L, 7L).random()
                while (MathUtils.gcd(modE1, modE2) != 1L) {
                    modE2 = listOf(4L, 5L, 7L).random()
                }
                val remA = random.nextInt(1, modE1.toInt()).toLong()
                val remB = random.nextInt(1, modE2.toInt()).toLong()
                val eggAns = MathUtils.solveCRT(listOf(remA to modE1, remB to modE2)) ?: 0
                steps.add(PracticeStepQuestion(
                    stepIndex = 4,
                    questionText = "$pName has eggs. When he counts them in groups of $modE1, there are $remA eggs left over. When counted in groups of $modE2, there are $remB left over. What is the smallest positive number of eggs $pName could have?",
                    inputLabel = "Enter egg count",
                    hintText = "This translates to x ≡ $remA (mod $modE1) and x ≡ $remB (mod $modE2).",
                    correctAnswer = eggAns.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "Applying the CRT to remainder $remA mod $modE1 and $remB mod $modE2 yields the smallest solution $eggAns."
                ))

                // Step 5: Egg counting word problem (another variation)
                val modF1 = listOf(3L, 4L, 5L).random()
                var modF2 = listOf(5L, 7L, 8L).random()
                while (MathUtils.gcd(modF1, modF2) != 1L) {
                    modF2 = listOf(5L, 7L, 8L).random()
                }
                val remC = random.nextInt(1, modF1.toInt()).toLong()
                val remD = random.nextInt(1, modF2.toInt()).toLong()
                val finalAns = MathUtils.solveCRT(listOf(remC to modF1, remD to modF2)) ?: 0
                steps.add(PracticeStepQuestion(
                    stepIndex = 5,
                    questionText = "$pName2 packs yams. When counted in bags of $modF1, $remC are left. When packaged in bags of $modF2, $remD are left. What is the smallest possible number of yams?",
                    inputLabel = "Enter yam count",
                    hintText = "Solve x ≡ $remC (mod $modF1) and x ≡ $remD (mod $modF2).",
                    correctAnswer = finalAns.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "By checking y = $remD + ${modF2}k, we get the smallest positive solution congruent to $remC mod $modF1, which is $finalAns."
                ))
            }
            7 -> { // Primitive roots
                val p = primesUnder25.filter { it in 5..23 }.random().toLong()
                val roots = MathUtils.getPrimitiveRoots(p)
                val g = if (roots.isNotEmpty()) roots.random() else 2L
                val nonG = (2 until p).first { !roots.contains(it) }.toLong()

                // Step 1: Is primitive root?
                val primitiveCandidate = if (random.nextBoolean()) g else nonG
                val isP = MathUtils.isPrimitiveRoot(primitiveCandidate, p)
                steps.add(PracticeStepQuestion(
                    stepIndex = 1,
                    questionText = "Is $primitiveCandidate a primitive root modulo $p?",
                    inputLabel = "Answer 'Yes' or 'No'",
                    hintText = "A primitive root is a number whose powers generate all integers from 1 to p-1 modulo p.",
                    correctAnswer = if (isP) "Yes" else "No",
                    inputType = PracticeInputType.YES_NO,
                    explanation = "$primitiveCandidate is ${if(isP) "" else "not "}a primitive root mod $p. Order of $primitiveCandidate mod $p is ${MathUtils.getOrder(primitiveCandidate, p)}."
                ))

                // Step 2: Discrete Log
                val k = random.nextInt(2, (p - 1).toInt()).toLong()
                val h = MathUtils.modExponentiation(g, k, p)
                steps.add(PracticeStepQuestion(
                    stepIndex = 2,
                    questionText = "Find the discrete log k such that $g^k ≡ $h (mod $p).",
                    inputLabel = "Enter power k",
                    hintText = "Compute g^1, g^2, g^3, ... mod p until you get $h.",
                    correctAnswer = k.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "Indeed, $g^$k ≡ $h (mod $p), so the discrete log is $k."
                ))

                // Step 3: Diffie-Hellman step
                val priA = random.nextInt(2, (p - 2).toInt()).toLong()
                val pubA = MathUtils.modExponentiation(g, priA, p)
                steps.add(PracticeStepQuestion(
                    stepIndex = 3,
                    questionText = "In a Diffie-Hellman exchange with prime p = $p and generator g = $g, your private exponent is a = $priA. What is your public key value?",
                    inputLabel = "Enter public key",
                    hintText = "Compute g^a mod p.",
                    correctAnswer = pubA.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "Your public value = $g^$priA mod $p = $pubA."
                ))

                // Step 4: Order of number (fully dynamic)
                val testNum = random.nextInt(2, p.toInt() - 1).toLong()
                val order = MathUtils.getOrder(testNum, p)
                steps.add(PracticeStepQuestion(
                    stepIndex = 4,
                    questionText = "What is the mathematical order of $testNum modulo $p?",
                    inputLabel = "Enter active order k > 0",
                    hintText = "Smallest positive k such that testNum^k ≡ 1 mod p.",
                    correctAnswer = order.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "Powers of $testNum mod $p: ${List(order.toInt()) { MathUtils.modExponentiation(testNum, (it + 1).toLong(), p) }}. Smallest with remainder 1 is exponent $order."
                ))

                // Step 5: Duplicate of order mod p
                val anotherNum = (2 until p).first { it != testNum }.toLong()
                val orderAnother = MathUtils.getOrder(anotherNum, p)
                steps.add(PracticeStepQuestion(
                    stepIndex = 5,
                    questionText = "Determine the order of $anotherNum modulo $p.",
                    inputLabel = "Enter order",
                    hintText = "Test values of anotherNum^k mod p starting from k=1.",
                    correctAnswer = orderAnother.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "The smallest positive exponent making $anotherNum^k congruent to 1 mod $p is $orderAnother."
                ))
            }
            8 -> { // RSA An Approach to Data Protection
                val primes = listOf(3, 5, 7, 11, 13)
                val p = primes.filter { it < 13 }.random().toLong()
                var q = primes.filter { it < 13 && it != p.toInt() }.random().toLong()
                val n = p * q
                val phi = (p - 1) * (q - 1)

                // Finder for valid e
                var e = 3L
                while (MathUtils.gcd(e, phi) != 1L) {
                    e += 2L
                }
                val d = MathUtils.modInverse(e, phi) ?: 1L

                // Step 1: n and phi
                steps.add(PracticeStepQuestion(
                    stepIndex = 1,
                    questionText = "Given distinct primes p = $p and q = $q, compute the modulus n and the totient value φ(n).",
                    inputLabel = "Enter format 'n,phi' e.g. 15,8",
                    hintText = "n = p * q, and phi = (p - 1) * (q - 1).",
                    correctAnswer = "$n,$phi",
                    inputType = PracticeInputType.TEXT,
                    explanation = "n = $p × $q = $n. φ(n) = (${p-1}) × (${q-1}) = $phi."
                ))

                // Step 2: Valid e
                val invalidE = 2L
                val eList = listOf(e, invalidE, phi, phi * 2).distinct().map { it.toString() }.shuffled()
                steps.add(PracticeStepQuestion(
                    stepIndex = 2,
                    questionText = "Which value of encryption exponent e is mathematically valid for this setup?",
                    inputLabel = "Choose options",
                    hintText = "e must be coprime to φ(n) (GCD(e, φ(n)) = 1) and 1 < e < φ(n).",
                    correctAnswer = e.toString(),
                    inputType = PracticeInputType.MULTIPLE_CHOICE,
                    multipleChoiceOptions = eList,
                    explanation = "Because GCD($e, $phi) is 1, e = $e is valid."
                ))

                // Step 3: Compute d
                steps.add(PracticeStepQuestion(
                    stepIndex = 3,
                    questionText = "Compute the decryption index d, which is the modular inverse of e = $e mod φ(n) = $phi.",
                    inputLabel = "Enter inverse d",
                    hintText = "Solve e * d ≡ 1 (mod φ(n)).",
                    correctAnswer = d.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "Multiply $e and $d to check: ($e × $d) = ${e*d} ≡ 1 (mod $phi)."
                ))

                // Step 4: Encrypt
                val m = random.nextInt(2, (n - 1).coerceAtMost(8).toInt()).toLong()
                val c = MathUtils.modExponentiation(m, e, n)
                steps.add(PracticeStepQuestion(
                    stepIndex = 4,
                    questionText = "Encrypt the message m = $m using public exponent e = $e and modulus n = $n.",
                    inputLabel = "Enter cipher value",
                    hintText = "Compute c = m^e mod n.",
                    correctAnswer = c.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "The cipher value c = $m^$e mod $n = $c."
                ))

                // Step 5: Decrypt (fully dynamic)
                steps.add(PracticeStepQuestion(
                    stepIndex = 5,
                    questionText = "Decrypt the cipher text c = $c using your private key d = $d and modulus n = $n.",
                    inputLabel = "Enter decrypted message",
                    hintText = "Compute m = c^d mod n.",
                    correctAnswer = m.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "m = $c^$d mod $n = $m, giving back the original message."
                ))
            }
            9 -> { // Diffie‑Hellman
                val p = primesUnder25.filter { it in 11..23 }.random().toLong()
                val roots = MathUtils.getPrimitiveRoots(p)
                val g = if (roots.isNotEmpty()) roots.random() else 2L
                val a = random.nextInt(3, 10).toLong()
                val b = random.nextInt(3, 10).toLong()
                val pubA = MathUtils.modExponentiation(g, a, p)
                val pubB = MathUtils.modExponentiation(g, b, p)
                val secret = MathUtils.modExponentiation(pubB, a, p)

                // Step 1: Public value
                steps.add(PracticeStepQuestion(
                    stepIndex = 1,
                    questionText = "In a Diffie-Hellman key exchange with prime p = $p and generator g = $g, your private key is a = $a. Compute your public key value.",
                    inputLabel = "Enter public value",
                    hintText = "Public key = g^a mod p.",
                    correctAnswer = pubA.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "$g^$a mod $p = $pubA."
                ))

                // Step 2: Shared secret from partner's public
                steps.add(PracticeStepQuestion(
                    stepIndex = 2,
                    questionText = "Your partner's public key is B = $pubB and your private exponent is a = $a. Compute the shared secret key.",
                    inputLabel = "Enter secret",
                    hintText = "Shared Secret = B^a mod p.",
                    correctAnswer = secret.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "Secret = $pubB^$a mod $p = $secret."
                ))

                // Step 3: Secret from both publics
                steps.add(PracticeStepQuestion(
                    stepIndex = 3,
                    questionText = "Given a setup with prime p = $p, generator g = $g, Alice reports public A = $pubA and Bob reports public B = $pubB. Alice's secret key was $a. Compute the shared secret key.",
                    inputLabel = "Enter shared key",
                    hintText = "The shared secret is the same for both Bob and Alice: B^a mod p.",
                    correctAnswer = secret.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "Both arrive at the same key: B^a mod p = A^b mod p = $secret."
                ))

                // Step 4: Security question (Eve can calculate?)
                val wpSecretCorrect = "No, because solving the discrete logarithm problem ($g^a ≡ A mod $p) is mathematically hard."
                val securityOptions = listOf(
                    "No, because solving the discrete logarithm problem is mathematically hard to do.",
                    "Yes, by multiplying Alice's public and Bob's public together.",
                    "Yes, by dividing Bob's public key by the generator g.",
                    "Yes, Alice transmits the private exponent over the network."
                ).shuffled()
                steps.add(PracticeStepQuestion(
                    stepIndex = 4,
                    questionText = "If Eve eavesdrops and intercepts prime p = $p, generator g = $g, plus public values A = $pubA and B = $pubB, can she easily compute the shared secret?",
                    inputLabel = "Choose answer",
                    hintText = "Think about the Discrete Logarithm Problem.",
                    correctAnswer = securityOptions.first { it.startsWith("No") },
                    inputType = PracticeInputType.MULTIPLE_CHOICE,
                    multipleChoiceOptions = securityOptions,
                    explanation = "Eve only sees A and B. She would need to find the private exponents a or b to get the secret, which requires calculating discrete logarithms—a hard computational task."
                ))

                // Step 5: Challenge Security duplicates (fully dynamic)
                val securityOptions5 = listOf(
                    "No, because the discrete logarithm step is computationally hard, making it secure.",
                    "Yes, she can just compute (A * B) mod p.",
                    "Yes, using simple subtraction.",
                    "Yes, Diffie-Hellman transmits private parameters in plain text."
                ).shuffled()
                steps.add(PracticeStepQuestion(
                    stepIndex = 5,
                    questionText = "When doing an approach to data protection, why is information secure from eavesdroppers in the Diffie-Hellman algorithm?",
                    inputLabel = "Choose correct explanation",
                    hintText = "Think of why the math works visually and secretively.",
                    correctAnswer = securityOptions5.first { it.startsWith("No") },
                    inputType = PracticeInputType.MULTIPLE_CHOICE,
                    multipleChoiceOptions = securityOptions5,
                    explanation = "Diffie-Hellman relies on the extreme difficulty of the discrete logarithm problem over finite fields, meaning Eve cannot easily recover private exponents."
                ))
            }
            10 -> { // Classical Ciphers
                val charList = listOf('A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z')
                val baseChar = charList.random()
                val xVal = baseChar - 'A'
                val k = random.nextInt(3, 15)
                val encryptedVal = (xVal + k) % 26
                val encryptedChar = ('A' + encryptedVal)

                // Step 1: Caesar Encryption
                steps.add(PracticeStepQuestion(
                    stepIndex = 1,
                    questionText = "Encrypt the letter '$baseChar' (where A = 0, B = 1, ... $baseChar = $xVal) using a Caesar Cipher with shift key K = $k.",
                    inputLabel = "Enter uppercase letter",
                    hintText = "Formula: E(x) = (x + K) mod 26.",
                    correctAnswer = encryptedChar.toString(),
                    inputType = PracticeInputType.TEXT,
                    explanation = "E($xVal) = ($xVal + $k) mod 26 = ${xVal + k} mod 26 = $encryptedVal, which corresponds to the letter '$encryptedChar'."
                ))

                // Step 2: Caesar Decryption
                val decChar = charList.random()
                val decX = decChar - 'A'
                val kDec = random.nextInt(3, 15)
                val decEncryptedVal = (decX + kDec) % 26
                val decEncryptedChar = ('A' + decEncryptedVal)
                steps.add(PracticeStepQuestion(
                    stepIndex = 2,
                    questionText = "Decrypt the Caesar ciphertext letter '$decEncryptedChar' (value $decEncryptedVal) knowing the shift key is K = $kDec.",
                    inputLabel = "Enter decrypted uppercase letter",
                    hintText = "Formula: D(y) = (y - K) mod 26. If negative, add 26.",
                    correctAnswer = decChar.toString(),
                    inputType = PracticeInputType.TEXT,
                    explanation = "D($decEncryptedVal) = ($decEncryptedVal - $kDec) mod 26 = ${decEncryptedVal - kDec}. Since ${decEncryptedVal - kDec} ${if (decEncryptedVal - kDec < 0) "is negative, add 26: ${decEncryptedVal - kDec + 26}" else "is positive" } = $decX, which corresponds to '$decChar'."
                ))

                // Step 3: Coprimality Check for Affine
                val validA = listOf(3, 5, 7, 9, 11, 15, 17, 19, 21, 23, 25).random()
                val invalidA = listOf(2, 4, 6, 8, 10, 12, 13, 14, 16, 18, 20, 22, 24).random()
                steps.add(PracticeStepQuestion(
                    stepIndex = 3,
                    questionText = "For an Affine Cipher E(x) = (a × x + b) mod 26, which of the following multipliers 'a' is a VALID key (so decryption is mathematically possible)? Options: $validA or $invalidA.",
                    inputLabel = "Enter the valid multiplier",
                    hintText = "A multiplier 'a' is valid if and only if GCD(a, 26) = 1.",
                    correctAnswer = validA.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "For decryption to work, 'a' must have a modular inverse modulo 26, which exists if and only if GCD(a, 26) = 1. GCD($validA, 26) = 1 (coprime), whereas GCD($invalidA, 26) = ${MathUtils.gcd(invalidA.toLong(), 26)} > 1."
                ))

                // Step 4: Affine Encryption Calculation
                val affA = validA
                val affB = random.nextInt(1, 10)
                val affChar = listOf('A', 'B', 'C', 'D', 'E', 'F', 'G', 'H').random()
                val affX = affChar - 'A'
                val affEncryptedVal = (affA * affX + affB) % 26
                val affEncryptedChar = ('A' + affEncryptedVal)
                steps.add(PracticeStepQuestion(
                    stepIndex = 4,
                    questionText = "Using an Affine Cipher E(x) = ($affA × x + $affB) mod 26, encrypt the plaintext letter '$affChar' (value $affX).",
                    inputLabel = "Enter uppercase letter",
                    hintText = "E(x) = (a * x + b) mod 26.",
                    correctAnswer = affEncryptedChar.toString(),
                    inputType = PracticeInputType.TEXT,
                    explanation = "E($affX) = ($affA × $affX + $affB) mod 26 = ${affA * affX + affB} mod 26 = $affEncryptedVal, which corresponds to the letter '$affEncryptedChar'."
                ))

                // Step 5: Affine Decryption Explanation / Multiplicative Inverse
                val affInverse = MathUtils.modInverse(affA.toLong(), 26L) ?: 1L
                steps.add(PracticeStepQuestion(
                    stepIndex = 5,
                    questionText = "To decrypt an Affine Cipher with multiplier a = $affA, you need its modular inverse modulo 26 (such that $affA × a⁻¹ ≡ 1 mod 26). What is this modular inverse?",
                    inputLabel = "Enter modular inverse",
                    hintText = "Test integers x from 1 to 25 to see which one makes ($affA * x) mod 26 = 1.",
                    correctAnswer = affInverse.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "The modular inverse of $affA mod 26 is $affInverse because ($affA × $affInverse) = ${affA * affInverse}, which leaves a remainder of 1 when divided by 26 (${affA * affInverse} mod 26 = 1)."
                ))
            }
            11 -> { // Euler's Totient Function
                val coprimePairs = listOf(
                    Pair(8, 15) to "Yes",
                    Pair(9, 14) to "Yes",
                    Pair(12, 25) to "Yes",
                    Pair(6, 15) to "No",
                    Pair(10, 25) to "No",
                    Pair(14, 21) to "No"
                )
                val chosenPair = coprimePairs.random()
                val n1 = chosenPair.first.first
                val n2 = chosenPair.first.second
                val isCoprime = chosenPair.second
                steps.add(PracticeStepQuestion(
                    stepIndex = 1,
                    questionText = "Are the numbers $n1 and $n2 coprime to each other?",
                    inputLabel = "Answer 'Yes' or 'No'",
                    hintText = "Two numbers are coprime if their Greatest Common Divisor (GCD) is exactly 1.",
                    correctAnswer = isCoprime,
                    inputType = PracticeInputType.YES_NO,
                    explanation = "GCD($n1, $n2) = ${MathUtils.gcd(n1.toLong(), n2.toLong())}. Since the GCD is ${if (isCoprime == "Yes") "1, they are indeed coprime." else "greater than 1, they are not coprime."}"
                ))

                // Step 2: Totient of a prime p
                val primeVal = listOf(11, 13, 17, 19, 23).random()
                steps.add(PracticeStepQuestion(
                    stepIndex = 2,
                    questionText = "Calculate the Euler's Totient value φ($primeVal) for the prime number $primeVal.",
                    inputLabel = "Enter a whole number",
                    hintText = "For any prime number p, φ(p) = p - 1.",
                    correctAnswer = (primeVal - 1).toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "Since $primeVal is a prime number, all positive integers less than $primeVal are coprime to it. Therefore, φ($primeVal) = $primeVal - 1 = ${primeVal - 1}."
                ))

                // Step 3: Counting for small composite n
                val smallComposites = listOf(
                    9 to 6,   // coprimes: 1, 2, 4, 5, 7, 8
                    8 to 4,   // coprimes: 1, 3, 5, 7
                    10 to 4   // coprimes: 1, 3, 7, 9
                )
                val chosenSmall = smallComposites.random()
                val compN = chosenSmall.first
                val totN = chosenSmall.second
                val coprimesList = when (compN) {
                    9 -> "{1, 2, 4, 5, 7, 8}"
                    8 -> "{1, 3, 5, 7}"
                    else -> "{1, 3, 7, 9}"
                }
                steps.add(PracticeStepQuestion(
                    stepIndex = 3,
                    questionText = "Find the value of φ($compN) by counting the positive integers less than $compN that share no common factors with $compN.",
                    inputLabel = "Enter the totient count",
                    hintText = "List numbers up to $compN and filter out those that share factors with $compN.",
                    correctAnswer = totN.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "The positive integers less than or equal to $compN that are coprime to $compN are $coprimesList. Counting them gives exactly $totN, so φ($compN) = $totN."
                ))

                // Step 4: Totient of a product of two distinct primes
                val primesPair = listOf(
                    Pair(3, 11) to 20, // 2 * 10
                    Pair(5, 7) to 24,  // 4 * 6
                    Pair(3, 7) to 12   // 2 * 6
                ).random()
                val pr1 = primesPair.first.first
                val pr2 = primesPair.first.second
                val totProd = primesPair.second
                steps.add(PracticeStepQuestion(
                    stepIndex = 4,
                    questionText = "Calculate the Euler's Totient value φ(${pr1 * pr2}) for the number ${pr1 * pr2}, which is the product of distinct primes $pr1 and $pr2.",
                    inputLabel = "Enter the totient value",
                    hintText = "For two coprime numbers a and b, φ(a × b) = φ(a) × φ(b). Since they are prime, φ(p) = p - 1.",
                    correctAnswer = totProd.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "φ(${pr1 * pr2}) = φ($pr1) × φ($pr2) = ($pr1 - 1) × ($pr2 - 1) = ${pr1 - 1} × ${pr2 - 1} = $totProd."
                ))

                // Step 5: Euler's Product Formula
                val formulaTargets = listOf(
                    12 to 4,   // 12 * 1/2 * 2/3 = 4
                    18 to 6,   // 18 * 1/2 * 2/3 = 6
                    20 to 8    // 20 * 1/2 * 4/5 = 8
                ).random()
                val targetN = formulaTargets.first
                val targetTot = formulaTargets.second
                val primeFactorsStr = when (targetN) {
                    12 -> "2 and 3"
                    18 -> "2 and 3"
                    else -> "2 and 5"
                }
                val formulaCalculationStr = when (targetN) {
                    12 -> "12 × (1 - 1/2) × (1 - 1/3) = 12 × (1/2) × (2/3) = 4"
                    18 -> "18 × (1 - 1/2) × (1 - 1/3) = 18 × (1/2) × (2/3) = 6"
                    else -> "20 × (1 - 1/2) × (1 - 1/5) = 20 × (1/2) × (4/5) = 8"
                }
                steps.add(PracticeStepQuestion(
                    stepIndex = 5,
                    questionText = "Use Euler's Product Formula to calculate φ($targetN).",
                    inputLabel = "Enter the final totient value",
                    hintText = "Formula: φ(n) = n × ∏(1 - 1/p) for each unique prime factor p.",
                    correctAnswer = targetTot.toString(),
                    inputType = PracticeInputType.NUMBER,
                    explanation = "The unique prime factors of $targetN are $primeFactorsStr. Using Euler's Product Formula: φ($targetN) = $formulaCalculationStr."
                ))
            }
        }
        return steps
    }

    fun generateChallengeQuestions(unitNumber: Int): List<ChallengeQuestion> {
        val practice = generatePracticeSteps(unitNumber)
        // Let's create exactly 3 challenge questions from our random layouts.
        // We can sample 3 steps and convert them, or we can transform steps into Multiple Choice format!
        // This is brilliantly generic and guarantees that the questions are matched to what they learned!
        
        val sampledSteps = practice.shuffled().take(3)
        return sampledSteps.mapIndexed { idx, step ->
            val correctAns = step.correctAnswer
            
            // Build options
            val optionsList = mutableListOf<String>()
            optionsList.add(correctAns)
            
            // Generate some distractors
            if (step.inputType == PracticeInputType.YES_NO) {
                val dist = if (correctAns.lowercase() == "yes") "No" else "Yes"
                optionsList.add(dist)
            } else if (step.inputType == PracticeInputType.MULTIPLE_CHOICE) {
                optionsList.addAll(step.multipleChoiceOptions.filter { it != correctAns })
            } else {
                // Number or Text: let's generate numerical or text offsets
                val numericVal = correctAns.toLongOrNull()
                if (numericVal != null) {
                    val factors = listOf(-1, 1, 2, -2)
                    for (f in factors) {
                        val offsetVal = numericVal + f * (1 + random.nextInt(3))
                        if (offsetVal >= 0 && offsetVal != numericVal) {
                            optionsList.add(offsetVal.toString())
                        }
                    }
                } else {
                    // Try to generate some alternative formats/values
                    optionsList.add("None of these")
                    optionsList.add(correctAns.uppercase())
                    optionsList.add(correctAns + " + k")
                }
            }

            val distinctOptionsList = mutableListOf<String>()
            for (opt in optionsList) {
                if (distinctOptionsList.none { MathUtils.EquivalenceChecker.isEquivalent(it, opt) }) {
                    distinctOptionsList.add(opt)
                }
            }
            val finalOptions = distinctOptionsList.shuffled().take(4)
            val correctIdx = finalOptions.indexOf(correctAns).coerceAtLeast(0)
            
            // Double check if the correct answer is indeed in options
            val optionsWithCorrect = if (finalOptions.contains(correctAns)) finalOptions else finalOptions.toMutableList().apply { 
                val mathEquivIdx = finalOptions.indexOfFirst { MathUtils.EquivalenceChecker.isEquivalent(it, correctAns) }
                if (mathEquivIdx >= 0) {
                    set(mathEquivIdx, correctAns)
                } else {
                    set(0, correctAns)
                }
            }.shuffled()
            val newCorrectIdx = optionsWithCorrect.indexOf(correctAns)

            ChallengeQuestion(
                id = idx + 1,
                questionText = step.questionText,
                options = optionsWithCorrect,
                correctIndex = newCorrectIdx,
                explanation = step.explanation
            )
        }
    }
}
