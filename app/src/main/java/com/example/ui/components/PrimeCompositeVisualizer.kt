package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.utils.MathUtils

@Composable
fun PrimeCompositeVisualizer(
    initialNumVal: Int,
    isDark: Boolean,
    activeTheme: ModuMathsTheme,
    fontSizePref: String,
    interactive: Boolean = true
) {
    var numState by remember(initialNumVal) { mutableStateOf(initialNumVal.coerceIn(1, 100)) }
    var selectedGridRep by remember { mutableStateOf("dots") } // "dots" or "tiles"
    
    // Compute factor pairs
    val factorPairs = remember(numState) {
        val pairs = mutableListOf<Pair<Int, Int>>()
        for (i in 1..numState) {
            if (numState % i == 0) {
                pairs.add(Pair(i, numState / i))
            }
        }
        pairs
    }

    // Default to the most square-like arrangement (trivial or non-trivial)
    // Non-trivial factor pairs (R > 1 and C > 1)
    val nonTrivialPairs = remember(factorPairs) {
        factorPairs.filter { it.first > 1 && it.second > 1 }
    }

    // Select default pair
    var activePair by remember(numState) {
        val defaultPair = if (nonTrivialPairs.isNotEmpty()) {
            // Find pair where difference between R and C is smallest
            nonTrivialPairs.minByOrNull { kotlin.math.abs(it.first - it.second) } ?: nonTrivialPairs.first()
        } else {
            // It's a prime number (or 1)! Default to 1 x N
            Pair(1, numState)
        }
        mutableStateOf(defaultPair)
    }

    val isPrime = remember(numState) {
        if (numState <= 1) false else MathUtils.isPrime(numState.toLong())
    }

    val isComposite = remember(numState) {
        numState > 1 && !isPrime
    }

    Surface(
        color = if (isDark) Color(0xFF1E1715) else Color(0xFFFFF9F5),
        border = BorderStroke(1.dp, activeTheme.glassBorder),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Section Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text(
                        text = "📐 Visual Prime & Composite Inspector",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(13, fontSizePref),
                        color = if (isDark) Color(0xFFFFB74D) else Color(0xFFD84315)
                    )
                    Text(
                        text = "See how integer structures rearrange into physical coordinates!",
                        fontSize = getScaledSp(9, fontSizePref),
                        color = activeTheme.onBackground.copy(alpha = 0.6f)
                    )
                }
            }

            // Interactive Controls (if enabled)
            if (interactive) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (isDark) Color(0xFF281C17) else Color(0xFFFFECE0),
                            RoundedCornerShape(10.dp)
                        )
                        .padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Choose any number to inspect:",
                        fontSize = getScaledSp(10, fontSizePref),
                        fontWeight = FontWeight.Bold,
                        color = activeTheme.onBackground.copy(alpha = 0.8f)
                    )
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(
                            onClick = { if (numState > 1) { numState -= 1 } },
                            modifier = Modifier
                                .size(34.dp)
                                .background(activeTheme.primary.copy(alpha = 0.2f), CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Remove,
                                contentDescription = "Decrement",
                                tint = activeTheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Text(
                            text = "$numState",
                            fontSize = getScaledSp(22, fontSizePref),
                            fontWeight = FontWeight.Black,
                            color = activeTheme.primary,
                            modifier = Modifier.widthIn(min = 40.dp),
                            textAlign = TextAlign.Center
                        )

                        IconButton(
                            onClick = { if (numState < 100) { numState += 1 } },
                            modifier = Modifier
                                .size(34.dp)
                                .background(activeTheme.primary.copy(alpha = 0.2f), CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Increment",
                                tint = activeTheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        // Slider representation
                        Slider(
                            value = numState.toFloat(),
                            onValueChange = { numState = it.toInt().coerceIn(1, 100) },
                            valueRange = 1f..100f,
                            steps = 98,
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 8.dp),
                            colors = SliderDefaults.colors(
                                thumbColor = activeTheme.primary,
                                activeTrackColor = activeTheme.primary,
                                inactiveTrackColor = activeTheme.primary.copy(alpha = 0.2f)
                            )
                        )
                    }
                }
            } else {
                // Read-only indicator of target positive integer N
                Surface(
                    color = activeTheme.primary.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Analyzing Number: ",
                            fontSize = getScaledSp(11, fontSizePref),
                            color = activeTheme.onBackground.copy(alpha = 0.8f)
                        )
                        Text(
                            text = "$numState",
                            fontSize = getScaledSp(16, fontSizePref),
                            fontWeight = FontWeight.Black,
                            color = activeTheme.primary
                        )
                    }
                }
            }

            // Structured dynamic badge (Prime, Composite, or Neither)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val badgeColor = when {
                    isPrime -> if (isDark) Color(0xFF1B5E20) else Color(0xFFE8F5E9)
                    isComposite -> if (isDark) Color(0xFF0D47A1) else Color(0xFFE3F2FD)
                    else -> if (isDark) Color(0xFF424242) else Color(0xFFEEEEEE)
                }
                val badgeText = when {
                    isPrime -> "🟢 PRIME (Has exactly 2 factors: 1 and $numState)"
                    isComposite -> "🔵 COMPOSITE (Has 3 or more factors)"
                    else -> "⚪ NEITHER (1 is the unit element)"
                }
                val badgeTextColor = when {
                    isPrime -> if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)
                    isComposite -> if (isDark) Color(0xFF90CAF9) else Color(0xFF1565C0)
                    else -> if (isDark) Color(0xFFBDBDBD) else Color(0xFF616161)
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(badgeColor, RoundedCornerShape(8.dp))
                        .padding(vertical = 6.dp, horizontal = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = badgeText,
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = badgeTextColor
                    )
                }
            }

            // Tabs for choosing visual design: dots vs tiles
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        if (isDark) Color(0xFF151110) else Color(0xFFEFEBEE),
                        RoundedCornerShape(8.dp)
                    )
                    .padding(3.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                listOf("dots" to "🔵 Dot Counters", "tiles" to "🟩 Algebra Tiles").forEach { (type, label) ->
                    val isSelected = (selectedGridRep == type)
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .height(30.dp)
                            .background(
                                color = if (isSelected) activeTheme.primary else Color.Transparent,
                                shape = RoundedCornerShape(6.dp)
                            )
                            .clip(RoundedCornerShape(6.dp))
                            .clickable { selectedGridRep = type }
                    ) {
                        Text(
                            text = label,
                            fontSize = getScaledSp(10, fontSizePref),
                            fontWeight = FontWeight.ExtraBold,
                            color = if (isSelected) {
                                if (isDark) Color.Black else Color.White
                            } else {
                                activeTheme.onBackground.copy(alpha = 0.7f)
                            }
                        )
                    }
                }
            }

            // Arrangement Pills (All divisor combinations in a row)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "🔧 Choose layout arrangement (R × C = $numState):",
                    fontSize = getScaledSp(9, fontSizePref),
                    fontWeight = FontWeight.Medium,
                    color = activeTheme.onBackground.copy(alpha = 0.7f)
                )

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(factorPairs) { pair ->
                        val isPairActive = (activePair == pair)
                        val pillBg = if (isPairActive) {
                            activeTheme.accentSecondary
                        } else {
                            if (isDark) Color(0xFF2B2625) else Color(0xFFF0EAE8)
                        }
                        val pillTextColor = if (isPairActive) {
                            Color.White
                        } else {
                            activeTheme.onBackground.copy(alpha = 0.8f)
                        }

                        Box(
                            modifier = Modifier
                                .background(pillBg, RoundedCornerShape(16.dp))
                                .border(
                                    1.dp,
                                    if (isPairActive) Color.White.copy(alpha = 0.5f) else Color.Transparent,
                                    RoundedCornerShape(16.dp)
                                )
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { activePair = pair }
                                .padding(vertical = 4.dp, horizontal = 10.dp)
                        ) {
                            Text(
                                text = "${pair.first} × ${pair.second}",
                                fontSize = getScaledSp(9, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = pillTextColor
                            )
                        }
                    }
                }
            }

            // Rendering Grid Area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        if (isDark) Color(0xFF130E0D) else Color(0xFFFAF2ED),
                        RoundedCornerShape(12.dp)
                    )
                    .border(1.dp, activeTheme.glassBorder, RoundedCornerShape(12.dp))
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                val activeRows = activePair.first
                val activeCols = activePair.second

                // Scale grid size to fit beautifully
                val itemSize = when {
                    activeCols > 50 -> 3.5.dp
                    activeCols > 25 -> 6.dp
                    activeCols > 15 -> 10.dp
                    activeCols > 10 -> 14.dp
                    activeCols > 6 -> 20.dp
                    else -> 28.dp
                }
                val gapSize = if (activeCols > 50) 0.5.dp else if (activeCols > 25) 1.dp else if (activeCols > 15) 1.5.dp else 3.dp

                Column(
                    verticalArrangement = Arrangement.spacedBy(gapSize),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    for (r in 0 until activeRows) {
                        Row(horizontalArrangement = Arrangement.spacedBy(gapSize)) {
                            for (c in 0 until activeCols) {
                                val index = r * activeCols + c + 1
                                if (selectedGridRep == "dots") {
                                    // Circular Dot Counters
                                    Box(
                                        modifier = Modifier
                                            .size(itemSize)
                                            .background(
                                                color = if (isComposite) Color(0xFF1E88E5) else Color(0xFF4CAF50),
                                                shape = CircleShape
                                            )
                                            .border(1.dp, Color.White.copy(alpha = 0.6f), CircleShape)
                                    )
                                } else {
                                    // Algebra Tiles (Solid squares touching, with optional index numbers inside if large enough)
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .size(itemSize)
                                            .background(
                                                color = if (isComposite) Color(0xFF42A5F5) else Color(0xFF66BB6A),
                                                shape = RoundedCornerShape(if (itemSize > 12.dp) 3.dp else 1.dp)
                                            )
                                            .border(
                                                width = 0.5.dp,
                                                color = if (isDark) Color.Black.copy(alpha = 0.7f) else Color.White.copy(alpha = 0.8f),
                                                shape = RoundedCornerShape(if (itemSize > 12.dp) 3.dp else 1.dp)
                                            )
                                    ) {
                                        if (itemSize >= 20.dp) {
                                            Text(
                                                text = "$index",
                                                color = Color.White,
                                                fontSize = if (itemSize > 25.dp) 9.sp else 7.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Concrete Dynamic Explanation for Students
            Surface(
                color = if (isDark) Color(0x1A00E5FF) else Color(0x0DE3F2FD),
                border = BorderStroke(1.dp, activeTheme.primary.copy(alpha = 0.25f)),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = "📖 Structural Insight:",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = activeTheme.primary
                    )
                    Spacer(modifier = Modifier.height(2.dp))

                    val explanation = when {
                        numState == 1 -> {
                            "The number 1 only has 1 factor. Because prime numbers require exactly two unique positive divisors (1 and itself) and composite numbers require three or more, the number 1 is NEITHER prime nor composite."
                        }
                        isPrime -> {
                            "Notice that $numState resists being divided into nice rectangular plates. It ONLY forms a straight line of 1 × $numState or $numState × 1. Because you CANNOT create a non-trivial rectangular grid of height > 1 and width > 1, $numState is mathematically certified as a PRIME number."
                        }
                        else -> {
                            val candidatePairsExcludingTrivial = nonTrivialPairs.joinToString(", ") { "${it.first}×${it.second}" }
                            "Notice that $numState successfully arranges into a perfect solid rectangle such as ${activePair.first} × ${activePair.second}! This rectangular grouping visually proves that $numState is built from multiplying smaller parts. It has non-trivial factor dimensions ($candidatePairsExcludingTrivial), mathematically certifying it as a COMPOSITE number."
                        }
                    }

                    Text(
                        text = explanation,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = activeTheme.onBackground,
                        lineHeight = 14.sp
                    )
                }
            }
        }
    }
}
