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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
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

/**
 * Affine Cipher Geometric Shear & Letter Mapping Matrix Visualizer
 * Visualizes the function E(x) = (ax + b) mod 26 around a 26-node alphabet circle.
 * Shows why gcd(a, 26) = 1 is mandatory to prevent collision tangles and guarantee unique decryption.
 */
@Composable
fun AffineCipherVisualizer(
    fontSizePref: String,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val bgCard = if (isDark) Color(0xFF221824) else Color(0xFFFAF4FB)
    val textColor = if (isDark) Color(0xFFEDE4EF) else Color(0xFF332036)
    val roseAccent = if (isDark) Color(0xFFF48FB1) else Color(0xFFD81B60)
    val validGreen = Color(0xFF00E676)
    val collisionRed = Color(0xFFFF1744)

    var multiplierA by remember { mutableStateOf(3L) }
    var shiftB by remember { mutableStateOf(5L) }
    var sampleText by remember { mutableStateOf("HELLO") }

    val gcdA = remember(multiplierA) { MathUtils.gcd(multiplierA, 26L) }
    val isValidCipher = gcdA == 1L

    // Mapping matrix for letters A-Z (0-25)
    val alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    val letterMappings = remember(multiplierA, shiftB) {
        (0 until 26).map { x ->
            val enc = (multiplierA * x + shiftB) % 26
            val positiveEnc = if (enc < 0) (enc + 26) % 26 else enc
            Pair(alphabet[x], alphabet[positiveEnc.toInt()])
        }
    }

    // Check collisions
    val destinationCounts = remember(letterMappings) {
        letterMappings.groupingBy { it.second }.eachCount()
    }
    val hasCollisions = destinationCounts.values.any { it > 1 }

    Card(
        colors = CardDefaults.cardColors(containerColor = bgCard),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, roseAccent.copy(alpha = 0.3f)),
        modifier = modifier.fillMaxWidth().testTag("affine_cipher_card")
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
                    Text(text = "🎨", fontSize = 18.sp)
                    Column {
                        Text(
                            text = "Affine Cipher Wheel & Geometric Shear",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref),
                            color = roseAccent
                        )
                        Text(
                            text = "E(x) = (${multiplierA}x + $shiftB) mod 26",
                            fontFamily = FontFamily.Monospace,
                            fontSize = getScaledSp(9, fontSizePref),
                            color = textColor.copy(alpha = 0.7f)
                        )
                    }
                }

                Surface(
                    color = if (isValidCipher) validGreen.copy(alpha = 0.15f) else collisionRed.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, if (isValidCipher) validGreen.copy(alpha = 0.4f) else collisionRed.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = if (isValidCipher) "✅ BIJECTIVE" else "❌ COLLISION",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (isValidCipher) validGreen else collisionRed
                    )
                }
            }

            // Sliders for Multiplier 'a' and Shift 'b'
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(if (isDark) Color(0xFF19111B) else Color(0xFFEFE6F0), RoundedCornerShape(10.dp))
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Slope multiplier a = $multiplierA (GCD(a, 26) = $gcdA)", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = if (isValidCipher) roseAccent else collisionRed)
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        listOf(1L, 3L, 5L, 7L, 9L, 11L, 2L, 4L).forEach { testA ->
                            Surface(
                                color = if (multiplierA == testA) roseAccent else roseAccent.copy(alpha = 0.15f),
                                shape = RoundedCornerShape(4.dp),
                                modifier = Modifier.clickable { multiplierA = testA }
                            ) {
                                Text(
                                    text = "$testA",
                                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp),
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (multiplierA == testA) Color.White else roseAccent
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Additive shift b = $shiftB", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = textColor)
                    Slider(
                        value = shiftB.toFloat(),
                        onValueChange = { shiftB = it.toLong() },
                        valueRange = 0f..25f,
                        modifier = Modifier.width(160.dp).height(24.dp)
                    )
                }
            }

            // 26-Letter Circular Chord Mapping Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .background(if (isDark) Color(0xFF140D16) else Color(0xFFF3EAF4), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(18.dp)
                ) {
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val radius = min(size.width, size.height) / 2f - 14.dp.toPx()

                    // Draw circular track
                    drawCircle(
                        color = textColor.copy(alpha = 0.15f),
                        radius = radius,
                        center = center,
                        style = Stroke(width = 2.dp.toPx())
                    )

                    // Compute node positions for 26 letters
                    val nodePositions = (0 until 26).map { idx ->
                        val angle = (-90f + (idx.toFloat() / 26f) * 360f) * (PI / 180f)
                        Offset(
                            (center.x + radius * cos(angle)).toFloat(),
                            (center.y + radius * sin(angle)).toFloat()
                        )
                    }

                    // Draw mapping chords from plaintext x -> ciphertext E(x)
                    letterMappings.forEachIndexed { srcIdx, pair ->
                        val dstIdx = alphabet.indexOf(pair.second)
                        if (dstIdx != -1) {
                            val startPt = nodePositions[srcIdx]
                            val endPt = nodePositions[dstIdx]
                            val chordColor = if (hasCollisions) collisionRed.copy(alpha = 0.4f) else roseAccent.copy(alpha = 0.45f)
                            drawLine(
                                color = chordColor,
                                start = startPt,
                                end = endPt,
                                strokeWidth = if (srcIdx % 2 == 0) 1.5.dp.toPx() else 1.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                        }
                    }

                    // Draw letter nodes around rim
                    nodePositions.forEachIndexed { idx, pt ->
                        val isHit = destinationCounts.getOrDefault(alphabet[idx], 0) > 0
                        val isCollision = destinationCounts.getOrDefault(alphabet[idx], 0) > 1

                        drawCircle(
                            color = when {
                                isCollision -> collisionRed
                                isHit -> roseAccent
                                else -> textColor.copy(alpha = 0.3f)
                            },
                            radius = 4.dp.toPx(),
                            center = pt
                        )
                    }
                }

                // Center Indicator
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = if (isValidCipher) "1-to-1 Mapping" else "Collision Tangle!",
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        color = if (isValidCipher) validGreen else collisionRed
                    )
                    Text(
                        text = if (isValidCipher) "26 distinct outputs" else "${destinationCounts.size} unique outputs",
                        fontSize = 8.sp,
                        color = textColor.copy(alpha = 0.6f)
                    )
                }
            }

            // Live Phrase Encryption Playground with Clear Button
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(if (isDark) Color(0xFF19111B) else Color(0xFFEFE6F0), RoundedCornerShape(10.dp))
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                OutlinedTextField(
                    value = sampleText,
                    onValueChange = { sampleText = it.uppercase() },
                    label = { Text("Test Plaintext Phrase", fontSize = 9.sp) },
                    trailingIcon = {
                        if (sampleText.isNotEmpty()) {
                            IconButton(onClick = { sampleText = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear phrase", modifier = Modifier.size(16.dp))
                            }
                        }
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(10, fontSizePref))
                )

                val encryptedSample = sampleText.map { char ->
                    if (char in 'A'..'Z') {
                        val x = char - 'A'
                        val enc = (multiplierA * x + shiftB) % 26
                        val posEnc = if (enc < 0) (enc + 26) % 26 else enc
                        ('A'.code + posEnc.toInt()).toChar()
                    } else char
                }.joinToString("")

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Encrypted Output:", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = roseAccent)
                    Text(
                        text = if (sampleText.isEmpty()) "(empty)" else encryptedSample,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 11.sp,
                        color = if (isValidCipher) roseAccent else collisionRed
                    )
                }
            }

            // Cryptographic explanation
            Surface(
                color = if (isDark) Color(0xFF19111B) else Color(0xFFEFE6F0),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (isValidCipher) {
                        "💡 Coprime Beauty: Since GCD($multiplierA, 26) = 1, every plaintext letter maps to a unique ciphertext letter, allowing flawless decryption via D(y) = $multiplierA⁻¹(y - $shiftB) mod 26."
                    } else {
                        "⚠️ Collision Warning: Since GCD($multiplierA, 26) = $gcdA ≠ 1, multiple plaintext letters collide into the exact same ciphertext letter, destroying secret messages!"
                    },
                    modifier = Modifier.padding(8.dp),
                    fontSize = getScaledSp(8.5f.toInt(), fontSizePref),
                    color = if (isValidCipher) textColor.copy(alpha = 0.9f) else collisionRed,
                    lineHeight = 12.sp
                )
            }
        }
    }
}
