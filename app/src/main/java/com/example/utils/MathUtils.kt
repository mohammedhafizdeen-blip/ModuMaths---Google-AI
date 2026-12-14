package com.example.utils

import kotlin.math.sqrt

object MathUtils {

    // Diverse Name Pool
    private val akanNames = listOf("Kofi", "Ama", "Adwoa", "Yaw", "Esi", "Kwame", "Akua", "Mensah", "Abena", "Kwasi")
    private val muslimNames = listOf("Amina", "Abdul", "Fatima", "Ibrahim", "Mariam", "Osman", "Zainab", "Iddrisu", "Rashid", "Aisha")
    private val northernNames = listOf("Abubakari", "Abiba", "Sumaila", "Ayishetu", "Munkaila", "Zenabu", "Alhassan", "Wuni", "Awindor", "Atiah")
    
    private val allNames = akanNames + muslimNames + northernNames

    fun getRandomName(): String {
        return allNames.random()
    }

    fun getRandomTwoNames(): Pair<String, String> {
        val n1 = allNames.random()
        var n2 = allNames.random()
        while (n2 == n1) {
            n2 = allNames.random()
        }
        return Pair(n1, n2)
    }

    fun formatScientificMath(input: String): String {
        val superscripts = mapOf(
            '0' to '⁰', '1' to '¹', '2' to '²', '3' to '³', '4' to '⁴',
            '5' to '⁵', '6' to '⁶', '7' to '⁷', '8' to '⁸', '9' to '⁹',
            'a' to 'ᵃ', 'b' to 'ᵇ', 'c' to 'ᶜ', 'd' to 'ᵈ', 'e' to 'ᵉ',
            'f' to 'ᶠ', 'g' to 'ᵍ', 'h' to 'ʰ', 'i' to 'ⁱ', 'j' to 'ʲ',
            'k' to 'ᵏ', 'l' to 'ˡ', 'm' to 'ᵐ', 'n' to 'ⁿ', 'o' to 'ᵒ',
            'p' to 'ᵖ', 'r' to 'ʳ', 's' to 'ˢ', 't' to 'ᵗ', 'u' to 'ᵘ',
            'v' to 'ᵛ', 'w' to 'ʷ', 'x' to 'ˣ', 'y' to 'ʸ', 'z' to 'ᶻ',
            'A' to 'ᴬ', 'B' to 'ᴮ', 'C' to 'ᶜ', 'D' to 'ᴰ', 'E' to 'ᴱ',
            'G' to 'ᴳ', 'H' to 'ᴴ', 'I' to 'ᴵ', 'J' to 'ᴶ', 'K' to 'ᴷ',
            'L' to 'ᴸ', 'M' to 'ᴹ', 'N' to 'ᴺ', 'O' to 'ᴼ', 'P' to 'ᴾ',
            'R' to 'ᴿ', 'T' to 'ᵀ', 'U' to 'ᵁ', 'W' to 'ᵂ',
            '+' to '⁺', '-' to '⁻', '=' to '⁼', '(' to '⁽', ')' to '⁾'
        )

        val sb = java.lang.StringBuilder()
        var i = 0
        while (i < input.length) {
            if (input[i] == '^') {
                i++
                if (i < input.length) {
                    if (input[i] == '(') {
                        i++ // Skip '('
                        val start = i
                        var openCount = 1
                        while (i < input.length && openCount > 0) {
                            if (input[i] == '(') openCount++
                            else if (input[i] == ')') openCount--
                            if (openCount > 0) i++
                        }
                        val content = input.substring(start, i)
                        if (i < input.length && input[i] == ')') {
                            i++ // Skip corresponding ')'
                        }
                        sb.append('⁽')
                        for (ch in content) {
                            sb.append(superscripts[ch] ?: ch)
                        }
                        sb.append('⁾')
                    } else {
                        val start = i
                        while (i < input.length && (input[i].isLetterOrDigit() || input[i] == '+' || input[i] == '-' || input[i] == '=' || input[i] == '(' || input[i] == ')')) {
                            val superChar = superscripts[input[i]]
                            if (superChar != null) {
                                sb.append(superChar)
                            } else {
                                sb.append(input[i])
                            }
                            i++
                        }
                        if (i == start) {
                            sb.append("^")
                        }
                    }
                } else {
                    sb.append("^")
                }
            } else {
                val remain = input.substring(i)
                when {
                    remain.startsWith("==") -> {
                        sb.append(" ≡ ")
                        i += 2
                    }
                    remain.startsWith("!=") -> {
                        sb.append(" ≠ ")
                        i += 2
                    }
                    remain.startsWith(">=") -> {
                        sb.append(" ≥ ")
                        i += 2
                    }
                    remain.startsWith("<=") -> {
                        sb.append(" ≤ ")
                        i += 2
                    }
                    remain.startsWith(" -> ") -> {
                        sb.append(" → ")
                        i += 4
                    }
                    remain.startsWith("->") -> {
                        sb.append(" → ")
                        i += 2
                    }
                    else -> {
                        val curr = input[i]
                        if (curr == '*') {
                            val nextIsAsterisk = (i + 1 < input.length && input[i + 1] == '*')
                            val prevIsAsterisk = (i - 1 >= 0 && input[i - 1] == '*')
                            if (nextIsAsterisk || prevIsAsterisk) {
                                sb.append('*')
                            } else {
                                sb.append(" × ")
                            }
                        } else {
                            sb.append(curr)
                        }
                        i++
                    }
                }
            }
        }
        
        return sb.toString()
            .replace("  ×  ", " × ")
            .replace(" ×  ", " × ")
            .replace("  × ", " × ")
            .replace("  ≡  ", " ≡ ")
            .replace(" ≡  ", " ≡ ")
            .replace("  ≡ ", " ≡ ")
    }

    fun formatToSuperscripts(input: String): String {
        return formatScientificMath(input)
    }

    // Standard Math Helpers
    fun isPrime(n: Long): Boolean {
        if (n <= 1) return false
        if (n == 2L || n == 3L) return true
        if (n % 2L == 0L || n % 3L == 0L) return false
        val limit = sqrt(n.toDouble()).toLong()
        for (i in 5L..limit step 6L) {
            if (n % i == 0L || n % (i + 2L) == 0L) return false
        }
        return true
    }

    fun getSmallestPrimeDivisor(n: Long): Long {
        if (n <= 1) return 1
        if (n % 2 == 0L) return 2
        if (n % 3 == 0L) return 3
        val limit = sqrt(n.toDouble()).toLong()
        for (i in 5L..limit step 6L) {
            if (n % i == 0L) return i
            if (n % (i + 2L) == 0L) return i + 2
        }
        return n
    }

