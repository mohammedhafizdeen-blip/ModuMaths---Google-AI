package com.example.ui.components

import androidx.compose.animation.*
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.getScaledSp
import com.example.utils.MathUtils
import kotlin.math.min

/**
 * Euler's Totient φ(n) Coprime Venn & Sieve Visualizer
 * Dynamically demonstrates Euler's product formula φ(n) = n ∏ (1 - 1/p) using Inclusion-Exclusion,
 * highlighting coprime numbers vs shared divisor sectors.
 */
@Composable
fun EulerTotientVennVisualizer(
    fontSizePref: String,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val bgCard = if (isDark) Color(0xFF1E1B2E) else Color(0xFFF7F5FC)
    val textColor = if (isDark) Color(0xFFE2E0EC) else Color(0xFF2D2A3E)
    val purpleAccent = if (isDark) Color(0xFFB39DDB) else Color(0xFF673AB7)
    val coprimeGold = Color(0xFFFFB300)
    val sharedRed = Color(0xFFEF5350)

    var rawInputN by remember { mutableStateOf("24") }
    val n: Long = (rawInputN.toLongOrNull() ?: 24L).coerceIn(2L, 60L)
    val primeFactors: List<Long> = remember(n) {
        MathUtils.getDistinctPrimeFactors(n)
    }

    val totientVal: Long = remember(n) { MathUtils.phi(n) }

    // Map numbers 1..n into coprime vs shares prime factor
    data class NumberStatus(val value: Long, val isCoprime: Boolean, val sharedPrime: Long?)
    val numbersList: List<NumberStatus> = remember(n, primeFactors) {
        (1..n).map { k ->
            val gcd = MathUtils.gcd(k, n)
            val isCoprime = gcd == 1L
            val sharedP = if (!isCoprime) primeFactors.firstOrNull { k % it == 0L } else null
            NumberStatus(k, isCoprime, sharedP)
        }
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = bgCard),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, purpleAccent.copy(alpha = 0.3f)),
        modifier = modifier.fillMaxWidth().testTag("euler_totient_venn_card")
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
                    Text(text = "🥧", fontSize = 18.sp)
                    Column {
                        Text(
                            text = "Euler's Totient φ(n) Sieve",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref),
                            color = purpleAccent
                        )
                        Text(
                            text = "Inclusion-Exclusion & Coprime Density",
                            fontSize = getScaledSp(9, fontSizePref),
                            color = textColor.copy(alpha = 0.7f)
                        )
                    }
                }

                Surface(
                    color = coprimeGold.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, coprimeGold.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = "φ($n) = $totientVal",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = getScaledSp(11, fontSizePref),
                        color = coprimeGold
                    )
                }
            }

            // Number Selector & Custom Input with Clear Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = rawInputN,
                    onValueChange = { if (it.all { c -> c.isDigit() }) rawInputN = it },
                    label = { Text("Enter n (2-60)", fontSize = 9.sp) },
                    trailingIcon = {
                        if (rawInputN.isNotEmpty()) {
                            IconButton(onClick = { rawInputN = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear n", modifier = Modifier.size(16.dp))
                            }
                        }
                    },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(10, fontSizePref))
                )

                if (rawInputN.isNotEmpty()) {
                    FilledTonalButton(
                        onClick = { rawInputN = "" },
                        shape = RoundedCornerShape(6.dp),
                        contentPadding = PaddingValues(horizontal = 6.dp),
                        modifier = Modifier.height(44.dp).testTag("clear_totient_venn_btn")
                    ) {
                        Icon(Icons.Default.DeleteSweep, contentDescription = "Clear Input", modifier = Modifier.size(16.dp))
                    }
                }

                val testNumbers = listOf(12L, 20L, 24L, 30L, 36L)
                testNumbers.forEach { testN ->
                    Surface(
                        color = if (n == testN) purpleAccent else purpleAccent.copy(alpha = 0.12f),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.clickable { rawInputN = testN.toString() }
                    ) {
                        Text(
                            text = "$testN",
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp),
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (n == testN) Color.White else purpleAccent
                        )
                    }
                }
            }

            // Sieve Grid Display of {1, 2, ..., n}
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(if (isDark) Color(0xFF141221) else Color(0xFFEDE9F5), RoundedCornerShape(10.dp))
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Residues modulo $n:",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(9, fontSizePref),
                        color = purpleAccent
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                            Box(modifier = Modifier.size(8.dp).background(coprimeGold, CircleShape))
                            Text(text = "Coprime (${totientVal})", fontSize = 8.sp, color = textColor)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                            Box(modifier = Modifier.size(8.dp).background(sharedRed.copy(alpha = 0.5f), CircleShape))
                            Text(text = "Shared (${n - totientVal})", fontSize = 8.sp, color = textColor)
                        }
                    }
                }

                // Grid of elements
                val columnsCount = if (n <= 20) 5 else 6
                LazyVerticalGrid(
                    columns = GridCells.Fixed(columnsCount),
                    modifier = Modifier.height(130.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(numbersList) { item ->
                        Surface(
                            color = if (item.isCoprime) coprimeGold.copy(alpha = 0.2f) else sharedRed.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(6.dp),
                            border = BorderStroke(1.dp, if (item.isCoprime) coprimeGold else sharedRed.copy(alpha = 0.3f))
                        ) {
                            Column(
                                modifier = Modifier.padding(4.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "${item.value}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp,
                                    color = if (item.isCoprime) coprimeGold else sharedRed
                                )
                                Text(
                                    text = if (item.isCoprime) "gcd=1" else "÷${item.sharedPrime}",
                                    fontSize = 7.sp,
                                    color = textColor.copy(alpha = 0.6f)
                                )
                            }
                        }
                    }
                }
            }

            // Euler Product Formula Visualization
            Surface(
                color = if (isDark) Color(0xFF141221) else Color(0xFFEDE9F5),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "📐 Euler's Product Formula Step-by-Step:",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(9.5f.toInt(), fontSizePref),
                        color = purpleAccent
                    )
                    val formulaString = primeFactors.joinToString(" × ") { pf -> "(1 - 1/$pf)" }
                    val fractionString = primeFactors.joinToString(" × ") { pf -> "${pf - 1}/$pf" }
                    Text(
                        text = "• Distinct prime factors of $n: {${primeFactors.joinToString(", ")}}\n" +
                               "• φ($n) = $n × $formulaString\n" +
                               "• φ($n) = $n × $fractionString = $totientVal coprimes",
                        fontFamily = FontFamily.Monospace,
                        fontSize = getScaledSp(8.5f.toInt(), fontSizePref),
                        color = textColor.copy(alpha = 0.9f),
                        lineHeight = 13.sp
                    )
                }
            }
        }
    }
}
