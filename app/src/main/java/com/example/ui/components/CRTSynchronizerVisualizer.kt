package com.example.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.getScaledSp
import com.example.utils.MathUtils
import kotlin.math.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Multi-Ring Chinese Remainder Theorem (CRT) Synchronizer
 * Displays concentric modular rings that rotate at proportional speeds as counter x increments,
 * demonstrating simultaneous gear alignment where x ≡ a_i (mod m_i).
 */
@Composable
fun CRTSynchronizerVisualizer(
    fontSizePref: String,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val bgCard = if (isDark) Color(0xFF191724) else Color(0xFFF9F7FD)
    val textColor = if (isDark) Color(0xFFE0DEF4) else Color(0xFF26233A)
    val primaryAccent = if (isDark) Color(0xFFC4A7E7) else Color(0xFF673AB7)
    val ringColors = listOf(
        Color(0xFFE91E63), // Ring 1: Mod m1 (Pink/Red)
        Color(0xFF2196F3), // Ring 2: Mod m2 (Blue)
        Color(0xFF4CAF50)  // Ring 3: Mod m3 (Green)
    )

    var m1 by remember { mutableStateOf(3) }
    var m2 by remember { mutableStateOf(5) }
    var m3 by remember { mutableStateOf(7) }

    var a1 by remember { mutableStateOf(2) }
    var a2 by remember { mutableStateOf(3) }
    var a3 by remember { mutableStateOf(2) }

    // Solution calculation
    val crtResult = remember(m1, m2, m3, a1, a2, a3) {
        val totalM = m1 * m2 * m3
        if (MathUtils.gcd(m1.toLong(), m2.toLong()) == 1L &&
            MathUtils.gcd(m2.toLong(), m3.toLong()) == 1L &&
            MathUtils.gcd(m1.toLong(), m3.toLong()) == 1L) {
            val res = MathUtils.solveCRT(
                listOf(a1.toLong(), a2.toLong(), a3.toLong()),
                listOf(m1.toLong(), m2.toLong(), m3.toLong())
            )
            Pair(res, totalM)
        } else {
            Pair(null, totalM)
        }
    }

    var currentX by remember { mutableStateOf(0) }
    var isAutoStepping by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    val targetX = crtResult.first ?: 0L

    // Auto animate stepping
    LaunchedEffect(isAutoStepping) {
        while (isAutoStepping) {
            delay(350)
            currentX = (currentX + 1) % ((m1 * m2 * m3).coerceAtLeast(1))
        }
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = bgCard),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, primaryAccent.copy(alpha = 0.3f)),
        modifier = modifier.fillMaxWidth().testTag("crt_synchronizer_card")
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
                    Text(text = "⏱️", fontSize = 18.sp)
                    Column {
                        Text(
                            text = "Multi-Ring CRT Synchronizer",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref),
                            color = primaryAccent
                        )
                        Text(
                            text = "Visual gear alignment for simultaneous congruences",
                            fontSize = getScaledSp(8.5f.toInt(), fontSizePref),
                            color = textColor.copy(alpha = 0.7f)
                        )
                    }
                }

                Surface(
                    color = if (crtResult.first != null && (currentX.toLong() % (m1 * m2 * m3)) == crtResult.first)
                        Color(0xFF4CAF50).copy(alpha = 0.2f) else primaryAccent.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, if (crtResult.first != null && (currentX.toLong() % (m1 * m2 * m3)) == crtResult.first)
                        Color(0xFF4CAF50) else primaryAccent.copy(alpha = 0.3f))
                ) {
                    Text(
                        text = if (crtResult.first != null && (currentX.toLong() % (m1 * m2 * m3)) == crtResult.first) "🎯 ALIGNED!" else "x = $currentX",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (crtResult.first != null && (currentX.toLong() % (m1 * m2 * m3)) == crtResult.first)
                            Color(0xFF4CAF50) else primaryAccent
                    )
                }
            }

            // Congruence Configuration Matrix
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(if (isDark) Color(0xFF13111C) else Color(0xFFEDE9F6), RoundedCornerShape(10.dp))
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "System of Congruences:",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(9, fontSizePref),
                    color = primaryAccent
                )

                // Row 1
                CongruenceRow(
                    index = 1,
                    modVal = m1,
                    remVal = a1,
                    color = ringColors[0],
                    fontSizePref = fontSizePref,
                    textColor = textColor,
                    onModChange = { m1 = it; if (a1 >= it) a1 = it - 1 },
                    onRemChange = { a1 = it },
                    isCurrentMatch = (currentX % m1) == a1
                )

                // Row 2
                CongruenceRow(
                    index = 2,
                    modVal = m2,
                    remVal = a2,
                    color = ringColors[1],
                    fontSizePref = fontSizePref,
                    textColor = textColor,
                    onModChange = { m2 = it; if (a2 >= it) a2 = it - 1 },
                    onRemChange = { a2 = it },
                    isCurrentMatch = (currentX % m2) == a2
                )

                // Row 3
                CongruenceRow(
                    index = 3,
                    modVal = m3,
                    remVal = a3,
                    color = ringColors[2],
                    fontSizePref = fontSizePref,
                    textColor = textColor,
                    onModChange = { m3 = it; if (a3 >= it) a3 = it - 1 },
                    onRemChange = { a3 = it },
                    isCurrentMatch = (currentX % m3) == a3
                )
            }

            // Concentric Rings Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .background(if (isDark) Color(0xFF100E17) else Color(0xFFF3F0F9), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val maxRadius = min(size.width, size.height) / 2f - 12.dp.toPx()
                    val radii = listOf(maxRadius * 0.95f, maxRadius * 0.68f, maxRadius * 0.42f)
                    val strokeWidth = 8.dp.toPx()

                    // Draw reference alignment beam at Top (-90 degrees)
                    val beamEnd = Offset(center.x, center.y - maxRadius - 10.dp.toPx())
                    drawLine(
                        color = Color(0xFFFFD54F).copy(alpha = 0.5f),
                        start = center,
                        end = beamEnd,
                        strokeWidth = 2.dp.toPx(),
                        cap = StrokeCap.Round
                    )

                    val mods = listOf(m1, m2, m3)
                    val rems = listOf(a1, a2, a3)

                    // Draw 3 concentric rings
                    for (i in 0..2) {
                        val radius = radii[i]
                        val mod = mods[i]
                        val targetRem = rems[i]
                        val curRem = currentX % mod
                        val ringColor = ringColors[i]

                        // Base track
                        drawCircle(
                            color = ringColor.copy(alpha = 0.15f),
                            radius = radius,
                            center = center,
                            style = Stroke(width = strokeWidth)
                        )

                        // Draw ticks for each remainder
                        for (r in 0 until mod) {
                            val angleRad = (-90f + (r.toFloat() / mod) * 360f) * (PI / 180f)
                            val tickInner = Offset(
                                (center.x + (radius - strokeWidth / 2f) * cos(angleRad)).toFloat(),
                                (center.y + (radius - strokeWidth / 2f) * sin(angleRad)).toFloat()
                            )
                            val tickOuter = Offset(
                                (center.x + (radius + strokeWidth / 2f) * cos(angleRad)).toFloat(),
                                (center.y + (radius + strokeWidth / 2f) * sin(angleRad)).toFloat()
                            )

                            val isTarget = (r == targetRem)
                            val isCurrent = (r == curRem)

                            drawLine(
                                color = if (isTarget) Color(0xFFFFD54F) else ringColor.copy(alpha = 0.4f),
                                start = tickInner,
                                end = tickOuter,
                                strokeWidth = if (isTarget) 4.dp.toPx() else 1.5.dp.toPx()
                            )

                            // Highlight current pointer
                            if (isCurrent) {
                                val dotCenter = Offset(
                                    (center.x + radius * cos(angleRad)).toFloat(),
                                    (center.y + radius * sin(angleRad)).toFloat()
                                )
                                drawCircle(
                                    color = if (isTarget) Color(0xFF4CAF50) else ringColor,
                                    radius = 6.dp.toPx(),
                                    center = dotCenter
                                )
                                drawCircle(
                                    color = Color.White,
                                    radius = 2.5.dp.toPx(),
                                    center = dotCenter
                                )
                            }
                        }
                    }

                    // Center Hub
                    drawCircle(
                        color = primaryAccent,
                        radius = 16.dp.toPx(),
                        center = center
                    )
                    drawCircle(
                        color = Color.White,
                        radius = 4.dp.toPx(),
                        center = center
                    )
                }

                // Center Label
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(top = 2.dp)
                ) {
                    Text(
                        text = "$currentX",
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 11.sp
                    )
                }
            }

            // Interactive Controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    FilledTonalButton(
                        onClick = { if (currentX > 0) currentX-- else currentX = (m1 * m2 * m3) - 1 },
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier.height(34.dp)
                    ) {
                        Icon(Icons.Default.Remove, contentDescription = "Step back", modifier = Modifier.size(16.dp))
                        Text(text = " -1", fontSize = 10.sp)
                    }

                    Button(
                        onClick = { currentX = (currentX + 1) % (m1 * m2 * m3) },
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier.height(34.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Step forward", modifier = Modifier.size(16.dp))
                        Text(text = " +1", fontSize = 10.sp)
                    }

                    IconButton(
                        onClick = { isAutoStepping = !isAutoStepping },
                        modifier = Modifier.size(34.dp)
                    ) {
                        Icon(
                            imageVector = if (isAutoStepping) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = "Toggle auto step",
                            tint = primaryAccent
                        )
                    }

                    IconButton(
                        onClick = { currentX = 0; isAutoStepping = false },
                        modifier = Modifier.size(34.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Clear/Reset counter x to 0",
                            tint = textColor.copy(alpha = 0.7f)
                        )
                    }
                }

                FilledTonalButton(
                    onClick = {
                        if (crtResult.first != null) {
                            currentX = crtResult.first!!.toInt()
                        }
                    },
                    enabled = crtResult.first != null,
                    colors = ButtonDefaults.filledTonalButtonColors(containerColor = Color(0xFF4CAF50).copy(alpha = 0.2f)),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    modifier = Modifier.height(34.dp)
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color(0xFF4CAF50))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (crtResult.first != null) "Align to x=${crtResult.first}" else "No Solution",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (crtResult.first != null) Color(0xFF4CAF50) else textColor.copy(alpha = 0.5f)
                    )
                }
            }

            // CRT Mathematical Insight Breakdown
            Surface(
                color = if (isDark) Color(0xFF13101D) else Color(0xFFEFEAF6),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "💡 Mathematical CRT Solution Step:",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(9, fontSizePref),
                        color = primaryAccent
                    )
                    if (crtResult.first != null) {
                        val M = m1 * m2 * m3
                        Text(
                            text = "• Modulus Product M = $m1 × $m2 × $m3 = $M\n" +
                                   "• Smallest positive integer solution: x ≡ ${crtResult.first} (mod $M)\n" +
                                   "• All solutions have form x = ${crtResult.first} + $M·k for integer k.",
                            fontSize = getScaledSp(8.5f.toInt(), fontSizePref),
                            color = textColor.copy(alpha = 0.85f),
                            lineHeight = 12.sp
                        )
                    } else {
                        Text(
                            text = "⚠️ Moduli ($m1, $m2, $m3) are not pairwise coprime! CRT requires gcd(m_i, m_j) = 1.",
                            fontSize = getScaledSp(8.5f.toInt(), fontSizePref),
                            color = Color(0xFFE57373),
                            lineHeight = 12.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CongruenceRow(
    index: Int,
    modVal: Int,
    remVal: Int,
    color: Color,
    fontSizePref: String,
    textColor: Color,
    onModChange: (Int) -> Unit,
    onRemChange: (Int) -> Unit,
    isCurrentMatch: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .background(color, CircleShape)
            )
            Text(
                text = "Ring $index:",
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(9, fontSizePref),
                color = textColor
            )
            Text(
                text = "x ≡ $remVal (mod $modVal)",
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(9, fontSizePref),
                color = color
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            // Remainder dropdown/stepper
            Row(
                modifier = Modifier
                    .background(color.copy(alpha = 0.1f), RoundedCornerShape(4.dp))
                    .clickable { onRemChange((remVal + 1) % modVal) }
                    .padding(horizontal = 6.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "a_$index=$remVal", fontSize = 8.sp, fontWeight = FontWeight.Bold, color = color)
            }

            // Modulus stepper
            Row(
                modifier = Modifier
                    .background(color.copy(alpha = 0.15f), RoundedCornerShape(4.dp))
                    .clickable {
                        val primes = listOf(2, 3, 5, 7, 11, 13)
                        val curIdx = primes.indexOf(modVal)
                        val nextPrime = if (curIdx >= 0 && curIdx < primes.size - 1) primes[curIdx + 1] else primes[0]
                        onModChange(nextPrime)
                    }
                    .padding(horizontal = 6.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "m_$index=$modVal", fontSize = 8.sp, fontWeight = FontWeight.Bold, color = color)
            }

            if (isCurrentMatch) {
                Text(text = "✅", fontSize = 10.sp)
            } else {
                Text(text = "⏳", fontSize = 10.sp)
            }
        }
    }
}