    fun getPrimeFactorization(n: Long): String {
        if (n <= 1) return "No prime factorization for $n"
        var temp = n
        val factors = mutableListOf<Long>()
        // extract 2s
        while (temp % 2 == 0L) {
            factors.add(2)
            temp /= 2
        }
        // extract larger factors
        var i = 3L
        while (i * i <= temp) {
            while (temp % i == 0L) {
                factors.add(i)
                temp /= i
            }
            i += 2
        }
        if (temp > 1) {
            factors.add(temp)
        }
        
        // Group factors
        val counts = factors.groupingBy { it }.eachCount()
        return counts.entries.sortedBy { it.key }.joinToString(" × ") { (factor, count) ->
            if (count > 1) "$factor^$count" else "$factor"
        }
    }

    fun getPrimeFactorsWithMultiplicity(n: Long): Int {
        if (n <= 1) return 0
        var temp = n
        var count = 0
        while (temp % 2 == 0L) {
            count++
            temp /= 2
        }
        var i = 3L
        while (i * i <= temp) {
            while (temp % i == 0L) {
                count++
                temp /= i
            }
            i += 2
        }
        if (temp > 1) {
            count++
        }
        return count
    }

    fun getNextPrime(p: Long): Long {
        var candidate = p + 1
        while (!isPrime(candidate)) {
            candidate++
        }
        return candidate
    }

    fun getFactors(n: Long): List<Long> {
        val factors = java.util.TreeSet<Long>()
        if (n < 1) return emptyList()
        val limit = kotlin.math.sqrt(n.toDouble()).toLong()
        for (i in 1L..limit) {
            if (n % i == 0L) {
                factors.add(i)
                factors.add(n / i)
            }
        }
        return factors.toList()
    }

    fun getGCDFactorListApproachSteps(a: Long, b: Long): List<String> {
        val steps = mutableListOf<String>()
        val absA = kotlin.math.abs(a)
        val absB = kotlin.math.abs(b)
        val aFactors = getFactors(absA)
        val bFactors = getFactors(absB)
        
        steps.add("To find HCF / GCD($absA, $absB) using the Factor Listing Method:")
        steps.add("• Step 1: List all positive factors (divisors) of $absA:")
        steps.add("  F_{$absA} = { ${aFactors.joinToString(", ")} }")
        steps.add("• Step 2: List all positive factors (divisors) of $absB:")
        steps.add("  F_{$absB} = { ${bFactors.joinToString(", ")} }")
        
        val commonFactors = aFactors.intersect(bFactors.toSet()).sorted()
        steps.add("• Step 3: Identify the set of common factors shared by both numbers:")
        steps.add("  F_{$absA} ∩ F_{$absB} = { ${commonFactors.joinToString(", ")} }")
        
        val hcf = if (commonFactors.isNotEmpty()) commonFactors.last() else 1L
        steps.add("• Step 4: Identify the Highest Common Factor (HCF / GCD), which is the greatest number in this common set:")
        steps.add("  HCF($absA, $absB) = $hcf")
        return steps
    }

    fun getGCDPrimeFactorizationSteps(a: Long, b: Long): List<String> {
        val steps = mutableListOf<String>()
        val absA = kotlin.math.abs(a)
        val absB = kotlin.math.abs(b)
        val mapA = getPrimeFactorizationMap(absA)
        val mapB = getPrimeFactorizationMap(absB)
        val g = gcd(absA, absB)
        
        steps.add("To find HCF / GCD($absA, $absB) using Prime Factorization (Index Notation):")
        
        val fAStr = if (mapA.isEmpty()) "$absA" else mapA.entries.sortedBy { it.key }.joinToString(" × ") { (f, c) -> if (c > 1) "$f^$c" else "$f" }
        val fBStr = if (mapB.isEmpty()) "$absB" else mapB.entries.sortedBy { it.key }.joinToString(" × ") { (f, c) -> if (c > 1) "$f^$c" else "$f" }
        
        steps.add("• Step 1: Express each number as a product of prime factors in index/power form:")
        steps.add("  - $absA = $fAStr")
        steps.add("  - $absB = $fBStr")
        
        // Find common prime factors
        val commonPrimes = mapA.keys.intersect(mapB.keys).sorted()
        
        if (commonPrimes.isEmpty()) {
            steps.add("• Step 2: Identify common prime factors.")
            steps.add("  - There are NO common prime factors between $absA and $absB.")
            steps.add("• Step 3: Since they do not share any prime factors, they are coprime (relatively prime).")
            steps.add("  - Therefore, HCF / GCD($absA, $absB) = 1.")
            return steps
        }
        
        steps.add("• Step 2: Identify the common prime factor(s): { ${commonPrimes.joinToString(", ")} }")
        steps.add("• Step 3: For each common prime factor, select the lowest exponent (minimum power) appearing in both factorizations:")
        
        val components = mutableListOf<String>()
        for (p in commonPrimes) {
            val powA = mapA[p] ?: 0
            val powB = mapB[p] ?: 0
            val minPow = minOf(powA, powB)
            
            steps.add("  - Prime $p: Power in $absA is $p^$powA, Power in $absB is $p^$powB ➔ Select lowest power: $p^$minPow")
            
            if (minPow > 0) {
                components.add(if (minPow > 1) "$p^$minPow" else "$p")
            }
        }
        
        steps.add("• Step 4: Multiply these lowest powers together to obtain the HCF / GCD:")
        if (components.isNotEmpty()) {
            val formula = components.joinToString(" × ")
            steps.add("  - HCF($absA, $absB) = $formula = $g")
        } else {
            steps.add("  - HCF($absA, $absB) = 1")
        }
        
        return steps
    }

    fun gcd(a: Long, b: Long): Long {
        var x = kotlin.math.abs(a)
        var y = kotlin.math.abs(b)
        while (y != 0L) {
            val temp = y
            y = x % y
            x = temp
        }
        return x
    }

    fun gcdWithSteps(a: Long, b: Long): Pair<Long, List<String>> {
        val steps = mutableListOf<String>()
        var x = kotlin.math.abs(a)
        var y = kotlin.math.abs(b)
        steps.add("To find HCF / GCD($x, $y) using Euclid's Division Algorithm:")
        steps.add("Euclid's Division Lemma states: Dividend = (Divisor × Quotient) + Remainder, where 0 ≤ Remainder < Divisor.")
        
        if (x < y) {
            steps.add("Since $x < $y, we swap them to start with the larger number as dividend:")
            val temp = x
            x = y
            y = temp
        }
        
        var stepNum = 1
        while (y != 0L) {
            val q = x / y
            val r = x % y
            steps.add("• Step $stepNum: $x = ($y × $q) + $r  (Dividend: $x, Divisor: $y, Quotient: $q, Remainder: $r)")
            x = y
            y = r
            stepNum++
        }
        steps.add("• Since the remainder is now 0, the division process terminates.")
        steps.add("• The last non-zero remainder (the divisor in this final step) is $x.")
        steps.add("• Therefore, HCF / GCD($a, $b) = $x.")
        return Pair(x, steps)
    }

