package com.example.ui.components

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.getScaledSp
import com.example.utils.MathUtils

/**
 * Modular Inverse & Extended Euclidean Lattice Walker
 * Traces Bézout's Identity ax + my = gcd(a, m) = 1 across a 2D integer coordinate lattice,
 * identifying the exact inverse x ≡ a^(-1) (mod m).
 */
@Composable
fun LatticeWalkerVisualizer(
    fontSizePref: String,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val bgCard = if (isDark) Color(0xFF161F28) else Color(0xFFF1F6FB)
    val textColor = if (isDark) Color(0xFFDCE6EF) else Color(0xFF22303E)
    val indigoAccent = if (isDark) Color(0xFF81D4FA) else Color(0xFF0288D1)
    val emeraldInverse = Color(0xFF00E676)
    val coralErr = Color(0xFFFF5252)

    var inputA by remember { mutableStateOf("3") }
    var inputM by remember { mutableStateOf("7") }

    val safeA = (inputA.toLongOrNull() ?: 3L).coerceIn(1, 30)
    val safeM = (inputM.toLongOrNull() ?: 7L).coerceIn(2, 30)

    val gcdVal = remember(safeA, safeM) { MathUtils.gcd(safeA, safeM) }
    val inverseVal = remember(safeA, safeM) { MathUtils.modInverse(safeA, safeM) }

    // Extended GCD calculation returning Bézout coefficients (x, y) where a*x + m*y = gcd
    val bezoutSteps = remember(safeA, safeM) {
        val steps = mutableListOf<String>()
        var r0 = safeA
        var r1 = safeM
        var s0 = 1L
        var s1 = 0L
        var t0 = 0L
        var t1 = 1L

        while (r1 != 0L) {
            val q = r0 / r1
            val r = r0 - q * r1
            val s = s0 - q * s1
            val t = t0 - q * t1

            steps.add("$r0 = $q×($r1) + $r  ➔  ($s0 - $q×$s1)a + ($t0 - $q×$t1)m")

            r0 = r1
            r1 = r
            s0 = s1
            s1 = s
            t0 = t1
            t1 = t
        }
        Pair(Pair(s0, t0), steps)
    }

    val bezoutX = bezoutSteps.first.first
    val bezoutY = bezoutSteps.first.second

    Card(
        colors = CardDefaults.cardColors(containerColor = bgCard),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, indigoAccent.copy(alpha = 0.3f)),
        modifier = modifier.fillMaxWidth().testTag("lattice_walker_card")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(text = "🔀", fontSize = 18.sp)
                    Column {
                        Text(
                            text = "Extended Euclidean Lattice Walker",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref),
                            color = indigoAccent
                        )
                        Text(
                            text = "Bézout's Identity: $safeA·x + $safeM·y = $gcdVal",
                            fontSize = getScaledSp(9, fontSizePref),
                            color = textColor.copy(alpha = 0.7f)
                        )
                    }
                }

                Surface(
                    color = if (inverseVal != null) emeraldInverse.copy(alpha = 0.15f) else coralErr.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, if (inverseVal != null) emeraldInverse.copy(alpha = 0.4f) else coralErr.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = if (inverseVal != null) "$safeA⁻¹ ≡ $inverseVal (mod $safeM)" else "No Inverse",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (inverseVal != null) emeraldInverse else coralErr
                    )
                }
            }

            // Input Fields
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = inputA,
                    onValueChange = { if (it.all { c -> c.isDigit() }) inputA = it },
                    label = { Text("Base a", fontSize = 10.sp) },
                    trailingIcon = {
                        if (inputA.isNotEmpty()) {
                            IconButton(onClick = { inputA = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear base a", modifier = Modifier.size(16.dp))
                            }
                        }
                    },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                )
                OutlinedTextField(
                    value = inputM,
                    onValueChange = { if (it.all { c -> c.isDigit() }) inputM = it },
                    label = { Text("Modulus m", fontSize = 10.sp) },
                    trailingIcon = {
                        if (inputM.isNotEmpty()) {
                            IconButton(onClick = { inputM = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear modulus m", modifier = Modifier.size(16.dp))
                            }
                        }
                    },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                )

                if (inputA.isNotEmpty() || inputM.isNotEmpty()) {
                    FilledTonalButton(
                        onClick = {
                            inputA = ""
                            inputM = ""
                        },
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp),
                        modifier = Modifier.height(48.dp).testTag("clear_lattice_inputs_btn")
                    ) {
                        Icon(Icons.Default.DeleteSweep, contentDescription = "Clear All Inputs", modifier = Modifier.size(18.dp))
                    }
                }
            }

            // 2D Lattice Walker Coordinate Grid
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .background(if (isDark) Color(0xFF0F161E) else Color(0xFFE5EEF6), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    val centerX = size.width / 2f
                    val centerY = size.height / 2f
                    val gridSpacing = 24.dp.toPx()

                    // Draw Cartesian axes
                    drawLine(
                        color = textColor.copy(alpha = 0.25f),
                        start = Offset(0f, centerY),
                        end = Offset(size.width, centerY),
                        strokeWidth = 1.dp.toPx()
                    )
                    drawLine(
                        color = textColor.copy(alpha = 0.25f),
                        start = Offset(centerX, 0f),
                        end = Offset(centerX, size.height),
                        strokeWidth = 1.dp.toPx()
                    )

                    // Draw Lattice Dots
                    for (gx in -5..5) {
                        for (gy in -4..4) {
                            val dotX = centerX + gx * gridSpacing
                            val dotY = centerY - gy * gridSpacing
                            drawCircle(
                                color = textColor.copy(alpha = 0.15f),
                                radius = 2.dp.toPx(),
                                center = Offset(dotX, dotY)
                            )
                        }
                    }

                    // Draw Bézout Target Point (bezoutX, bezoutY) clamped to visible area
                    val clampedX = bezoutX.coerceIn(-5, 5)
                    val clampedY = bezoutY.coerceIn(-4, 4)
                    val targetDot = Offset(centerX + clampedX * gridSpacing, centerY - clampedY * gridSpacing)

                    // Path from Origin to Bézout point
                    drawLine(
                        color = indigoAccent,
                        start = Offset(centerX, centerY),
                        end = targetDot,
                        strokeWidth = 3.dp.toPx(),
                        cap = StrokeCap.Round
                    )

                    // Draw Target Node
                    drawCircle(
                        color = if (gcdVal == 1L) emeraldInverse else coralErr,
                        radius = 7.dp.toPx(),
                        center = targetDot
                    )
                    drawCircle(
                        color = Color.White,
                        radius = 3.dp.toPx(),
                        center = targetDot
                    )
                }

                // Overlay Coordinate Legend
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(8.dp)
                        .background(bgCard.copy(alpha = 0.85f), RoundedCornerShape(6.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "Bézout Point: (x=$bezoutX, y=$bezoutY)",
                        fontSize = 8.sp,
                        fontFamily = FontFamily.Monospace,
                        color = indigoAccent,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Extended Euclidean Step Breakdown
            Surface(
                color = if (isDark) Color(0xFF0F161E) else Color(0xFFE5EEF6),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(
                        text = "📐 Bézout Identity Equation:",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(9, fontSizePref),
                        color = indigoAccent
                    )
                    Text(
                        text = "($safeA) × ($bezoutX) + ($safeM) × ($bezoutY) = $gcdVal\n" +
                               if (gcdVal == 1L) {
                                   "• Taking modulo $safeM: ($safeA) × ($bezoutX) ≡ 1 (mod $safeM)\n" +
                                   "• Canonical Inverse: $bezoutX mod $safeM = $inverseVal"
                               } else {
                                   "• Since GCD($safeA, $safeM) = $gcdVal ≠ 1, NO modular inverse exists!"
                               },
                        fontFamily = FontFamily.Monospace,
                        fontSize = getScaledSp(8.5f.toInt(), fontSizePref),
                        color = textColor.copy(alpha = 0.9f),
                        lineHeight = 12.sp
                    )
                }
            }
        }
    }
}
