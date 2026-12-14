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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.getScaledSp
import com.example.utils.MathUtils

/**
 * RSA Trapdoor Color Mixing & Key Generation Pipeline Visualizer
 * Visualizes the 4-stage asymmetric cryptography conveyor pipeline:
 * 1. Prime Seed -> 2. Key Pair Wheel -> 3. Encryption Padlock -> 4. Decryption Key
 */
@Composable
fun RSAPipelineVisualizer(
    fontSizePref: String,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val bgCard = if (isDark) Color(0xFF131B24) else Color(0xFFF0F7FB)
    val textColor = if (isDark) Color(0xFFDCEAF5) else Color(0xFF1E2D3D)
    val cyanAccent = if (isDark) Color(0xFF4DD0E1) else Color(0xFF00838F)
    val goldKey = Color(0xFFFFB300)
    val lockPurple = Color(0xFFAB47BC)
    val greenSuccess = Color(0xFF43A047)

    var p by remember { mutableStateOf(5L) }
    var q by remember { mutableStateOf(11L) }
    var e by remember { mutableStateOf(3L) }
    var rawMessage by remember { mutableStateOf("7") }

    val n: Long = p * q
    val phi: Long = (p - 1) * (q - 1)
    val d: Long? = remember(e, phi) {
        MathUtils.modInverse(e, phi)
    }

    val msgVal: Long = (rawMessage.toLongOrNull() ?: 7L).coerceIn(1L, (n - 1L).coerceAtLeast(1L))
    val cipherVal: Long = remember(msgVal, e, n) {
        MathUtils.modPow(msgVal, e, n)
    }
    val decryptedVal: Long = remember(cipherVal, d, n) {
        if (d != null) MathUtils.modPow(cipherVal, d, n) else 0L
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = bgCard),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, cyanAccent.copy(alpha = 0.3f)),
        modifier = modifier.fillMaxWidth().testTag("rsa_pipeline_card")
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
                    Text(text = "🛡️", fontSize = 18.sp)
                    Column {
                        Text(
                            text = "RSA KeyGen & Trapdoor Pipeline",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref),
                            color = cyanAccent
                        )
                        Text(
                            text = "Visualizing the 4-Stage Asymmetric Lock & Key Lifecycle",
                            fontSize = getScaledSp(9, fontSizePref),
                            color = textColor.copy(alpha = 0.7f)
                        )
                    }
                }

                Surface(
                    color = greenSuccess.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, greenSuccess.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = if (decryptedVal == msgVal) "🔒 VERIFIED" else "INVALID",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = greenSuccess
                    )
                }
            }

            // Prime Selector Chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val samplePrimes = listOf(3L, 5L, 7L, 11L, 13L, 17L)
                Text(text = "Primes:", fontSize = getScaledSp(9, fontSizePref), fontWeight = FontWeight.Bold, color = textColor)
                
                // P Selector
                Surface(
                    color = cyanAccent.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(6.dp),
                    modifier = Modifier.clickable {
                        val next = samplePrimes[(samplePrimes.indexOf(p) + 1) % samplePrimes.size]
                        if (next != q) p = next
                    }
                ) {
                    Text(text = "p = $p", modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = cyanAccent)
                }

                // Q Selector
                Surface(
                    color = cyanAccent.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(6.dp),
                    modifier = Modifier.clickable {
                        val next = samplePrimes[(samplePrimes.indexOf(q) + 1) % samplePrimes.size]
                        if (next != p) q = next
                    }
                ) {
                    Text(text = "q = $q", modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = cyanAccent)
                }

                // E Selector
                Surface(
                    color = lockPurple.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(6.dp),
                    modifier = Modifier.clickable {
                        val eOptions = listOf(3L, 5L, 7L, 11L, 17L, 65537L).filter { MathUtils.gcd(it, phi) == 1L }
                        if (eOptions.isNotEmpty()) {
                            val curIdx = eOptions.indexOf(e)
                            e = if (curIdx >= 0 && curIdx < eOptions.size - 1) eOptions[curIdx + 1] else eOptions[0]
                        }
                    }
                ) {
                    Text(text = "e = $e", modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = lockPurple)
                }
            }

            // The 4-Stage Conveyor Pipeline Flow
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(if (isDark) Color(0xFF0C141C) else Color(0xFFE4EDF5), RoundedCornerShape(12.dp))
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Stage 1: Prime Seeds
                PipelineStageCard(
                    stageNum = 1,
                    title = "Prime Seeds & Modulus n",
                    badge = "n = $n, φ(n) = $phi",
                    badgeColor = cyanAccent,
                    description = "Two secret primes p=$p and q=$q multiply to produce public modulus n = p×q = $n. Computing totient φ(n) = ($p-1)×($q-1) = $phi is the secret size.",
                    isDark = isDark,
                    fontSizePref = fontSizePref,
                    textColor = textColor
                )

                // Stage 2: Key Pair Construction
                PipelineStageCard(
                    stageNum = 2,
                    title = "Key Pair Asymmetry",
                    badge = "Public: ($e, $n) | Private: (d=${d ?: "none"})",
                    badgeColor = goldKey,
                    description = "Public lock exponent e=$e is coprime to φ(n)=$phi. Extended Euclidean Algorithm calculates private key d=$d such that (e × d) ≡ 1 (mod $phi).",
                    isDark = isDark,
                    fontSizePref = fontSizePref,
                    textColor = textColor
                )

                // Stage 3: Encryption Transformer
                PipelineStageCard(
                    stageNum = 3,
                    title = "Encryption: Snap the Padlock",
                    badge = "M = $msgVal ➔ Ciphertext C = $cipherVal",
                    badgeColor = lockPurple,
                    description = "Anyone can encrypt numeric message M=$msgVal with public key (e=$e, n=$n): C = $msgVal^$e mod $n = $cipherVal.",
                    isDark = isDark,
                    fontSizePref = fontSizePref,
                    textColor = textColor
                )

                // Stage 4: Decryption Trapdoor
                PipelineStageCard(
                    stageNum = 4,
                    title = "Decryption: Secret Key Unlock",
                    badge = "C = $cipherVal ➔ Plaintext M = $decryptedVal",
                    badgeColor = greenSuccess,
                    description = "Only receiver with secret key d=$d can unlock ciphertext C=$cipherVal: M = $cipherVal^$d mod $n = $decryptedVal. Original message restored!",
                    isDark = isDark,
                    fontSizePref = fontSizePref,
                    textColor = textColor
                )
            }

            // Message Input with Direct Entry & Clear Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = rawMessage,
                    onValueChange = { if (it.all { c -> c.isDigit() }) rawMessage = it },
                    label = { Text("Message M (1..${n - 1})", fontSize = 9.sp) },
                    trailingIcon = {
                        if (rawMessage.isNotEmpty()) {
                            IconButton(onClick = { rawMessage = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear message", modifier = Modifier.size(16.dp))
                            }
                        }
                    },
                    singleLine = true,
                    modifier = Modifier.width(135.dp),
                    textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(10, fontSizePref))
                )

                if (rawMessage.isNotEmpty()) {
                    FilledTonalButton(
                        onClick = { rawMessage = "" },
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 6.dp),
                        modifier = Modifier.height(44.dp).testTag("clear_rsa_pipeline_msg_btn")
                    ) {
                        Icon(Icons.Default.DeleteSweep, contentDescription = "Clear Message", modifier = Modifier.size(16.dp))
                    }
                }

                Slider(
                    value = msgVal.toFloat(),
                    onValueChange = { rawMessage = it.toLong().toString() },
                    valueRange = 1f..(n - 1).coerceAtLeast(2).toFloat(),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun PipelineStageCard(
    stageNum: Int,
    title: String,
    badge: String,
    badgeColor: Color,
    description: String,
    isDark: Boolean,
    fontSizePref: String,
    textColor: Color
) {
    Surface(
        color = if (isDark) Color(0xFF16202A) else Color(0xFFFFFFFF),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, badgeColor.copy(alpha = 0.3f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .background(badgeColor, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "$stageNum", color = Color.Black, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                    }
                    Text(text = title, fontWeight = FontWeight.Bold, fontSize = getScaledSp(9.5f.toInt(), fontSizePref), color = textColor)
                }

                Surface(
                    color = badgeColor.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(text = badge, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), fontSize = 8.sp, fontWeight = FontWeight.Bold, color = badgeColor)
                }
            }
            Text(text = description, fontSize = getScaledSp(8.5f.toInt(), fontSizePref), color = textColor.copy(alpha = 0.8f), lineHeight = 12.sp)
        }
    }
}