    fun lcm(a: Long, b: Long): Long {
        if (a == 0L || b == 0L) return 0
        return (a / gcd(a, b)) * b
    }

    fun getPrimeFactorizationMap(n: Long): Map<Long, Int> {
        if (n <= 1) return emptyMap()
        var temp = n
        val factors = mutableListOf<Long>()
        while (temp % 2 == 0L) {
            factors.add(2)
            temp /= 2
        }
        var i = 3L
        while (i * i <= temp) {
            while (temp % i == 0L) {
                factors.add(i)
                temp /= i
            }
            i += 2
        }
        if (temp > 1) {
            factors.add(temp)
        }
        return factors.groupingBy { it }.eachCount()
    }

    fun getLCMFactorsAndMultiplesApproachSteps(a: Long, b: Long): Pair<List<String>, List<String>> {
        val multiplesSteps = mutableListOf<String>()
        val absA = kotlin.math.abs(a)
        val absB = kotlin.math.abs(b)
        val l = lcm(absA, absB)
        
        // --- 1. Multiples Approach ---
        multiplesSteps.add("To find Least Common Multiple (LCM) of $absA and $absB by listing multiples:")
        
        // Generate list of multiples of a
        val multA = mutableListOf<Long>()
        var multValA = absA
        while (multValA <= l || multA.size < 6) {
            multA.add(multValA)
            if (multA.size >= 12 && multValA > l) break
            multValA += absA
        }
        val suffixA = if (multValA > multA.last()) ", ..." else ""
        multiplesSteps.add("• Step 1: List consecutive positive multiples of $absA:")
        multiplesSteps.add("  M_{$absA} = { " + multA.joinToString(", ") + suffixA + " }")
        
        // Generate list of multiples of b
        val multB = mutableListOf<Long>()
        var multValB = absB
        while (multValB <= l || multB.size < 6) {
            multB.add(multValB)
            if (multB.size >= 12 && multValB > l) break
            multValB += absB
        }
        val suffixB = if (multValB > multB.last()) ", ..." else ""
        multiplesSteps.add("• Step 2: List consecutive positive multiples of $absB:")
        multiplesSteps.add("  M_{$absB} = { " + multB.joinToString(", ") + suffixB + " }")
        
        // Find common multiples (elements in both lists up to LCM)
        val common = multA.intersect(multB.toSet()).sorted()
        if (common.isNotEmpty()) {
            multiplesSteps.add("• Step 3: Identify the common multiples shared by both sets:")
            multiplesSteps.add("  M_{$absA} ∩ M_{$absB} = { " + common.joinToString(", ") + "... }")
            multiplesSteps.add("• Step 4: The Least Common Multiple (LCM) is the SMALLEST positive integer in this common set:")
            multiplesSteps.add("  LCM($absA, $absB) = $l")
        } else {
            multiplesSteps.add("• Step 3: Find the first common multiple where both lists meet.")
            multiplesSteps.add("• Step 4: Therefore, LCM($absA, $absB) = $l.")
        }
        
        // --- 2. Prime Factors Listing Approach ---
        val primeSteps = mutableListOf<String>()
        primeSteps.add("To find LCM($absA, $absB) using Prime Factorization (Highest Powers Method):")
        
        val mapA = getPrimeFactorizationMap(absA)
        val mapB = getPrimeFactorizationMap(absB)
        
        val fAStr = if (mapA.isEmpty()) "$absA (no prime factors)" else mapA.entries.sortedBy { it.key }.joinToString(" × ") { (f, c) -> if (c > 1) "$f^$c" else "$f" }
        val fBStr = if (mapB.isEmpty()) "$absB (no prime factors)" else mapB.entries.sortedBy { it.key }.joinToString(" × ") { (f, c) -> if (c > 1) "$f^$c" else "$f" }
        
        primeSteps.add("• Step 1: Express each number as a product of prime factors in index notation:")
        primeSteps.add("  - $absA = $fAStr")
        primeSteps.add("  - $absB = $fBStr")
        
        // Find union of prime factor keys
        val allPrimes = (mapA.keys + mapB.keys).sorted()
        val choiceDetails = mutableListOf<String>()
        val factorsToMultiply = mutableListOf<String>()
        
        for (p in allPrimes) {
            val powA = mapA[p] ?: 0
            val powB = mapB[p] ?: 0
            val maxPow = maxOf(powA, powB)
            choiceDetails.add("  - For prime factor $p: Exponents are $powA (in $absA) and $powB (in $absB) ➔ Select highest power: $p^$maxPow")
            factorsToMultiply.add(if (maxPow > 1) "$p^$maxPow" else "$p")
        }
        
        primeSteps.add("• Step 2: For every distinct prime factor appearing, choose the highest exponent (maximum power):")
        primeSteps.addAll(choiceDetails)
        primeSteps.add("• Step 3: Multiply the maximum power of each prime factor together to get the LCM:")
        primeSteps.add("  - LCM($absA, $absB) = " + factorsToMultiply.joinToString(" × ") + " = $l")
        
        return Pair(multiplesSteps, primeSteps)
    }

    fun lcmWithSteps(a: Long, b: Long): Pair<Long, List<String>> {
        val absA = kotlin.math.abs(a)
        val absB = kotlin.math.abs(b)
        val (g, gcdSteps) = gcdWithSteps(absA, absB)
        val l = (absA / g) * absB
        val steps = gcdSteps.toMutableList()
        steps.add("")
        steps.add("• Step: Use the HCF-LCM Product Relation theorem:")
        steps.add("  Theorem: HCF(a, b) × LCM(a, b) = a × b")
        steps.add("  Rearranging: LCM(a, b) = (a × b) / HCF(a, b)")
        steps.add("  LCM($absA, $absB) = ($absA × $absB) / $g = ${absA * absB} / $g = $l")
        return Pair(l, steps)
    }

    // Bezout Coefficients (Extended Euclidean Algorithm)
    // a * s + b * t = gcd(a, b)
    fun extendedGCD(a: Long, b: Long): Triple<Long, Long, Long> {
        var s = 0L
        var oldS = 1L
        var t = 1L
        var oldT = 0L
        var r = b
        var oldR = a

        while (r != 0L) {
            val quotient = oldR / r
            
            var temp = r
            r = oldR - quotient * temp
            oldR = temp

            temp = s
            s = oldS - quotient * temp
            oldS = temp

            temp = t
            t = oldT - quotient * temp
            oldT = temp
        }
        return Triple(oldR, oldS, oldT) // Returns (gcd, s, t)
    }

