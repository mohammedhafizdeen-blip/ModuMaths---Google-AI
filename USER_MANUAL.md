# 📘 ModuMath — Comprehensive Academic Field Guide & Technical Manual
**Version:** 1.1.0-Pro  
**Target Audience:** Ghanaian Senior High School (WASSCE Core & Elective Mathematics), Undergraduate Discrete Mathematics Students, STEM Educators, and Cryptography Researchers  
**Author & Developer:** Hafizdeen Mohammed  

---

# 📑 Master Table of Contents
1. [Executive Overview & Pedagogical Philosophy](#1-executive-overview--pedagogical-philosophy)
2. [Global Application Architecture & Navigation](#2-global-application-architecture--navigation)
3. [Exhaustive Syllabus Units (Units 1 to 11)](#3-exhaustive-syllabus-units)
   - [Unit 1: Number Sensing, Divisibility & Prime Numbers](#unit-1-number-sensing-divisibility--prime-numbers)
   - [Unit 2: HCF (GCD) & LCM Fundamentals](#unit-2-hcf-gcd--lcm-fundamentals)
   - [Unit 3: Euclid's Division Algorithm & Geometric Tiling](#unit-3-euclids-division-algorithm--geometric-tiling)
   - [Unit 4: Modular Arithmetic, Congruence & Residue Systems](#unit-4-modular-arithmetic-congruence--residue-systems)
   - [Unit 5: Linear Congruence Equations (ax ≡ b mod m)](#unit-5-linear-congruence-equations)
   - [Unit 6: Chinese Remainder Theorem (CRT)](#unit-6-chinese-remainder-theorem-crt)
   - [Unit 7: Primitive Roots & Discrete Logarithms](#unit-7-primitive-roots--discrete-logarithms)
   - [Unit 8: The RSA Public-Key Cryptosystem](#unit-8-the-rsa-public-key-cryptosystem)
   - [Unit 9: Diffie-Hellman Key Exchange Protocol](#unit-9-diffie-hellman-key-exchange-protocol)
   - [Unit 10: Classical Cryptographic Ciphers (Caesar & Affine)](#unit-10-classical-cryptographic-ciphers)
   - [Unit 11: Euler's Totient Function φ(n)](#unit-11-eulers-totient-function-φn)
4. [The Three-Pillar Study Workflow (Learn, Practice, Challenge)](#4-the-three-pillar-study-workflow)
5. [Interactive Math Toolkit: 12 Dedicated Solvers](#5-interactive-math-toolkit-12-dedicated-solvers)
6. [Interactive Geometric Canvas Visualizers](#6-interactive-geometric-canvas-visualizers)
7. [Gamification: XP, Badges, Streaks & 10-D Performance Radar](#7-gamification-xp-badges-streaks--10-d-performance-radar)
8. [Personalization, Theming & Accessibility](#8-personalization-theming--accessibility)
9. [Frequently Asked Questions (FAQ) & Problem Troubleshooting](#9-frequently-asked-questions-faq--problem-troubleshooting)

---

# 1. Executive Overview & Pedagogical Philosophy

**ModuMath** is an offline-first mobile learning laboratory engineered to bridge the conceptual chasm between abstract algebraic number theory and practical computational intuition. Designed specifically in alignment with the **West African Examinations Council (WAEC / WASSCE)** Core and Elective Mathematics syllabi as well as university-level discrete mathematics curricula, ModuMath replaces rote memorization with dynamic visualization, constructive proofs, and interactive sandboxes.

### Key Architectural Pillars
- **Zero Cloud Reliance (100% Offline):** All computational algorithms, step generation engines, graph canvas renderers, and quiz evaluation logic execute entirely on the local device.
- **Formal WASSCE/SHS Step Derivations:** Mathematical solutions are rendered with full intermediate justifications, including Euclid's Division Lemma, Bézout's Identity, and Euler's Product expansions.
- **Visual Spatial Reasoning:** Dynamic clock dials, recursive factor trees, Euclidean rectangular tiling canvases, and concentric cipher rings enable multi-sensory learning.
- **Strict Error Guardrails:** Real-time solvability tests (e.g. verifying $\gcd(a, m) \mid b$ before solving congruences, or confirming coprimality before generating modular inverses) prevent runtime failure and explain mathematical boundary limitations.

---

# 2. Global Application Architecture & Navigation

ModuMath utilizes an ergonomic, Material 3 bottom-navigation scaffold structured into four primary hubs:

```
+-----------------------------------------------------------------------------------+
|                                  MODUMATH                                         |
|  [🌌 Theme Selector]                     [XP: 1,450 ⚡]        [🔥 7-Day Streak]  |
+-----------------------------------------------------------------------------------+
|                                                                                   |
|                                ACTIVE SCREEN CONTENT                              |
|                                                                                   |
+-----------------------------------------------------------------------------------+
|    [ 🏠 Home ]     |    [ 🧮 Toolkit ]    |    [ 📊 Progress ]   |   [ ⚙️ Settings ]  |
+-----------------------------------------------------------------------------------+
```

### Tab Roles
1. **🏠 Home (Curriculum Hub):** The structured learning highway containing all 11 curricular units with progress indicators, theoretical reading notes, interactive sandboxes, and timed exam challenges.
2. **🧮 Toolkit (Solvers & Calculators):** Fast on-demand computational tools equipped with single-field clear buttons (`Icons.Default.Clear`), global reset (`Icons.Default.DeleteSweep`), and complete step-by-step derivations.
3. **📊 Progress (Analytics Dashboard):** A holistic 10-dimensional spider-web radar chart, syllabus completion metrics, badge showcase, and study habit telemetry.
4. **⚙️ Settings (Preferences):** Theme customizer (Cosmic Dusk, Sage Garden, Ocean Breeze, Amber Glow), Dark/Light toggles, typography scale adjuster, manual export, and data management.

---

# 3. Exhaustive Syllabus Units

```
===================================================================================
UNIT 1: NUMBER SENSING, DIVISIBILITY & PRIME NUMBERS
===================================================================================
```

### 1.1 Mathematical Theory & Formal Foundations
An integer $p > 1$ is defined as a **prime number** if its only positive divisors are $1$ and $p$. If an integer $n > 1$ has more than two positive divisors, it is classified as a **composite number**.

The **Fundamental Theorem of Arithmetic** states:
$$orall n \in \mathbb{Z}^+, n > 1: \quad n = p_1^{a_1} p_2^{a_2} \cdots p_k^{a_k}$$
where $p_1 < p_2 < \dots < p_k$ are distinct primes, and $a_i \ge 1$ are unique positive integers.

### 1.2 Step-by-Step Computational Example: Primality Verification
**Problem:** Determine whether $n = 137$ is prime or composite.

- **Step 1:** Compute the integer square root limit: $\lfloor \sqrt{137} floor = 11$ (since $11^2 = 121 \le 137 < 144 = 12^2$).
- **Step 2:** List all candidate prime test divisors $p \le 11$: $\{2, 3, 5, 7, 11\}$.
- **Step 3:** Perform trial divisions:
  - $137 \div 2 = 68 	ext{ R } 1 \implies 2 
mid 137$
  - $137 \div 3 = 45 	ext{ R } 2 \implies 3 
mid 137$ (Sum of digits: $1+3+7=11$, not divisible by 3)
  - $137 \div 5 = 27 	ext{ R } 2 \implies 5 
mid 137$ (Last digit is not 0 or 5)
  - $137 \div 7 = 19 	ext{ R } 4 \implies 7 
mid 137$
  - $137 \div 11 = 12 	ext{ R } 5 \implies 11 
mid 137$
- **Step 4:** Conclusion: Since no prime $p \le \sqrt{n}$ divides $137$, $137$ is **PRIME**.

### 1.3 Pictorial App Interface & UI Layout
```
+-------------------------------------------------------------------+
| 🔍 PRIME CHECKER & FACTOR EXPLORER                                |
+-------------------------------------------------------------------+
|  Enter integer n: [ 137                  ] [✖]                    |
|  [ ⚡ TEST PRIMALITY ]                   [ 🗑️ CLEAR ALL ]         |
+-------------------------------------------------------------------+
|  STATUS: ✅ 137 IS A PRIME NUMBER!                                |
|  Divisors: { 1, 137 }  |  Trial Division Limit: √137 ≈ 11.7       |
|                                                                   |
|  [ 🔴 🔴 🔴 🔴 🔴 🔴 🔴 🔴 🔴 🔴 🔴 ]  <-- Dot Grid Visualization |
|  [ 🔴 🔴 🔴 🔴 🔴 🔴 🔴 🔴 🔴 🔴 🔴 ]      (Cannot be arranged into|
|  [ 🔴 🔴 🔴 🔴 🔴 🔴 🔴 🔴 🔴 🔴 🔴 ]       a rectangular matrix) |
+-------------------------------------------------------------------+
```

---

```
===================================================================================
UNIT 2: HCF (GCD) & LCM FUNDAMENTALS
===================================================================================
```

### 2.1 Theoretical Laws & Index Form Relationships
- **Highest Common Factor (HCF / GCD):** The largest positive integer dividing both $a$ and $b$.
- **Least Common Multiple (LCM):** The smallest positive integer divisible by both $a$ and $b$.
- **The Product Theorem:**
$$	ext{HCF}(a, b) 	imes 	ext{LCM}(a, b) = a 	imes b \implies 	ext{LCM}(a, b) = rac{a 	imes b}{	ext{HCF}(a, b)}$$

### 2.2 Step-by-Step Computational Example
**Problem:** Find the HCF and LCM of $a = 72$ and $b = 120$ using prime index notation.

- **Step 1: Canonical Prime Factorizations:**
  - $72 = 2 	imes 2 	imes 2 	imes 3 	imes 3 = 2^3 	imes 3^2$
  - $120 = 2 	imes 2 	imes 2 	imes 3 	imes 5 = 2^3 	imes 3^1 	imes 5^1$
- **Step 2: Calculate HCF (Lowest Exponents of Common Primes):**
  - Common primes: $\{2, 3\}$
  - Prime 2: $\min(3, 3) = 3 \implies 2^3$
  - Prime 3: $\min(2, 1) = 1 \implies 3^1$
  - $	ext{HCF}(72, 120) = 2^3 	imes 3^1 = 8 	imes 3 = 24$.
- **Step 3: Calculate LCM (Highest Exponents of All Primes):**
  - Distinct primes: $\{2, 3, 5\}$
  - Prime 2: $\max(3, 3) = 3 \implies 2^3 = 8$
  - Prime 3: $\max(2, 1) = 2 \implies 3^2 = 9$
  - Prime 5: $\max(0, 1) = 1 \implies 5^1 = 5$
  - $	ext{LCM}(72, 120) = 2^3 	imes 3^2 	imes 5^1 = 8 	imes 9 	imes 5 = 360$.
- **Step 4: Product Verification:**
  - $	ext{HCF} 	imes 	ext{LCM} = 24 	imes 360 = 8640$.
  - $a 	imes b = 72 	imes 120 = 8640$. $\checkmark$

### 2.3 Pictorial App Interface & UI Layout
```
+-------------------------------------------------------------------+
| 🧮 HCF & LCM DUAL CALCULATOR                                      |
+-------------------------------------------------------------------+
|  First Integer (a):  [ 72                ] [✖]                    |
|  Second Integer (b): [ 120               ] [✖]                    |
|  [ 🚀 SOLVE STEP-BY-STEP ]               [ 🗑️ CLEAR ALL ]         |
+-------------------------------------------------------------------+
|  RESULTS:                                                         |
|  ⭐ HCF(72, 120) = 24                                             |
|  ⭐ LCM(72, 120) = 360                                            |
|                                                                   |
|  Prime Power Breakdown:                                           |
|  • 72  = 2³ × 3²                                                  |
|  • 120 = 2³ × 3¹ × 5¹                                             |
|                                                                   |
|  Lowest Powers (HCF)  = 2³ × 3¹ = 24                              |
|  Highest Powers (LCM) = 2³ × 3² × 5¹ = 360                        |
+-------------------------------------------------------------------+
```

---

```
===================================================================================
UNIT 3: EUCLID'S DIVISION ALGORITHM & GEOMETRIC TILING
===================================================================================
```

### 3.1 Euclid's Division Lemma
For any two integers $a$ and $b$ with $b > 0$, there exist unique integers $q$ (quotient) and $r$ (remainder) such that:
$$a = b \cdot q + r, \quad 0 \le r < b$$
This implies $\gcd(a, b) = \gcd(b, r)$.

### 3.2 Step-by-Step Worked Example
**Problem:** Find $\gcd(252, 105)$ and express it as a linear combination (Bézout's identity).

- **Euclidean Division Steps:**
  - **Step 1:** $252 = (105 	imes 2) + 42 \quad (	ext{Dividend } 252, 	ext{ Divisor } 105, 	ext{ Remainder } 42)$
  - **Step 2:** $105 = (42 	imes 2) + 21 \quad (	ext{Dividend } 105, 	ext{ Divisor } 42, 	ext{ Remainder } 21)$
  - **Step 3:** $42 = (21 	imes 2) + 0 \quad (	ext{Dividend } 42, 	ext{ Divisor } 21, 	ext{ Remainder } 0)$
  - Since the remainder is now $0$, the last non-zero remainder is **$21$**.
  - Therefore, $\gcd(252, 105) = 21$.

- **Extended Euclidean Algorithm (Bézout Back-Substitution):**
  - From Step 2: $21 = 105 - (42 	imes 2)$
  - From Step 1: $42 = 252 - (105 	imes 2)$
  - Substitute for 42: $21 = 105 - [252 - (105 	imes 2)] 	imes 2$
  - Simplify: $21 = 105 - [2 	imes 252 - 4 	imes 105] = 5 	imes 105 - 2 	imes 252$
  - Bézout coefficients: $s = -2, t = 5 \implies (-2 	imes 252) + (5 	imes 105) = 21$.

### 3.3 Pictorial App Interface: Geometric Tiling Canvas
```
+-------------------------------------------------------------------+
| 📐 EUCLIDEAN TILING CANVAS                                        |
+-------------------------------------------------------------------+
|  Rectangle Dimensions: 252 × 105                                  |
|                                                                   |
|  +--------------------+--------------------+----------+           |
|  |                    |                    |  42×42   |           |
|  |     105 × 105      |     105 × 105      |  Tile 1  |           |
|  |     Square #1      |     Square #2      +----------+           |
|  |                    |                    |  42×42   |           |
|  |                    |                    |  Tile 2  |           |
|  +--------------------+--------------------+----+-----+           |
|                                            |21x21|                |
|                                            +-----+                |
|  Visual Concept: The largest square that tiles the entire         |
|  rectangle without overlap or remainder is 21 × 21.               |
+-------------------------------------------------------------------+
```

---

```
===================================================================================
UNIT 4: MODULAR ARITHMETIC, CONGRUENCE & RESIDUE SYSTEMS
===================================================================================
```

### 4.1 Fundamental Congruence Laws
Two integers $a$ and $b$ are **congruent modulo $m$** (written $a \equiv b \pmod m$) if their difference is divisible by $m$:
$$a \equiv b \pmod m \iff m \mid (a - b) \iff a mod m = b mod m$$

**Modular Arithmetic Theorems:**
1. **Addition Rule:** $(a + b) mod m = ((a mod m) + (b mod m)) mod m$
2. **Subtraction Rule:** $(a - b) mod m = ((a mod m) - (b mod m) + m) mod m$
3. **Multiplication Rule:** $(a 	imes b) mod m = ((a mod m) 	imes (b mod m)) mod m$

### 4.2 Step-by-Step Expression Evaluation Example
**Problem:** Evaluate $(45 	imes 38 - 89) \pmod 7$.

- **Step 1: Reduce each operand modulo 7:**
  - $45 = (6 	imes 7) + 3 \implies 45 \equiv 3 \pmod 7$
  - $38 = (5 	imes 7) + 3 \implies 38 \equiv 3 \pmod 7$
  - $89 = (12 	imes 7) + 5 \implies 89 \equiv 5 \pmod 7$
- **Step 2: Multiply reduced values:**
  - $(3 	imes 3) \equiv 9 \equiv 2 \pmod 7$
- **Step 3: Subtract reduced value:**
  - $(2 - 5) = -3$
- **Step 4: Normalize negative residue:**
  - $-3 + 7 = 4 \pmod 7$
- **Result:** $(45 	imes 38 - 89) \equiv 4 \pmod 7$.

### 4.3 Pictorial App Interface: 12-Hour Rotary Dial Visualizer
```
+-------------------------------------------------------------------+
| ⏰ MODULAR CLOCK ROTARY DIAL (Modulo 7)                           |
+-------------------------------------------------------------------+
|                                0                                  |
|                         6            1                            |
|                                                                   |
|                      5        [🎯 4]       2                      |
|                                                                   |
|                            4          3                           |
|                                                                   |
|  Forward Jumps: Start at 0 ➔ Hop +9 (Lands on 2) ➔ Hop -5 (Lands on 4)
|  Current Residue Class: [4]₇ = { ..., -10, -3, 4, 11, 18, 25, ... }
+-------------------------------------------------------------------+
```

---

```
===================================================================================
UNIT 5: LINEAR CONGRUENCE EQUATIONS (ax ≡ b mod m)
===================================================================================
```

### 5.1 The Linear Congruence Solvability Theorem
The equation $ax \equiv b \pmod m$ is solvable if and only if:
$$d = \gcd(a, m) \mid b$$
- If $d 
mid b$, there are **ZERO** solutions.
- If $d \mid b$, there are **EXACTLY $d$ MUTUALLY INCONGRUENT SOLUTIONS** modulo $m$.

### 5.2 Step-by-Step Complete Solution Derivation
**Problem:** Solve $6x \equiv 9 \pmod{15}$.

- **Step 1: Solvability Check:**
  - $a = 6, b = 9, m = 15$.
  - Calculate $d = \gcd(6, 15) = 3$.
  - Check divisibility: $9 \div 3 = 3$ (Remainder $0 \implies 3 \mid 9$). $\checkmark$
  - **Verdict:** Solutions exist! Exactly $d = 3$ distinct solutions modulo $15$.

- **Step 2: Simplify Congruence by Dividing by $d = 3$:**
  - $a' = 6 \div 3 = 2$
  - $b' = 9 \div 3 = 3$
  - $m' = 15 \div 3 = 5$
  - Simplified equation: $2x \equiv 3 \pmod 5$ where $\gcd(2, 5) = 1$.

- **Step 3: Find the Modular Inverse of $a'=2 \pmod 5$:**
  - We solve $2y \equiv 1 \pmod 5$.
  - Testing $y \in \{0, 1, 2, 3, 4\}$:
    - $y = 1: 2(1) = 2 
ot\equiv 1$
    - $y = 2: 2(2) = 4 
ot\equiv 1$
    - $y = 3: 2(3) = 6 \equiv 1 \pmod 5 \implies (2)^{-1} \equiv 3 \pmod 5$.

- **Step 4: Compute the Base Solution $x_0$:**
  - $x_0 \equiv b' 	imes (a')^{-1} \pmod{m'}$
  - $x_0 \equiv 3 	imes 3 = 9 \equiv 4 \pmod 5$.

- **Step 5: Generate All $d = 3$ Solutions Modulo $m = 15$:**
  - Formula: $x_k = x_0 + k \cdot m' = 4 + k(5)$ for $k \in \{0, 1, 2\}$.
  - $k = 0 \implies x_0 = 4 + 0(5) = 4$
  - $k = 1 \implies x_1 = 4 + 1(5) = 9$
  - $k = 2 \implies x_2 = 4 + 2(5) = 14$

- **Step 6: Formal Verification in Original Equation ($6x \equiv 9 \pmod{15}$):**
  - Check $x = 4: 6(4) = 24 = (1 	imes 15) + 9 \equiv 9 \pmod{15} \checkmark$
  - Check $x = 9: 6(9) = 54 = (3 	imes 15) + 9 \equiv 9 \pmod{15} \checkmark$
  - Check $x = 14: 6(14) = 84 = (5 	imes 15) + 9 \equiv 9 \pmod{15} \checkmark$
  - **Solution Set:** $\{4, 9, 14\} \pmod{15}$.

### 5.3 Pictorial App Interface & UI Layout
```
+-------------------------------------------------------------------+
| 🎯 LINEAR CONGRUENCE SOLVER                                       |
+-------------------------------------------------------------------+
|  Equation Form: a · x ≡ b (mod m)                                 |
|  Enter a: [ 6   ] [✖]  Enter b: [ 9   ] [✖]  Enter m: [ 15  ] [✖] |
|  [ ⚡ SOLVE CONGRUENCE ]                  [ 🗑️ CLEAR ALL ]         |
+-------------------------------------------------------------------+
|  ✅ Solvability: gcd(6, 15) = 3 divides 9 (3 solutions exist)    |
|  Simplified: 2x ≡ 3 (mod 5) ➔ Modular Inverse 2⁻¹ ≡ 3 (mod 5)    |
|  Base Root: x₀ = 4                                                |
|                                                                   |
|  SOLUTION SET: x ∈ { 4, 9, 14 } (mod 15)                          |
|  • Verification 1: 6 × 4  = 24  ≡ 9 (mod 15) ✅                   |
|  • Verification 2: 6 × 9  = 54  ≡ 9 (mod 15) ✅                   |
|  • Verification 3: 6 × 14 = 84  ≡ 9 (mod 15) ✅                   |
+-------------------------------------------------------------------+
```

---

```
===================================================================================
UNIT 6: CHINESE REMAINDER THEOREM (CRT)
===================================================================================
```

### 6.1 Theorem & Mathematical Statement
Let $m_1, m_2, \dots, m_k$ be pairwise coprime positive integers ($\gcd(m_i, m_j) = 1$ for $i 
e j$). The simultaneous system:
$$x \equiv a_1 \pmod{m_1}, \quad x \equiv a_2 \pmod{m_2}, \quad \dots, \quad x \equiv a_k \pmod{m_k}$$
has a unique solution modulo $M = m_1 	imes m_2 	imes \dots 	imes m_k$, given by:
$$x = \left(\sum_{i=1}^k a_i \cdot M_i \cdot y_iight) mod M$$
where $M_i = M / m_i$, and $y_i \equiv M_i^{-1} \pmod{m_i}$.

### 6.2 Step-by-Step Computational Example
**Problem:** Solve the system:
- $x \equiv 2 \pmod 3$
- $x \equiv 3 \pmod 5$
- $x \equiv 2 \pmod 7$

- **Step 1: Calculate Total Modulus $M$:**
  - $M = 3 	imes 5 	imes 7 = 105$.
- **Step 2: Calculate Partial Moduli $M_i = M / m_i$:**
  - $M_1 = 105 / 3 = 35$
  - $M_2 = 105 / 5 = 21$
  - $M_3 = 105 / 7 = 15$
- **Step 3: Compute Modular Inverses $y_i \equiv M_i^{-1} \pmod{m_i}$:**
  - For $i=1: 35 y_1 \equiv 1 \pmod 3 \implies 2 y_1 \equiv 1 \pmod 3 \implies y_1 = 2$.
  - For $i=2: 21 y_2 \equiv 1 \pmod 5 \implies 1 y_2 \equiv 1 \pmod 5 \implies y_2 = 1$.
  - For $i=3: 15 y_3 \equiv 1 \pmod 7 \implies 1 y_3 \equiv 1 \pmod 7 \implies y_3 = 1$.
- **Step 4: Compute Linear Combination Sum:**
  - Term 1: $a_1 M_1 y_1 = 2 	imes 35 	imes 2 = 140$
  - Term 2: $a_2 M_2 y_2 = 3 	imes 21 	imes 1 = 63$
  - Term 3: $a_3 M_3 y_3 = 2 	imes 15 	imes 1 = 30$
  - Total Sum = $140 + 63 + 30 = 233$.
- **Step 5: Reduce Sum Modulo $M = 105$:**
  - $x = 233 mod 105 = 23$.
- **Step 6: Verify in Original Congruences:**
  - $23 mod 3 = 2 \checkmark$
  - $23 mod 5 = 3 \checkmark$
  - $23 mod 7 = 2 \checkmark$
  - **Unique Solution:** $x \equiv 23 \pmod{105}$.

---

```
===================================================================================
UNIT 7: PRIMITIVE ROOTS & DISCRETE LOGARITHMS
===================================================================================
```

### 7.1 Orders and Primitive Root Criteria
- **Order of an element:** $	ext{ord}_m(a)$ is the smallest positive integer $k$ such that $a^k \equiv 1 \pmod m$.
- **Primitive Root:** An integer $g$ is a primitive root modulo $p$ if $	ext{ord}_p(g) = \phi(p) = p - 1$. Its successive powers generate all residue classes in $(\mathbb{Z}/p\mathbb{Z})^	imes$.

### 7.2 Step-by-Step Computational Example
**Problem:** Determine whether $g = 3$ is a primitive root modulo $p = 7$.

- Compute powers of $3 \pmod 7$:
  - $3^1 = 3 \equiv 3 \pmod 7$
  - $3^2 = 9 \equiv 2 \pmod 7$
  - $3^3 = 3 	imes 2 = 6 \equiv 6 \pmod 7$
  - $3^4 = 3 	imes 6 = 18 \equiv 4 \pmod 7$
  - $3^5 = 3 	imes 4 = 12 \equiv 5 \pmod 7$
  - $3^6 = 3 	imes 5 = 15 \equiv 1 \pmod 7$
- **Analysis:** The smallest power reaching $1$ is $k = 6 = p - 1$.
- The set of generated residues is $\{3, 2, 6, 4, 5, 1\} = \{1, 2, 3, 4, 5, 6\}$.
- **Conclusion:** $g = 3$ **is a primitive root modulo 7**.

---

```
===================================================================================
UNIT 8: THE RSA PUBLIC-KEY CRYPTOSYSTEM
===================================================================================
```

### 8.1 Mathematical Architecture of RSA
1. **Key Generation:**
   - Choose two distinct large primes $p$ and $q$.
   - Calculate modulus $n = p \cdot q$.
   - Calculate Euler's totient: $\phi(n) = (p - 1)(q - 1)$.
   - Choose public encryption exponent $e$ such that $1 < e < \phi(n)$ and $\gcd(e, \phi(n)) = 1$.
   - Compute private decryption exponent $d \equiv e^{-1} \pmod{\phi(n)}$.
2. **Encryption:** Ciphertext $C = M^e mod n$.
3. **Decryption:** Plaintext $M = C^d mod n$.

### 8.2 Step-by-Step Worked Cryptographic Example
**Parameters:** Let $p = 11, q = 13, e = 7$. Encrypt message $M = 9$.

- **Step 1: Compute Modulus & Totient:**
  - $n = 11 	imes 13 = 143$.
  - $\phi(143) = (11 - 1)(13 - 1) = 10 	imes 12 = 120$.
- **Step 2: Confirm Exponent Coprimality:**
  - $\gcd(7, 120) = 1 \checkmark$.
- **Step 3: Compute Private Key $d$:**
  - $7d \equiv 1 \pmod{120} \implies 7d = 120k + 1$.
  - For $k = 6: 120(6) + 1 = 721$.
  - $d = 721 / 7 = 103$.
  - Private key $d = 103$.
- **Step 4: Encrypt Plaintext $M = 9$:**
  - $C = 9^7 mod 143$.
  - Square-and-Multiply:
    - $9^2 = 81 \equiv 81 \pmod{143}$
    - $9^4 = 81^2 = 6561 = (45 	imes 143) + 126 \equiv 126 \equiv -17 \pmod{143}$
    - $9^7 = 9^4 	imes 9^2 	imes 9^1 = (-17) 	imes 81 	imes 9 = -17 	imes 729 \equiv -17 	imes 14 = -238 \equiv 48 \pmod{143}$.
  - Ciphertext $C = 48$.
- **Step 5: Decrypt Ciphertext $C = 48$:**
  - $M = 48^{103} mod 143 = 9$. Plaintext recovered! $\checkmark$

---

```
===================================================================================
UNIT 9: DIFFIE-HELLMAN KEY EXCHANGE PROTOCOL
===================================================================================
```

### 9.1 Mathematical Key Exchange Protocol
1. Alice and Bob publicly agree on prime $p$ and base generator $g$.
2. Alice chooses private secret $a$, sends public $A = g^a mod p$.
3. Bob chooses private secret $b$, sends public $B = g^b mod p$.
4. Shared Secret Derivation:
   - Alice computes: $K = B^a mod p = (g^b)^a mod p = g^{ab} mod p$.
   - Bob computes: $K = A^b mod p = (g^a)^b mod p = g^{ab} mod p$.

### 9.2 Step-by-Step Computational Example
- Public parameters: $p = 23, g = 5$.
- Alice private secret: $a = 6 \implies A = 5^6 mod 23 = 15625 mod 23 = 8$.
- Bob private secret: $b = 15 \implies B = 5^{15} mod 23 = 19$.
- Alice computes: $K = 19^6 mod 23 = 2$.
- Bob computes: $K = 8^{15} mod 23 = 2$.
- Matching shared key: $K = 2$.

---

```
===================================================================================
UNIT 10: CLASSICAL CRYPTOGRAPHIC CIPHERS (CAESAR & AFFINE)
===================================================================================
```

### 10.1 Transformations & Alphabet Index Mapping ($A \mapsto 0, B \mapsto 1, \dots, Z \mapsto 25$)
- **Caesar Cipher:**
  $$E(x) = (x + k) mod 26, \quad D(y) = (y - k + 26) mod 26$$
- **Affine Cipher (Dual Key $(a, b)$ where $\gcd(a, 26) = 1$):**
  $$E(x) = (a \cdot x + b) mod 26, \quad D(y) = a^{-1} \cdot (y - b + 26) mod 26$$

### 10.2 Step-by-Step Worked Example: Affine Cipher
**Parameters:** Multiplier $a = 5$, Shift $b = 8$. Encrypt the letter **'M'** (Index $x = 12$).

- **Step 1: Check Invertibility:** $\gcd(5, 26) = 1 \checkmark$. Modular inverse $5^{-1} \equiv 21 \pmod{26}$ (since $5 	imes 21 = 105 \equiv 1 \pmod{26}$).
- **Step 2: Encryption:**
  - $E(12) = (5 	imes 12 + 8) mod 26 = (60 + 8) mod 26 = 68 mod 26 = 16$.
  - Index $16 \mapsto$ **'Q'**.
- **Step 3: Decryption:**
  - $D(16) = 21 	imes (16 - 8) mod 26 = 21 	imes 8 = 168 = (6 	imes 26) + 12 \equiv 12$.
  - Index $12 \mapsto$ **'M'**. Decryption verified! $\checkmark$

---

```
===================================================================================
UNIT 11: EULER'S TOTIENT FUNCTION φ(n)
===================================================================================
```

### 11.1 Definition & Euler's Product Formula
Euler's Totient function $\phi(n)$ counts the number of positive integers up to $n$ that are coprime to $n$:
$$\phi(n) = n \prod_{p \mid n} \left(1 - rac{1}{p}ight) = n \prod_{p \mid n} \left(rac{p - 1}{p}ight)$$

### 11.2 Step-by-Step Computational Example
**Problem:** Calculate $\phi(360)$.

- **Step 1: Prime Factorization:** $360 = 2^3 	imes 3^2 	imes 5^1$.
- **Step 2: Extract Unique Prime Factors:** $p \in \{2, 3, 5\}$.
- **Step 3: Apply Euler's Product Formula:**
  $$\phi(360) = 360 	imes \left(1 - rac{1}{2}ight) 	imes \left(1 - rac{1}{3}ight) 	imes \left(1 - rac{1}{5}ight)$$
  $$\phi(360) = 360 	imes \left(rac{1}{2}ight) 	imes \left(rac{2}{3}ight) 	imes \left(rac{4}{5}ight)$$
- **Step 4: Sequential Arithmetic:**
  - $360 	imes rac{1}{2} = 180$
  - $180 	imes rac{2}{3} = 120$
  - $120 	imes rac{4}{5} = 96$
- **Result:** $\phi(360) = 96$.

---

# 4. The Three-Pillar Study Workflow

```
+-------------------------------------------------------------------------------+
|                             THREE STUDY PILLARS                               |
+-----------------------+-------------------------------+-----------------------+
| 📖 1. LEARN MODE      | ✍️ 2. PRACTICE SANDBOX        | 🏆 3. CHALLENGE EXAM  |
| • Formal Theorems     | • Unlimited Dynamic Questions | • 5 Timed Questions   |
| • WASSCE Tips         | • Step-by-Step Hint Reveals   | • Speed/Accuracy Multi|
| • Animated Explainers | • Instant Error Corrections   | • Badge Trophies & XP |
+-----------------------+-------------------------------+-----------------------+
```

---

# 5. Interactive Math Toolkit: 12 Dedicated Solvers

1. **Prime Checker & Grid Inspector:** Identifies divisors, tests trial limits up to $\sqrt{n}$, and renders spatial dot arrays.
2. **Factor Tree Generator:** Recursive graphical tree decomposition into irreducible prime power leaves.
3. **HCF / GCD Solver:** Factor listing, prime index comparison, and formal Euclidean division steps.
4. **LCM Calculator:** Multiples set listings, maximum prime exponents, and HCF-LCM product theorems.
5. **Linear Congruence Solver:** Solvability test ($d \mid b$), modular inverse derivation, and all $d$ incongruent solutions.
6. **Modular Multiplicative Inverse (MMI):** Coprimality check, small modulus multiple inspection, and Extended Euclidean steps.
7. **Modular Operations & Cayley Tables:** Addition, subtraction, multiplication with quotient tracking and grid tables.
8. **Fast Modular Exponentiation:** Square-and-Multiply method tracking intermediate residues.
9. **Euler's Totient $\phi(n)$ Calculator:** Coprime listing and fraction product evaluation.
10. **Diffie-Hellman Key Simulator:** Exchange pipeline deriving symmetric shared key $K$.
11. **Classical Cipher Studio:** Caesar shift and Affine encryption with dual concentric alphabet wheels.
12. **RSA Cryptography Studio:** Full key pair creation, string-to-ASCII integer encoding, and decryption pipeline.

---

# 6. Interactive Geometric Canvas Visualizers

- **Rotary Clock Dial Canvas:** Dynamic angle trigonometry rendering circular modular jumps and residue wraps.
- **Euclidean Tiling Canvas:** Geometrically packs rectangles with squares of side length equal to successive Euclidean remainders.
- **Concentric Cipher Wheels:** Two rotating concentric character rings showing instantaneous letter mapping.
- **Sieve of Eratosthenes Matrix:** Animated matrix crossing out composite multiples in real-time.
- **CRT Gear Synchronizer:** Interlocking multi-radius gears displaying simultaneous rotational phase alignment.

---

# 7. Gamification: XP, Badges, Streaks & 10-D Performance Radar

- **Experience Points (XP):** Earned by reading theory (+15 XP), solving practice problems (+25 XP), and completing timed exams (+100 XP).
- **Academic Ranks:** Novice Apprentice ➔ Residue Explorer ➔ Congruence Scholar ➔ Modular Master.
- **Achievement Badges:**
  - 🥇 *Prime Pioneer:* Identify 10 prime numbers correctly.
  - 🗝️ *Euclid's Apprentice:* Solve 5 GCD problems via the Euclidean Algorithm.
  - 🛡️ *Cryptographic Warden:* Successfully encrypt/decrypt RSA messages.
  - ⚡ *Congruence Conqueror:* Solve 10 linear congruences without hints.
- **10-Dimensional Radar Chart:** Spider-web graph tracking mastery in Primes, HCF, LCM, Euclid, Modulo, Congruences, CRT, PrimRoots, RSA, and Ciphers.

---

# 8. Personalization, Theming & Accessibility

- **Theme Palettes:**
  - 🌌 **Cosmic Dusk:** High-contrast deep purple canvas with electric cyan highlights.
  - 🌿 **Sage Garden:** Calming organic emerald background with forest green accents.
  - 🌊 **Ocean Breeze:** Refreshing marine azure with crisp sapphire details.
  - 🌅 **Amber Glow:** Warm neutral background with rich goldenrod accents.
- **Typography Scale:** Small, Medium (Standard), and Large typography modes.
- **Manual Export:** Export full documentation directly from **Settings ➔ Student User Manual & Guide**.

---

# 9. Frequently Asked Questions (FAQ) & Problem Troubleshooting

**Q: Why does the Linear Congruence solver return "No Solutions"?**  
*A:* By the Linear Congruence Theorem, $ax \equiv b \pmod m$ requires that $d = \gcd(a, m)$ divides $b$. If $d 
mid b$, no integer $x$ can satisfy the equation because $ax - my$ is always a multiple of $d$, while $b$ is not.

**Q: Why is a Modular Multiplicative Inverse (MMI) not possible for some numbers?**  
*A:* The modular inverse $a^{-1} \pmod n$ exists if and only if $\gcd(a, n) = 1$. If $a$ and $n$ share a factor $g > 1$, every multiple $a \cdot x \pmod n$ will be a multiple of $g$ and can never equal $1$.

**Q: Is an internet connection required?**  
*A:* No. ModuMath is 100% offline-first. All algorithms and visualizers execute on-device.

---
*ModuMath — Empowering Every Learner to Master Modular Arithmetic with Confidence & Clarity.*
