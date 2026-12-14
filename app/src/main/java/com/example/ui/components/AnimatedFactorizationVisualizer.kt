package com.example.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.getScaledSp
import com.example.utils.MathUtils
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

/**
 * Single step in an animated prime factorization sequence.
 */
data class FactorizationStep(
    val stepNumber: Int,
    val currentQuotient: Long,
    val primeDivisor: Long,
    val newQuotient: Long,
    val isFinalPrime: Boolean,
    val explanation: String
)

/**
 * Animated Factorization Diagrams Component.
 * Supports interactive Animated Factor Trees, Continuous Division Ladders, and Exponent Footprints.
 */
@Composable
fun AnimatedFactorizationVisualizer(
    initialNumber: Long = 60L,
    fontSizePref: String,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()

    var targetNumber by remember { mutableLongStateOf(initialNumber) }
    var inputCustomText by remember { mutableStateOf("") }
    var selectedVisualMode by remember { mutableIntStateOf(0) } // 0: Animated Factor Tree, 1: Division Ladder

    // Generate decomposition steps
    val factorizationSteps = remember(targetNumber) {
        val steps = mutableListOf<FactorizationStep>()
        if (targetNumber <= 1) return@remember steps

        var temp = targetNumber
        var stepNum = 1

        while (temp > 1) {
            val smallestPrime = MathUtils.getSmallestPrimeDivisor(temp)
            val nextQuot = temp / smallestPrime
            val isFinal = MathUtils.isPrime(nextQuot) || nextQuot == 1L

            val expl = if (nextQuot == 1L || isFinal) {
                "$temp ÷ $smallestPrime = $nextQuot. Since $nextQuot is prime (or 1), our decomposition is complete!"
            } else {
                "$temp is divisible by prime $smallestPrime ($temp ÷ $smallestPrime = $nextQuot). Split $temp into $smallestPrime × $nextQuot and continue factoring $nextQuot."
            }

            steps.add(
                FactorizationStep(
                    stepNumber = stepNum,
                    currentQuotient = temp,
                    primeDivisor = smallestPrime,
                    newQuotient = nextQuot,
                    isFinalPrime = isFinal,
                    explanation = expl
                )
            )

            stepNum++
            if (nextQuot == 1L) break
            temp = nextQuot
        }
        steps
    }

    // Step state (0: Initial number, 1..factorizationSteps.size: Steps revealed)
    var currentVisibleStep by remember(targetNumber) { mutableIntStateOf(0) }
    var isAutoPlaying by remember { mutableStateOf(false) }
    var animationSpeedMs by remember { mutableLongStateOf(800L) }

    // Auto-player Coroutine
    LaunchedEffect(isAutoPlaying, currentVisibleStep, factorizationSteps.size) {
        if (!isAutoPlaying) return@LaunchedEffect

        while (isActive && isAutoPlaying) {
            if (currentVisibleStep < factorizationSteps.size) {
                delay(animationSpeedMs)
                currentVisibleStep++
            } else {
                isAutoPlaying = false
            }
        }
    }

    // Colors
    val cardBg = if (isDark) Color(0xFF131720) else Color(0xFFFFFFFF)
    val cardBorder = if (isDark) Color(0xFF232B3B) else Color(0xFFE2E8F0)
    val textColor = if (isDark) Color(0xFFF1F5F9) else Color(0xFF0F172A)
    val primeLeafColor = if (isDark) Color(0xFF10B981) else Color(0xFF059669)
    val compositeNodeColor = if (isDark) Color(0xFF3B82F6) else Color(0xFF2563EB)
    val accentGold = if (isDark) Color(0xFFFFD54F) else Color(0xFFF59E0B)

    Card(
        colors = CardDefaults.cardColors(containerColor = cardBg),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.5.dp, cardBorder),
        modifier = modifier
            .fillMaxWidth()
            .testTag("animated_factorization_container")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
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
                                imageVector = Icons.Default.AccountTree,
                                contentDescription = null,
                                tint = Color(0xFF10B981),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Animated Factor Diagrams",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = getScaledSp(16, fontSizePref),
                            color = textColor
                        )
                        Text(
                            text = "Step-by-Step Prime Factor Decomposition",
                            fontSize = getScaledSp(10, fontSizePref),
                            color = textColor.copy(alpha = 0.65f)
                        )
                    }
                }
            }

            // Quick Preset Chips
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Select Demonstration Number:",
                    fontSize = getScaledSp(10, fontSizePref),
                    fontWeight = FontWeight.Bold,
                    color = textColor.copy(alpha = 0.7f)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(12L, 24L, 60L, 84L, 120L, 180L, 210L, 360L).forEach { num ->
                        val isSelected = (targetNumber == num)
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isSelected) Color(0xFF10B981) else (if (isDark) Color(0xFF1E293B) else Color(0xFFF1F5F9)),
                            border = BorderStroke(1.dp, if (isSelected) Color(0xFF10B981) else cardBorder),
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable {
                                    targetNumber = num
                                    currentVisibleStep = 0
                                    isAutoPlaying = false
                                }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = "N = $num",
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(10, fontSizePref),
                                color = if (isSelected) Color.White else textColor
                            )
                        }
                    }
                }
            }

            // Custom Number Input Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = inputCustomText,
                    onValueChange = { inputCustomText = it.filter { ch -> ch.isDigit() }.take(7) },
                    placeholder = { Text("Custom integer (e.g. 72, 250)", fontSize = getScaledSp(10, fontSizePref), color = textColor.copy(alpha = 0.5f)) },
                    trailingIcon = {
                        if (inputCustomText.isNotEmpty()) {
                            IconButton(onClick = { inputCustomText = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear input", tint = textColor, modifier = Modifier.size(16.dp))
                            }
                        }
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF10B981),
                        unfocusedBorderColor = cardBorder,
                        focusedTextColor = textColor,
                        unfocusedTextColor = textColor
                    ),
                    modifier = Modifier.weight(1f).height(48.dp)
                )

                if (inputCustomText.isNotEmpty()) {
                    FilledTonalButton(
                        onClick = { inputCustomText = "" },
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp),
                        modifier = Modifier.height(48.dp).testTag("clear_factorization_input_btn")
                    ) {
                        Icon(Icons.Default.DeleteSweep, contentDescription = "Clear Input", modifier = Modifier.size(16.dp))
                    }
                }

                Button(
                    onClick = {
                        val customN = inputCustomText.toLongOrNull()
                        if (customN != null && customN >= 2) {
                            targetNumber = customN
                            currentVisibleStep = 0
                            isAutoPlaying = false
                        }
                    },
                    enabled = inputCustomText.isNotEmpty() && (inputCustomText.toLongOrNull() ?: 0) >= 2,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.height(48.dp)
                ) {
                    Text("SET", fontWeight = FontWeight.Bold, fontSize = getScaledSp(10, fontSizePref), color = Color.White)
                }
            }

            // Visual Mode Switcher (Factor Tree vs. Division Ladder)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (isDark) Color(0xFF1E293B) else Color(0xFFF1F5F9))
                    .padding(3.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (selectedVisualMode == 0) (if (isDark) Color(0xFF10B981) else Color(0xFF059669)) else Color.Transparent,
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { selectedVisualMode = 0 }
                        .padding(vertical = 6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.AccountTree,
                            contentDescription = null,
                            tint = if (selectedVisualMode == 0) Color.White else textColor.copy(alpha = 0.6f),
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Factor Tree",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(10, fontSizePref),
                            color = if (selectedVisualMode == 0) Color.White else textColor.copy(alpha = 0.6f)
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (selectedVisualMode == 1) (if (isDark) Color(0xFF3B82F6) else Color(0xFF2563EB)) else Color.Transparent,
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { selectedVisualMode = 1 }
                        .padding(vertical = 6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.FormatListNumbered,
                            contentDescription = null,
                            tint = if (selectedVisualMode == 1) Color.White else textColor.copy(alpha = 0.6f),
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Division Ladder",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(10, fontSizePref),
                            color = if (selectedVisualMode == 1) Color.White else textColor.copy(alpha = 0.6f)
                        )
                    }
                }
            }

            // Current Step Educational Banner
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isDark) Color(0xFF1E293B) else Color(0xFFF8FAFC),
                border = BorderStroke(1.dp, cardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (currentVisibleStep >= factorizationSteps.size) Icons.Default.CheckCircle else Icons.Default.TrendingFlat,
                            contentDescription = null,
                            tint = if (currentVisibleStep >= factorizationSteps.size) Color(0xFF10B981) else accentGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (currentVisibleStep == 0) {
                                "Step 0: Target Composite Number N = $targetNumber"
                            } else if (currentVisibleStep <= factorizationSteps.size) {
                                val s = factorizationSteps[currentVisibleStep - 1]
                                "Step ${s.stepNumber}: Divide by Prime Divisor ${s.primeDivisor}"
                            } else {
                                "✨ Decomposition Complete!"
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(11, fontSizePref),
                            color = textColor
                        )
                    }

                    Text(
                        text = if (currentVisibleStep == 0) {
                            "Press 'PLAY' or 'STEP' to animate the division of $targetNumber down into its fundamental prime components."
                        } else {
                            val s = factorizationSteps[currentVisibleStep - 1]
                            s.explanation
                        },
                        fontSize = getScaledSp(10, fontSizePref),
                        color = textColor.copy(alpha = 0.8f),
                        lineHeight = 14.sp
                    )
                }
            }

            // ==========================================
            // MAIN DIAGRAM CANVAS VIEW
            // ==========================================
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (isDark) Color(0xFF0D1117) else Color(0xFFF8FAFC),
                border = BorderStroke(1.dp, cardBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 200.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    if (selectedVisualMode == 0) {
                        // ----------------------------------------------------
                        // MODE 0: ANIMATED STEP-BY-STEP FACTOR TREE
                        // ----------------------------------------------------
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.horizontalScroll(rememberScrollState())
                        ) {
                            // Root Node
                            NodeBadge(
                                value = targetNumber,
                                isPrime = false,
                                isDark = isDark,
                                fontSizePref = fontSizePref,
                                label = "Root"
                            )

                            // Render branches according to current visible steps
                            var runningQuotient = targetNumber
                            for (idx in 0 until currentVisibleStep) {
                                val step = factorizationSteps[idx]
                                val isLastStep = (idx == factorizationSteps.size - 1)

                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    // Branch Connector Lines
                                    Text(
                                        text = "↙   ↘",
                                        fontFamily = FontFamily.Monospace,
                                        fontWeight = FontWeight.Black,
                                        fontSize = getScaledSp(12, fontSizePref),
                                        color = if (isDark) Color(0xFF64748B) else Color(0xFF94A3B8)
                                    )

                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(18.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        // Left Branch: Prime Leaf
                                        NodeBadge(
                                            value = step.primeDivisor,
                                            isPrime = true,
                                            isDark = isDark,
                                            fontSizePref = fontSizePref,
                                            label = "Prime Leaf"
                                        )

                                        // Right Branch: Quotient
                                        if (isLastStep && step.newQuotient > 1L) {
                                            NodeBadge(
                                                value = step.newQuotient,
                                                isPrime = true,
                                                isDark = isDark,
                                                fontSizePref = fontSizePref,
                                                label = "Prime Leaf"
                                            )
                                        } else if (idx < currentVisibleStep - 1 || currentVisibleStep == factorizationSteps.size) {
                                            // Quotient has been further decomposed or remains
                                            if (!isLastStep) {
                                                NodeBadge(
                                                    value = step.newQuotient,
                                                    isPrime = false,
                                                    isDark = isDark,
                                                    fontSizePref = fontSizePref,
                                                    label = "Quotient"
                                                )
                                            }
                                        } else {
                                            // Current active quotient waiting next split
                                            NodeBadge(
                                                value = step.newQuotient,
                                                isPrime = step.isFinalPrime,
                                                isDark = isDark,
                                                fontSizePref = fontSizePref,
                                                label = if (step.isFinalPrime) "Prime Leaf" else "Active Quotient"
                                            )
                                        }
                                    }
                                }
                                runningQuotient = step.newQuotient
                            }
                        }
                    } else {
                        // ----------------------------------------------------
                        // MODE 1: CONTINUOUS DIVISION LADDER (CAKE METHOD)
                        // ----------------------------------------------------
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp),
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Text(
                                text = "Division Ladder (Short Division)",
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(10, fontSizePref),
                                color = textColor.copy(alpha = 0.6f)
                            )
                            Spacer(modifier = Modifier.height(4.dp))

                            // Initial top row
                            LadderRow(
                                divisor = if (currentVisibleStep > 0) factorizationSteps[0].primeDivisor.toString() else " ",
                                dividend = targetNumber.toString(),
                                isPrimeDivisor = true,
                                isDark = isDark,
                                fontSizePref = fontSizePref
                            )

                            // Steps rows
                            for (idx in 0 until currentVisibleStep) {
                                val step = factorizationSteps[idx]
                                val nextDivisor = if (idx + 1 < currentVisibleStep) {
                                    factorizationSteps[idx + 1].primeDivisor.toString()
                                } else {
                                    " "
                                }

                                LadderRow(
                                    divisor = nextDivisor,
                                    dividend = step.newQuotient.toString(),
                                    isPrimeDivisor = true,
                                    isDark = isDark,
                                    fontSizePref = fontSizePref,
                                    isFinal = (idx == factorizationSteps.size - 1)
                                )
                            }
                        }
                    }
                }
            }

            // ==========================================
            // PLAYBACK & STEP CONTROLS
            // ==========================================
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Reset
                IconButton(
                    onClick = {
                        isAutoPlaying = false
                        currentVisibleStep = 0
                    },
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isDark) Color(0xFF1E293B) else Color(0xFFF1F5F9))
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = "Reset", tint = textColor, modifier = Modifier.size(18.dp))
                }

                // Step Back
                IconButton(
                    onClick = {
                        isAutoPlaying = false
                        if (currentVisibleStep > 0) currentVisibleStep--
                    },
                    enabled = currentVisibleStep > 0,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isDark) Color(0xFF1E293B) else Color(0xFFF1F5F9))
                ) {
                    Icon(Icons.Default.SkipPrevious, contentDescription = "Step Back", tint = textColor, modifier = Modifier.size(18.dp))
                }

                // Play / Pause Auto-Animate
                Button(
                    onClick = {
                        if (currentVisibleStep >= factorizationSteps.size) {
                            currentVisibleStep = 0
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
                        text = if (isAutoPlaying) "PAUSE" else if (currentVisibleStep >= factorizationSteps.size) "REPLAY" else "ANIMATE",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = Color.White
                    )
                }

                // Step Forward
                IconButton(
                    onClick = {
                        isAutoPlaying = false
                        if (currentVisibleStep < factorizationSteps.size) currentVisibleStep++
                    },
                    enabled = currentVisibleStep < factorizationSteps.size,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isDark) Color(0xFF1E293B) else Color(0xFFF1F5F9))
                ) {
                    Icon(Icons.Default.SkipNext, contentDescription = "Step Forward", tint = textColor, modifier = Modifier.size(18.dp))
                }

                // Complete Instant
                IconButton(
                    onClick = {
                        isAutoPlaying = false
                        currentVisibleStep = factorizationSteps.size
                    },
                    enabled = currentVisibleStep < factorizationSteps.size,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isDark) Color(0xFF1E293B) else Color(0xFFF1F5F9))
                ) {
                    Icon(Icons.Default.FastForward, contentDescription = "Complete All", tint = textColor, modifier = Modifier.size(18.dp))
                }
            }

            // ==========================================
            // EXPONENT FOOTPRINT & EQUATION SYNTHESIS
            // ==========================================
            val primeFactorMap = remember(targetNumber) { MathUtils.getPrimeFactorizationMap(targetNumber) }
            val primeString = remember(targetNumber) { MathUtils.getPrimeFactorization(targetNumber) }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isDark) Color(0xFF1E293B) else Color(0xFFF1F5F9),
                border = BorderStroke(1.dp, cardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "📦 Canonical Prime Factorization Footprint:",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = textColor.copy(alpha = 0.7f)
                    )

                    Text(
                        text = "$targetNumber = $primeString",
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = getScaledSp(13, fontSizePref),
                        color = Color(0xFF10B981)
                    )

                    // Individual Factor Exponent Chips
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        primeFactorMap.forEach { (base, power) ->
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Color(0xFF10B981).copy(alpha = 0.15f),
                                border = BorderStroke(1.dp, Color(0xFF10B981).copy(alpha = 0.4f)),
                                modifier = Modifier.padding(vertical = 2.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Prime Base: $base",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = getScaledSp(9, fontSizePref),
                                        color = textColor
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Surface(
                                        shape = CircleShape,
                                        color = Color(0xFF10B981),
                                        modifier = Modifier.size(16.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = "^$power",
                                                fontWeight = FontWeight.ExtraBold,
                                                fontSize = getScaledSp(8, fontSizePref),
                                                color = Color.White
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Visual Node badge for the Factor Tree.
 */
@Composable
private fun NodeBadge(
    value: Long,
    isPrime: Boolean,
    isDark: Boolean,
    fontSizePref: String,
    label: String
) {
    val bgColor = if (isPrime) {
        if (isDark) Color(0xFF065F46) else Color(0xFFD1FAE5)
    } else {
        if (isDark) Color(0xFF1E293B) else Color(0xFFE2E8F0)
    }

    val borderColor = if (isPrime) {
        Color(0xFF10B981)
    } else {
        if (isDark) Color(0xFF475569) else Color(0xFF94A3B8)
    }

    val textColor = if (isPrime) {
        if (isDark) Color(0xFFA7F3D0) else Color(0xFF065F46)
    } else {
        if (isDark) Color.White else Color.Black
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            shape = CircleShape,
            color = bgColor,
            border = BorderStroke(2.dp, borderColor),
            modifier = Modifier.size(46.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = value.toString(),
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = getScaledSp(12, fontSizePref),
                    color = textColor
                )
            }
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            fontWeight = FontWeight.SemiBold,
            fontSize = getScaledSp(8, fontSizePref),
            color = if (isPrime) Color(0xFF10B981) else (if (isDark) Color(0xFF94A3B8) else Color(0xFF64748B))
        )
    }
}

/**
 * Visual row in the Division Ladder (Short Division).
 */
@Composable
private fun LadderRow(
    divisor: String,
    dividend: String,
    isPrimeDivisor: Boolean,
    isDark: Boolean,
    fontSizePref: String,
    isFinal: Boolean = false
) {
    val textColor = if (isDark) Color.White else Color.Black
    val lineColor = if (isDark) Color(0xFF64748B) else Color(0xFF94A3B8)

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.width(160.dp)
    ) {
        // Divisor Box (Left)
        Box(
            modifier = Modifier
                .width(44.dp)
                .padding(end = 6.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            Text(
                text = divisor,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Monospace,
                fontSize = getScaledSp(12, fontSizePref),
                color = if (divisor.isNotBlank()) Color(0xFF10B981) else Color.Transparent
            )
        }

        // Division Bracket & Dividend
        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Vertical bar
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(24.dp)
                        .background(lineColor)
                )
                Spacer(modifier = Modifier.width(10.dp))
                // Dividend Value
                Text(
                    text = dividend,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace,
                    fontSize = getScaledSp(13, fontSizePref),
                    color = if (isFinal && dividend == "1") Color(0xFF10B981) else textColor
                )
            }

            // Horizontal bottom bar
            if (!isFinal || dividend != "1") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.5.dp)
                        .background(lineColor)
                )
            }
        }
    }
}