    // Modular Operations
    fun modNormalize(a: Long, n: Long): Long {
        val res = a % n
        return if (res < 0) res + n else res
    }

    fun modInverse(a: Long, m: Long): Long? {
        val (g, s, _) = extendedGCD(a, m)
        if (g != 1L) return null // No inverse
        return modNormalize(s, m)
    }

    data class LinearCongruenceStepResult(
        val isSolvable: Boolean,
        val gcdValue: Long,
        val steps: List<String>,
        val solutions: List<Long>
    )

    fun solveLinearCongruenceSteps(a: Long, b: Long, m: Long): LinearCongruenceStepResult {
        val steps = mutableListOf<String>()
        val solutions = mutableListOf<Long>()
        
        // 1. Normalize a and b
        val normA = modNormalize(a, m)
        val normB = modNormalize(b, m)
        
        steps.add("To solve the linear congruence equation:")
        steps.add("👉 $normA × x ≡ $normB (mod $m)")
        steps.add("")
        
        // 2. Compute GCD(a, m)
        steps.add("🔍 Step 1: Find the Greatest Common Divisor d = HCF / GCD(a, m) = GCD($normA, $m).")
        val g = gcd(normA, m)
        steps.add("• d = GCD($normA, $m) = $g")
        
        // 3. Check Solvability
        steps.add("")
        steps.add("🔍 Step 2: Apply the Linear Congruence Solvability Theorem.")
        steps.add("• Theorem: The congruence a × x ≡ b (mod m) has a solution if and only if d = GCD(a, m) divides b (i.e. d | b).")
        steps.add("• Division test: $normB ÷ $g = ${normB / g}, Remainder = ${normB % g}")
        
        if (normB % g != 0L) {
            steps.add("❌ Since $g does not divide $normB (remainder is ${normB % g} ≠ 0), NO SOLUTIONS exist!")
            steps.add("💡 Algebraic Reason: By definition, $normA × x - $m × y = $normB. Since $g divides both $normA and $m, $g must also divide their linear combination. But $g does not divide $normB, making the equation impossible.")
            steps.add("💡 Clock Intuition: On a modulo-$m dial, stepping by increments of $normA only lands on multiples of $g (0, $g, ${g*2}, ...). Because $normB is not a multiple of $g, you can never land on it!")
            return LinearCongruenceStepResult(false, g, steps, emptyList())
        }
        
        steps.add("✅ Since $g divides $normB ($normB ÷ $g = ${normB / g}), solutions are GUARANTEED to exist!")
        steps.add("• By the Linear Congruence Theorem, there are exactly d = $g distinct (incongruent) solutions modulo $m.")
        
        // 4. Simplify if g > 1
        var simpA = normA
        var simpB = normB
        var simpM = m
        if (g > 1) {
            simpA = normA / g
            simpB = normB / g
            simpM = m / g
            steps.add("")
            steps.add("🔍 Step 3: Divide the entire congruence (multiplier, target, and modulus) by d = $g to obtain the simplified congruence:")
            steps.add("• Simplified multiplier a' = $normA ÷ $g = $simpA")
            steps.add("• Simplified target b' = $normB ÷ $g = $simpB")
            steps.add("• Simplified modulus m' = $m ÷ $g = $simpM")
            steps.add("👉 $simpA × x ≡ $simpB (mod $simpM)")
            steps.add("• Notice that GCD($simpA, $simpM) = 1, ensuring a single unique base solution modulo $simpM.")
        } else {
            steps.add("")
            steps.add("🔍 Step 3: Since d = 1, the congruence is already in its simplest form:")
            steps.add("👉 $simpA × x ≡ $simpB (mod $simpM)")
        }
        
        // 5. Find the Modular Multiplicative Inverse of simpA modulo simpM
        steps.add("")
        steps.add("🔍 Step 4: Find the Modular Multiplicative Inverse of $simpA modulo $simpM.")
        steps.add("• We need to find an integer a⁻¹ such that ($simpA × a⁻¹) ≡ 1 (mod $simpM).")
        
        val inv = modInverse(simpA, simpM)
        if (inv == null) {
            steps.add("❌ Error: Modular inverse could not be found.")
            return LinearCongruenceStepResult(false, g, steps, emptyList())
        }
        
        steps.add("• Testing values from 0 to ${simpM - 1}:")
        var foundInv = -1L
        for (y in 0 until simpM) {
            val prod = (simpA * y) % simpM
            if (prod == 1L) {
                foundInv = y
                steps.add("  ➔ Try y = $y: ($simpA × $y) = ${simpA * y} ≡ 1 (mod $simpM) ✅ Match found!")
                break
            } else {
                if (simpM <= 12) {
                    steps.add("  ➔ Try y = $y: ($simpA × $y) = ${simpA * y} ≡ $prod (mod $simpM)")
                }
            }
        }
        if (foundInv == -1L) foundInv = inv
        
        steps.add("• The Modular Multiplicative Inverse is ($simpA)⁻¹ ≡ $foundInv (mod $simpM).")
        
        // 6. Compute base solution
        val x0 = (simpB * foundInv) % simpM
        steps.add("")
        steps.add("🔍 Step 5: Calculate the primary base solution x₀.")
        steps.add("• Multiply the simplified target ($simpB) by the modular inverse ($foundInv):")
        steps.add("  x₀ ≡ $simpB × $foundInv (mod $simpM)")
        steps.add("  x₀ ≡ ${simpB * foundInv} ≡ $x0 (mod $simpM)")
        steps.add("• Base solution: x₀ = $x0")
        
        // 7. Generate all solutions modulo m
        steps.add("")
        steps.add("🔍 Step 6: Generate all $g distinct solutions modulo the original modulus $m.")
        steps.add("• General formula: x_k = x₀ + k × (m / d) = $x0 + k × $simpM, for k = 0, 1, ..., ${g - 1}")
        
        for (k in 0 until g) {
            val sol = x0 + k * simpM
            solutions.add(sol)
            val verifyProd = (normA * sol) % m
            steps.add("• For k = $k: x_$k = $x0 + ($k × $simpM) = $sol")
            steps.add("  ➔ Verification: ($normA × $sol) = ${normA * sol} ≡ $verifyProd (mod $m) " +
                      if (verifyProd == normB) "Matches target $normB! ✅" else "Mismatch! ❌")
        }
        
        steps.add("")
        steps.add("🎉 Solution Set modulo $m: { ${solutions.joinToString(", ")} }")
        return LinearCongruenceStepResult(true, g, steps, solutions)
    }

