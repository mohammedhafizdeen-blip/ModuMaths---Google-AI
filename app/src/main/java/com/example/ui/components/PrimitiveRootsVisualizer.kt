package com.example.ui.components

import android.graphics.Paint
import android.graphics.Rect
import android.graphics.Typeface
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.getScaledSp
import com.example.utils.MathUtils
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.*

/**
 * Interactive Graphical Visualizer for Primitive Roots & Discrete Logarithms.
 *
 * Visual Features:
 * - Circular Multiplicative Orbit Wheel: 2D circular dial mapping residues 1..p-1 with chord jump trajectories
 * - Real-time step-by-step cycle animation and discrete log tracing
 * - Power sequence breakdown with intermediate modulo reductions
 * - Discrete log lookup grid mapping target residues h to secret exponent x
 * - Full Generator vs. Subgroup Cycle comparison with order analysis
 * - Interactive preset moduli and base generator candidate selection
 */
@Composable
fun PrimitiveRootsVisualizer(
    fontSizePref: String,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val scope = rememberCoroutineScope()

    // Configuration state
    var selectedP by remember { mutableLongStateOf(7L) }
    var selectedG by remember { mutableLongStateOf(3L) }
    var targetH by remember { mutableLongStateOf(5L) }
    var customPInput by remember { mutableStateOf("7") }
    var showCustomInput by remember { mutableStateOf(false) }

    // 0: Circular Orbit Wheel, 1: Discrete Log Table, 2: Power Steps
    var visualMode by remember { mutableIntStateOf(0) }

    // Animation & Playback state
    var currentHopStep by remember { mutableIntStateOf(0) }
    var isPlaying by remember { mutableStateOf(false) }
    var playbackSpeedMs by remember { mutableLongStateOf(700L) }

    // Preset primes for seamless exploration
    val presetPrimes = listOf(5L, 7L, 11L, 13L, 17L, 19L)

    val safeP = selectedP.coerceIn(3L, 43L)
    val isPrime = MathUtils.isPrime(safeP)
    val safeG = selectedG.coerceIn(1L, safeP - 1)
    val safeH = targetH.coerceIn(1L, safeP - 1)

    // Compute complete power cycle: (exponent k -> residue r)
    val powerCycle = remember(safeP, safeG) {
        val cycle = mutableListOf<Pair<Int, Long>>() // (k, g^k mod p)
        var curr = 1L
        cycle.add(Pair(0, 1L))
        for (k in 1 until safeP.toInt()) {
            curr = (curr * safeG) % safeP
            cycle.add(Pair(k, curr))
            if (curr == 1L) {
                // Loop closed
                break
            }
        }
        cycle
    }

    val order = MathUtils.getOrder(safeG, safeP)
    val isPrimitiveRoot = MathUtils.isPrimitiveRoot(safeG, safeP)
    val allPrimitiveRoots = remember(safeP) {
        if (isPrime) MathUtils.getPrimitiveRoots(safeP) else emptyList()
    }
    val totientPMinus1 = remember(safeP) {
        if (isPrime) MathUtils.eulerTotient(safeP - 1) else 0L
    }

    // Set of visited residues
    val visitedResidues = remember(powerCycle, currentHopStep) {
        val count = (currentHopStep + 1).coerceAtMost(powerCycle.size)
        powerCycle.take(count).map { it.second }.toSet()
    }

    // Discrete log of targetH
    val discreteLogAns = remember(safeG, safeH, safeP) {
        MathUtils.findDiscreteLog(safeG, safeH, safeP)
    }

    // Auto-play coroutine
    LaunchedEffect(isPlaying, currentHopStep, powerCycle.size, playbackSpeedMs) {
        if (isPlaying) {
            while (isPlaying && currentHopStep < powerCycle.size - 1) {
                delay(playbackSpeedMs)
                currentHopStep++
            }
            if (currentHopStep >= powerCycle.size - 1) {
                isPlaying = false
            }
        }
    }

    // Reset step when p or g changes
    LaunchedEffect(safeP, safeG) {
        currentHopStep = 0
        isPlaying = false
    }

    // Colors
    val cardBg = if (isDark) Color(0xFF1E222D) else Color(0xFFF8FAFC)
    val borderColor = if (isDark) Color(0xFF334155) else Color(0xFFE2E8F0)
    val textColor = if (isDark) Color(0xFFF1F5F9) else Color(0xFF0F172A)
    val primaryAccent = if (isDark) Color(0xFFA855F7) else Color(0xFF9333EA) // Purple/Violet
    val generatorGold = if (isDark) Color(0xFFFBBF24) else Color(0xFFD97706) // Amber/Gold
    val emeraldSuccess = if (isDark) Color(0xFF34D399) else Color(0xFF059669) // Emerald
    val coralWarning = if (isDark) Color(0xFFF87171) else Color(0xFFDC2626) // Red/Coral

    Card(
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = BorderStroke(1.dp, borderColor),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header with badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = CircleShape,
                        color = primaryAccent.copy(alpha = 0.15f),
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.AllInclusive,
                                contentDescription = null,
                                tint = primaryAccent,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Multiplicative Orbit & Discrete Log",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(14, fontSizePref),
                            color = textColor
                        )
                        Text(
                            text = "Circular Power Dial & Cryptographic Trajectories",
                            fontSize = getScaledSp(9, fontSizePref),
                            color = textColor.copy(alpha = 0.65f)
                        )
                    }
                }

                // Generator Status Badge
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (isPrimitiveRoot) emeraldSuccess.copy(alpha = 0.18f) else coralWarning.copy(alpha = 0.18f),
                    border = BorderStroke(1.dp, if (isPrimitiveRoot) emeraldSuccess else coralWarning)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (isPrimitiveRoot) Icons.Default.CheckCircle else Icons.Default.Warning,
                            contentDescription = null,
                            tint = if (isPrimitiveRoot) emeraldSuccess else coralWarning,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (isPrimitiveRoot) "Primitive Root (Full Generator)" else "Subgroup (Order $order/${safeP - 1})",
                            fontSize = getScaledSp(9, fontSizePref),
                            fontWeight = FontWeight.Bold,
                            color = if (isPrimitiveRoot) emeraldSuccess else coralWarning
                        )
                    }
                }
            }

            // 1. Parameter Selectors (Prime p and Base g)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                // Modulus Selector
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "1. Choose Modulus Prime (p):",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = textColor.copy(alpha = 0.8f)
                    )
                    TextButton(
                        onClick = { showCustomInput = !showCustomInput },
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp),
                        modifier = Modifier.height(24.dp)
                    ) {
                        Text(
                            text = if (showCustomInput) "Presets" else "Custom Prime",
                            fontSize = getScaledSp(9, fontSizePref),
                            color = primaryAccent
                        )
                    }
                }

                if (!showCustomInput) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        presetPrimes.forEach { p ->
                            val isSel = (p == safeP)
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isSel) primaryAccent else (if (isDark) Color(0xFF282F3E) else Color(0xFFE2E8F0)),
                                border = BorderStroke(1.dp, if (isSel) primaryAccent else borderColor),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable {
                                        selectedP = p
                                        selectedG = 2L.coerceAtMost(p - 1)
                                    }
                            ) {
                                Text(
                                    text = "p = $p",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(10, fontSizePref),
                                    color = if (isSel) Color.White else textColor,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = customPInput,
                            onValueChange = { input ->
                                if (input.all { it.isDigit() } && input.length <= 2) {
                                    customPInput = input
                                    val parsed = input.toLongOrNull()
                                    if (parsed != null && parsed in 3..43) {
                                        selectedP = parsed
                                        selectedG = 2L.coerceAtMost(parsed - 1)
                                    }
                                }
                            },
                            label = { Text("Prime p (3..43)", fontSize = 10.sp) },
                            trailingIcon = {
                                if (customPInput.isNotEmpty()) {
                                    IconButton(onClick = { customPInput = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = "Clear prime p", modifier = Modifier.size(16.dp))
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                        )
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isPrime) emeraldSuccess.copy(alpha = 0.15f) else coralWarning.copy(alpha = 0.15f),
                            border = BorderStroke(1.dp, if (isPrime) emeraldSuccess else coralWarning),
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            Text(
                                text = if (isPrime) "Valid Prime" else "Composite (Sub-optimal)",
                                fontSize = getScaledSp(9, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = if (isPrime) emeraldSuccess else coralWarning,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                // Generator Candidate Selector
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "2. Select Base Candidate (g mod $safeP):",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = textColor.copy(alpha = 0.8f)
                    )
                    if (isPrime) {
                        Text(
                            text = "Found ${allPrimitiveRoots.size} Primitive Roots (φ(${safeP - 1}) = $totientPMinus1)",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(9, fontSizePref),
                            color = generatorGold
                        )
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    for (g in 2L until safeP) {
                        val isRoot = allPrimitiveRoots.contains(g)
                        val isSel = (g == safeG)
                        val btnBg = when {
                            isSel -> primaryAccent
                            isRoot -> (if (isDark) Color(0xFF332910) else Color(0xFFFEF3C7))
                            else -> (if (isDark) Color(0xFF282F3E) else Color(0xFFE2E8F0))
                        }
                        val btnBorder = when {
                            isSel -> primaryAccent
                            isRoot -> generatorGold
                            else -> borderColor
                        }

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = btnBg,
                            border = BorderStroke(1.dp, btnBorder),
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { selectedG = g }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "g = $g",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(10, fontSizePref),
                                    color = if (isSel) Color.White else (if (isRoot) (if (isDark) generatorGold else Color(0xFFB45309)) else textColor)
                                )
                                if (isRoot) {
                                    Spacer(modifier = Modifier.width(3.dp))
                                    Text(
                                        text = "★",
                                        fontSize = getScaledSp(10, fontSizePref),
                                        color = if (isSel) Color.White else generatorGold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // View Mode Switcher (Orbit Wheel, Discrete Log Grid, Power Steps)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (isDark) Color(0xFF161A23) else Color(0xFFE2E8F0))
                    .padding(3.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                val tabs = listOf(
                    Triple(0, "Circular Orbit Wheel", Icons.Default.AllInclusive),
                    Triple(1, "Discrete Log Grid", Icons.Default.GridOn),
                    Triple(2, "Power Steps Table", Icons.Default.FormatListNumbered)
                )

                tabs.forEach { (tabIdx, tabTitle, tabIcon) ->
                    val isTabSel = (visualMode == tabIdx)
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (isTabSel) primaryAccent else Color.Transparent,
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { visualMode = tabIdx }
                            .padding(vertical = 6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = tabIcon,
                                contentDescription = null,
                                tint = if (isTabSel) Color.White else textColor.copy(alpha = 0.6f),
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = tabTitle,
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(9, fontSizePref),
                                color = if (isTabSel) Color.White else textColor.copy(alpha = 0.7f),
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            // Visualizer View
            when (visualMode) {
                0 -> {
                    // CIRCULAR ORBIT WHEEL CANVAS
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // The Canvas Wheel
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (isDark) Color(0xFF131720) else Color(0xFFF1F5F9))
                                .border(1.dp, borderColor, RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularOrbitCanvas(
                                modulus = safeP.toInt(),
                                baseG = safeG.toInt(),
                                powerCycle = powerCycle,
                                currentHopStep = currentHopStep,
                                targetH = safeH.toInt(),
                                isDark = isDark,
                                isPrimitiveRoot = isPrimitiveRoot,
                                fontSizePref = fontSizePref,
                                modifier = Modifier.fillMaxSize()
                            )
                        }

                        // Current Step Details Banner
                        val currentHopInfo = powerCycle.getOrNull(currentHopStep)
                        if (currentHopInfo != null) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (isDark) Color(0xFF282F3E) else Color(0xFFE2E8F0),
                                border = BorderStroke(1.dp, primaryAccent.copy(alpha = 0.5f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Text(
                                            text = "Active Hop: Step k = ${currentHopInfo.first}",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = getScaledSp(10, fontSizePref),
                                            color = primaryAccent
                                        )
                                        Text(
                                            text = "$safeG^${currentHopInfo.first} ≡ ${currentHopInfo.second} (mod $safeP)",
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = getScaledSp(12, fontSizePref),
                                            color = textColor
                                        )
                                    }

                                    Column(horizontalAlignment = Alignment.End) {
                                        Text(
                                            text = "Residues Visited: ${visitedResidues.size} / ${safeP - 1}",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = getScaledSp(9, fontSizePref),
                                            color = if (visitedResidues.size.toLong() == safeP - 1) emeraldSuccess else generatorGold
                                        )
                                        Text(
                                            text = if (currentHopInfo.second == 1L && currentHopInfo.first > 0) "Loop closed at 1" else "Hopping...",
                                            fontSize = getScaledSp(9, fontSizePref),
                                            color = textColor.copy(alpha = 0.6f)
                                        )
                                    }
                                }
                            }
                        }

                        // Playback & Animation Controls
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Step Back
                            IconButton(
                                onClick = {
                                    isPlaying = false
                                    if (currentHopStep > 0) currentHopStep--
                                },
                                enabled = currentHopStep > 0,
                                modifier = Modifier.testTag("step_back_button")
                            ) {
                                Icon(Icons.Default.SkipPrevious, contentDescription = "Step Back", tint = textColor)
                            }

                            // Play / Pause
                            Button(
                                onClick = { isPlaying = !isPlaying },
                                colors = ButtonDefaults.buttonColors(containerColor = primaryAccent),
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                                modifier = Modifier.testTag("play_pause_button")
                            ) {
                                Icon(
                                    imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isPlaying) "Pause" else "Auto Hop",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(10, fontSizePref),
                                    color = Color.White
                                )
                            }

                            // Step Forward
                            IconButton(
                                onClick = {
                                    isPlaying = false
                                    if (currentHopStep < powerCycle.size - 1) currentHopStep++
                                },
                                enabled = currentHopStep < powerCycle.size - 1,
                                modifier = Modifier.testTag("step_forward_button")
                            ) {
                                Icon(Icons.Default.SkipNext, contentDescription = "Step Forward", tint = textColor)
                            }

                            // Instant Solve / Complete
                            IconButton(
                                onClick = {
                                    isPlaying = false
                                    currentHopStep = powerCycle.size - 1
                                },
                                modifier = Modifier.testTag("instant_solve_button")
                            ) {
                                Icon(Icons.Default.DoneAll, contentDescription = "Complete Cycle", tint = primaryAccent)
                            }

                            // Reset
                            IconButton(
                                onClick = {
                                    isPlaying = false
                                    currentHopStep = 0
                                },
                                modifier = Modifier.testTag("reset_button")
                            ) {
                                Icon(Icons.Default.Refresh, contentDescription = "Reset", tint = textColor.copy(alpha = 0.7f))
                            }
                        }

                        // Speed Chips
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "Speed: ",
                                fontSize = getScaledSp(9, fontSizePref),
                                color = textColor.copy(alpha = 0.6f)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            val speedOptions = listOf(Pair("0.5x", 1200L), Pair("1x", 700L), Pair("2x", 350L), Pair("4x", 150L))
                            speedOptions.forEach { (lbl, spd) ->
                                val isCur = (playbackSpeedMs == spd)
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = if (isCur) primaryAccent.copy(alpha = 0.25f) else Color.Transparent,
                                    border = BorderStroke(1.dp, if (isCur) primaryAccent else borderColor),
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .clickable { playbackSpeedMs = spd }
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = lbl,
                                        fontSize = getScaledSp(9, fontSizePref),
                                        fontWeight = FontWeight.Bold,
                                        color = if (isCur) primaryAccent else textColor.copy(alpha = 0.7f)
                                    )
                                }
                                Spacer(modifier = Modifier.width(4.dp))
                            }
                        }
                    }
                }

                1 -> {
                    // DISCRETE LOGARITHM GRID TABLE
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "🔑 Discrete Log Lookup Table: Base $safeG mod $safeP",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(11, fontSizePref),
                            color = primaryAccent
                        )
                        Text(
                            text = "For each target remainder h ∈ {1, 2, ..., ${safeP - 1}}, find exponent x such that $safeG^x ≡ h (mod $safeP). Tap any tile to select target h for visualization!",
                            fontSize = getScaledSp(10, fontSizePref),
                            color = textColor.copy(alpha = 0.7f),
                            lineHeight = 14.sp
                        )

                        LazyVerticalGrid(
                            columns = GridCells.Adaptive(minSize = 65.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 280.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            items((1L until safeP).toList()) { h ->
                                val logVal = MathUtils.findDiscreteLog(safeG, h, safeP)
                                val isSelected = (h == safeH)
                                val hasLog = (logVal != null)

                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = when {
                                        isSelected -> primaryAccent
                                        hasLog -> (if (isDark) Color(0xFF1E2E24) else Color(0xFFECFDF5))
                                        else -> (if (isDark) Color(0xFF2C1A1D) else Color(0xFFFEF2F2))
                                    },
                                    border = BorderStroke(
                                        1.dp,
                                        when {
                                            isSelected -> Color.White
                                            hasLog -> (if (isDark) emeraldSuccess else Color(0xFFA7F3D0))
                                            else -> (if (isDark) coralWarning else Color(0xFFFECACA))
                                        }
                                    ),
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable { targetH = h }
                                ) {
                                    Column(
                                        modifier = Modifier.padding(6.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = "h = $h",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = getScaledSp(10, fontSizePref),
                                            color = if (isSelected) Color.White else textColor
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = if (hasLog) "x = $logVal" else "No Log",
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = getScaledSp(9, fontSizePref),
                                            color = if (isSelected) Color.White else (if (hasLog) emeraldSuccess else coralWarning)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                2 -> {
                    // POWER STEPS DETAILED BREAKDOWN
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "📜 Step-by-Step Exponential Orbit Sequence",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(11, fontSizePref),
                            color = primaryAccent
                        )

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (isDark) Color(0xFF131720) else Color(0xFFF1F5F9),
                            border = BorderStroke(1.dp, borderColor),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 260.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .padding(12.dp)
                                    .verticalScroll(rememberScrollState()),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                powerCycle.forEach { (k, r) ->
                                    val isCurrent = (k == currentHopStep)
                                    val isTarget = (r == safeH)

                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = if (isCurrent) primaryAccent.copy(alpha = 0.2f) else Color.Transparent,
                                        border = if (isCurrent) BorderStroke(1.dp, primaryAccent) else null,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    text = "Hop $k:",
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = getScaledSp(10, fontSizePref),
                                                    color = if (isCurrent) primaryAccent else textColor.copy(alpha = 0.7f)
                                                )
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Text(
                                                    text = "$safeG^$k ≡ $r (mod $safeP)",
                                                    fontFamily = FontFamily.Monospace,
                                                    fontWeight = FontWeight.SemiBold,
                                                    fontSize = getScaledSp(10, fontSizePref),
                                                    color = textColor
                                                )
                                            }

                                            if (isTarget) {
                                                Surface(
                                                    shape = RoundedCornerShape(4.dp),
                                                    color = generatorGold.copy(alpha = 0.2f),
                                                    border = BorderStroke(1.dp, generatorGold)
                                                ) {
                                                    Text(
                                                        text = "Target h = $safeH",
                                                        fontSize = getScaledSp(8, fontSizePref),
                                                        fontWeight = FontWeight.Bold,
                                                        color = generatorGold,
                                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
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

            // 3. Target Discrete Logarithm Investigation Card
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isDark) Color(0xFF1A1F2C) else Color(0xFFF1F5F9),
                border = BorderStroke(1.dp, borderColor),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = generatorGold,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "🎯 Discrete Logarithm Puzzle: Solve for x",
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(11, fontSizePref),
                                color = generatorGold
                            )
                        }

                        // Target Selector
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Target h = ",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = textColor.copy(alpha = 0.7f)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = primaryAccent.copy(alpha = 0.15f),
                                border = BorderStroke(1.dp, primaryAccent),
                                modifier = Modifier.clickable {
                                    // Cycle target h
                                    targetH = if (targetH >= safeP - 1) 1L else targetH + 1
                                }
                            ) {
                                Text(
                                    text = "$safeH ▾",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(10, fontSizePref),
                                    color = primaryAccent,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }

                    Text(
                        text = "Equation: $safeG^x ≡ $safeH (mod $safeP)",
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(11, fontSizePref),
                        color = textColor
                    )

                    if (discreteLogAns != null) {
                        Text(
                            text = "🏆 Solution Found: x = $discreteLogAns, because $safeG^$discreteLogAns = ${(1..discreteLogAns).fold(1L) { acc, _ -> acc * safeG }} ≡ $safeH (mod $safeP).\nIn group theory: dlog_$safeG($safeH) = $discreteLogAns (mod ${safeP - 1}).",
                            fontSize = getScaledSp(10, fontSizePref),
                            color = emeraldSuccess,
                            lineHeight = 14.sp
                        )
                    } else {
                        Text(
                            text = "❌ No Discrete Logarithm Exists: Base g = $safeG generates a subgroup of order $order (only visiting {${powerCycle.map { it.second }.toSet().sorted().joinToString(", ")}}). Target h = $safeH is outside this orbit and cannot be reached.",
                            fontSize = getScaledSp(10, fontSizePref),
                            color = coralWarning,
                            lineHeight = 14.sp
                        )
                    }
                }
            }

            // 4. Pedagogical Takeaways
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (isDark) Color(0xFF171B24) else Color(0xFFF8FAFC),
                border = BorderStroke(1.dp, borderColor),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "💡 Number Theory Insights:",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = primaryAccent
                    )
                    Text(
                        text = "• Primitive Roots are generators: If ord_p(g) = p - 1, then powers of g visit every single non-zero residue before looping back.\n" +
                               "• Exact Primitive Roots Count: For prime p, there are always exactly φ(p - 1) primitive roots.\n" +
                               "• One-Way Trapdoor: Computing g^x mod p takes milliseconds with Fast Exponentiation, but reversing it (finding x from h) requires searching modular cycles—the bedrock of Diffie-Hellman & RSA cryptography.",
                        fontSize = getScaledSp(9, fontSizePref),
                        color = textColor.copy(alpha = 0.75f),
                        lineHeight = 13.sp
                    )
                }
            }
        }
    }
}

