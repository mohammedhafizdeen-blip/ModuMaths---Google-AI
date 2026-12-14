package com.example.data

import com.example.utils.MathUtils

data class UnitData(
    val id: Int,
    val title: String,
    val description: String,
    val analogy: String,
    val definition: String,
    val stepsHeader: String,
    val stepsList: List<String>,
    val realWorldImpact: String
)

object UnitContent {

    fun getUnitData(unitNumber: Int): UnitData {
        val name1 = MathUtils.getRandomName()
        val name2 = MathUtils.getRandomName()
        
        return when (unitNumber) {
            1 -> UnitData(
                id = 1,
                title = "Number Sensing & Number Families",
                description = "Master your mathematical intuition! Study number classifications—from counting whole numbers (natural numbers) and negative whole numbers, to fractions and decimal families (rational vs. irrational) that form the real numbers set.",
                analogy = "Imagine $name1 counting items at a local market. They use counting numbers—1, 2, 3...—called natural numbers. If they have an empty stall, they include 0, forming the whole numbers. If they owe a supplier 5 tubers of yam, they use a negative whole number (-5), which expands their system to the entire integers set. When sharing a heap of 10 groundnuts equally among 4 friends, they discover fractions like 10/4 = 2.5 (a rational number). Yet, if they try to measure the diagonal across a square mat of side 1, they meet √2—a number whose decimal expansion continues forever without repeating! This is an irrational number. Together, all these families combine to form the infinite real numbers line.",
                definition = "Developing a sharp number sense means understanding how different groups of numbers are related. Let's review the standard number families:\n\n1. Natural (Counting) Numbers (N): {1, 2, 3, 4, ...}. These represent concrete physical counts. (0 is NOT included in N).\n\n2. Whole Numbers (W): {0, 1, 2, 3, 4, ...}. This is the set of natural numbers plus zero.\n\n3. Integers (Z): {..., -3, -2, -1, 0, 1, 2, 3, ...}. This set includes positive whole numbers, negative numbers, and zero. Parity checks (even vs. odd) apply only to integers!\n\n4. Rational Numbers (Q): Any number that can be expressed as a fraction 'a/b' where 'a' and 'b' are integers and 'b' is not zero. They include finite terminating decimals (e.g., 0.75 = 3/4) and infinite recurring decimals (e.g., 0.333... = 1/3).\n\n5. Irrational Numbers (I): Numbers that CANNOT be written as a/b. Their decimal expansions are non-terminating and non-recurring (e.g., √2, √5, π, e). Heaps of surds belong here!\n\n6. Real Numbers (R): The union of all rational and irrational numbers. Every position on a standard number line corresponds to a unique real number!\n\nUnderstanding these nested circles is the bedrock of algebraic reasoning. For instance, any modular system operates strictly over residues representing specific integer blocks!",
                stepsHeader = "Let's classify a variety of numeric targets step-by-step using our scientific math intuition:",
                stepsList = listOf(
                    "Step 1 (Classification of natural number, e.g., 17): Since 17 is a positive whole counting number, it is natural (N) and whole (W). Since it has no fractional part, it's also an integer (Z), rational (17/1) (Q), and real (R). Since its only divisors are 1 and 17, it is a prime number with odd parity.",
                    "Step 2 (Classification of negative number, e.g., -5): Since it is negative, it does not belong to counting numbers (N) or whole numbers (W). Since it is a negative whole number, it is an integer (Z), rational (-5/1) (Q), and real (R). With a division remainder of -1 when divided by 2, it holds odd parity.",
                    "Step 3 (Classification of fraction/decimal, e.g., 3/4 or 0.75): This is a ratio of integers, so it belongs to rational numbers (Q) and real numbers (R), but is neither a whole number (W) nor an integer (Z). It completely lacks parity (neither even nor odd!).",
                    "Step 4 (Classification of square root of non-square, e.g., √2): Since 2 is not a perfect square, its square root √2 leaves an endless, non-repeating decimal sequence. This makes it an irrational number (I) and real (R), but not rational (Q).",
                    "Step 5 (Establish Primality boundaries): Primality (prime/composite) is strictly defined for positive integers greater than 1. This means fractions, decimals, negatives, and zero are NEITHER prime nor composite!"
                ),
                realWorldImpact = "Why this matters: Sharp number sense stops arithmetic errors in business and calculates mobile money transactions safely. Classifying numbers correctly helps you understand where and how to apply modulo math safely!"
            )
            2 -> UnitData(
                id = 2,
                title = "HCF & LCM",
                description = "Master shared factors and upcoming schedules. Learn to find common ground using lists, prime exponents, and clock-like cycles.",
                analogy = "Suppose $name1 rides a trotro bus that leaves every 4 days, and $name2 rides a cargo boat that sets off every 6 days. If both depart today, when will they next leave at the same time? By listing their future schedules (multiples), they will align perfectly on day 12! This is their Lowest Common Multiple (LCM). Now, if $name1 has 12 tubers of raw yam and 18 bags of groundnuts and wants to create identical food gift boxes for local market stalls without empty leftovers, what is the largest number of stalls they can serve? By finding the highest shared divider of 12 and 18, which is 6, they can supply exactly 6 stalls, with each box containing 2 yams and 3 bags of groundnuts!",
                definition = "1. Highest Common Factor (HCF) — also known as Greatest Common Divisor (GCD): The largest positive integer that divides both inputs exactly. We find it by listing all divisors for each number and picking the largest number that appears in both lists.\n\n2. Lowest Common Multiple (LCM): The smallest positive integer that is divisible by both numbers. On a clock dial or cyclic wheel, if both numbers start walking from 0, the LCM is the first dial tick mark where their cyclic trails land together again!",
                stepsHeader = "Let's find the HCF and LCM of 12 and 18 step-by-step using list matching:",
                stepsList = listOf(
                    "Step 1 (List All Factors for HCF): Find every whole number that divides each input with 0 remainder.\n  • Factors of 12 = {1, 2, 3, 4, 6, 12}\n  • Factors of 18 = {1, 2, 3, 6, 9, 18}",
                    "Step 2 (Compare and Find HCF): Locate the intersection of both list sets (shared divisors): {1, 2, 3, 6}. The largest element here is 6. Thus, HCF(12, 18) = 6.",
                    "Step 3 (List Multiples for LCM): Write successive multiples of each number to map out their periodic repetition:\n  • Multiples of 12 = {12, 24, 36, 48, 60, ...}\n  • Multiples of 18 = {18, 36, 54, 72, 90, ...}",
                    "Step 4 (Identify Smallest Common Multiple): Find the smallest positive number that belongs to both multiples lists, which is 36. Hence, LCM(12, 18) = 36.",
                    "Step 5 (Formula Check): Verify using the product formula: LCM(a, b) = (a × b) ÷ HCF(a, b). Substituting our values: (12 × 18) ÷ 6 = 216 ÷ 6 = 36. Everything balances perfectly!"
                ),
                realWorldImpact = "Why this matters: HCF allows traders to partition stock into equal boxes with zero wastage. LCM is used to synchronize transport routes, schedule periodic alarms, and coordinate planetary orbits."
            )
            3 -> UnitData(
                id = 3,
                title = "Euclidean Algorithm",
                description = "Master the ancient, division-based subtraction protocol to compute the Greatest Common Divisor (GCD/HCF) for large integers.",
                analogy = "Suppose $name1 has 140 sweet mangoes and $name2 has 84 fresh oranges. They want to arrange them into rows of equal length, such that each row has only one type of fruit, with no fruits remaining. To find the largest possible row size, they calculate GCD(140, 84). Listing dozens of factors of 140 and 84 would take too much time and lead to mistakes. The Euclidean algorithm uses a shortcut based on subtraction and division to find the answer (28) in just three quick steps!",
                definition = "The Euclidean Algorithm is a highly efficient method for finding the Greatest Common Divisor (GCD) of two numbers. It is based on the key principle that the GCD of two numbers also divides their difference. This means: GCD(A, B) = GCD(B, A mod B). We continuously divide the larger number by the smaller one and take the remainder. We repeat this process, shifting the variables until the remainder drops to exactly zero. The final positive non-zero remainder in this sequence is the GCD!",
                stepsHeader = "Let's calculate GCD(140, 84) using the Euclidean continuous remainder algorithm:",
                stepsList = listOf(
                    "Step 1 (Compare and Divide): Arrange inputs so the larger number is A. Let A = 140, B = 84. Divide 140 by 84: 140 = 1 × 84 + 56 (the division remainder is 56).",
                    "Step 2 (Shift Divisor to dividend): Take the previous divisor 84, and divide it by the previous remainder 56: 84 = 1 × 56 + 28 (the new remainder is 28).",
                    "Step 3 (Divide Again): Slide terms: divide the divisor 56 by the remainder 28: 56 = 2 × 28 + 0. The remainder has successfully hit zero!",
                    "Step 4 (Extract result): Look at the last non-zero remainder in the division chain, which is 28. Therefore, GCD(140, 84) = 28.",
                    "Step 5 (Interpret Practical Answer): $name1 and $name2 can package their fruits into rows of exactly 28 fruits each. This guarantees equal density and tidy arrangements with no leftovers."
                ),
                realWorldImpact = "Why this matters: The Euclidean Algorithm is the foundational engine of modern computer algebra. It is used to solve linear equations, compute modular fractions, and initialize encryption systems."
            )
            4 -> UnitData(
                id = 4,
                title = "Modular Arithmetic & Clock Math",
                description = "Enter the world of 'clock arithmetic' where numbers wrap around a circle. Master the mathematics of modular remainders that runs modern computer systems.",
                analogy = "Think about a standard 12-hour school clock. If it is 10 o'clock now, what time will it be in 5 hours? Standard addition says 10 + 5 = 15. But clocks wrap around past 12. 15 hours is actually 3 o'clock! Mathematically, we say 15 is congruent to 3 modulo 12, written as 15 ≡ 3 (mod 12). In this unit, we perform arithmetic operators on a circle dial where the modulus behaves like the clock's maximum hour ticks, wrapping all values into a safe boundary.",
                definition = "Modular Arithmetic is a system of arithmetic for integers, where numbers wrap around upon reaching a central value called the modulus, n. We write a ≡ b (mod n) (read as 'a is congruent to b modulo n') if the difference (a - b) is divisible by n. This means both numbers leave the exact same remainder when divided by n, mapping to the exact same tick number on a circular clock dial with 'n' hours (numbered 0 to n-1).",
                stepsHeader = "Let's practice computing additions, subtractions, and multiplications modulo 7 step-by-step:",
                stepsList = listOf(
                    "Step 1 (Clockwise Addition): To calculate (5 + 4) mod 7, add them normally to get 9. Divide 9 by the modulus 7: 9 = 1 × 7 + 2. The remainder is 2. (Or on a 7-tick dial, start at 5, hop 4 steps forward, wrapping past 0 to land on 2).",
                    "Step 2 (Counter-Clockwise Subtraction): To calculate (2 - 5) mod 7, subtract normally to get -3 (starting at 2 and hopping 5 steps backward, wrapping past 0). Since remainders must be positive, add the modulus 7 to normalize: -3 + 7 = 4.",
                    "Step 3 (Multiplication Hops): To calculate (5 × 4) mod 7, multiply normally to get 20. Divide 20 by 7: 20 = 2 × 7 + 6. The remainder is 6. Thus, 20 ≡ 6 (mod 7). On our clock dial, 5 hops of size 4 land exactly on 6.",
                    "Step 4 (Exponentiation Powers): To calculate 3^3 mod 7, expand the powers: 3 × 3 × 3 = 27. Now divide 27 by 7: 27 = 3 × 7 + 6. The remainder is 6. Hence, 3^3 ≡ 6 (mod 7). Use intermediate reductions to keep numbers tiny!",
                    "Step 5 (Observe the Modulus Bounds): Always make sure your final answers are positive integers between 0 and m-1 (for modulus m). In mod 7, the only valid final clock residiues are {0, 1, 2, 3, 4, 5, 6}."
                ),
                realWorldImpact = "Why this matters: Modulo arithmetic prevents digital overflow and keeps track of time, dates, and weekdays. It also compresses big transaction files into small barcode checksums!"
            )
            5 -> UnitData(
                id = 5,
                title = "Linear Congruences & Multiplicative Inverses",
                description = "Solve algebraic equations like ax ≡ b (mod m). Learn how to undo multiplication on a circular clock dial using modular inverses.",
                analogy = "In school algebra, to solve 3x = 12, you divide by 3 (or multiply by 1/3) to get x = 4. But in clock arithmetic, divisions and fractions do not exist! All answers must be whole ticks on our dial. Suppose you want to solve: 3x ≡ 2 (mod 5). How can we undo multiplication by 3 on a 5-hour clock? We find a 'modular multiplicative inverse'—the dial's equivalent of 1/3. By testing ticks, we see 3 × 2 = 6, which wraps mod 5 to land exactly on 1! Therefore, multiplying by 2 on a 5-hour clock is the exact same as dividing by 3! We can now solve equations easily.",
                definition = "Let's make an important mathematical distinction clear:\n\n1. Modular Congruence of Numbers:\nThis is a comparison between known, fixed numbers. It tells us that two or more numbers land on the exact same tick on our clock dial (they share the same remainder). For example:\n👉 17 ≡ 5 (mod 12)\nThis is a statement of fact, since 17 and 5 both leave a remainder of 5 when divided by 12. There are no unknown variables here.\n\n2. Linear Congruence (Modular Equation):\nThis is an algebraic equation that contains an unknown variable 'x' (usually in the form ax ≡ b (mod m)). Our job is to solve for 'x'—to find which whole number tick(s) can be substituted for 'x' to make the congruence true. For example:\n👉 3x ≡ 2 (mod 5)\nHere, 'x' is a mystery value! By testing ticks on a mod 5 clock {0, 1, 2, 3, 4}, we find that if x = 4, then 3(4) = 12 ≡ 2 (mod 5). So x = 4 is our solution.\n\nA linear congruence ax ≡ b (mod m) has a solution if and only if the Greatest Common Divisor, GCD(a, m), divides the target 'b'. To solve it mathematically, we find the modular inverse of the multiplier 'a' (written as a⁻¹) and multiply both sides by it, isolating our unknown variable 'x'!",
                stepsHeader = "Let's solve the linear congruence 3x ≡ 2 (mod m) step-by-step for modulus m = 5:",
                stepsList = listOf(
                    "Step 1 (Check Solvability): Identify the coefficients: a = 3, b = 2, m = 5. Find GCD(3, 5). Since 3 and 5 are prime to each other, GCD(3, 5) = 1. Since 1 divides the target 2, a solution is guaranteed to exist!",
                    "Step 2 (Find the Modular inverse): We need to find a number 'y' such that 3 × y ≡ 1 (mod 5). We test residues sequentially:\n  • Try y=1: (3 × 1) mod 5 = 3 mod 5 = 3 ≠ 1\n  • Try y=2: (3 × 2) mod 5 = 6 mod 5 = 1. Success! Thus, the modular inverse of 3 mod 5 is 2.",
                    "Step 3 (Apply Inverse to Both Sides): Multiply both sides of the congruence formula 3x ≡ 2 (mod 5) by our inverse number 2:\n  2 × (3x) ≡ 2 × 2 (mod 5).",
                    "Step 4 (Simplify and Isolate x): Group the left side: (2 × 3)x ≡ 6x. Since 6 ≡ 1 (mod 5), this becomes 1x ≡ x. Under mod 5, the right side becomes: 2 × 2 = 4.",
                    "Step 5 (Conclude the Solutions): We get x ≡ 4 (mod 5). On our clock dialed with 5 ticks, only tick 4 satisfies the condition. On the infinite number line, any integer that lands on tick 4 is a solution: {4, 9, 14, 19, ...}."
                ),
                realWorldImpact = "Why this matters: Solving linear congruences allows communication systems to resolve coordinate grids, decode sensor data, and run repeating schedules without overlaps."
            )
            6 -> UnitData(
                id = 6,
                title = "Chinese Remainder Theorem",
                description = "Solve systems of simultaneous equations with different moduli. Learn how overlapping prime cycles align on a unique coordinate.",
                analogy = "Suppose $name1 has a basket of fresh eggs. When they sort them into piles of 3, they are left with exactly 2 eggs. When they sort them into piles of 5, they are left with 3 eggs. How many eggs are in $name1's basket? The Chinese Remainder Theorem (CRT) is a mathematical trick that behaves like a gearing coordinate system. Because the divisors 3 and 5 are coprime, their periodic cycles overlap and align at a unique number modulo 15 (which is 8!), giving the exact correct count.",
                definition = "The Chinese Remainder Theorem (CRT) states that if we have a system of linear congruences with moduli that are pairwise coprime (meaning they share no common dividers other than 1), there exists a unique simultaneous solution 'x' modulo the product of all those moduli (M = m₁ × m₂ × ... × m_k). On a multi-dial clock with wheels of sizes m_i, the CRT guarantees there is a unique step where all cycles align perfectly with their given remainders.",
                stepsHeader = "Let's solve the simultaneous system of remainders x ≡ 2 (mod 3) and x ≡ 3 (mod 5) step-by-step:",
                stepsList = listOf(
                    "Step 1 (Define Equations): Write the congruent rules we must satisfy: x mod 3 must equal 2, and x mod 5 must equal 3.",
                    "Step 2 (List Candidates for the Larger Modulus): Start with the larger modulus rule to find candidates quickly. List numbers that leave 3 when divided by 5: {3, 8, 13, 18, 23, 28, ...}.",
                    "Step 3 (Test Candidates modulo the second modulus): Check each candidate from our list modulo 3, looking for a remainder of 2:\n  • Try 3: 3 mod 3 = 0 (Incorrect)\n  • Try 8: 8 mod 3 = 2. Success! 8 satisfies both equations.",
                    "Step 4 (Calculate Moduli Product): Multiply the moduli to find the cycle period: Product M = 3 × 5 = 15. The Chinese Remainder Theorem guarantees that the solution is unique modulo M = 15.",
                    "Step 5 (Write the General Solution): The solution is x ≡ 8 (mod 15). This means any number that matches 8 + 15k (like 8, 23, 38, 53, etc.) is a valid egg count for $name1's collection."
                ),
                realWorldImpact = "Why this matters: CRT allows computer chips to run massive arithmetic calculations by splitting large numbers into tiny, independent modulo components. This allows processors to compute in parallel and run at blazing-fast speeds."
            )
            7 -> UnitData(
                id = 7,
                title = "Primitive Roots & Data Protection Logarithms",
                description = "Explore generator cycles that visit every tick mark on a clock dial, and look at the discrete logarithm problem that acts as a secure digital shield.",
                analogy = "Imagine an electronic clock with 7 ticks (numbered 1 to 6, with 0 discarded). You start at 1, and your operation is to repeatedly multiply your value by 3 (modulo 7). Look at where you land on each hop:\n  • Hop 1: 3^1 mod 7 = 3\n  • Hop 2: 3^2 mod 7 = 2\n  • Hop 3: 3^3 mod 7 = 6\n  • Hop 4: 3^4 mod 7 = 4\n  • Hop 5: 3^5 mod 7 = 5\n  • Hop 6: 3^6 mod 7 = 1\nWithin 6 multiplication hops, you visited every single number from 1 to 6 on the dial exactly once! This means 3 is a 'Primitive Root' or a generator. If Bob tells you: 'I ended up on tick 5, how many hops did it take?', finding the answer (5 hops) is called the Discrete Logarithm. If the clock has billions of ticks, calculating this reversed puzzle is practically impossible!",
                definition = "An integer 'g' is a Primitive Root modulo a prime 'p' if its powers g¹, g², ..., g^(p-1) are distinct modulo p. This means they generate all non-zero residues modulo 'p' in a unique cyclic order. The Discrete Logarithm Problem is: given base 'g', modulus 'p', and result 'h', find exponent 'x' such that g^x ≡ h (mod p). While multiplying exponents is easy, finding 'x' on huge primes is an extremely hard mathematical problem that modern hackers cannot solve.",
                stepsHeader = "Let's analyze if 3 is a primitive root modulo 7 step-by-step:",
                stepsList = listOf(
                    "Step 1 (Determine Group Size): For prime p = 7, we want to find if the powers of 3 generate the complete set of non-zero numbers: {1, 2, 3, 4, 5, 6} (size is p-1 = 6).",
                    "Step 2 (Compute Consecutive Powers): Walk through exponents k = 1 to 6, reducing modulo 7 at each step:\n  • 3^1 = 3 ≡ 3 (mod 7)\n  • 3^2 = 9 ≡ 2 (mod 7)\n  • 3^3 = 2 × 3 = 6 ≡ 6 (mod 7)\n  • 3^4 = 6 × 3 = 18 ≡ 4 (mod 7)\n  • 3^5 = 4 × 3 = 12 ≡ 5 (mod 7)\n  • 3^6 = 5 × 3 = 15 ≡ 1 (mod 7).",
                    "Step 3 (Evaluate the Cycle): The set of power remainders is {3, 2, 6, 4, 5, 1}. Since all 6 residues are unique, 3 is officially a Primitive Root modulo 7.",
                    "Step 4 (Test an Invalid Candidate): Try g = 2: powers are 2^1 ≡ 2, 2^2 ≡ 4, 2^3 ≡ 8 ≡ 1 (mod 7). The cycle loops back to 1 too quickly, only generating {2, 4, 1}. So 2 is NOT a primitive root.",
                    "Step 5 (Formulate the Logarithm Puzzle): The equation 3^x ≡ 5 (mod 7) can be solved by checking our list, which reveals x = 5. On a giant prime, doing this search takes centuries, forming an incredibly strong lock!"
                ),
                realWorldImpact = "Why this matters: Reversing exponentiation on modular clocks is so computationally expensive that it is used to secure your online bank transfers and website passwords. If someone intercepts your login codes, they cannot work backward because of the discrete log!"
            )
            8 -> UnitData(
                id = 8,
                title = "RSA: An Approach to Data Protection & Prime Factoring Security",
                description = "Master the asymmetric cipher that protects the entire internet. Discover how easy it is to close a public lock, and how impossible it is to open without the private prime key.",
                analogy = "Suppose $name1 wants to send a secret password to $name2. $name2 leaves an open chest in the public square with a padlock. Anyone can put a letter inside and snap the lock shut (encrypting with Bob's public key (e, n)), but only $name2 holds the physical key to unlock it (decrypting with their private key 'd'). In RSA, our padlock is a public exponent 'e' and clock size 'n'. This padlock is built by multiplying two secret primes p and q. Multiplying primes is simple, but breaking the modulus back into primes is virtually impossible for any computer!",
                definition = "The RSA Data Protection System is an asymmetric encryption method based on the prime factorization problem. It uses a public key (e, n) to encrypt and a private key (d, n) to decrypt. The variables satisfy: e × d ≡ 1 (mod φ(n)), where n = p × q, and φ(n) = (p-1) × (q-1) is Euler's totient. Breaking RSA requires factoring 'n' into 'p' and 'q', which would take millions of years for actual security keys (which use numbers over 600 digits long!).",
                stepsHeader = "Let's set up a miniature RSA key exchange step-by-step:",
                stepsList = listOf(
                    "Step 1 (Generate Modulus from Prime Atoms): Select two prime numbers: p = 3 and q = 11. Multiply them to find the clock size: n = p × q = 3 × 11 = 33.",
                    "Step 2 (Calculate Totient Size): Compute Euler's totient φ(33) = (p-1) × (q-1) = 2 × 10 = 20. This is the count of numbers smaller than 33 that do not share factors with 33.",
                    "Step 3 (Select Public Exponent): Choose an exponent 'e' coprime to φ(n)=20. Let's elect e = 3. Your public encryption lock is the pair (e=3, n=33).",
                    "Step 4 (Construct Private Key): Solve the linear congruence for the private exponent 'd' as the modular inverse of 3 mod 20: 3 × d ≡ 1 (mod 20). Testing residues, we find d = 7 (since 3 × 7 = 21 ≡ 1 mod 20).",
                    "Step 5 (Perform Encryption and Decryption):\n  • Let message M = 7. Encrypt it using public key: C = M^e mod n = 7^3 mod 33 = 343 mod 33 = 13 (a secure cipher code!).\n  • Bob receives C = 13. Decrypt it using private key 'd': M = C^d mod n = 13^7 mod 33 = 62,748,517 mod 33 = 7. The original message 7 is perfectly recovered!"
                ),
                realWorldImpact = "Why this matters: Every time you visit a secure portal (with 'https://' and a green lock) or login to your online profile, RSA is actively working in the background to encrypt your traffic, ensuring no hackers can steal your data on public Wi-Fi networks."
            )
            9 -> UnitData(
                id = 9,
                title = "Diffie-Hellman Key Exchange",
                description = "Coordinate a shared secret key securely over an open, insecure channel. Discover how mixed cyclic paint colors protect your encryption keys.",
                analogy = "Imagine Alice and Bob want to share a secret paint color. They start with a public bucket of yellow paint. Alice adds her private blue paint to get a green mix. Bob adds his private red to get an orange mix. In the open public square, Alice and Bob exchange their mixed buckets. This is safe, because separating the blue or red paint out of the mixes is impossible! Finally, Alice adds her private blue to Bob's orange mix, and Bob adds his private red to Alice's green mix. Both arrive at the exact same final brown shade! In math, the public yellow paint is a prime clock 'p' with generator 'g'. The private paint is our secret exponent, and the mixing is modular exponentiation!",
                definition = "The Diffie-Hellman Key Exchange protocol enables two users to establish a shared secret session key across an unsecure public network. The security is based on the Discrete Logarithm Problem. Alice and Bob agree on a public prime modulus 'p' and a generator 'g'. Alice selects a private integer 'a' and computes her public contribution: A = g^a (mod p). Bob selects a private 'b' and computes his contribution: B = g^b (mod p). Both are able to compute the exact same final key: K = B^a ≡ A^b ≡ g^(ab) (mod p). But an observer cannot solve it!",
                stepsHeader = "Let's run a full Diffie-Hellman Key Exchange step-by-step with p = 13, g = 2:",
                stepsList = listOf(
                    "Step 1 (Set Public Parameters): Alice and Bob agree on a public prime modulus p = 13 and a primitive generator g = 2. These are visible to anyone.",
                    "Step 2 (Alice's Private Exponent): Alice chooses a secret number a = 4. She calculates her public key: A = g^a mod p = 2^4 mod 13 = 16 mod 13 = 3. Alice sends A = 3 to Bob in the open.",
                    "Step 3 (Bob's Private Exponent): Bob chooses a secret number b = 3. He calculates his public key: B = g^b mod p = 2^3 mod 13 = 8. Bob sends B = 8 to Alice in the open.",
                    "Step 4 (Interception Immunity): An eavesdropper (Eve) intercepts A = 3 and B = 8, but cannot easily find secret exponents 'a' or 'b' because finding 'x' in 2^x ≡ 3 mod 13 is computationally hard.",
                    "Step 5 (Merge to Shared Key):\n  • Alice takes Bob's B = 8 and raises it to her secret 'a': K = B^a mod p = 8^4 mod p = 4096 mod 13 = 1.\n  • Bob takes Alice's A = 3 and raises it to his secret 'b': K = A^b mod p = 3^3 mod p = 27 mod 13 = 1.\n  • Both successfully arrive at the exact same secret key K = 1, ready to encrypt their mutual messages!"
                ),
                realWorldImpact = "Why this matters: This system powers encrypted modern chatting suites like WhatsApp, Signal, and Telegram. It allows two mobile phones to establish a private, end-to-end secure line without ever having to exchange key files or meeting beforehand."
            )
            10 -> UnitData(
                id = 10,
                title = "Classical Ciphers",
                description = "Discover the history of secret writing! Master the Caesar and Affine ciphers, and learn how modular arithmetic maps letters to numbers to encrypt messages.",
                analogy = "Suppose $name1 wants to send a secret command to $name2. To prevent enemy eyes from reading it, they agree to map the alphabet letters A to Z to numbers 0 to 25 (A=0, B=1, ..., Z=25). If $name1 shifts every letter forward by 3 steps, the word 'BAG' (1, 0, 6) becomes (4, 3, 9), which spells 'EDJ'. This is the Caesar Cipher! Later, to make it even more secure, they use a multiplier 'a' and a shift 'b' to stretch and slide the alphabet. This is the Affine Cipher! Decrypting is like reversing a line, which is only possible if our multiplier shares no common factors with 26—meaning GCD(a, 26) = 1!",
                definition = "Classical Ciphers are character-level encryption schemes that rely on modular arithmetic on an alphabet of size 26:\n\n1. Caesar Cipher: Each letter 'x' is shifted forward by a constant key 'K' modulo 26:\n   👉 E(x) = (x + K) mod 26\n   To decrypt, simply shift backward: D(y) = (y - K) mod 26.\n\n2. Affine Cipher: A double-layered cipher that multiplies the letter 'x' by a scale 'a' and then adds a shift 'b' modulo 26:\n   👉 E(x) = (a × x + b) mod 26\n   To decrypt, we must undo the operations in reverse order: D(y) = a⁻¹ × (y - b) mod 26, where a⁻¹ is the modular multiplicative inverse of 'a' modulo 26. This inverse exists ONLY if GCD(a, 26) = 1!",
                stepsHeader = "Let's encrypt and decrypt letters using Caesar and Affine ciphers step-by-step:",
                stepsList = listOf(
                    "Step 1 (Map Alphabet to Numbers): Convert your plaintext letters to numbers: A ➔ 0, B ➔ 1, C ➔ 2, ..., H ➔ 7, ..., Z ➔ 25. Let's encrypt the letter 'H' (value x = 7).",
                    "Step 2 (Apply Caesar Shift): Choose Caesar key K = 5. Calculate the shift: E(7) = (7 + 5) mod 26 = 12. Convert 12 back to a letter: 12 corresponds to 'M'. The letter 'H' becomes 'M'!",
                    "Step 3 (Setup Affine Key Parameters): For an Affine Cipher, choose multiplier a = 5 and shift b = 8. Check if 'a' is valid: GCD(5, 26) = 1, which is coprime! Thus, decryption is mathematically possible because an inverse exists.",
                    "Step 4 (Apply Affine Encryption): Let's encrypt the letter 'H' (x = 7) using our Affine parameters: E(7) = (5 × 7 + 8) mod 26 = (35 + 8) mod 26 = 43 mod 26 = 17. Convert 17 back to a letter: 17 corresponds to 'R'. The letter 'H' becomes 'R'!",
                    "Step 5 (Decrypt Affine Cipher): To decrypt the ciphertext 'R' (y = 17), find the modular inverse of a = 5 modulo 26. Testing ticks, 5 × 21 = 105 ≡ 1 (mod 26), so the inverse is 21. Now calculate: D(17) = 21 × (17 - 8) mod 26 = 21 × 9 mod 26 = 189 mod 26 = 7. The decoded value 7 gives back 'H'. Perfect recovery!"
                ),
                realWorldImpact = "Why this matters: Caesar and Affine ciphers are the historic foundations of cryptography. While they are too simple for modern computers to protect top-secret data, understanding how they work helps us grasp the core cyclic logic that secures the internet today!"
            )
            11 -> UnitData(
                id = 11,
                title = "Euler's Totient Function φ(n)",
                description = "Master Euler's Totient function, representing the count of integers coprime to n. Study properties of primes, prime powers, and products of primes.",
                analogy = "Suppose $name1 operates a circular cycle track with 12 lanes. They want to set up warning flags at distances that share no cyclic resonance with 12. These are numbers that have no common dividers with 12. By listing numbers from 1 to 12, they filter out those sharing common factors {2, 3, 4, 6, 8, 9, 10, 12}. The remaining coprime positions are {1, 5, 7, 11}. Counting them gives exactly 4 positions! This count is Euler's Totient of 12, written as φ(12) = 4. When the modulus is a large prime, or a product of two primes in RSA encryption, finding this totient count is key to creating secure cryptographic keys!",
                definition = "Euler's Totient Function, written as φ(n) (phi of n), is the count of positive integers up to n that are coprime to n (meaning their Highest Common Factor is exactly 1, i.e., GCD(i, n) = 1). Let's review the fundamental mathematical rules for calculating φ(n):\n\n1. For a prime p:\n   Since every number from 1 to p-1 is coprime to p, we have:\n   👉 φ(p) = p - 1\n\n2. For coprime numbers a and b (where GCD(a, b) = 1):\n   The function is multiplicative:\n   👉 φ(a × b) = φ(a) × φ(b)\n\n3. For any prime power p^k:\n   👉 φ(p^k) = p^k - p^(k-1) = p^k × (1 - 1/p)\n\n4. Euler's Product Formula (for any integer n):\n   👉 φ(n) = n × ∏(1 - 1/p_i) for all unique prime factors p_i of n.\n   For example, for n = 12 (prime factors are 2 and 3):\n   φ(12) = 12 × (1 - 1/2) × (1 - 1/3) = 12 × (1/2) × (2/3) = 4.",
                stepsHeader = "Let's compute Euler's Totient values step-by-step using these properties:",
                stepsList = listOf(
                    "Step 1 (Coprimality Check): Determine if 8 and 15 are coprime to each other. Calculate their Greatest Common Divisor: Factors of 8 = {1, 2, 4, 8}; Factors of 15 = {1, 3, 5, 15}. Their only shared factor is 1, so GCD(8, 15) = 1. Therefore, they are indeed coprime (Yes).",
                    "Step 2 (Totient of a Prime p): Calculate φ(17). Since 17 is a prime number, every positive integer less than 17 is coprime to 17. Using the prime rule: φ(17) = 17 - 1 = 16.",
                    "Step 3 (Counting for Small Composite n): Calculate φ(9) by listing coprimes. The positive integers less than or equal to 9 are {1, 2, 3, 4, 5, 6, 7, 8, 9}. Numbers sharing factors with 9 are {3, 6, 9}. The remaining coprime numbers are {1, 2, 4, 5, 7, 8}. There are exactly 6 coprime numbers, so φ(9) = 6.",
                    "Step 4 (Totient of a Product of Two Primes): Calculate φ(35). Since 35 is the product of two distinct primes 5 and 7, we can use the multiplicative property: φ(35) = φ(5 × 7) = φ(5) × φ(7) = (5 - 1) × (7 - 1) = 4 × 6 = 24.",
                    "Step 5 (Euler's Product Formula): Calculate φ(12). The unique prime factors of 12 are 2 and 3. Applying the product formula: φ(12) = 12 × (1 - 1/2) × (1 - 1/3) = 12 × (1/2) × (2/3) = 4. The 4 coprime numbers are {1, 5, 7, 11}."
                ),
                realWorldImpact = "Why this matters: Euler's Totient function is the absolute mathematical heart of the RSA encryption standard. It defines the size of the secret wrapping cycle φ(n) used to calculate the private decryption key. This makes online communication and banking safe!"
            )
            else -> throw IllegalArgumentException("Unknown unit number: $unitNumber")
        }
    }
}