    fun getModInverseSteps(a: Long, n: Long): List<String> {
        val steps = mutableListOf<String>()
        val normalizedA = modNormalize(a, n)
        steps.add("To find the Modular Multiplicative Inverse of $normalizedA modulo $n:")
        steps.add("We seek an integer x such that ($normalizedA × x) ≡ 1 (mod $n).")
        
        val g = gcd(normalizedA, n)
        if (g != 1L) {
            steps.add("❌ Step 1: Check coprimality condition: GCD($normalizedA, $n) = 1.")
            steps.add("• HCF / GCD($normalizedA, $n) = $g ≠ 1.")
            steps.add("• Since $normalizedA and $n share a common factor of $g, they are NOT coprime.")
            steps.add("• Therefore, no modular multiplicative inverse exists modulo $n!")
            return steps
        }
        
        steps.add("✅ Step 1: Check coprimality condition: GCD($normalizedA, $n) = 1.")
        steps.add("• HCF / GCD($normalizedA, $n) = 1. The numbers are coprime (relatively prime).")
        steps.add("• A unique modular inverse modulo $n is GUARANTEED to exist!")
        
        if (n <= 100) {
            steps.add("")
            steps.add("🔍 Step 2: Method (Inspection / Multiples of Modulus):")
            steps.add("We find an integer k (k ≥ 0) such that (k × $n + 1) is divisible by $normalizedA:")
            steps.add("Formula: x = (k × $n + 1) / $normalizedA")
            
            var found = false
            for (k in 0..normalizedA) {
                val target = k * n + 1
                val isDivisible = (target % normalizedA == 0L)
                val checkStr = "• Try k = $k: target = ($k × $n) + 1 = $target. Is $target divisible by $normalizedA? " +
                        if (isDivisible) "Yes! $target ÷ $normalizedA = ${target / normalizedA}." else "No."
                steps.add(checkStr)
                if (isDivisible) {
                    val inv = target / normalizedA
                    steps.add("")
                    steps.add("🎉 Step 3: Match found! The modular inverse of $normalizedA modulo $n is x = $inv.")
                    steps.add("• Proof / Verification: ($normalizedA × $inv) = $target = ($k × $n) + 1 ≡ 1 (mod $n) ✅")
                    found = true
                    break
                }
            }
        } else {
            steps.add("")
            steps.add("⚙ Step 2: Method (Extended Euclidean Algorithm / Bézout's Identity):")
            steps.add("We express GCD($normalizedA, $n) = 1 as a linear combination: s × $normalizedA + t × $n = 1.")
            
            var s = 0L
            var oldS = 1L
            var t = 1L
            var oldT = 0L
            var r = n
            var oldR = normalizedA
            
            val divSteps = mutableListOf<String>()
            divSteps.add("Euclidean division steps to find GCD:")
            while (r != 0L) {
                val quotient = oldR / r
                val remainder = oldR % r
                divSteps.add("• $oldR = ($quotient × $r) + $remainder")
                
                var temp = r
                r = oldR - quotient * temp
                oldR = temp

                temp = s
                s = oldS - quotient * temp
                oldS = temp

                temp = t
                t = oldT - quotient * temp
                oldT = temp
            }
            steps.addAll(divSteps)
            
            val rawS = oldS
            val finalInv = modNormalize(rawS, n)
            steps.add("• Bézout coefficient found: s = $rawS")
            if (rawS < 0) {
                steps.add("• Since s = $rawS is negative, we add the modulus $n to obtain the smallest positive representative:")
                steps.add("  $rawS + $n = $finalInv")
            }
            steps.add("")
            steps.add("🎉 Step 3: The modular multiplicative inverse is x = $finalInv.")
            steps.add("• Proof / Verification: ($normalizedA × $finalInv) ≡ 1 (mod $n) ✅")
        }
        return steps
    }

    fun modExponentiation(base: Long, exp: Long, mod: Long): Long {
        var res = 1L
        var b = base % mod
        var e = exp
        while (e > 0) {
            if (e % 2L == 1L) {
                res = (res * b) % mod
            }
            b = (b * b) % mod
            e /= 2L
        }
        return res
    }

    fun getOrder(g: Long, p: Long): Long {
        if (gcd(g, p) != 1L) return -1L
        for (k in 1 until p) {
            if (modExponentiation(g, k, p) == 1L) {
                return k
            }
        }
        return p - 1
    }

    fun isPrimitiveRoot(g: Long, p: Long): Boolean {
        if (g <= 1 || g >= p) return false
        val order = getOrder(g, p)
        return order == p - 1
    }

    fun getPrimitiveRoots(p: Long): List<Long> {
        val roots = mutableListOf<Long>()
        if (!isPrime(p)) return roots
        for (g in 2 until p) {
            if (isPrimitiveRoot(g, p)) {
                roots.add(g)
            }
        }
        return roots
    }

    fun findDiscreteLog(g: Long, h: Long, p: Long): Long? {
        // g^k == h (mod p)
        for (k in 0 until p - 1) {
            if (modExponentiation(g, k, p) == h % p) {
                return k
            }
        }
        return null
    }

    fun modPow(base: Long, exp: Long, mod: Long): Long {
        return modExponentiation(base, exp, mod)
    }

    fun getDistinctPrimeFactors(n: Long): List<Long> {
        if (n <= 1) return emptyList()
        val primes = mutableListOf<Long>()
        var temp = n
        if (temp % 2L == 0L) {
            primes.add(2L)
            while (temp % 2L == 0L) temp /= 2L
        }
        var d = 3L
        while (d * d <= temp) {
            if (temp % d == 0L) {
                primes.add(d)
                while (temp % d == 0L) temp /= d
            }
            d += 2L
        }
        if (temp > 1L) {
            primes.add(temp)
        }
        return primes
    }

    fun phi(n: Long): Long {
        return eulerTotient(n)
    }

    fun solveCRT(remainders: List<Long>, moduli: List<Long>): Long? {
        if (remainders.size != moduli.size || remainders.isEmpty()) return null
        return solveCRT(remainders.indices.map { i -> Pair(remainders[i], moduli[i]) })
    }

    fun eulerTotient(n: Long): Long {
        if (n <= 0) return 0
        if (n == 1L) return 1
        var result = n
        var temp = n
        var p = 2L
        while (p * p <= temp) {
            if (temp % p == 0L) {
                while (temp % p == 0L) {
                    temp /= p
                }
                result -= result / p
            }
            p++
        }
        if (temp > 1) {
            result -= result / temp
        }
        return result
    }

    data class EulerTotientStepsResult(
        val factors: List<Long>,
        val primeFactors: List<Long>,
        val coprimeList: List<Long>,
        val coprimesCount: Long,
        val limitExceeded: Boolean,
        val formulaExplanation: String,
        val detailsExplanation: String
    )