/**
 * 2D Circular Orbit Wheel Canvas.
 * Renders:
 * - A circular dial with nodes representing 1..p-1
 * - Directional arrow chords showing the exponential trajectory from 1 -> g^1 -> g^2 -> ...
 * - Color-coded glowing highlights for visited nodes, current node, and target h
 */
@Composable
private fun CircularOrbitCanvas(
    modulus: Int,
    baseG: Int,
    powerCycle: List<Pair<Int, Long>>,
    currentHopStep: Int,
    targetH: Int,
    isDark: Boolean,
    isPrimitiveRoot: Boolean,
    fontSizePref: String,
    modifier: Modifier = Modifier
) {
    val textColor = if (isDark) Color.White else Color.Black
    val dialRingColor = if (isDark) Color(0xFF334155) else Color(0xFFCBD5E1)
    val primaryColor = if (isDark) Color(0xFFA855F7) else Color(0xFF9333EA)
    val emeraldColor = if (isDark) Color(0xFF34D399) else Color(0xFF059669)
    val goldColor = if (isDark) Color(0xFFFBBF24) else Color(0xFFD97706)
    val unvisitedNodeBg = if (isDark) Color(0xFF1E293B) else Color(0xFFE2E8F0)
    val unvisitedNodeText = if (isDark) Color(0xFF94A3B8) else Color(0xFF64748B)

    // Animated pulse for current node
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseRadius by infiniteTransition.animateFloat(
        initialValue = 18f,
        targetValue = 26f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseRadius"
    )

    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height
        val center = Offset(width / 2f, height / 2f)
        val radius = min(width, height) / 2f - 40.dp.toPx()

        if (radius <= 0f || modulus <= 1) return@Canvas

        val nodeCount = modulus - 1

        // Map each residue r ∈ 1..p-1 to its angle on the circle
        // 1 is placed at -90° (12 o'clock), and residues are evenly spaced clockwise
        fun getAngleForResidue(r: Int): Double {
            val index = (r - 1).coerceIn(0, nodeCount - 1)
            return -Math.PI / 2.0 + (index * 2.0 * Math.PI / nodeCount)
        }

        fun getPosForResidue(r: Int): Offset {
            val angle = getAngleForResidue(r)
            return Offset(
                center.x + (radius * cos(angle)).toFloat(),
                center.y + (radius * sin(angle)).toFloat()
            )
        }

        // 1. Draw outer reference orbit circle
        drawCircle(
            color = dialRingColor.copy(alpha = 0.4f),
            radius = radius,
            center = center,
            style = Stroke(width = 1.5.dp.toPx())
        )

        // 2. Draw Trajectory Chords up to currentHopStep
        val activeSteps = powerCycle.take((currentHopStep + 1).coerceAtMost(powerCycle.size))
        for (i in 0 until activeSteps.size - 1) {
            val fromResidue = activeSteps[i].second.toInt()
            val toResidue = activeSteps[i + 1].second.toInt()

            val fromPos = getPosForResidue(fromResidue)
            val toPos = getPosForResidue(toResidue)

            val hopFraction = (i + 1).toFloat() / powerCycle.size.toFloat()
            val chordColor = if (isPrimitiveRoot) {
                lerpColor(primaryColor, emeraldColor, hopFraction)
            } else {
                primaryColor.copy(alpha = 0.75f)
            }

            // Draw line / chord
            drawLine(
                color = chordColor.copy(alpha = 0.85f),
                start = fromPos,
                end = toPos,
                strokeWidth = 2.dp.toPx(),
                cap = StrokeCap.Round
            )

            // Draw small directional arrowhead near 65% of the path
            val arrowMid = Offset(
                fromPos.x + (toPos.x - fromPos.x) * 0.65f,
                fromPos.y + (toPos.y - fromPos.y) * 0.65f
            )
            val angle = atan2(toPos.y - fromPos.y, toPos.x - fromPos.x)
            val arrowSize = 7.dp.toPx()
            val arrowAngle = Math.PI / 6.0

            val p1 = Offset(
                arrowMid.x - arrowSize * cos(angle - arrowAngle).toFloat(),
                arrowMid.y - arrowSize * sin(angle - arrowAngle).toFloat()
            )
            val p2 = Offset(
                arrowMid.x - arrowSize * cos(angle + arrowAngle).toFloat(),
                arrowMid.y - arrowSize * sin(angle + arrowAngle).toFloat()
            )

            val arrowPath = Path().apply {
                moveTo(arrowMid.x, arrowMid.y)
                lineTo(p1.x, p1.y)
                lineTo(p2.x, p2.y)
                close()
            }
            drawPath(arrowPath, color = chordColor)
        }

        // 3. Draw Nodes (1 to p-1)
        val visitedSet = activeSteps.map { it.second.toInt() }.toSet()
        val currentResidue = activeSteps.lastOrNull()?.second?.toInt() ?: 1

        drawIntoCanvas { canvas ->
            val nativePaint = Paint().apply {
                isAntiAlias = true
                textAlign = Paint.Align.CENTER
                textSize = 11.sp.toPx()
                typeface = Typeface.DEFAULT_BOLD
            }

            for (r in 1..nodeCount) {
                val pos = getPosForResidue(r)
                val isVisited = visitedSet.contains(r)
                val isCurrent = (r == currentResidue)
                val isTarget = (r == targetH)

                val nodeRadius = 14.dp.toPx()

                // If target h, draw special halo
                if (isTarget) {
                    drawCircle(
                        color = goldColor.copy(alpha = 0.35f),
                        radius = nodeRadius + 6.dp.toPx(),
                        center = pos,
                        style = Stroke(width = 2.dp.toPx())
                    )
                }

                // If current node, draw pulse
                if (isCurrent) {
                    drawCircle(
                        color = primaryColor.copy(alpha = 0.3f),
                        radius = pulseRadius.dp.toPx(),
                        center = pos
                    )
                }

                // Node Body
                val nodeColor = when {
                    isCurrent -> primaryColor
                    isVisited -> (if (isPrimitiveRoot) emeraldColor else primaryColor.copy(alpha = 0.8f))
                    else -> unvisitedNodeBg
                }

                drawCircle(
                    color = nodeColor,
                    radius = nodeRadius,
                    center = pos
                )

                drawCircle(
                    color = if (isCurrent || isVisited) Color.White.copy(alpha = 0.6f) else dialRingColor,
                    radius = nodeRadius,
                    center = pos,
                    style = Stroke(width = 1.2.dp.toPx())
                )

                // Draw residue label text
                nativePaint.color = if (isVisited || isCurrent) Color.White.toArgb() else unvisitedNodeText.toArgb()
                val bounds = Rect()
                val label = r.toString()
                nativePaint.getTextBounds(label, 0, label.length, bounds)
                val textY = pos.y + (bounds.height() / 2f)
                canvas.nativeCanvas.drawText(label, pos.x, textY, nativePaint)

                // If node is 1 (starting origin), draw small "g⁰=1" tag above it
                if (r == 1) {
                    val tagPaint = Paint().apply {
                        isAntiAlias = true
                        textAlign = Paint.Align.CENTER
                        textSize = 8.sp.toPx()
                        color = (if (isDark) Color(0xFFA7F3D0) else Color(0xFF047857)).toArgb()
                        typeface = Typeface.DEFAULT_BOLD
                    }
                    canvas.nativeCanvas.drawText("Start (1)", pos.x, pos.y - nodeRadius - 4.dp.toPx(), tagPaint)
                }
            }
        }
    }
}

// Helper linear color interpolation
private fun lerpColor(c1: Color, c2: Color, fraction: Float): Color {
    val f = fraction.coerceIn(0f, 1f)
    return Color(
        red = c1.red + (c2.red - c1.red) * f,
        green = c1.green + (c2.green - c1.green) * f,
        blue = c1.blue + (c2.blue - c1.blue) * f,
        alpha = c1.alpha + (c2.alpha - c1.alpha) * f
    )
}
