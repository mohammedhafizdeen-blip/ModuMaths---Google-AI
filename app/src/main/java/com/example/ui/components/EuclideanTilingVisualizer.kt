package com.example.ui.components

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.getScaledSp
import com.example.utils.MathUtils
import kotlin.math.max
import kotlin.math.min

/**
 * Geometric Tiling and Euclidean Algorithm Visualizer (Lamé's Rectangle Tiling)
 * Visually carves an a × b rectangle into successive maximal squares until reaching gcd(a, b).
 */
@Composable
fun EuclideanTilingVisualizer(
    fontSizePref: String,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val bgCard = if (isDark) Color(0xFF161B22) else Color(0xFFF6F8FA)
    val textColor = if (isDark) Color(0xFFE6EDF3) else Color(0xFF1F2328)
    val primaryAccent = if (isDark) Color(0xFF58A6FF) else Color(0xFF0969DA)

    var inputA by remember { mutableStateOf("48") }
    var inputB by remember { mutableStateOf("18") }

    val numA = (inputA.toLongOrNull() ?: 48L).coerceIn(1, 200)
    val numB = (inputB.toLongOrNull() ?: 18L).coerceIn(1, 200)

    // Calculate Euclidean Division Steps & Tiling blocks
    data class TileStep(
        val stepNum: Int,
        val width: Long,
        val height: Long,
        val squareSize: Long,
        val count: Long,
        val remainder: Long
    )

    val tileSteps = remember(numA, numB) {
        val list = mutableListOf<TileStep>()
        var a = max(numA, numB)
        var b = min(numA, numB)
        var step = 1

        while (b > 0) {
            val q = a / b
            val r = a % b
            list.add(TileStep(step++, a, b, b, q, r))
            a = b
            b = r
        }
        list
    }

    val gcdVal = remember(numA, numB) { MathUtils.gcd(numA, numB) }

    // Palette of nice colors for each successive subdivision
    val stepColors = listOf(
        Color(0xFF3B82F6), // Blue
        Color(0xFF10B981), // Emerald
        Color(0xFFF59E0B), // Amber
        Color(0xFFEC4899), // Pink
        Color(0xFF8B5CF6), // Purple
        Color(0xFF06B6D4)  // Cyan
    )

    Card(
        colors = CardDefaults.cardColors(containerColor = bgCard),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, primaryAccent.copy(alpha = 0.3f)),
        modifier = modifier.fillMaxWidth().testTag("euclidean_tiling_card")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Title Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(text = "🔲", fontSize = 18.sp)
                    Column {
                        Text(
                            text = "Euclidean Geometric Tiling",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref),
                            color = primaryAccent
                        )
                        Text(
                            text = "Lamé's 2D Rectangle Square-Subdivision",
                            fontSize = getScaledSp(9, fontSizePref),
                            color = textColor.copy(alpha = 0.7f)
                        )
                    }
                }

                Surface(
                    color = Color(0xFF10B981).copy(alpha = 0.15f),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, Color(0xFF10B981).copy(alpha = 0.4f))
                ) {
                    Text(
                        text = "GCD = $gcdVal",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = getScaledSp(11, fontSizePref),
                        color = Color(0xFF10B981)
                    )
                }
            }

            // Dimension Input Controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = inputA,
                    onValueChange = { if (it.all { c -> c.isDigit() }) inputA = it },
                    label = { Text("Width a", fontSize = 10.sp) },
                    trailingIcon = {
                        if (inputA.isNotEmpty()) {
                            IconButton(onClick = { inputA = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear width a", modifier = Modifier.size(16.dp))
                            }
                        }
                    },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                )
                OutlinedTextField(
                    value = inputB,
                    onValueChange = { if (it.all { c -> c.isDigit() }) inputB = it },
                    label = { Text("Height b", fontSize = 10.sp) },
                    trailingIcon = {
                        if (inputB.isNotEmpty()) {
                            IconButton(onClick = { inputB = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear height b", modifier = Modifier.size(16.dp))
                            }
                        }
                    },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                )

                if (inputA.isNotEmpty() || inputB.isNotEmpty()) {
                    FilledTonalButton(
                        onClick = {
                            inputA = ""
                            inputB = ""
                        },
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp),
                        modifier = Modifier.height(48.dp).testTag("clear_euclidean_inputs_btn")
                    ) {
                        Icon(Icons.Default.DeleteSweep, contentDescription = "Clear All Inputs", modifier = Modifier.size(18.dp))
                    }
                }
            }

            // Geometric Tiling Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(if (isDark) Color(0xFF0D1117) else Color(0xFFEAEFF5), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    val maxW = size.width
                    val maxH = size.height

                    val bigA = max(numA, numB).toFloat()
                    val bigB = min(numA, numB).toFloat()

                    val scale = min(maxW / bigA, maxH / bigB)
                    val rectW = bigA * scale
                    val rectH = bigB * scale

                    val startX = (maxW - rectW) / 2f
                    val startY = (maxH - rectH) / 2f

                    // Draw main bounding box
                    drawRect(
                        color = primaryAccent.copy(alpha = 0.2f),
                        topLeft = Offset(startX, startY),
                        size = Size(rectW, rectH),
                        style = Stroke(width = 2.dp.toPx())
                    )

                    // Recursively draw tiled squares
                    var curX = startX
                    var curY = startY
                    var curW = rectW
                    var curH = rectH
                    var horizontalSplit = true

                    for (idx in tileSteps.indices) {
                        val step = tileSteps[idx]
                        val color = stepColors[idx % stepColors.size]
                        val q = step.count.toInt()

                        if (horizontalSplit) {
                            val squarePixel = curH
                            for (s in 0 until q) {
                                val sqX = curX + s * squarePixel
                                drawRect(
                                    color = color.copy(alpha = 0.7f),
                                    topLeft = Offset(sqX, curY),
                                    size = Size(squarePixel, squarePixel)
                                )
                                drawRect(
                                    color = Color.White.copy(alpha = 0.6f),
                                    topLeft = Offset(sqX, curY),
                                    size = Size(squarePixel, squarePixel),
                                    style = Stroke(width = 1.5.dp.toPx())
                                )
                            }
                            curX += q * squarePixel
                            curW -= q * squarePixel
                            horizontalSplit = false
                        } else {
                            val squarePixel = curW
                            for (s in 0 until q) {
                                val sqY = curY + s * squarePixel
                                drawRect(
                                    color = color.copy(alpha = 0.7f),
                                    topLeft = Offset(curX, sqY),
                                    size = Size(squarePixel, squarePixel)
                                )
                                drawRect(
                                    color = Color.White.copy(alpha = 0.6f),
                                    topLeft = Offset(curX, sqY),
                                    size = Size(squarePixel, squarePixel),
                                    style = Stroke(width = 1.5.dp.toPx())
                                )
                            }
                            curY += q * squarePixel
                            curH -= q * squarePixel
                            horizontalSplit = true
                        }
                    }
                }
            }

            // Step-by-Step Tiling Breakdown
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(if (isDark) Color(0xFF0D1117) else Color(0xFFE9ECEF), RoundedCornerShape(10.dp))
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "📐 Tiling Steps & Continued Fractions:",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(9, fontSizePref),
                    color = primaryAccent
                )

                tileSteps.forEachIndexed { index, step ->
                    val color = stepColors[index % stepColors.size]
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Box(modifier = Modifier.size(8.dp).background(color, RoundedCornerShape(2.dp)))
                            Text(
                                text = "Step ${step.stepNum}: Cut ${step.count} square(s) of size ${step.squareSize}×${step.squareSize}",
                                fontSize = getScaledSp(8.5f.toInt(), fontSizePref),
                                color = textColor
                            )
                        }
                        Text(
                            text = "${step.width} = ${step.count}×${step.squareSize} + ${step.remainder}",
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(8.5f.toInt(), fontSizePref),
                            color = color
                        )
                    }
                }
            }

            // Lamé Theorem explanation
            Surface(
                color = if (isDark) Color(0xFF1F1D2B) else Color(0xFFF1EFF9),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "💡 Lamé's Geometric Principle: The smallest square of size $gcdVal×$gcdVal perfectly tiles the remainder with zero leftover space. Thus, GCD($numA, $numB) = $gcdVal!",
                    modifier = Modifier.padding(8.dp),
                    fontSize = getScaledSp(8.5f.toInt(), fontSizePref),
                    color = textColor.copy(alpha = 0.85f),
                    lineHeight = 12.sp
                )
            }
        }
    }
}