    fun getEulerTotientSteps(n: Long): EulerTotientStepsResult {
        val absN = kotlin.math.abs(n)
        val factors = getFactors(absN)
        val primeFactorsMap = getPrimeFactorizationMap(absN)
        val primeFactors = primeFactorsMap.keys.toList().sorted()
        
        val coprimeList = mutableListOf<Long>()
        var limitExceeded = false
        for (i in 1L..absN) {
            if (gcd(i, absN) == 1L) {
                if (coprimeList.size < 120) {
                    coprimeList.add(i)
                } else {
                    limitExceeded = true
                }
            }
        }
        
        val totientValue = eulerTotient(absN)
        
        val detailsSb = java.lang.StringBuilder()
        detailsSb.append("To determine Euler's Totient φ($absN) by definition (Coprime Counting):\n\n")
        detailsSb.append("• Step 1: List all positive factors (divisors) of $absN:\n")
        detailsSb.append("  F_{$absN} = { ${factors.joinToString(", ")} }\n\n")
        
        detailsSb.append("• Step 2: Identify the distinct prime factors of $absN:\n")
        if (primeFactors.isEmpty()) {
            detailsSb.append("  $absN has no prime factors (it is 1).\n\n")
        } else {
            detailsSb.append("  Distinct Prime Factors = { ${primeFactors.joinToString(", ")} }\n\n")
        }

        detailsSb.append("• Step 3: Test each integer k in the range 1 ≤ k ≤ $absN to check if it is coprime to $absN (i.e. GCD(k, $absN) = 1):\n")
        
        if (absN <= 120) {
            detailsSb.append("  Coprime set = { ${coprimeList.joinToString(", ")} }\n\n")
            detailsSb.append("• Step 4: Count the elements in the coprime set:\n")
            detailsSb.append("  Total count = $totientValue. Therefore, φ($absN) = $totientValue.")
        } else {
            detailsSb.append("  First ${coprimeList.size} coprime numbers = { ${coprimeList.joinToString(", ")} ... }\n\n")
            detailsSb.append("  (Note: List truncated because $absN is large)\n")
            detailsSb.append("• Step 4: Total count of integers coprime to $absN is $totientValue. Therefore, φ($absN) = $totientValue.")
        }
        
        val formulaSb = java.lang.StringBuilder()
        formulaSb.append("To calculate φ($absN) using Euler's Product Formula:\n\n")
        formulaSb.append("• Theorem (Euler's Product Formula):\n")
        formulaSb.append("  φ(n) = n × ∏ [p|n] (1 - 1/p) = n × ∏ [p|n] ((p - 1)/p)\n\n")
        
        if (absN == 1L) {
            formulaSb.append("For n = 1, by definition φ(1) = 1.")
        } else {
            formulaSb.append("• Step 1: Distinct prime factors of $absN: { ${primeFactors.joinToString(", ")} }\n\n")
            
            val terms = mutableListOf<String>()
            val calculationParts = mutableListOf<String>()
            
            for (p in primeFactors) {
                terms.add("(1 - 1/$p)")
                calculationParts.add("(${p - 1}/$p)")
            }
            
            formulaSb.append("• Step 2: Substitute each prime factor into the formula:\n")
            formulaSb.append("  φ($absN) = $absN × ${terms.joinToString(" × ")}\n\n")
            formulaSb.append("• Step 3: Simplify fraction terms:\n")
            formulaSb.append("  φ($absN) = $absN × ${calculationParts.joinToString(" × ")}\n\n")
            
            var currentVal = absN
            val mathStepSb = java.lang.StringBuilder()
            mathStepSb.append("φ($absN) = $absN")
            for (p in primeFactors) {
                val nextVal = currentVal * (p - 1) / p
                mathStepSb.append(" × (${p - 1}/$p) [= $nextVal]")
                currentVal = nextVal
            }
            formulaSb.append("• Step 4: Multiply sequentially:\n")
            formulaSb.append("  ${mathStepSb.toString()}\n\n")
            formulaSb.append("• Final Result: φ($absN) = $totientValue")
        }
        
        return EulerTotientStepsResult(
            factors = factors,
            primeFactors = primeFactors,
            coprimeList = coprimeList,
            coprimesCount = totientValue,
            limitExceeded = limitExceeded,
            formulaExplanation = formulaSb.toString(),
            detailsExplanation = detailsSb.toString()
        )
    }

    // CRT (Chinese Remainder Theorem) solver
    // Finds smallest x >= 0 such that x = r_i (mod m_i)
    fun solveCRT(congruences: List<Pair<Long, Long>>): Long? {
        if (congruences.isEmpty()) return null
        var m_val = 1L
        for (c in congruences) {
            m_val *= c.second
        }

        var total = 0L
        for (c in congruences) {
            val r = c.first
            val m = c.second
            val M = m_val / m
            val M_inv = modInverse(M, m) ?: return null // Moduli are not coprime
            total = (total + r * M_inv % m_val * M) % m_val
        }
        return modNormalize(total, m_val)
    }

    // Classical Ciphers
    fun caesarEncrypt(text: String, key: Int): String {
        return text.uppercase().map { char ->
            if (char in 'A'..'Z') {
                val offset = (char - 'A' + key) % 26
                val norm = if (offset < 0) offset + 26 else offset
                ('A' + norm)
            } else char
        }.joinToString("")
    }

    fun caesarDecrypt(text: String, key: Int): String {
        return caesarEncrypt(text, -key)
    }

    fun affineEncrypt(text: String, a: Int, b: Int): String? {
        if (gcd(a.toLong(), 26) != 1L) return null
        return text.uppercase().map { char ->
            if (char in 'A'..'Z') {
                val offset = (a * (char - 'A') + b) % 26
                val norm = if (offset < 0) offset + 26 else offset
                ('A' + norm)
            } else char
        }.joinToString("")
    }

    fun affineDecrypt(text: String, a: Int, b: Int): String? {
        val aInv = modInverse(a.toLong(), 26)?.toInt() ?: return null
        return text.uppercase().map { char ->
            if (char in 'A'..'Z') {
                val offset = (aInv * ((char - 'A') - b)) % 26
                val norm = if (offset < 0) offset + 26 else offset
                ('A' + norm)
            } else char
        }.joinToString("")
    }

    fun affineBruteForceCrack(cipherText: String): List<String> {
        val results = mutableListOf<String>()
        val possibleAs = listOf(1, 3, 5, 7, 9, 11, 15, 17, 19, 21, 23, 25)
        for (a in possibleAs) {
            for (b in 0..25) {
                val dec = affineDecrypt(cipherText, a, b)
                if (dec != null) {
                    results.add("a=$a, b=$b -> $dec")
                }
            }
        }
        return results
    }

    // Tokenizer & Safe Math Expression Evaluator
    fun evaluateExpressionModulo(expr: String, modulus: Long): Pair<Long, List<String>> {
        val steps = mutableListOf<String>()
        steps.add("🔍 Starting evaluation of expression '$expr' under Modulo $modulus:")
        steps.add("💡 Remember: In modular arithmetic, you don't need to work with huge numbers! We can replace any number with its remainder (modulo) at any step before or after an operation.")
        
        // Let's tokenize first and parse using recursive descent.
        try {
            val tokenizer = Tokenizer(expr)
            val ast = Parser(tokenizer).parse()
            val (result, evalSteps) = ast.evaluate(modulus)
            steps.addAll(evalSteps)
            val finalRes = modNormalize(result, modulus)
            steps.add("🎉 Final Answer: After evaluating all operations, we get a simplified remainder of $finalRes (mod $modulus).")
            return Pair(finalRes, steps)
        } catch (e: Exception) {
            throw IllegalArgumentException("Invalid expression or division by zero. Error: ${e.message}")
        }
    }

    // Expression Evaluator Classes
    sealed class ASTNode {
        abstract fun evaluate(mod: Long): Pair<Long, List<String>>
    }

    class NumberNode(val value: Long) : ASTNode() {
        override fun evaluate(mod: Long): Pair<Long, List<String>> {
            return Pair(value, emptyList())
        }
    }

    class BinOpNode(val op: Char, val left: ASTNode, val right: ASTNode) : ASTNode() {
        override fun evaluate(mod: Long): Pair<Long, List<String>> {
            val (lVal, lSteps) = left.evaluate(mod)
            val (rVal, rSteps) = right.evaluate(mod)
            val steps = mutableListOf<String>()
            steps.addAll(lSteps)
            steps.addAll(rSteps)
            
            val normLVal = modNormalize(lVal, mod)
            val normRVal = modNormalize(rVal, mod)
            
            val result = when (op) {
                '+' -> normLVal + normRVal
                '-' -> normLVal - normRVal
                '*' -> normLVal * normRVal
                else -> throw IllegalArgumentException("Unknown operator: $op")
            }
            
            val finalVal = modNormalize(result, mod)
            val quotient = result / mod
            val remainder = finalVal
            val stepExplanation = when (op) {
                '+' -> {
                    "➕ Add reduced terms: $normLVal + $normRVal = $result. Division check: $result = ($quotient × $mod) + $remainder. Remainder = $remainder (mod $mod)"
                }
                '-' -> {
                    if (result < 0) {
                        "➖ Subtract reduced terms: $normLVal - $normRVal = $result. Since it is negative, we add the modulus $mod to get a positive remainder: $result + $mod = $remainder ≡ $remainder (mod $mod)"
                    } else {
                        "➖ Subtract reduced terms: $normLVal - $normRVal = $result. Division check: $result = ($quotient × $mod) + $remainder. Remainder = $remainder (mod $mod)"
                    }
                }
                '*' -> {
                    "✖ Multiply reduced terms: $normLVal × $normRVal = $result. Division check: $result = ($quotient × $mod) + $remainder. Remainder = $remainder (mod $mod)"
                }
                else -> throw IllegalArgumentException("Unknown operator: $op")
            }
            steps.add(stepExplanation)
            return Pair(finalVal, steps)
        }
    }

    class Tokenizer(val source: String) {
        var pos = 0
        fun peek(): Char? {
            while (pos < source.length && source[pos].isWhitespace()) {
                pos++
            }
            return if (pos < source.length) source[pos] else null
        }
        fun next(): Char? {
            val char = peek()
            if (char != null) {
                pos++
            }
            return char
        }
        fun readNumber(): Long {
            val sb = StringBuilder()
            while (peek() != null && peek()!!.isDigit()) {
                sb.append(next())
            }
            return sb.toString().toLong()
        }
    }

    class Parser(val tokenizer: Tokenizer) {
        fun parse(): ASTNode {
            return expr()
        }

        private fun expr(): ASTNode {
            var node = term()
            while (true) {
                val nextChar = tokenizer.peek()
                if (nextChar == '+' || nextChar == '-') {
                    tokenizer.next()
                    val rightNode = term()
                    node = BinOpNode(nextChar, node, rightNode)
                } else {
                    break
                }
            }
            return node
        }

        private fun term(): ASTNode {
            var node = factor()
            while (true) {
                val nextChar = tokenizer.peek()
                if (nextChar == '*') {
                    tokenizer.next()
                    val rightNode = factor()
                    node = BinOpNode(nextChar, node, rightNode)
                } else {
                    break
                }
            }
            return node
        }

        private fun factor(): ASTNode {
            val nextChar = tokenizer.peek() ?: throw IllegalArgumentException("Unexpected end of expression")
            if (nextChar.isDigit()) {
                return NumberNode(tokenizer.readNumber())
            } else if (nextChar == '(') {
                tokenizer.next()
                val innerNode = expr()
                if (tokenizer.peek() != ')') {
                    throw IllegalArgumentException("Missing matching parenthesized block")
                }
                tokenizer.next()
                return innerNode
            } else if (nextChar == '-') {
                // Negative number/Unary prefix
                tokenizer.next()
                val nextValNode = factor()
                if (nextValNode is NumberNode) {
                    return NumberNode(-nextValNode.value)
                } else {
                    return BinOpNode('*', NumberNode(-1), nextValNode)
                }
            } else {
                throw IllegalArgumentException("Unexpected character in layout: $nextChar")
            }
        }
    }

    object EquivalenceChecker {
        sealed interface Node {
            data class Number(val value: Double) : Node
            data class Variable(val name: String) : Node
            data class Add(val operands: List<Node>) : Node
            data class Multiply(val operands: List<Node>) : Node
            data class Subtract(val left: Node, val right: Node) : Node
            data class Power(val base: Node, val exponent: Node) : Node
        }

        fun isEquivalent(expr1: String, expr2: String): Boolean {
            val s1 = expr1.trim()
            val s2 = expr2.trim()
            if (s1.lowercase() == s2.lowercase()) return true

            // If comma-separated lists, compare as multisets
            if (s1.contains(",") || s2.contains(",")) {
                val parts1 = s1.split(",").map { it.trim() }.filter { it.isNotEmpty() }
                val parts2 = s2.split(",").map { it.trim() }.filter { it.isNotEmpty() }
                if (parts1.size == parts2.size) {
                    val remaining = parts2.toMutableList()
                    var allMatched = true
                    for (p1 in parts1) {
                        val idx = remaining.indexOfFirst { p2 -> isEquivalent(p1, p2) }
                        if (idx == -1) {
                            allMatched = false
                            break
                        }
                        remaining.removeAt(idx)
                    }
                    if (allMatched) return true
                }
            }

            val node1 = parse(s1)
            val node2 = parse(s2)
            if (node1 != null && node2 != null) {
                return areNodesEquivalent(expandPowers(node1), expandPowers(node2))
            }
            return false
        }

        private fun areNodesEquivalent(n1: Node, n2: Node): Boolean {
            if (n1 == n2) return true
            return when {
                n1 is Node.Number && n2 is Node.Number -> {
                    Math.abs(n1.value - n2.value) < 1e-9
                }
                n1 is Node.Variable && n2 is Node.Variable -> {
                    n1.name.lowercase() == n2.name.lowercase()
                }
                n1 is Node.Add && n2 is Node.Add -> {
                    areListsEquivalent(n1.operands, n2.operands)
                }
                n1 is Node.Multiply && n2 is Node.Multiply -> {
                    areListsEquivalent(n1.operands, n2.operands)
                }
                n1 is Node.Subtract && n2 is Node.Subtract -> {
                    areNodesEquivalent(n1.left, n2.left) && areNodesEquivalent(n1.right, n2.right)
                }
                n1 is Node.Power && n2 is Node.Power -> {
                    areNodesEquivalent(n1.base, n2.base) && areNodesEquivalent(n1.exponent, n2.exponent)
                }
                else -> false
            }
        }

        private fun areListsEquivalent(l1: List<Node>, l2: List<Node>): Boolean {
            if (l1.size != l2.size) return false
            val remaining = l2.toMutableList()
            for (item1 in l1) {
                val idx = remaining.indexOfFirst { item2 -> areNodesEquivalent(item1, item2) }
                if (idx == -1) return false
                remaining.removeAt(idx)
            }
            return true
        }

        private fun expandPowers(node: Node): Node {
            return when (node) {
                is Node.Power -> {
                    val base = expandPowers(node.base)
                    val exp = node.exponent
                    if (exp is Node.Number) {
                        val k = exp.value.toInt()
                        if (k > 0 && Math.abs(exp.value - k) < 1e-9 && k <= 100) {
                            val ops = List(k) { base }
                            if (ops.size == 1) ops[0] else Node.Multiply(ops)
                        } else {
                            Node.Power(base, exp)
                        }
                    } else {
                        Node.Power(base, expandPowers(exp))
                    }
                }
                is Node.Add -> Node.Add(node.operands.map { expandPowers(it) })
                is Node.Multiply -> {
                    val newOps = mutableListOf<Node>()
                    for (op in node.operands) {
                        val expanded = expandPowers(op)
                        if (expanded is Node.Multiply) {
                            newOps.addAll(expanded.operands)
                        } else {
                            newOps.add(expanded)
                        }
                    }
                    Node.Multiply(newOps)
                }
                is Node.Subtract -> Node.Subtract(expandPowers(node.left), expandPowers(node.right))
                else -> node
            }
        }

        fun normalizeSuperscripts(input: String): String {
            val superscripts = mapOf(
                '⁰' to '0', '¹' to '1', '²' to '2', '³' to '3', '⁴' to '4',
                '⁵' to '5', '⁶' to '6', '⁷' to '7', '⁸' to '8', '⁹' to '9'
            )
            val sb = java.lang.StringBuilder()
            var inSuper = false
            for (char in input) {
                val mapped = superscripts[char]
                if (mapped != null) {
                    if (!inSuper) {
                        sb.append("^")
                        inSuper = true
                    }
                    sb.append(mapped)
                } else {
                    inSuper = false
                    sb.append(char)
                }
            }
            return sb.toString()
        }

        private fun parse(expr: String): Node? {
            val withNormalizedSupers = normalizeSuperscripts(expr)
            val normalized = withNormalizedSupers
                .replace("×", "*")
                .replace("x", "*")
                .replace("X", "*")
                .replace(" ", "")
            if (normalized.isEmpty()) return null
            return try {
                ExprParser(normalized).parseExpr()
            } catch (e: Exception) {
                null
            }
        }

        private class ExprParser(val s: String) {
            var pos = 0
            fun peek(): Char? = if (pos < s.length) s[pos] else null
            fun next(): Char? {
                val res = peek()
                if (res != null) pos++
                return res
            }

            fun parseExpr(): Node {
                var node = parseTerm()
                while (true) {
                    val c = peek()
                    if (c == '+') {
                        next()
                        val right = parseTerm()
                        val leftOps = if (node is Node.Add) node.operands else listOf(node)
                        val rightOps = if (right is Node.Add) right.operands else listOf(right)
                        node = Node.Add(leftOps + rightOps)
                    } else if (c == '-') {
                        next()
                        val right = parseTerm()
                        node = Node.Subtract(node, right)
                    } else {
                        break
                    }
                }
                return node
            }

            fun parseTerm(): Node {
                var node = parsePower()
                while (true) {
                    val c = peek()
                    if (c == '*') {
                        next()
                        val right = parsePower()
                        val leftOps = if (node is Node.Multiply) node.operands else listOf(node)
                        val rightOps = if (right is Node.Multiply) right.operands else listOf(right)
                        node = Node.Multiply(leftOps + rightOps)
                    } else {
                        break
                    }
                }
                return node
            }

            fun parsePower(): Node {
                var node = parseFactor()
                while (peek() == '^') {
                    next()
                    val exponent = parseFactor()
                    node = Node.Power(node, exponent)
                }
                return node
            }

            fun parseFactor(): Node {
                val c = peek() ?: throw IllegalArgumentException("Unexpected EOF")
                return when {
                    c.isDigit() || c == '.' -> {
                        val sb = StringBuilder()
                        while (peek() != null && (peek()!!.isDigit() || peek() == '.')) {
                            sb.append(next())
                        }
                        val numVal = sb.toString().toDoubleOrNull() ?: 0.0
                        Node.Number(numVal)
                    }
                    c.isLetter() -> {
                        val sb = StringBuilder()
                        while (peek() != null && peek()!!.isLetterOrDigit()) {
                            sb.append(next())
                        }
                        Node.Variable(sb.toString())
                    }
                    c == '(' -> {
                        next()
                        val node = parseExpr()
                        if (peek() == ')') {
                            next()
                        }
                        node
                    }
                    c == '-' -> {
                        next()
                        val factor = parseFactor()
                        if (factor is Node.Number) {
                            Node.Number(-factor.value)
                        } else {
                            Node.Multiply(listOf(Node.Number(-1.0), factor))
                        }
                    }
                    else -> {
                        next()
                        Node.Variable(c.toString())
                    }
                }
            }
        }
    }
}
