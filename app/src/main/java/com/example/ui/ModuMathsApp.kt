package com.example.ui

import android.content.Intent
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.animation.core.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.*
import com.example.utils.*
import com.example.ui.components.CaesarCipherWheelVisualizer
import com.example.ui.components.SieveOfEratosthenesVisualizer
import com.example.ui.components.AnimatedFactorizationVisualizer
import com.example.ui.components.PrimitiveRootsVisualizer
import com.example.ui.components.CRTSynchronizerVisualizer
import com.example.ui.components.EuclideanTilingVisualizer
import com.example.ui.components.RSAPipelineVisualizer
import com.example.ui.components.EulerTotientVennVisualizer
import com.example.ui.components.LatticeWalkerVisualizer
import com.example.ui.components.AffineCipherVisualizer
import com.example.ui.components.ModularClockVisualizer
import com.example.ui.components.ModularClockMode
import com.example.viewModel.MainViewModel


data class ModuMathsTheme(
    val name: String,
    val isDark: Boolean,
    val background: Color,
    val surface: Color,
    val onBackground: Color,
    val onSurface: Color,
    val primary: Color,
    val accentSecondary: Color,
    val glassBg: Color,
    val glassBorder: Color,
    val neubrutalistShadow: Color
)

object ModuMathsThemeSelector {
    fun getTheme(themeName: String, isDark: Boolean): ModuMathsTheme {
        return when (themeName) {
            "Cosmic Dusk" -> {
                if (isDark) {
                    ModuMathsTheme(
                        name = "Cosmic Dusk",
                        isDark = true,
                        background = Color(0xFF0D0B14),
                        surface = Color(0xFF1C1826),
                        onBackground = Color(0xFFFFFFFF),
                        onSurface = Color(0xFFFFFFFF),
                        primary = Color(0xFF00E5FF),
                        accentSecondary = Color(0xFF7C4DFF),
                        glassBg = Color(0xB11C1826),
                        glassBorder = Color(0x3300E5FF),
                        neubrutalistShadow = Color(0xFF050308)
                    )
                } else {
                    ModuMathsTheme(
                        name = "Cosmic Dusk",
                        isDark = false,
                        background = Color(0xFFF3F0FA),
                        surface = Color(0xFFFFFFFF),
                        onBackground = Color(0xFF000000),
                        onSurface = Color(0xFF000000),
                        primary = Color(0xFF7C4DFF),
                        accentSecondary = Color(0xFF00B0FF),
                        glassBg = Color(0xCCFFFFFF),
                        glassBorder = Color(0x1D7C4DFF),
                        neubrutalistShadow = Color(0xFF1A1829)
                    )
                }
            }
            "Sage Garden" -> {
                if (isDark) {
                    ModuMathsTheme(
                        name = "Sage Garden",
                        isDark = true,
                        background = Color(0xFF0C100D),
                        surface = Color(0xFF121814),
                        onBackground = Color(0xFFFFFFFF),
                        onSurface = Color(0xFFFFFFFF),
                        primary = Color(0xFF81C784),
                        accentSecondary = Color(0xFF2E7D32),
                        glassBg = Color(0xB1121814),
                        glassBorder = Color(0x3381C784),
                        neubrutalistShadow = Color(0xFF050806)
                    )
                } else {
                    ModuMathsTheme(
                        name = "Sage Garden",
                        isDark = false,
                        background = Color(0xFFF1F6F2),
                        surface = Color(0xFFFFFFFF),
                        onBackground = Color(0xFF000000),
                        onSurface = Color(0xFF000000),
                        primary = Color(0xFF2E7D32),
                        accentSecondary = Color(0xFF4CAF50),
                        glassBg = Color(0xCCE8F5E9),
                        glassBorder = Color(0x1C2E7D32),
                        neubrutalistShadow = Color(0xFF121412)
                    )
                }
            }
            "Ocean Breeze" -> {
                if (isDark) {
                    ModuMathsTheme(
                        name = "Ocean Breeze",
                        isDark = true,
                        background = Color(0xFF0B1015),
                        surface = Color(0xFF141A22),
                        onBackground = Color(0xFFFFFFFF),
                        onSurface = Color(0xFFFFFFFF),
                        primary = Color(0xFF29B6F6),
                        accentSecondary = Color(0xFF0288D1),
                        glassBg = Color(0xB1141A22),
                        glassBorder = Color(0x3329B6F6),
                        neubrutalistShadow = Color(0xFF050709)
                    )
                } else {
                    ModuMathsTheme(
                        name = "Ocean Breeze",
                        isDark = false,
                        background = Color(0xFFF0F4F8),
                        surface = Color(0xFFFFFFFF),
                        onBackground = Color(0xFF000000),
                        onSurface = Color(0xFF000000),
                        primary = Color(0xFF0288D1),
                        accentSecondary = Color(0xFF29B6F6),
                        glassBg = Color(0xCCEBF3F9),
                        glassBorder = Color(0x1A0288D1),
                        neubrutalistShadow = Color(0xFF10141A)
                    )
                }
            }
            else -> { // "Frosted Glass" default
                if (isDark) {
                    ModuMathsTheme(
                        name = "Frosted Glass",
                        isDark = true,
                        background = Color(0xFF16100E),
                        surface = Color(0xFF231A18),
                        onBackground = Color(0xFFFFFFFF),
                        onSurface = Color(0xFFFFFFFF),
                        primary = Color(0xFFDF573C),
                        accentSecondary = Color(0xFFF25C3E),
                        glassBg = Color(0xB1231A18),
                        glassBorder = Color(0x33FFFFFF),
                        neubrutalistShadow = Color(0xFF0D0A09)
                    )
                } else {
                    ModuMathsTheme(
                        name = "Frosted Glass",
                        isDark = false,
                        background = Color(0xFFFDF8F6),
                        surface = Color(0xFFFFFFFF),
                        onBackground = Color(0xFF000000),
                        onSurface = Color(0xFF000000),
                        primary = Color(0xFFF25C3E),
                        accentSecondary = Color(0xFFDF573C),
                        glassBg = Color(0xCCFFFFFF),
                        glassBorder = Color(0x1B000000),
                        neubrutalistShadow = Color(0xFF000000)
                    )
                }
            }
        }
    }
}

@Composable
fun SectionClearAllButton(
    onClear: () -> Unit,
    label: String = "Clear All Inputs",
    fontSizePref: String = "Medium",
    modifier: Modifier = Modifier
) {
    FilledTonalButton(
        onClick = onClear,
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = Color(0xFFEF5350).copy(alpha = 0.18f),
            contentColor = Color(0xFFE53935)
        ),
        shape = RoundedCornerShape(8.dp),
        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
        modifier = modifier.height(32.dp).testTag("clear_section_inputs_btn")
    ) {
        Icon(
            imageVector = Icons.Default.DeleteSweep,
            contentDescription = label,
            modifier = Modifier.size(14.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = label,
            fontSize = getScaledSp(9, fontSizePref),
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ModuleCompletionRing(
    passedCount: Int,
    totalCount: Int,
    textColor: Color,
    activeTheme: ModuMathsTheme,
    fontSizePref: String
) {
    val targetPercentage = if (totalCount > 0) (passedCount.toFloat() / totalCount) else 0f
    
    val animatedProgress by animateFloatAsState(
        targetValue = targetPercentage,
        animationSpec = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
        label = "completion_ring"
    )

    Surface(
        color = activeTheme.surface,
        border = BorderStroke(1.dp, activeTheme.glassBorder),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("completion_ring_card")
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(90.dp)
            ) {
                Canvas(modifier = Modifier.size(80.dp).testTag("ring_canvas")) {
                    val strokeWidth = 8.dp.toPx()
                    drawCircle(
                        color = if (activeTheme.isDark) Color(0xFF2E2421) else Color(0xFFF0EAE8),
                        radius = size.width / 2f - strokeWidth / 2f,
                        style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                    )
                    drawArc(
                        color = activeTheme.primary,
                        startAngle = -90f,
                        sweepAngle = animatedProgress * 360f,
                        useCenter = false,
                        topLeft = Offset(strokeWidth / 2f, strokeWidth / 2f),
                        size = Size(size.width - strokeWidth, size.height - strokeWidth),
                        style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${(targetPercentage * 100).toInt()}%",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = getScaledSp(16, fontSizePref),
                        color = textColor
                    )
                    Text(
                        text = "DONE",
                        fontSize = getScaledSp(8, fontSizePref),
                        color = textColor.copy(alpha = 0.6f),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Overall Math Mastery",
                    fontWeight = FontWeight.Bold,
                    color = textColor,
                    fontSize = getScaledSp(14, fontSizePref)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "You have mastered $passedCount out of $totalCount syllabus units. Aim for high scores to fully power your data protection radar!",
                    color = textColor.copy(alpha = 0.7f),
                    fontSize = getScaledSp(11, fontSizePref)
                )
            }
        }
    }
}

@Composable
fun PerformanceRadarChart(
    unitScores: List<Int>,
    unitsTitles: List<String>,
    textColor: Color,
    activeTheme: ModuMathsTheme,
    fontSizePref: String
) {
    val scores = (1..unitsTitles.size).map { unitNum ->
        unitScores.getOrNull(unitNum) ?: 0
    }
    
    val animatedScores = scores.map { score ->
        animateFloatAsState(
            targetValue = score.toFloat() / 100f,
            animationSpec = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            label = "radar_score"
        )
    }

    Surface(
        color = activeTheme.surface,
        border = BorderStroke(1.dp, activeTheme.glassBorder),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("performance_radar_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Performance Radar",
                fontWeight = FontWeight.Bold,
                color = textColor,
                fontSize = getScaledSp(14, fontSizePref),
                modifier = Modifier.align(Alignment.Start)
            )
            Text(
                text = "Your score strength across 10 mathematical dimensions",
                fontSize = getScaledSp(11, fontSizePref),
                color = textColor.copy(alpha = 0.6f),
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier
                        .size(200.dp)
                        .testTag("radar_canvas")
                ) {
                    val radius = size.width * 0.42f
                    val centerX = size.width / 2f
                    val centerY = size.height / 2f
                    val numAxes = 10
                    val angleStep = (2 * Math.PI / numAxes).toFloat()

                    // Web concentric rings at 25%, 50%, 75%, 100%
                    val gridLevels = listOf(0.25f, 0.5f, 0.75f, 1.0f)
                    gridLevels.forEach { level ->
                        val path = Path()
                        for (i in 0 until numAxes) {
                            val angle = i * angleStep - Math.PI.toFloat() / 2f
                            val x = centerX + radius * level * kotlin.math.cos(angle)
                            val y = centerY + radius * level * kotlin.math.sin(angle)
                            if (i == 0) {
                                path.moveTo(x, y)
                            } else {
                                path.lineTo(x, y)
                            }
                        }
                        path.close()
                        drawPath(
                            path = path,
                            color = textColor.copy(alpha = 0.12f),
                            style = Stroke(width = 1.dp.toPx())
                        )
                    }

                    // Axial spokes & labels
                    for (i in 0 until numAxes) {
                        val angle = i * angleStep - Math.PI.toFloat() / 2f
                        val outerX = centerX + radius * kotlin.math.cos(angle)
                        val outerY = centerY + radius * kotlin.math.sin(angle)
                        
                        drawLine(
                            color = textColor.copy(alpha = 0.15f),
                            start = Offset(centerX, centerY),
                            end = Offset(outerX, outerY),
                            strokeWidth = 1.dp.toPx()
                        )

                        val labelRadius = radius + 14.dp.toPx()
                        val labelX = centerX + labelRadius * kotlin.math.cos(angle)
                        val labelY = centerY + labelRadius * kotlin.math.sin(angle)
                        
                        val labelText = "U${i + 1}"
                        val paint = android.graphics.Paint().apply {
                            color = textColor.toArgb()
                            textSize = 8.dp.toPx()
                            textAlign = android.graphics.Paint.Align.CENTER
                            isAntiAlias = true
                            typeface = android.graphics.Typeface.DEFAULT_BOLD
                        }
                        
                        drawContext.canvas.nativeCanvas.drawText(
                            labelText,
                            labelX,
                            labelY + 3.dp.toPx(),
                            paint
                        )
                    }

                    // Polygon region of scores
                    val scorePath = Path()
                    var hasPoints = false
                    for (i in 0 until numAxes) {
                        val pct = animatedScores[i].value
                        val angle = i * angleStep - Math.PI.toFloat() / 2f
                        val x = centerX + radius * pct * kotlin.math.cos(angle)
                        val y = centerY + radius * pct * kotlin.math.sin(angle)
                        
                        if (i == 0) {
                            scorePath.moveTo(x, y)
                        } else {
                            scorePath.lineTo(x, y)
                        }
                        hasPoints = true
                    }
                    if (hasPoints) {
                        scorePath.close()
                        drawPath(
                            path = scorePath,
                            color = activeTheme.primary.copy(alpha = 0.25f)
                        )
                        drawPath(
                            path = scorePath,
                            color = activeTheme.primary,
                            style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
                        )

                        for (i in 0 until numAxes) {
                            val pct = animatedScores[i].value
                            val angle = i * angleStep - Math.PI.toFloat() / 2f
                            val x = centerX + radius * pct * kotlin.math.cos(angle)
                            val y = centerY + radius * pct * kotlin.math.sin(angle)
                            
                            drawCircle(
                                color = activeTheme.primary,
                                radius = 3.5.dp.toPx(),
                                center = Offset(x, y)
                            )
                            drawCircle(
                                color = Color.White,
                                radius = 1.5.dp.toPx(),
                                center = Offset(x, y)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Uniform grid legend
            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                for (row in 0..3) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        for (col in 0..2) {
                            val idx = row * 3 + col
                            if (idx < 10) {
                                val title = unitsTitles[idx]
                                val score = scores.getOrElse(idx) { 0 }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(6.dp)
                                            .background(
                                                color = if (score > 0) activeTheme.primary else textColor.copy(alpha = 0.2f),
                                                shape = RoundedCornerShape(3.dp)
                                            )
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "U${idx + 1}: $title",
                                        fontSize = getScaledSp(9, fontSizePref),
                                        color = textColor.copy(alpha = 0.7f),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            } else {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun getScaledSp(baseSp: Int, fontSizePreference: String): TextUnit {
    val scale = when (fontSizePreference) {
        "Small" -> 0.8f
        "Large" -> 1.3f
        else -> 1.0f
    }
    return (baseSp * scale).sp
}

@Composable
fun ModuMathsApp(viewModel: MainViewModel) {
    val context = LocalContext.current
    val progressState by viewModel.userProgress.collectAsStateWithLifecycle()
    
    val currentProgress = progressState ?: UserProgress()
    
    val isDark = currentProgress.darkMode
    val sizePref = currentProgress.fontSize

    // Listen to badge awards
    LaunchedEffect(Unit) {
        viewModel.badgeNotification.collect { (badgeName, desc) ->
            Toast.makeText(context, "🏆 Earned Badge: $badgeName\n$desc", Toast.LENGTH_LONG).show()
        }
    }

    // Dynamic theme resolving
    val selectedTheme = ModuMathsThemeSelector.getTheme(currentProgress.themeName, isDark)

    // Material 3 theme overrides that implement dynamic ModuMaths visual themes
    val themeColors = if (isDark) {
        darkColorScheme(
            background = selectedTheme.background,
            surface = selectedTheme.surface,
            onBackground = selectedTheme.onBackground,
            onSurface = selectedTheme.onSurface,
            primary = selectedTheme.primary
        )
    } else {
        lightColorScheme(
            background = selectedTheme.background,
            surface = selectedTheme.surface,
            onBackground = selectedTheme.onBackground,
            onSurface = selectedTheme.onSurface,
            primary = selectedTheme.primary
        )
    }

    MaterialTheme(colorScheme = themeColors) {
        Scaffold(
            topBar = {
                ModuMathsTopBar(currentProgress, sizePref)
            },
            bottomBar = {
                ModuMathsBottomBar(currentProgress, sizePref)
            },
            containerColor = MaterialTheme.colorScheme.background,
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                // Determine screen via in-memory tab state
                var currentTab by remember { mutableStateOf("home") }
                var activeUnitId by remember { mutableStateOf<Int?>(null) }

                LaunchedEffect(currentTab) {
                    // Back from unit screen when switching tabs
                    if (currentTab != "home_unit") {
                        activeUnitId = null
                    }
                }

                // If activeUnitId is set, show the reuseable UnitScreen
                if (activeUnitId != null) {
                    UnitScreen(
                        unitId = activeUnitId!!,
                        viewModel = viewModel,
                        fontSizePref = sizePref,
                        onBack = {
                            activeUnitId = null
                            currentTab = "home"
                        }
                    )
                } else {
                    when (currentTab) {
                        "home" -> HomeScreen(
                            progress = currentProgress,
                            fontSizePref = sizePref,
                            onUnitClick = { unitId ->
                                activeUnitId = unitId
                            }
                        )
                        "toolkit" -> ToolkitScreen(
                            viewModel = viewModel,
                            fontSizePref = sizePref,
                            activeTheme = selectedTheme,
                            isDark = isDark
                        )
                        "progress" -> ProgressScreen(
                            progress = currentProgress,
                            fontSizePref = sizePref
                        )
                        "settings" -> SettingsScreen(
                            viewModel = viewModel,
                            progress = currentProgress,
                            fontSizePref = sizePref
                        )
                    }
                }

                // Custom Tab synchronizer overlays
                var activeTabName = currentTab
                if (activeUnitId != null) activeTabName = "home_unit"

                // Wire up the bottom drawer clickers
                DisposableEffect(Unit) {
                    val hook = object : TabChangeListener {
                        override fun onTabChanged(newTab: String) {
                            if (newTab == "home") activeUnitId = null
                            currentTab = newTab
                        }
                    }
                    tabChangeListeners.add(hook)
                    onDispose {
                        tabChangeListeners.remove(hook)
                    }
                }
            }
        }
    }
}

// Simple Bottom Drawer coordination interface to bypass complex route serializations
private interface TabChangeListener {
    fun onTabChanged(newTab: String)
}
private val tabChangeListeners = mutableListOf<TabChangeListener>()

private fun changeTab(newTab: String) {
    tabChangeListeners.forEach { it.onTabChanged(newTab) }
}

@Composable
fun ModuMathsTopBar(progress: UserProgress, fontSizePref: String) {
    val isDark = progress.darkMode
    val activeTheme = ModuMathsThemeSelector.getTheme(progress.themeName, isDark)
    val textColor = activeTheme.onBackground
    val surfaceColor = activeTheme.glassBg
    val borderColor = activeTheme.glassBorder

    Surface(
        color = surfaceColor,
        border = BorderStroke(1.dp, borderColor),
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(8.dp)
            .clip(RoundedCornerShape(24.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // ModuMaths Simple, Elegant & Appealing Math Logo
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(38.dp)
                        .background(
                            brush = androidx.compose.ui.graphics.Brush.linearGradient(
                                colors = listOf(activeTheme.primary, activeTheme.accentSecondary)
                            ),
                            shape = RoundedCornerShape(10.dp)
                        )
                        .border(1.5.dp, textColor.copy(alpha = 0.3f), RoundedCornerShape(10.dp))
                ) {
                    Text(
                        text = "m≡",
                        color = Color.White,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Black,
                        fontFamily = FontFamily.Monospace,
                        style = androidx.compose.ui.text.TextStyle(
                            shadow = androidx.compose.ui.graphics.Shadow(
                                color = Color(0x66000000),
                                offset = Offset(1.5f, 1.5f),
                                blurRadius = 3f
                            )
                        )
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "ModuMath",
                        fontSize = getScaledSp(18, fontSizePref),
                        color = textColor,
                        fontWeight = FontWeight.Black,
                        fontFamily = FontFamily.SansSerif,
                        modifier = Modifier.testTag("app_title")
                    )
                    Text(
                        text = "Modular Mathematics",
                        fontSize = getScaledSp(10, fontSizePref),
                        color = textColor.copy(alpha = 0.6f),
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.SansSerif
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                // Gold coin count
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .background(if (isDark) Color(0x1AFFFFFF) else Color(0x0D000000), RoundedCornerShape(16.dp))
                        .border(1.dp, if (isDark) Color(0x1AFFFFFF) else Color(0x0D000000), RoundedCornerShape(16.dp))
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.MonetizationOn,
                        contentDescription = "Coins",
                        tint = Color(0xFFD4AF37),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${progress.coins}",
                        fontSize = getScaledSp(12, fontSizePref),
                        color = textColor,
                        fontWeight = FontWeight.Black,
                        modifier = Modifier.testTag("coin_count")
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                // XP Stars list
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .background(if (isDark) Color(0x1AFFFFFF) else Color(0x0D000000), RoundedCornerShape(16.dp))
                        .border(1.dp, if (isDark) Color(0x1AFFFFFF) else Color(0x0D000000), RoundedCornerShape(16.dp))
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Stars,
                        contentDescription = "Level",
                        tint = activeTheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Lvl ${progress.level}",
                        fontSize = getScaledSp(12, fontSizePref),
                        color = textColor,
                        fontWeight = FontWeight.Black,
                        modifier = Modifier.testTag("level_count")
                    )
                }
            }
        }
    }
}

@Composable
fun ModuMathsBottomBar(progress: UserProgress, fontSizePref: String) {
    var selectedTab by remember { mutableStateOf("home") }
    val isDark = progress.darkMode
    val activeTheme = ModuMathsThemeSelector.getTheme(progress.themeName, isDark)
    val backgroundColor = activeTheme.glassBg
    val borderColor = activeTheme.glassBorder
    
    // Listen to outer navigation changes to update menu selections
    DisposableEffect(Unit) {
        val listener = object : TabChangeListener {
            override fun onTabChanged(newTab: String) {
                if (newTab != "home_unit") {
                    selectedTab = newTab
                }
            }
        }
        tabChangeListeners.add(listener)
        onDispose { tabChangeListeners.remove(listener) }
    }

    Surface(
        color = backgroundColor,
        border = BorderStroke(1.dp, borderColor),
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val items = listOf(
                Triple("home", "Home", Icons.Default.Home),
                Triple("toolkit", "Toolkit", Icons.Default.Calculate),
                Triple("progress", "Progress", Icons.Default.BarChart),
                Triple("settings", "Settings", Icons.Default.Settings)
            )

            items.forEach { (route, label, icon) ->
                val isSelected = selectedTab == route
                
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable {
                            selectedTab = route
                            changeTab(route)
                        }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    val pillColor = if (isSelected) {
                        activeTheme.primary
                    } else {
                        Color.Transparent
                    }
                    val iconTint = if (isSelected) {
                        if (isDark) Color.Black else Color.White
                    } else {
                        activeTheme.onBackground.copy(alpha = 0.5f)
                    }

                    Surface(
                        color = pillColor,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.padding(bottom = 2.dp)
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = label,
                            tint = iconTint,
                            modifier = Modifier
                                .padding(horizontal = 16.dp, vertical = 6.dp)
                                .size(20.dp)
                        )
                    }
                    Text(
                        text = label,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = activeTheme.onBackground,
                        fontWeight = if (isSelected) FontWeight.Black else FontWeight.Normal
                    )
                }
            }
        }
    }
}

// -------------------------------------------------------------
// HOME SCREEN
// -------------------------------------------------------------

@Composable
fun HomeScreen(
    progress: UserProgress,
    fontSizePref: String,
    onUnitClick: (Int) -> Unit
) {
    val titles = listOf(
        "Number Sensing",
        "HCF & LCM",
        "Euclidean Algorithm",
        "Modular Arithmetic",
        "Linear Congruences",
        "Chinese Remainder Theorem (CRT)",
        "Primitive Roots & Discrete Logs",
        "RSA: An Approach to Data Protection",
        "Diffie-Hellman Key Exchange",
        "Classical Ciphers",
        "Euler's Totient Function φ(n)"
    )
    val isDark = progress.darkMode
    val activeTheme = ModuMathsThemeSelector.getTheme(progress.themeName, isDark)
    val textColor = activeTheme.onBackground

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 8.dp, bottom = 100.dp)
    ) {
        item {
            // Welcome Card Banner - Frosted Glass with Neubrutalist Shadow
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp, bottom = 16.dp)
            ) {
                // Background shadow plate
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .offset(x = 4.dp, y = 4.dp)
                        .background(
                            color = activeTheme.neubrutalistShadow,
                            shape = RoundedCornerShape(24.dp)
                        )
                )

                // Front color plate
                Surface(
                    color = activeTheme.primary,
                    border = BorderStroke(2.dp, if (isDark) Color.White else Color.Black),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Akwaaba! (Welcome)",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(18, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Streak: ${progress.streakDays} Day${if (progress.streakDays != 1) "s" else ""}! 🔥",
                                color = Color.White,
                                fontSize = getScaledSp(14, fontSizePref),
                                fontWeight = FontWeight.Black
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Complete daily units or practice to keep your math score rising!",
                                color = Color.White.copy(alpha = 0.9f),
                                fontSize = getScaledSp(12, fontSizePref),
                                fontWeight = FontWeight.Medium
                            )
                        }
                        Icon(
                            imageVector = Icons.Default.EmojiEvents,
                            contentDescription = "Streak Trophy",
                            tint = Color(0xFFFFD54F),
                            modifier = Modifier.size(52.dp)
                        )
                    }
                }
            }

            Text(
                text = "Sequential Syllabus",
                color = textColor,
                fontWeight = FontWeight.Black,
                fontSize = getScaledSp(18, fontSizePref),
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        items(titles.size) { index ->
            val unitNum = index + 1
            val isUnlocked = true
            val score = progress.unitScores.getOrNull(unitNum) ?: 0
            val isPassed = progress.passedUnit.getOrNull(unitNum) ?: false

            when {
                // 1. LOCKED UNIT
                !isUnlocked -> {
                    Surface(
                        color = if (isDark) activeTheme.surface.copy(alpha = 0.5f) else Color(0x0D000000),
                        border = BorderStroke(1.dp, activeTheme.glassBorder),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .testTag("unit_card_$unitNum")
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(44.dp)
                                    .background(
                                        color = if (isDark) Color(0x33FFFFFF) else Color(0x14000000),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "Locked",
                                    tint = textColor.copy(alpha = 0.4f),
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = titles[index],
                                    color = textColor.copy(alpha = 0.4f),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(14, fontSizePref)
                                )
                                Text(
                                    text = "Locked",
                                    color = textColor.copy(alpha = 0.4f),
                                    fontSize = getScaledSp(11, fontSizePref),
                                    fontFamily = FontFamily.SansSerif
                                )
                            }
                        }
                    }
                }

                // 2. UNLOCKED & COMPLETED (PASSED) UNIT -> Beautiful Frosted/Glass Card look
                isPassed -> {
                    Surface(
                        color = if (isDark) activeTheme.surface.copy(alpha = 0.4f) else Color(0x99FFFFFF), // Beautiful frosted transparent
                        border = BorderStroke(1.dp, activeTheme.glassBorder),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .clickable { onUnitClick(unitNum) }
                            .testTag("unit_card_$unitNum")
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(44.dp)
                                    .background(
                                        color = if (isDark) Color(0x1B2E7D32) else Color(0xFFE8F5E9),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                            ) {
                                Text(
                                    text = "✅",
                                    fontSize = 18.sp
                                )
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = titles[index],
                                    color = textColor,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(14, fontSizePref)
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (score > 0) {
                                        Text(
                                            text = "Top Score: $score%",
                                            color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32),
                                            fontSize = getScaledSp(11, fontSizePref),
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                    }
                                    Text(
                                        text = "Passed Unit",
                                        color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32),
                                        fontSize = getScaledSp(11, fontSizePref),
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }

                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Passed",
                                tint = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32),
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }

                // 3. ACTIVE IN-PROGRESS UNIT -> Pop Neubrutalist look with solid flat shadow
                else -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    ) {
                        // Ambient Solid Shadow Backplate
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .offset(x = 4.dp, y = 4.dp)
                                .background(
                                    color = activeTheme.neubrutalistShadow,
                                    shape = RoundedCornerShape(24.dp)
                                )
                        )

                        // Active Card Surface
                        Surface(
                            color = activeTheme.surface,
                            border = BorderStroke(2.dp, if (isDark) Color.White else Color.Black),
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(24.dp))
                                .clickable { onUnitClick(unitNum) }
                                .testTag("unit_card_$unitNum")
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(44.dp)
                                        .background(
                                            color = if (isDark) Color(0x1B1976D2) else Color(0xFFE3F2FD),
                                            shape = RoundedCornerShape(12.dp)
                                        )
                                ) {
                                    Text(
                                        text = "📖",
                                        fontSize = 18.sp
                                    )
                                }

                                Spacer(modifier = Modifier.width(16.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = titles[index],
                                        color = textColor,
                                        fontWeight = FontWeight.Black,
                                        fontSize = getScaledSp(14, fontSizePref)
                                    )
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        if (score > 0) {
                                            Text(
                                                text = "Top Score: $score%",
                                                color = textColor,
                                                fontSize = getScaledSp(11, fontSizePref),
                                                fontWeight = FontWeight.Bold
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                        }
                                        Text(
                                            text = "Active Unit",
                                            color = if (isDark) Color(0xFFFFB74D) else Color(0xFFF57C00),
                                            fontSize = getScaledSp(11, fontSizePref),
                                            fontWeight = FontWeight.Black
                                        )
                                    }
                                }

                                Icon(
                                    imageVector = Icons.Default.ArrowForwardIos,
                                    contentDescription = "Enter Unit",
                                    tint = textColor,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// -------------------------------------------------------------
// REUSEABLE UNIT SCREEN (Learn, Practice, Challenge)
// -------------------------------------------------------------

@Composable
fun UnitScreen(
    unitId: Int,
    viewModel: MainViewModel,
    fontSizePref: String,
    onBack: () -> Unit
) {
    val unitData = remember(unitId) { UnitContent.getUnitData(unitId) }
    var activeTab by remember { mutableStateOf("learn") }
    val progressState by viewModel.userProgress.collectAsStateWithLifecycle()
    val isDark = progressState?.darkMode ?: false
    val textColor = if (isDark) Color.White else Color.Black

    Column(modifier = Modifier.fillMaxSize()) {
        // Simple visual navigation header back to Home screen with Frosted styling
        Surface(
            color = if (isDark) Color(0xCC231A18) else Color(0xCCFFFFFF),
            border = BorderStroke(1.dp, if (isDark) Color(0x33FFFFFF) else Color(0x1B000000)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .border(1.dp, if (isDark) Color(0x33FFFFFF) else Color(0x1B000000), RoundedCornerShape(12.dp))
                        .testTag("back_to_home")
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = textColor
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = "Unit $unitId",
                        color = textColor.copy(alpha = 0.6f),
                        fontSize = getScaledSp(12, fontSizePref),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = unitData.title,
                        color = textColor,
                        fontSize = getScaledSp(14, fontSizePref),
                        fontWeight = FontWeight.Black,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // Three tabs toolbar: Learn, Practice, Challenge, styled in translucent frosted accent colors
        Surface(
            color = if (isDark) Color(0x661C1412) else Color(0x99FFFFFF),
            border = BorderStroke(1.dp, if (isDark) Color(0x1AFFFFFF) else Color(0x0D000000)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.fillMaxWidth()) {
                val tabs = listOf("learn" to "Learn", "practice" to "Practice", "challenge" to "Challenge")
                tabs.forEach { (tabId, label) ->
                    val isSelected = activeTab == tabId
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .background(
                                color = if (isSelected) {
                                    if (isDark) Color(0x33DF573C) else Color(0x1DF25C3E)
                                } else {
                                    Color.Transparent
                                }
                            )
                            .clickable {
                                activeTab = tabId
                                if (tabId == "practice") {
                                    viewModel.startNewPracticeSession(unitId)
                                } else if (tabId == "challenge") {
                                    viewModel.startNewChallengeSession(unitId)
                                }
                            }
                            .border(
                                width = if (isSelected) 2.dp else 0.dp,
                                color = if (isSelected) {
                                    if (isDark) Color(0xFFDF573C) else Color(0xFFF25C3E)
                                } else {
                                    Color.Transparent
                                }
                            )
                    ) {
                        Text(
                            text = label,
                            color = textColor,
                            fontWeight = if (isSelected) FontWeight.Black else FontWeight.Normal,
                            fontSize = getScaledSp(13, fontSizePref),
                            modifier = Modifier.testTag("tab_$tabId")
                        )
                    }
                }
            }
        }

        // Display contents based on active tab
        Box(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
        ) {
            when (activeTab) {
                "learn" -> LearnTab(unitData, fontSizePref, viewModel)
                "practice" -> PracticeTab(viewModel, unitId, fontSizePref)
                "challenge" -> ChallengeTab(viewModel, unitId, fontSizePref)
            }
        }
    }
}

@Composable
fun ChoicePill(
    text: String,
    isSelected: Boolean,
    activeTheme: ModuMathsTheme,
    onClick: () -> Unit
) {
    Surface(
        color = if (isSelected) activeTheme.primary else (if (activeTheme.isDark) Color(0xFF261D1B) else Color(0xFFF7F2F1)),
        border = BorderStroke(1.dp, if (isSelected) activeTheme.primary else activeTheme.glassBorder),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(horizontal = 4.dp, vertical = 2.dp)
            .testTag("choice_chip_$text")
    ) {
        Text(
            text = text,
            color = if (isSelected) (if (activeTheme.isDark) Color.Black else Color.White) else activeTheme.onBackground.copy(alpha = 0.8f),
            fontWeight = FontWeight.Bold,
            fontSize = 11.sp,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}

data class SensingQuestionState(
    val num: Double,
    val selectedIsPositiveInteger: Boolean? = null,
    val selectedParity: String? = null, // "Even", "Odd", "Neither"
    val selectedPrimality: String? = null, // "Prime", "Composite", "Neither"
    val checked: Boolean = false,
    val isCorrectResult: Boolean = false,
    val gameFeedback: String? = null
)

@Composable
fun NumberSensingGame(
    viewModel: MainViewModel,
    fontSizePref: String,
    activeTheme: ModuMathsTheme
) {
    // Game generator helper
    fun generateDiverseSensingNumbers(): List<Double> {
        val list = mutableListOf<Double>()
        // 1. Prime Number
        list.add(listOf(7.0, 11.0, 13.0, 17.0, 19.0, 23.0, 29.0, 31.0, 37.0).random())
        // 2. Composite Number
        list.add(listOf(6.0, 8.0, 9.0, 12.0, 15.0, 16.0, 18.0, 20.0, 24.0, 25.0).random())
        // 3. Negative integer
        list.add((-25..-2).random().toDouble())
        // 4. Zero
        list.add(0.0)
        // 5. Decimal fraction
        list.add(listOf(1.5, 3.25, 0.5, -4.5, 12.75).random())
        
        return list.shuffled()
    }

    var questionsList by remember {
        mutableStateOf(generateDiverseSensingNumbers().map { SensingQuestionState(num = it) })
    }
    
    var activeIndex by remember { mutableStateOf(0) }

    val currentQuestion = questionsList[activeIndex]
    val currentNum = currentQuestion.num
    val selectedIsPositiveInteger = currentQuestion.selectedIsPositiveInteger
    val selectedParity = currentQuestion.selectedParity
    val selectedPrimality = currentQuestion.selectedPrimality
    val checkedAnswer = currentQuestion.checked
    val isCorrectResult = currentQuestion.isCorrectResult
    val gameFeedback = currentQuestion.gameFeedback

    val isDark = activeTheme.isDark
    val textColor = activeTheme.onBackground

    fun updateActiveQuestion(updater: (SensingQuestionState) -> SensingQuestionState) {
        questionsList = questionsList.mapIndexed { idx, q ->
            if (idx == activeIndex) updater(q) else q
        }
    }

    fun setupNewSet() {
        questionsList = generateDiverseSensingNumbers().map { SensingQuestionState(num = it) }
        activeIndex = 0
    }

    Surface(
        color = activeTheme.surface,
        border = BorderStroke(1.5.dp, activeTheme.primary.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
            .testTag("number_sensing_playground_card")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Number Sensing",
                        tint = activeTheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "🧠 Practice Number Sensing Set",
                        fontWeight = FontWeight.ExtraBold,
                        color = textColor,
                        fontSize = getScaledSp(14, fontSizePref)
                    )
                }
            }

            Text(
                text = "Develop instant mathematical intuition! Below is a structured set of 5 diverse numbers to analyze and classify across integer boundaries, parity, and primality networks.",
                fontSize = getScaledSp(11, fontSizePref),
                color = textColor.copy(alpha = 0.7f),
                modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
            )

            // Problem Progression Dots
            Text(
                text = "Select a problem (1 to 5) to classify:",
                fontSize = getScaledSp(11, fontSizePref),
                fontWeight = FontWeight.Bold,
                color = textColor,
                modifier = Modifier.padding(bottom = 6.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                questionsList.forEachIndexed { i, q ->
                    val isSelected = (i == activeIndex)
                    val isCompleted = q.checked
                    val isCorrect = q.isCorrectResult
                    
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(36.dp)
                            .weight(1f)
                            .background(
                                color = when {
                                    isSelected -> Color(0xFFFFD54F) // active
                                    isCompleted && isCorrect -> Color(0xFFC8E6C9) // correct
                                    isCompleted && !isCorrect -> Color(0xFFFFCDD2) // incorrect
                                    else -> Color(0xFFECEFF1)
                                },
                                shape = RoundedCornerShape(18.dp)
                            )
                            .border(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) activeTheme.primary else Color.Black.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(18.dp)
                            )
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { activeIndex = i }
                    ) {
                        Text(
                            text = "${i + 1}",
                            color = Color.Black,
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Number Display Card
            Surface(
                color = if (isDark) Color(0xFF1E1715) else Color(0xFFFAF6F5),
                border = BorderStroke(1.dp, activeTheme.glassBorder),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "PROBLEM ${activeIndex + 1} OF 5: TARGET VALUE",
                        fontSize = getScaledSp(10, fontSizePref),
                        fontWeight = FontWeight.Bold,
                        color = textColor.copy(alpha = 0.5f)
                    )
                    Text(
                        text = if (currentNum == currentNum.toInt().toDouble()) "${currentNum.toInt()}" else "$currentNum",
                        fontSize = getScaledSp(36, fontSizePref),
                        fontWeight = FontWeight.Black,
                        color = activeTheme.primary,
                        modifier = Modifier.testTag("challenge_num_text")
                    )
                }
            }

            // Real-time Dot Array & Algebra Tile Helper for target value
            if (currentNum == currentNum.toInt().toDouble() && currentNum > 0 && currentNum <= 36) {
                var showVisualHint by remember(currentNum) { mutableStateOf(false) }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Button(
                        onClick = { showVisualHint = !showVisualHint },
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = activeTheme.primary),
                        modifier = Modifier.padding(vertical = 4.dp),
                        border = BorderStroke(1.dp, activeTheme.primary.copy(alpha = 0.4f)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = if (showVisualHint) "🙈 Hide Visual Structure Hint" else "💡 Show Visual Layout Hint",
                            fontSize = getScaledSp(10, fontSizePref),
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (showVisualHint) {
                        Spacer(modifier = Modifier.height(4.dp))
                        PrimeCompositeVisualizer(
                            initialNumVal = currentNum.toInt(),
                            isDark = isDark,
                            activeTheme = activeTheme,
                            fontSizePref = fontSizePref,
                            interactive = false
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Task 1: Positive Integer Check
            Text(
                text = "1. Is this a Positive Integer (+Z)?",
                fontWeight = FontWeight.Bold,
                color = textColor,
                fontSize = getScaledSp(12, fontSizePref),
                modifier = Modifier.padding(bottom = 6.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ChoicePill(
                    text = "Yes, is positive integer",
                    isSelected = selectedIsPositiveInteger == true,
                    activeTheme = activeTheme,
                    onClick = {
                        if (!checkedAnswer) updateActiveQuestion { it.copy(selectedIsPositiveInteger = true) }
                    }
                )
                ChoicePill(
                    text = "No, negative/decimal/zero",
                    isSelected = selectedIsPositiveInteger == false,
                    activeTheme = activeTheme,
                    onClick = {
                        if (!checkedAnswer) updateActiveQuestion { it.copy(selectedIsPositiveInteger = false) }
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Task 2: Odd/Even/Neither
            Text(
                text = "2. Parity Status (Odd, Even, or Neither)?",
                fontWeight = FontWeight.Bold,
                color = textColor,
                fontSize = getScaledSp(12, fontSizePref),
                modifier = Modifier.padding(bottom = 6.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                ChoicePill(
                    text = "Even Integer",
                    isSelected = selectedParity == "Even",
                    activeTheme = activeTheme,
                    onClick = {
                        if (!checkedAnswer) updateActiveQuestion { it.copy(selectedParity = "Even") }
                    }
                )
                ChoicePill(
                    text = "Odd Integer",
                    isSelected = selectedParity == "Odd",
                    activeTheme = activeTheme,
                    onClick = {
                        if (!checkedAnswer) updateActiveQuestion { it.copy(selectedParity = "Odd") }
                    }
                )
                ChoicePill(
                    text = "Neither (Decimal)",
                    isSelected = selectedParity == "Neither",
                    activeTheme = activeTheme,
                    onClick = {
                        if (!checkedAnswer) updateActiveQuestion { it.copy(selectedParity = "Neither") }
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Task 3: Primality Check
            Text(
                text = "3. Primality/Composite Structure",
                fontWeight = FontWeight.Bold,
                color = textColor,
                fontSize = getScaledSp(12, fontSizePref),
                modifier = Modifier.padding(bottom = 6.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                ChoicePill(
                    text = "Prime Number",
                    isSelected = selectedPrimality == "Prime",
                    activeTheme = activeTheme,
                    onClick = {
                        if (!checkedAnswer) updateActiveQuestion { it.copy(selectedPrimality = "Prime") }
                    }
                )
                ChoicePill(
                    text = "Composite Number",
                    isSelected = selectedPrimality == "Composite",
                    activeTheme = activeTheme,
                    onClick = {
                        if (!checkedAnswer) updateActiveQuestion { it.copy(selectedPrimality = "Composite") }
                    }
                )
                ChoicePill(
                    text = "Neither (<=1 or Decimal)",
                    isSelected = selectedPrimality == "Neither",
                    activeTheme = activeTheme,
                    onClick = {
                        if (!checkedAnswer) updateActiveQuestion { it.copy(selectedPrimality = "Neither") }
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Action Row
            if (!checkedAnswer) {
                val isSubmitEnabled = selectedIsPositiveInteger != null && selectedParity != null && selectedPrimality != null
                Button(
                    onClick = {
                        val N = currentNum
                        val correctIsPositiveInteger = (N == N.toInt().toDouble() && N > 0)
                        
                        val correctParity = if (N != N.toInt().toDouble()) {
                            "Neither"
                        } else {
                            if (N.toInt() % 2 == 0) "Even" else "Odd"
                        }

                        val correctPrimality = if (N != N.toInt().toDouble() || N.toInt() <= 1) {
                            "Neither"
                        } else {
                            val intVal = N.toInt()
                            if (MathUtils.isPrime(intVal.toLong())) "Prime" else "Composite"
                        }

                        val isPositiveCor = (selectedIsPositiveInteger == correctIsPositiveInteger)
                        val isParityCor = (selectedParity == correctParity)
                        val isPrimalityCor = (selectedPrimality == correctPrimality)
                        
                        val answerCorrect = isPositiveCor && isParityCor && isPrimalityCor
                        
                        val dispNum = if (currentNum == currentNum.toInt().toDouble()) "${currentNum.toInt()}" else "$currentNum"
                        
                        val feedback = if (answerCorrect) {
                            "Sensed $dispNum correctly!\n" +
                                    "• Is Positive whole (+Z)? ${if (correctIsPositiveInteger) "Yes" else "No"}.\n" +
                                    "• Parity: $correctParity.\n" +
                                    "• Primality/Composite Structure: $correctPrimality."
                        } else {
                            "Let's review our number sense for $dispNum:\n" +
                                    "• Positive Whole (+Z)? Should be ${if (correctIsPositiveInteger) "Yes" else "No"}. (Specified: ${if (selectedIsPositiveInteger == true) "Yes" else "No"})\n" +
                                    "• Parity: Should be $correctParity. (Specified: $selectedParity)\n" +
                                    "• Prime/Composite: Should be $correctPrimality. (Specified: $selectedPrimality)\n" +
                                    "Note: Non-integers are 'Neither' for prime/compositions & parity. Primes & composites must be positive integers > 1."
                        }

                        if (answerCorrect) {
                            viewModel.recordSensingGameAnswer(isCorrect = true, xpEarned = 5, coinsEarned = 2)
                        } else {
                            viewModel.recordSensingGameAnswer(isCorrect = false, xpEarned = 0, coinsEarned = 0)
                        }

                        val updatedQuestions = questionsList.mapIndexed { idx, q ->
                            if (idx == activeIndex) q.copy(checked = true, isCorrectResult = answerCorrect, gameFeedback = feedback) else q
                        }
                        if (updatedQuestions.all { it.checked }) {
                            viewModel.recordSensingGameSessionFinished()
                        }

                        updateActiveQuestion {
                            it.copy(
                                checked = true,
                                isCorrectResult = answerCorrect,
                                gameFeedback = feedback
                            )
                        }
                    },
                    enabled = isSubmitEnabled,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = activeTheme.primary,
                        contentColor = if (isDark) Color.Black else Color.White
                    ),
                    modifier = Modifier.fillMaxWidth().testTag("sensing_submit_btn"),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(text = "CHECK CLASSIFICATIONAL SENSE", fontWeight = FontWeight.Bold)
                }
            } else {
                val isLast = activeIndex == 4
                val allCompleted = questionsList.all { it.checked }
                if (isLast && allCompleted) {
                    Button(
                        onClick = {
                            setupNewSet()
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = activeTheme.primary,
                            contentColor = if (isDark) Color.Black else Color.White
                        ),
                        modifier = Modifier.fillMaxWidth().testTag("sensing_restart_btn"),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(text = "🔄 PLAY NEW SENSING SET", fontWeight = FontWeight.Bold)
                    }
                } else {
                    Button(
                        onClick = {
                            if (!isLast) {
                                activeIndex += 1
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = activeTheme.primary,
                            contentColor = if (isDark) Color.Black else Color.White
                        ),
                        enabled = !isLast,
                        modifier = Modifier.fillMaxWidth().testTag("sensing_next_btn"),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(text = "NEXT PROBLEM", fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Feedback panel
            if (gameFeedback != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    color = if (isCorrectResult) {
                        if (isDark) Color(0x331B5E20) else Color(0xFFE8F5E9)
                    } else {
                        if (isDark) Color(0x33B71C1C) else Color(0xFFFFEBEE)
                    },
                    border = BorderStroke(
                        1.dp,
                        if (isCorrectResult) (if (isDark) Color(0xFF2E7D32) else Color(0xFFA5D6A7)) 
                        else (if (isDark) Color(0xFFC62828) else Color(0xFFEF9A9A))
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = if (isCorrectResult) Icons.Default.CheckCircle else Icons.Default.Info,
                            contentDescription = if (isCorrectResult) "Correct" else "Hint",
                            tint = if (isCorrectResult) (if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32))
                                   else (if (isDark) Color(0xFFE57373) else Color(0xFFC62828)),
                            modifier = Modifier.size(18.dp)
                        )
                        Column {
                            Text(
                                text = if (isCorrectResult) "SENSING CORRECT! +5 XP & +2 Coins" else "SENSING CORRECTIVE GUIDANCE",
                                fontSize = getScaledSp(11, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = if (isCorrectResult) (if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32))
                                        else (if (isDark) Color(0xFFE57373) else Color(0xFFC62828))
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = gameFeedback ?: "",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = textColor,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }

            val allCompleted = questionsList.all { it.checked }
            val correctCount = questionsList.count { it.isCorrectResult }
            
            if (allCompleted) {
                Spacer(modifier = Modifier.height(16.dp))
                Surface(
                    color = activeTheme.primary.copy(alpha = 0.12f),
                    border = BorderStroke(1.5.dp, activeTheme.primary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "🎉 Number Sensing Practice Completed!",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(14, fontSizePref),
                            color = textColor
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "You classified $correctCount out of 5 problems correctly!",
                            fontSize = getScaledSp(12, fontSizePref),
                            color = textColor.copy(alpha = 0.8f)
                        )
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { setupNewSet() },
                            colors = ButtonDefaults.buttonColors(containerColor = activeTheme.primary),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "TRY ANOTHER RANDOM SET",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color.Black else Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NumberSystemDiagram(isDark: Boolean, activeTheme: ModuMathsTheme, fontSizePref: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = if (isDark) Color(0xFF1B1615) else Color(0xFFFFFFFA),
                shape = RoundedCornerShape(12.dp)
            )
            .border(1.dp, activeTheme.glassBorder, RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "🗺️ Visual Nested Map of Real Number Families (ℝ)",
            fontWeight = FontWeight.Bold,
            fontSize = getScaledSp(12, fontSizePref),
            color = activeTheme.onBackground,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.5.dp, if (isDark) Color(0xFFFFCC80) else Color(0xFFFFB74D), RoundedCornerShape(8.dp))
                .background(if (isDark) Color(0xFF2C221F) else Color(0xFFFFFDF8))
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "REAL NUMBERS (ℝ)",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = getScaledSp(11, fontSizePref),
                    color = if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100)
                )
                Text(
                    text = "Union of ALL Rational & Irrational numbers",
                    fontSize = getScaledSp(9, fontSizePref),
                    color = activeTheme.onBackground.copy(alpha = 0.6f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // RATIONALS SIDE (Contains Integers, Whole, Natural)
                Column(
                    modifier = Modifier
                        .weight(1.3f)
                        .border(1.2.dp, Color(0xFF4FC3F7), RoundedCornerShape(8.dp))
                        .background(if (isDark) Color(0xFF17242E) else Color(0xFFE1F5FE))
                        .padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Rational Numbers (ℚ)",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = Color(0xFF0288D1)
                    )
                    Text(
                        text = "Can be written as a/b (e.g., 3/4, -1.5, 0.333...)",
                        fontSize = getScaledSp(8, fontSizePref),
                        color = activeTheme.onBackground.copy(alpha = 0.7f),
                        lineHeight = 11.sp
                    )

                    // Nested Integers (ℤ)
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.2.dp, Color(0xFFBA68C8), RoundedCornerShape(6.dp))
                            .background(if (isDark) Color(0xFF231A27) else Color(0xFFF3E5F5))
                            .padding(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Integers (ℤ)",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(9, fontSizePref),
                            color = Color(0xFF7B1FA2)
                        )
                        Text(
                            text = "Negative & Positive Whole Numbers (e.g., -5, 0, 12)",
                            fontSize = getScaledSp(8, fontSizePref),
                            color = activeTheme.onBackground.copy(alpha = 0.7f),
                            lineHeight = 10.sp
                        )

                        // Nested Whole Numbers (𝕎)
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.2.dp, Color(0xFF4DB6AC), RoundedCornerShape(6.dp))
                                .background(if (isDark) Color(0xFF142422) else Color(0xFFE0F2F1))
                                .padding(5.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = "Whole Numbers (𝕎)",
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(8, fontSizePref),
                                color = Color(0xFF00796B)
                            )
                            Text(
                                text = "Counting plus Zero (e.g., 0, 1, 2...)",
                                fontSize = getScaledSp(7, fontSizePref),
                                color = activeTheme.onBackground.copy(alpha = 0.7f),
                                lineHeight = 9.sp
                            )

                            // Nested Natural Numbers (ℕ)
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.2.dp, Color(0xFFFF8A65), RoundedCornerShape(4.dp))
                                    .background(if (isDark) Color(0xFF281C17) else Color(0xFFFBE9E7))
                                    .padding(4.dp)
                            ) {
                                Column {
                                    Text(
                                        text = "Natural Numbers (ℕ)",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = getScaledSp(8, fontSizePref),
                                        color = Color(0xFFD84315)
                                    )
                                    Text(
                                        text = "Counting numbers: 1, 2, 3, 17...",
                                        fontSize = getScaledSp(7, fontSizePref),
                                        color = activeTheme.onBackground.copy(alpha = 0.7f)
                                    )
                                }
                            }
                        }
                    }
                }

                // IRRATIONALS SIDE
                Column(
                    modifier = Modifier
                        .weight(0.7f)
                        .border(1.2.dp, Color(0xFFE57373), RoundedCornerShape(8.dp))
                        .background(if (isDark) Color(0xFF2E1C1C) else Color(0xFFFFEBEE))
                        .padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Irrational (𝕀)",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = Color(0xFFC62828)
                    )
                    Text(
                        text = "Non-repeating, endless decimal part.",
                        fontSize = getScaledSp(8, fontSizePref),
                        color = activeTheme.onBackground.copy(alpha = 0.7f),
                        lineHeight = 11.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "• √2 ≈ 1.4142...\n  (Square mat diagonal)\n• π ≈ 3.14159...\n  (Circle helper)\n• √3 ≈ 1.732...",
                        fontSize = getScaledSp(8, fontSizePref),
                        color = activeTheme.onBackground,
                        lineHeight = 11.sp
                    )
                }
            }
        }
    }
}

@Composable
fun LearnTab(unitData: UnitData, fontSizePref: String, viewModel: MainViewModel) {
    val progressState by viewModel.userProgress.collectAsStateWithLifecycle()
    val isDark = progressState?.darkMode ?: false
    val activeTheme = remember(progressState?.themeName, isDark) {
        ModuMathsThemeSelector.getTheme(progressState?.themeName ?: "Frosted Glass", isDark)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Analogy Card Content
        Surface(
            color = Color(0xFFFFF9C4), // Warm light yellow page
            border = BorderStroke(1.dp, Color.Black),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "🇬🇭 Real-Life Analogy",
                    fontSize = getScaledSp(14, fontSizePref),
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = MathUtils.formatScientificMath(unitData.analogy),
                    fontSize = getScaledSp(12, fontSizePref),
                    color = Color.Black,
                    lineHeight = 18.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Formal Definition
        Surface(
            color = Color.White,
            border = BorderStroke(1.dp, Color.Black),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "📖 Mathematical Formula",
                    fontSize = getScaledSp(14, fontSizePref),
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = MathUtils.formatScientificMath(unitData.definition),
                    fontSize = getScaledSp(12, fontSizePref),
                    color = Color.Black,
                    lineHeight = 18.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // IF UNIT 1: Include rich educational discussion card on composite, integers, odd/even, and positive integer focus
        if (unitData.id == 1) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header card
                Surface(
                    color = if (isDark) Color(0xFF261D1A) else Color(0xFFFDF6F0),
                    border = BorderStroke(1.dp, activeTheme.glassBorder),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "🔬 Mathematical Families Deep-Dive",
                                fontSize = getScaledSp(14, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFFFFCC80) else Color(0xFFE65100)
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Mathematics and modular calculations rely on precise number groupings. Check out our interactive map below, and scroll down to master each group with hand-picked examples!",
                            fontSize = getScaledSp(11, fontSizePref),
                            color = activeTheme.onBackground.copy(alpha = 0.85f),
                            lineHeight = 16.sp
                        )
                    }
                }

                // 1. Nesting Visual Map Diagram
                NumberSystemDiagram(isDark, activeTheme, fontSizePref)

                // 2. Explanations of number types
                Text(
                    text = "📚 Detailed Reference Guide",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(13, fontSizePref),
                    color = activeTheme.onBackground,
                    modifier = Modifier.padding(top = 4.dp, bottom = 2.dp)
                )

                // Cards for individual families
                val families = listOf(
                    Triple(
                        "1. Natural (Counting) Numbers (ℕ)",
                        "These are core positive numbers used to count tangible discrete objects.",
                        "💡 Example: Counting 15 plantain fingers or 8 desks in a classroom. Set: {1, 2, 3, 4, ...}. (Note: 0 is NOT a counting number because you don't say 'I have zero sheep' when counting them!)."
                    ),
                    Triple(
                        "2. Whole Numbers (𝕎)",
                        "This family is simply the Natural Numbers plus the number Zero (0).",
                        "💡 Example: If a merchant sells out all their bags of rice, they have 0 bags of rice left. Zero is the foundation of digital registers! Set: {0, 1, 2, 3, ...}."
                    ),
                    Triple(
                        "3. Integers (ℤ) [Positive & Negative Whole Numbers]",
                        "This group extends whole numbers to include negative coordinates. They have no bits left over (no fractions/decimals). Parity (odd vs. even) is exclusively defined for integers!",
                        "💡 Example: Positive integers hold values like a mobile money balance of +50 Cedis. Negative integers represent debt, like owing a vendor -15 Cedis. Zero is neither positive nor negative. Set: {..., -3, -2, -1, 0, 1, 2, 3, ...}."
                    ),
                    Triple(
                        "4. Fractions & Decimals",
                        "Represent part of an absolute whole when sharing or performing precise measurements.",
                        "💡 Example: Sharing 3 loaves of tea bread equally among 4 students gives each student a fraction of 3/4 (which is 0.75 in decimal format). Decimals can be finite/terminating (e.g. 0.25) or infinite / repeating (e.g. 1/3 = 0.333...)."
                    ),
                    Triple(
                        "5. Rational Numbers (ℚ)",
                        "Any number that can be successfully written as a fraction 'a/b' where both 'a' and 'b' are integers, and 'b' is not zero.",
                        "💡 Example: This includes all finite fractions (like 2/5 = 0.4), repeating decimals (like 5/11 = 0.454545...), and all integers themselves (since -10 can be written as -10/1). They are sensible and predictable!"
                    ),
                    Triple(
                        "6. Irrational Numbers (𝕀)",
                        "Numbers whose decimal expansions go on forever without ever forming a repeating cycle. These cannot be written as simple fractions of integers.",
                        "💡 Example: If you draw a square of side 1, the diagonal length is √2 ≈ 1.41421356... which is irrational. The popular constant π (Pi) ≈ 3.14159... (needed to find circle boundaries) is also irrational. In mathematics, these are often called surds!"
                    ),
                    Triple(
                        "7. Real Numbers (ℝ)",
                        "The comprehensive master set formed by combining all rational and irrational families.",
                        "💡 Example: Any spot you can possibly pinpoint on a continuous measuring tape—whether a perfect whole number like 5, a fraction like 9.25, or an offset surd like √3—is a Real Number!"
                    ),
                    Triple(
                        "8. Prime vs. Composite Numbers",
                        "These live strictly in the domain of Positive Integers greater than 1. Primes are the multiplicative atoms, while Composites can be split into factor blocks.",
                        "💡 Example: 13 is a prime number because it only divides by 1 and 13. 12 is composite because 12 = 2 × 2 × 3. Negative numbers, zero, and fractions are NEVER prime or composite!"
                    )
                )

                families.forEach { (title, definition, example) ->
                    Surface(
                        color = if (isDark) Color(0xFF231C1A) else Color.White,
                        border = BorderStroke(1.dp, activeTheme.glassBorder),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = title,
                                fontSize = getScaledSp(12, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFFFFB74D) else Color(0xFF0D47A1)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = definition,
                                fontSize = getScaledSp(11, fontSizePref),
                                color = activeTheme.onBackground,
                                lineHeight = 15.sp
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Surface(
                                color = if (isDark) Color(0x224FC3F7) else Color(0xFFE1F5FE),
                                shape = RoundedCornerShape(6.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = example,
                                    fontSize = getScaledSp(10, fontSizePref),
                                    color = if (isDark) Color(0xFF81D4FA) else Color(0xFF0277BD),
                                    modifier = Modifier.padding(8.dp),
                                    lineHeight = 14.sp
                                )
                            }
                        }
                    }
                }

                // Interactive Prime vs. Composite visual sandbox explorer
                PrimeCompositeVisualizer(
                    initialNumVal = 12,
                    isDark = isDark,
                    activeTheme = activeTheme,
                    fontSizePref = fontSizePref,
                    interactive = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Core alert focus card
                Surface(
                    color = if (isDark) Color(0x33FFB74D) else Color(0xFFFFE0B2),
                    border = BorderStroke(1.dp, if (isDark) Color(0xFFFFB74D) else Color(0xFFFFB04C)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(
                            text = "💡 MODULAR SYSTEM FOCUS: POSITIVE INTEGERS",
                            fontSize = getScaledSp(10, fontSizePref),
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Modern clock arithmetic and our data protection simulators (RSA and Diffie-Hellman) operate strictly over Positive Integers (counting numbers: 1, 2, 3...). Our practice models focus heavily on these integers for clock arithmetic calculations.",
                            fontSize = getScaledSp(10, fontSizePref),
                            color = activeTheme.onBackground,
                            lineHeight = 14.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        // IF UNIT 2: Include rich educational discussion card on HCF and the Euclidean Algorithm relationship, highlighting the factor list approach
        if (unitData.id == 2) {
            EuclideanTilingVisualizer(
                fontSizePref = fontSizePref,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                color = if (isDark) Color(0xFF1B2330) else Color(0xFFF1F8E9), // Gentle green or dark scheme
                border = BorderStroke(1.dp, activeTheme.glassBorder),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "💬 HCF, GCD & Euclidean Algorithm Discussion",
                        fontSize = getScaledSp(14, fontSizePref),
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) Color.White else Color(0xFF2E7D32)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = "Let's discuss an essential connection: the Highest Common Factor (HCF) and the Greatest Common Divisor (GCD) solved via the Euclidean Algorithm are the exact same concept! Both represent the absolute largest whole number that divides a given set of numbers with zero remainder.",
                        fontSize = getScaledSp(11, fontSizePref),
                        color = activeTheme.onBackground,
                        lineHeight = 16.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "However, for dealing with instructions and further explanations, we use the 'Factor List approach'. This approach displays the complete, transparent list of every factor for each number. Showing lists allows us to visually inspect common overlaps and truly grasp why a factor is 'common', rather than just automating the division steps of the Euclidean process.",
                        fontSize = getScaledSp(11, fontSizePref),
                        color = activeTheme.onBackground,
                        lineHeight = 16.sp
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
        }

        // IF UNIT 5: Provide a detailed explanation of linear congruences, modular multiplicative inverses, and an interactive step-by-step trial solver!
        if (unitData.id == 5) {
            LatticeWalkerVisualizer(
                fontSizePref = fontSizePref,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                color = if (isDark) Color(0xFF1B1A24) else Color(0xFFF9F7FC),
                border = BorderStroke(1.dp, activeTheme.glassBorder),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🔬 Guide on Linear Congruences & Multiplicative Inverses",
                        fontSize = getScaledSp(14, fontSizePref),
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isDark) Color(0xFFB39DDB) else Color(0xFF5E35B1)
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Students often find Modular division tricky. Let's break down the two most important ideas in elective mathematics step-by-step:",
                        fontSize = getScaledSp(11, fontSizePref),
                        color = activeTheme.onBackground.copy(alpha = 0.9f),
                        lineHeight = 16.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Crucial Distinction Card
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1B3F51B5) else Color(0x0C3F51B5)),
                        border = BorderStroke(1.dp, if (isDark) Color(0xFF5C6BC0) else Color(0xFFC5CAE9)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "💡 Crucial Distinction: Congruence vs. Equation",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFF8C9EFF) else Color(0xFF3F51B5),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "In modular arithmetic, you'll encounter two different terms that sound similar but do very different jobs. Let's distinguish them clearly:",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground.copy(alpha = 0.8f),
                                lineHeight = 14.sp
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            // Sub-section A: Modular Congruence
                            Text(
                                text = "1. Modular Congruence (Comparing Numbers)",
                                fontWeight = FontWeight.Bold,
                                color = activeTheme.onBackground,
                                fontSize = getScaledSp(10, fontSizePref)
                            )
                            Text(
                                text = "• What it is: A statement comparing two or more known, fixed numbers to see if they land on the same clock tick (i.e., they share the same remainder).\n" +
                                       "• Example: 17 ≡ 5 (mod 12)\n" +
                                       "• Why? This is just a statement of fact. There is NO variable to solve for! 17 and 5 both leave a remainder of 5 when divided by 12.",
                                fontSize = getScaledSp(9, fontSizePref),
                                color = activeTheme.onBackground.copy(alpha = 0.9f),
                                lineHeight = 13.sp,
                                modifier = Modifier.padding(start = 6.dp, top = 2.dp, bottom = 6.dp)
                            )

                            // Sub-section B: Linear Congruence
                            Text(
                                text = "2. Linear Congruence (Solving a Modular Equation)",
                                fontWeight = FontWeight.Bold,
                                color = activeTheme.onBackground,
                                fontSize = getScaledSp(10, fontSizePref)
                            )
                            Text(
                                text = "• What it is: An algebraic equation containing an unknown variable 'x' (usually like ax ≡ b (mod m)).\n" +
                                       "• Example: 3x ≡ 2 (mod 5)\n" +
                                       "• Why? Here, 'x' is a mystery value! Your goal is to solve the puzzle: 'What clock tick x, when multiplied by 3, gives a remainder of 2 under modulo 5?' By testing ticks, we find x = 4 works, because 3 × 4 = 12 ≡ 2 (mod 5).",
                                fontSize = getScaledSp(9, fontSizePref),
                                color = activeTheme.onBackground.copy(alpha = 0.9f),
                                lineHeight = 13.sp,
                                modifier = Modifier.padding(start = 6.dp, top = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Explanation 1: Why Division Is Forbidden
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1A9575CD) else Color(0x0A5E35B1)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "🚫 Rule 1: No Fractions on the Clock Dial",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "In normal algebra, solving 3x = 6 is easy: we divide both sides by 3 to get x = 2. But we cannot write x = 6/3 modulo 5! All modular arithmetic answers must be whole integers (like 0, 1, 2, 3, 4). Fractions like 1/3 have no meaning on the clock dial. Instead, division is replaced by multiplying by the MULTIPLICATIVE INVERSE.",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground,
                                lineHeight = 14.sp
                            )
                        }
                    }

                    // Explanation 2: The Multiplicative Inverse explained simply
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1A9575CD) else Color(0x0A5E35B1)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "🔑 Rule 2: Multiplicative Inverse acts as a 'Key'",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "The multiplicative inverse of 'a' modulo 'm' is a number 'y' that satisfies:\n  a × y ≡ 1 (mod m)\n\nThink of it as finding a perfect partner number on the clock that multiplies with 'a' to land exactly on tick 1. Multiplying by 'y' does the exact same job as 'dividing' by 'a'! For example, modulo 5:\n  • 2 × 3 = 6 ≡ 1 (mod 5), so the inverse of 2 is 3 (and vice-versa).\n  • To divide 4 by 2 in modulo 5: multiply 4 by the inverse of 2 (which is 3). This gives 4 × 3 = 12 ≡ 2 (mod 5). Indeed, 2 × 2 = 4!",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground,
                                lineHeight = 14.sp
                            )
                        }
                    }

                    // Explanation 3: Solvability & GCD
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1A9575CD) else Color(0x0A5E35B1)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "⚠️ Rule 3: The Solvability Law",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFFE57373) else Color(0xFFC62828),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "An equation ax ≡ b (mod m) has a solution only if the Greatest Common Divisor (GCD) of 'a' and 'm' divides 'b' exactly. If GCD(a, m) = 1, then the equation has exactly ONE unique solution modulo 'm' because 'a' has a unique inverse.",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground,
                                lineHeight = 14.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // LIVE CLASSROOM EXPERIMENT WORKBENCH
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "👩‍🏫 Live Interactive Sandbox Solver",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref),
                            color = if (isDark) Color(0xFFFFB74D) else Color(0xFFB15B00)
                        )
                    }
                    Text(
                        text = "Input intermediate values to see step-by-step how to check solvability, search for modular inverses, and construct linear congruence equations manually!",
                        fontSize = getScaledSp(10, fontSizePref),
                        color = activeTheme.onBackground.copy(alpha = 0.7f),
                        lineHeight = 13.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    var inputA by remember { mutableStateOf("3") }
                    var inputB by remember { mutableStateOf("2") }
                    var inputM by remember { mutableStateOf("5") }

                    if (inputA.isNotEmpty() || inputB.isNotEmpty() || inputM.isNotEmpty()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            SectionClearAllButton(
                                onClear = {
                                    inputA = ""
                                    inputB = ""
                                    inputM = ""
                                },
                                fontSizePref = fontSizePref,
                                modifier = Modifier.padding(bottom = 6.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = inputA,
                            onValueChange = { if (it.all { char -> char.isDigit() }) inputA = it },
                            label = { Text("a", fontSize = 10.sp) },
                            trailingIcon = {
                                if (inputA.isNotEmpty()) {
                                    IconButton(onClick = { inputA = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = "Clear a", modifier = Modifier.size(16.dp))
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                        )
                        OutlinedTextField(
                            value = inputB,
                            onValueChange = { if (it.all { char -> char.isDigit() }) inputB = it },
                            label = { Text("b", fontSize = 10.sp) },
                            trailingIcon = {
                                if (inputB.isNotEmpty()) {
                                    IconButton(onClick = { inputB = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = "Clear b", modifier = Modifier.size(16.dp))
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                        )
                        OutlinedTextField(
                            value = inputM,
                            onValueChange = { if (it.all { char -> char.isDigit() }) inputM = it },
                            label = { Text("m", fontSize = 10.sp) },
                            trailingIcon = {
                                if (inputM.isNotEmpty()) {
                                    IconButton(onClick = { inputM = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = "Clear m", modifier = Modifier.size(16.dp))
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                        )
                    }

                    val aVal = inputA.toLongOrNull() ?: 1L
                    val bVal = inputB.toLongOrNull() ?: 0L
                    val mVal = inputM.toLongOrNull() ?: 2L
                    
                    val safeM = mVal.coerceIn(2, 50) // clamp modulus for clean walkthrough
                    val safeA = aVal.coerceIn(1, 100)
                    val safeB = bVal.coerceIn(0, 100)

                    Spacer(modifier = Modifier.height(10.dp))

                    val gcdVal = MathUtils.gcd(safeA, safeM)
                    val isSolvable = safeB % gcdVal == 0L

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(if (isDark) Color(0xFF16151E) else Color(0xFFF2EFF7), RoundedCornerShape(8.dp))
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Step-by-Step Solver: ${safeA}x ≡ ${safeB} (mod ${safeM})",
                            fontWeight = FontWeight.Bold,
                            color = activeTheme.primary,
                            fontSize = getScaledSp(10, fontSizePref)
                        )

                        Text(
                            text = "Step 1: Check Solvability\n" +
                                   "• Multiplier a = $safeA, Modulus m = $safeM.\n" +
                                   "• GCD($safeA, $safeM) = $gcdVal.\n" +
                                   "• Target b = $safeB. Does $gcdVal divide $safeB?\n" +
                                   if (isSolvable) {
                                       "✅ Yes, $safeB is divisible by $gcdVal! There are exactly $gcdVal distinct solution(s) modulo $safeM."
                                   } else {
                                       "❌ No, $safeB is NOT divisible by $gcdVal. This congruence has ZERO solutions!"
                                   },
                            fontSize = getScaledSp(10, fontSizePref),
                            color = activeTheme.onBackground.copy(alpha = 0.9f),
                            lineHeight = 14.sp
                        )

                        if (isSolvable) {
                            Spacer(modifier = Modifier.height(4.dp))
                            
                            // Let's divide by gcd of (a, m, b) if gcd > 1
                            val dA = safeA / gcdVal
                            val dB = safeB / gcdVal
                            val dM = safeM / gcdVal

                            val simplificationText = if (gcdVal > 1) {
                                "• Simplification (dividing all terms by GCD $gcdVal):\n" +
                                "  New congruence: ${dA}x ≡ ${dB} (mod ${dM})\n" +
                                "  Now we find the multiplicative inverse of $dA modulo $dM."
                            } else {
                                "• Since GCD is 1, the equation is already simplified.\n" +
                                "  Now we find the multiplicative inverse of $safeA modulo $safeM."
                            }

                            Text(
                                text = simplificationText,
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground.copy(alpha = 0.9f),
                                lineHeight = 14.sp
                            )

                            // Find inverse of dA mod dM
                            var foundInverse = -1L
                            val trials = mutableListOf<String>()
                            for (y in 0 until dM) {
                                val product = (dA * y)
                                val residue = product % dM
                                val match = residue == 1L
                                if (match && foundInverse == -1L) {
                                    foundInverse = y
                                }
                                if (y < 8) { // cap logs to keep it neat
                                    trials.add("  - Try y = $y: ($dA × $y) = $product ≡ $residue (mod $dM)${if (match) " 🎯 MATCH!" else ""}")
                                }
                            }
                            if (dM > 8) {
                                trials.add("  - ... truncated trial check up to ${dM - 1}")
                            }

                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Step 2: Find Modular Multiplicative inverse of $dA modulo $dM:\n" +
                                       trials.joinToString("\n") + "\n" +
                                       if (foundInverse != -1L) {
                                           "🏆 Found! The modular inverse of $dA mod $dM is $foundInverse."
                                       } else {
                                           "⚠️ No inverse exists since they are not coprime."
                                       },
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground.copy(alpha = 0.9f),
                                lineHeight = 14.sp
                            )

                            if (foundInverse != -1L) {
                                val intermediateSol = (foundInverse * dB) % dM
                                
                                val solutions = mutableListOf<Long>()
                                for (i in 0 until gcdVal) {
                                    solutions.add(intermediateSol + i * dM)
                                }

                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Step 3: Solve the Simplified Equation\n" +
                                           "• Multiply both sides of ${dA}x ≡ ${dB} (mod ${dM}) by the inverse $foundInverse:\n" +
                                           "  $foundInverse × (${dA}x) ≡ $foundInverse × $dB (mod $dM)\n" +
                                           "  1x ≡ ${foundInverse * dB} ≡ $intermediateSol (mod $dM)\n\n" +
                                           "Step 4: Lift solutions to original Modulus $safeM\n" +
                                           "• The complete set of $gcdVal different solution(s) modulo $safeM is/are:\n" +
                                           "  x = { " + solutions.joinToString(", ") + " } (mod $safeM)\n" +
                                           "• Examples of satisfying positive integers on the infinite number line:\n" +
                                           "  { " + solutions.map { "$it, ${it + safeM}, ${it + 2 * safeM}" }.joinToString(", ") + ", ... }",
                                    fontSize = getScaledSp(10, fontSizePref),
                                    color = activeTheme.onBackground.copy(alpha = 0.9f),
                                    lineHeight = 14.sp
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        // IF UNIT 6: Provide a detailed explanation of the Chinese Remainder Theorem with an interactive step-by-step sandbox solver!
        if (unitData.id == 6) {
            CRTSynchronizerVisualizer(
                fontSizePref = fontSizePref,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                color = if (isDark) Color(0xFF1B1A24) else Color(0xFFF9F7FC),
                border = BorderStroke(1.dp, activeTheme.glassBorder),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🔬 Guide on the Chinese Remainder Theorem (CRT)",
                        fontSize = getScaledSp(14, fontSizePref),
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isDark) Color(0xFFB39DDB) else Color(0xFF5E35B1)
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "The Chinese Remainder Theorem (CRT) is an ancient, beautiful mathematical principle that allows us to find a single mystery integer based on its remainders when divided by different pairwise coprime divisors. It is a key topic in discrete mathematics and cryptography.",
                        fontSize = getScaledSp(11, fontSizePref),
                        color = activeTheme.onBackground.copy(alpha = 0.9f),
                        lineHeight = 16.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Explanation 1: Pairwise Coprimality
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1A9575CD) else Color(0x0A5E35B1)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "🤝 Rule 1: Divisors Must Be Pairwise Coprime",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "To find a unique solution, the divisors (moduli) m₁, m₂, ... must be relatively prime to each other (coprime). This means for any two different modulus values, their Greatest Common Divisor (GCD) must equal 1 (e.g., GCD(m₁, m₂) = 1, GCD(m₂, m₃) = 1). If they aren't coprime, their cycles overlap in non-unique ways, which can cause contradictions!",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground,
                                lineHeight = 14.sp
                            )
                        }
                    }

                    // Explanation 2: The Magic Formula
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1A9575CD) else Color(0x0A5E35B1)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "🔮 Rule 2: The Magic Construction Formula",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Instead of endlessly listing candidates, we construct the solution directly using five simple numbers:\n" +
                                       "1. Total Modulus M: Multiply all your divisors (M = m₁ × m₂ × m₃).\n" +
                                       "2. Step Modulus M_i: For each system, compute M_i = M / m_i (multiplying all moduli EXCEPT the current one).\n" +
                                       "3. Multiplicative Inverse y_i: Find y_i such that M_i × y_i ≡ 1 (mod m_i).\n" +
                                       "4. Combine: Multiply the original remainder a_i by M_i by y_i, then sum all terms: x = (a₁·M₁·y₁ + a₂·M₂·y₂ + a₃·M₃·y₃) mod M.",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground,
                                lineHeight = 14.sp
                            )
                        }
                    }

                    // Explanation 3: Why it Works
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1A9575CD) else Color(0x0A5E35B1)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "✨ Rule 3: The Secret of Zero Cancellation",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFFE57373) else Color(0xFFC62828),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Why does this genius formula work? Notice that M₂ (which is m₁ × m₃) and M₃ (which is m₁ × m₂) are multiples of m₁. Therefore, they become exactly 0 when looked at modulo m₁! Under mod m₁, the entire formula collapses beautifully to a₁ × M₁ × y₁ ≡ a₁ × (1) ≡ a₁ because we designed M₁ × y₁ ≡ 1 (mod m₁).",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground,
                                lineHeight = 14.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // CRT SANDBOX INTERACTIVE LAB
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "👩‍🏫 Live CRT Sandbox Solver",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref),
                            color = if (isDark) Color(0xFFFFB74D) else Color(0xFFB15B00)
                        )
                    }
                    Text(
                        text = "Input custom remainder and modulus values below to watch the Chinese Remainder Theorem construct its unique synchronized solution step-by-step!",
                        fontSize = getScaledSp(10, fontSizePref),
                        color = activeTheme.onBackground.copy(alpha = 0.7f),
                        lineHeight = 13.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    var crtA1 by remember { mutableStateOf("2") }
                    var crtM1 by remember { mutableStateOf("3") }
                    var crtA2 by remember { mutableStateOf("3") }
                    var crtM2 by remember { mutableStateOf("5") }
                    var crtA3 by remember { mutableStateOf("2") }
                    var crtM3 by remember { mutableStateOf("7") }

                    if (crtA1.isNotEmpty() || crtM1.isNotEmpty() || crtA2.isNotEmpty() || crtM2.isNotEmpty() || crtA3.isNotEmpty() || crtM3.isNotEmpty()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            SectionClearAllButton(
                                onClear = {
                                    crtA1 = ""
                                    crtM1 = ""
                                    crtA2 = ""
                                    crtM2 = ""
                                    crtA3 = ""
                                    crtM3 = ""
                                },
                                fontSizePref = fontSizePref,
                                modifier = Modifier.padding(bottom = 6.dp)
                            )
                        }
                    }

                    Column(
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("1st Eq:", fontWeight = FontWeight.Bold, fontSize = getScaledSp(10, fontSizePref), modifier = Modifier.width(55.dp), color = activeTheme.onBackground)
                            OutlinedTextField(
                                value = crtA1,
                                onValueChange = { if (it.all { char -> char.isDigit() }) crtA1 = it },
                                label = { Text("Remainder a₁", fontSize = 10.sp) },
                                trailingIcon = {
                                    if (crtA1.isNotEmpty()) {
                                        IconButton(onClick = { crtA1 = "" }) {
                                            Icon(Icons.Default.Clear, contentDescription = "Clear a₁", modifier = Modifier.size(16.dp))
                                        }
                                    }
                                },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                                textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                            )
                            OutlinedTextField(
                                value = crtM1,
                                onValueChange = { if (it.all { char -> char.isDigit() }) crtM1 = it },
                                label = { Text("Modulus m₁", fontSize = 10.sp) },
                                trailingIcon = {
                                    if (crtM1.isNotEmpty()) {
                                        IconButton(onClick = { crtM1 = "" }) {
                                            Icon(Icons.Default.Clear, contentDescription = "Clear m₁", modifier = Modifier.size(16.dp))
                                        }
                                    }
                                },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                                textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("2nd Eq:", fontWeight = FontWeight.Bold, fontSize = getScaledSp(10, fontSizePref), modifier = Modifier.width(55.dp), color = activeTheme.onBackground)
                            OutlinedTextField(
                                value = crtA2,
                                onValueChange = { if (it.all { char -> char.isDigit() }) crtA2 = it },
                                label = { Text("Remainder a₂", fontSize = 10.sp) },
                                trailingIcon = {
                                    if (crtA2.isNotEmpty()) {
                                        IconButton(onClick = { crtA2 = "" }) {
                                            Icon(Icons.Default.Clear, contentDescription = "Clear a₂", modifier = Modifier.size(16.dp))
                                        }
                                    }
                                },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                                textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                            )
                            OutlinedTextField(
                                value = crtM2,
                                onValueChange = { if (it.all { char -> char.isDigit() }) crtM2 = it },
                                label = { Text("Modulus m₂", fontSize = 10.sp) },
                                trailingIcon = {
                                    if (crtM2.isNotEmpty()) {
                                        IconButton(onClick = { crtM2 = "" }) {
                                            Icon(Icons.Default.Clear, contentDescription = "Clear m₂", modifier = Modifier.size(16.dp))
                                        }
                                    }
                                },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                                textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("3rd Eq:", fontWeight = FontWeight.Bold, fontSize = getScaledSp(10, fontSizePref), modifier = Modifier.width(55.dp), color = activeTheme.onBackground)
                            OutlinedTextField(
                                value = crtA3,
                                onValueChange = { if (it.all { char -> char.isDigit() }) crtA3 = it },
                                label = { Text("Remainder a₃", fontSize = 10.sp) },
                                trailingIcon = {
                                    if (crtA3.isNotEmpty()) {
                                        IconButton(onClick = { crtA3 = "" }) {
                                            Icon(Icons.Default.Clear, contentDescription = "Clear a₃", modifier = Modifier.size(16.dp))
                                        }
                                    }
                                },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                                textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                            )
                            OutlinedTextField(
                                value = crtM3,
                                onValueChange = { if (it.all { char -> char.isDigit() }) crtM3 = it },
                                label = { Text("Modulus m₃", fontSize = 10.sp) },
                                trailingIcon = {
                                    if (crtM3.isNotEmpty()) {
                                        IconButton(onClick = { crtM3 = "" }) {
                                            Icon(Icons.Default.Clear, contentDescription = "Clear m₃", modifier = Modifier.size(16.dp))
                                        }
                                    }
                                },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                                textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                            )
                        }
                    }

                    val a1Val = crtA1.toLongOrNull() ?: 0L
                    val m1Val = crtM1.toLongOrNull() ?: 2L
                    val a2Val = crtA2.toLongOrNull() ?: 0L
                    val m2Val = crtM2.toLongOrNull() ?: 2L
                    val a3Val = crtA3.toLongOrNull() ?: 0L
                    val m3Val = crtM3.toLongOrNull() ?: 2L

                    val safeM1 = m1Val.coerceIn(2, 50)
                    val safeM2 = m2Val.coerceIn(2, 50)
                    val safeM3 = m3Val.coerceIn(2, 50)

                    val safeA1 = a1Val.coerceIn(0, safeM1 - 1)
                    val safeA2 = a2Val.coerceIn(0, safeM2 - 1)
                    val safeA3 = a3Val.coerceIn(0, safeM3 - 1)

                    Spacer(modifier = Modifier.height(10.dp))

                    val gcd12 = MathUtils.gcd(safeM1, safeM2)
                    val gcd23 = MathUtils.gcd(safeM2, safeM3)
                    val gcd13 = MathUtils.gcd(safeM1, safeM3)

                    val isPairwiseCoprime = (gcd12 == 1L && gcd23 == 1L && gcd13 == 1L)

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(if (isDark) Color(0xFF16151E) else Color(0xFFF2EFF7), RoundedCornerShape(8.dp))
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Step-by-Step Solver: Find x such that\n" +
                                   "x ≡ $safeA1 (mod $safeM1),  " +
                                   "x ≡ $safeA2 (mod $safeM2),  " +
                                   "x ≡ $safeA3 (mod $safeM3)",
                            fontWeight = FontWeight.Bold,
                            color = activeTheme.primary,
                            fontSize = getScaledSp(10, fontSizePref)
                        )

                        Text(
                            text = "Step 1: Check Pairwise Coprimality\n" +
                                   "• GCD($safeM1, $safeM2) = $gcd12\n" +
                                   "• GCD($safeM2, $safeM3) = $gcd23\n" +
                                   "• GCD($safeM1, $safeM3) = $gcd13\n" +
                                   if (isPairwiseCoprime) {
                                       "✅ Moduli are pairwise coprime! The CRT guarantees a unique solution modulo their product."
                                   } else {
                                       "⚠️ WARNING: The moduli are NOT pairwise coprime (GCD > 1). The CRT formula requires coprime moduli. General solutions may not exist or require specialized modular reductions."
                                   },
                            fontSize = getScaledSp(10, fontSizePref),
                            color = activeTheme.onBackground.copy(alpha = 0.9f),
                            lineHeight = 14.sp
                        )

                        if (isPairwiseCoprime) {
                            val masterM = safeM1 * safeM2 * safeM3
                            val M1 = masterM / safeM1
                            val M2 = masterM / safeM2
                            val M3 = masterM / safeM3

                            val y1 = MathUtils.modInverse(M1, safeM1) ?: 1L
                            val y2 = MathUtils.modInverse(M2, safeM2) ?: 1L
                            val y3 = MathUtils.modInverse(M3, safeM3) ?: 1L

                            val term1 = safeA1 * M1 * y1
                            val term2 = safeA2 * M2 * y2
                            val term3 = safeA3 * M3 * y3
                            val sumTerms = term1 + term2 + term3
                            val solutionX = sumTerms % masterM

                            Text(
                                text = "Step 2: Calculate Master Modulus M & Step Moduli M_i\n" +
                                       "• Master M = $safeM1 × $safeM2 × $safeM3 = $masterM\n" +
                                       "• M₁ = M / m₁ = $masterM / $safeM1 = $M1\n" +
                                       "• M₂ = M / m₂ = $masterM / $safeM2 = $M2\n" +
                                       "• M₃ = M / m₃ = $masterM / $safeM3 = $M3",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground.copy(alpha = 0.9f),
                                lineHeight = 14.sp
                            )

                            Text(
                                text = "Step 3: Calculate Modular Multiplicative Inverses y_i\n" +
                                       "• Find y₁: $M1 × y₁ ≡ 1 (mod $safeM1)  =>  ${M1 % safeM1} × y₁ ≡ 1 (mod $safeM1).  =>  y₁ = $y1\n" +
                                       "• Find y₂: $M2 × y₂ ≡ 1 (mod $safeM2)  =>  ${M2 % safeM2} × y₂ ≡ 1 (mod $safeM2).  =>  y₂ = $y2\n" +
                                       "• Find y₃: $M3 × y₃ ≡ 1 (mod $safeM3)  =>  ${M3 % safeM3} × y₃ ≡ 1 (mod $safeM3).  =>  y₃ = $y3",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground.copy(alpha = 0.9f),
                                lineHeight = 14.sp
                            )

                            Text(
                                text = "Step 4: Combine the Terms & Find Solution modulo M\n" +
                                       "• x ≡ (a₁ × M₁ × y₁ + a₂ × M₂ × y₂ + a₃ × M₃ × y₃) mod M\n" +
                                       "• x = ($safeA1 × $M1 × $y1  +  $safeA2 × $M2 × $y2  +  $safeA3 × $M3 × $y3) mod $masterM\n" +
                                       "• x = ($term1 + $term2 + $term3) mod $masterM = $sumTerms mod $masterM\n" +
                                       "• x = $solutionX (mod $masterM)",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground.copy(alpha = 0.9f),
                                lineHeight = 14.sp
                            )

                            Text(
                                text = "Step 5: Classroom Verification Check\n" +
                                       "• Does $solutionX mod $safeM1 = $safeA1?   ${if (solutionX % safeM1 == safeA1) "✅ Yes!" else "❌ No"}\n" +
                                       "• Does $solutionX mod $safeM2 = $safeA2?   ${if (solutionX % safeM2 == safeA2) "✅ Yes!" else "❌ No"}\n" +
                                       "• Does $solutionX mod $safeM3 = $safeA3?   ${if (solutionX % safeM3 == safeA3) "✅ Yes!" else "❌ No"}\n\n" +
                                       "🏆 Conclusion: The smallest positive integer solution is $solutionX. The general solutions are of the form $solutionX + $masterM·k, on the infinite number line: { $solutionX, ${solutionX + masterM}, ${solutionX + 2 * masterM}, ... }",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground.copy(alpha = 0.9f),
                                lineHeight = 14.sp
                            )
                        } else {
                            Text(
                                text = "Since moduli are not pairwise coprime, the standard CRT formula cannot be executed automatically. Please adjust moduli to be pairwise relatively prime (e.g., 3, 5, 7) to run the master algorithm walkthrough.",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = Color(0xFFC62828),
                                lineHeight = 14.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        // IF UNIT 7: Provide a detailed explanation of primitive roots, discrete logarithms, and interactive cycles solver!
        if (unitData.id == 7) {
            PrimitiveRootsVisualizer(
                fontSizePref = fontSizePref,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                color = if (isDark) Color(0xFF1B1A24) else Color(0xFFF9F7FC),
                border = BorderStroke(1.dp, activeTheme.glassBorder),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🔬 Guide on Primitive Roots & Discrete Logarithms",
                        fontSize = getScaledSp(14, fontSizePref),
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isDark) Color(0xFFB39DDB) else Color(0xFF5E35B1)
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "To understand modern cybersecurity, we start with a very special clock multiplication pattern. Let's break down how primitive roots work and why modern digital shields rely on them:",
                        fontSize = getScaledSp(11, fontSizePref),
                        color = activeTheme.onBackground.copy(alpha = 0.9f),
                        lineHeight = 16.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Explanation 1: Clock multiplication
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1A9575CD) else Color(0x0A5E35B1)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "🔄 Rule 1: Multiplication Cycles (The Clock Multiplier)",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Standard clock arithmetic uses addition. But for encryption, we use MULTIPLICATION! We select a modulus 'p' (usually a prime) and multiply a starting number 'g' by itself repeatedly, reducing modulo 'p' each time. Note that since multiplying by 0 always stays 0, we throw away 0 and only use the numbers {1, 2, ..., p-1}.",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground,
                                lineHeight = 14.sp
                            )
                        }
                    }

                    // Explanation 2: Primitive Roots explained simply
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1A9575CD) else Color(0x0A5E35B1)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "🔑 Rule 2: What is a Primitive Root / Generator?",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "A number 'g' is called a Primitive Root (or Generator) modulo 'p' if its powers visit EVERY SINGLE number in {1, 2, ..., p-1} exactly once before returning to 1! This means the cycle is as large as possible (size p-1). If a candidate loops back to 1 too early, it's NOT a primitive root because it leaves some numbers unvisited.",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground,
                                lineHeight = 14.sp
                            )
                        }
                    }

                    // Explanation 3: Discrete Logarithm explained simply
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1A9575CD) else Color(0x0A5E35B1)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "🛡️ Rule 3: The Discrete Logarithm (Unbreakable Lock)",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFFE57373) else Color(0xFFC62828),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "If you choose a generator g and calculate g^x ≡ h (mod p), finding 'h' is super fast (modular exponentiation). But if helper Bob only knows g, h, and p, finding 'x' (how many hops it took to land on h) is extremely hard! This is the Discrete Logarithm Problem. There is no simple algebraic formula to reverse it. On huge prime numbers with hundreds of digits, even supercomputers would take trillions of years to guess the matching 'x'. This forms the core shield of bank transactions and HTTPS secure connections!",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground,
                                lineHeight = 14.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // GEN-CYCLE SANDBOX INTERACTIVE LAB
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "👩‍🏫 Live Primitive Root & Discrete Log Sandbox",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref),
                            color = if (isDark) Color(0xFFFFB74D) else Color(0xFFB15B00)
                        )
                    }
                    Text(
                        text = "Input intermediate values to see how a base is analyzed for being a primitive root generator, trace the power cycles, and solve discrete log secrets step-by-step!",
                        fontSize = getScaledSp(10, fontSizePref),
                        color = activeTheme.onBackground.copy(alpha = 0.7f),
                        lineHeight = 13.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    var inputP by remember { mutableStateOf("7") }
                    var inputG by remember { mutableStateOf("3") }
                    var inputH by remember { mutableStateOf("5") }

                    if (inputP.isNotEmpty() || inputG.isNotEmpty() || inputH.isNotEmpty()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            SectionClearAllButton(
                                onClear = {
                                    inputP = ""
                                    inputG = ""
                                    inputH = ""
                                },
                                fontSizePref = fontSizePref,
                                modifier = Modifier.padding(bottom = 6.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = inputP,
                            onValueChange = { if (it.all { char -> char.isDigit() }) inputP = it },
                            label = { Text("Prime p", fontSize = 10.sp) },
                            singleLine = true,
                            modifier = Modifier.weight(1.5f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                        )
                        OutlinedTextField(
                            value = inputG,
                            onValueChange = { if (it.all { char -> char.isDigit() }) inputG = it },
                            label = { Text("Base g", fontSize = 10.sp) },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                        )
                        OutlinedTextField(
                            value = inputH,
                            onValueChange = { if (it.all { char -> char.isDigit() }) inputH = it },
                            label = { Text("Target h", fontSize = 10.sp) },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                        )
                    }

                    val pVal = inputP.toLongOrNull() ?: 7L
                    val safeP = pVal.coerceIn(3, 43) // Clamp modulus for beautiful cycle logs
                    val isTruePrime = MathUtils.isPrime(safeP)

                    val gVal = inputG.toLongOrNull() ?: 3L
                    val safeG = gVal.coerceIn(1, safeP - 1)

                    val hVal = inputH.toLongOrNull() ?: 5L
                    val safeH = hVal.coerceIn(1, safeP - 1)

                    Spacer(modifier = Modifier.height(10.dp))

                    val order = MathUtils.getOrder(safeG, safeP)
                    val isRoot = MathUtils.isPrimitiveRoot(safeG, safeP)

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(if (isDark) Color(0xFF16151E) else Color(0xFFF2EFF7), RoundedCornerShape(8.dp))
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Step-by-Step Cycle Calculator: Base $safeG modulo $safeP",
                            fontWeight = FontWeight.Bold,
                            color = activeTheme.primary,
                            fontSize = getScaledSp(10, fontSizePref)
                        )

                        Text(
                            text = "Step 1: Primality & Range Check\n" +
                                   "• Your chosen modulus p is $safeP.\n" +
                                   "• Is p a prime number? ${if (isTruePrime) "✅ Yes! (Perfect for learning primitive roots)" else "⚠️ No! (Note: primitive roots are normally studied modulo primes)."}\n" +
                                   "• Base g = $safeG. GCD($safeG, $safeP) = ${MathUtils.gcd(safeG, safeP)}.",
                            fontSize = getScaledSp(10, fontSizePref),
                            color = activeTheme.onBackground.copy(alpha = 0.9f),
                            lineHeight = 14.sp
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        // Compute consecutive power residues
                        val powerSteps = mutableListOf<String>()
                        val generatedSet = mutableSetOf<Long>()
                        var currentPower = 1L
                        var hasFirstOneIndex = -1L

                        for (k in 1 until safeP) {
                            currentPower = (currentPower * safeG) % safeP
                            generatedSet.add(currentPower)
                            if (currentPower == 1L && hasFirstOneIndex == -1L) {
                                hasFirstOneIndex = k
                            }
                            if (k <= 20) { // Limit items to prevent overflow in display
                                powerSteps.add("  - Exponent $k: $safeG^$k ≡ $currentPower (mod $safeP)")
                            }
                        }
                        if (safeP > 21) {
                            powerSteps.add("  - ... truncated listings up to exponent ${safeP - 1}.")
                        }

                        Text(
                            text = "Step 2: Walk Through Power Cycle Residues\n" +
                                   "Let's repeatedly multiply by $safeG modulo $safeP:\n" +
                                   powerSteps.joinToString("\n"),
                            fontSize = getScaledSp(10, fontSizePref),
                            color = activeTheme.onBackground.copy(alpha = 0.9f),
                            lineHeight = 14.sp
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Step 3: Analyze Generator Capabilities\n" +
                                   "• Set of unique visited numbers: { " + generatedSet.sorted().joinToString(", ") + " } (Size: ${generatedSet.size}).\n" +
                                   "• Exponent cycle order (first time powers return to 1): Order($safeG) = $order.\n" +
                                   "• Is $safeG a Primitive Root? " +
                                   if (isRoot) {
                                       "🏆 YES! It generated all ${safeP - 1} possible non-zero values uniquely! It acts as a perfect generator."
                                   } else {
                                       "❌ NO. It looped back to 1 on exponent k = $order and only generated ${generatedSet.size} values (expected ${safeP - 1})."
                                   },
                            fontSize = getScaledSp(10, fontSizePref),
                            color = activeTheme.onBackground.copy(alpha = 0.9f),
                            lineHeight = 14.sp
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        // Discrete Log Solver
                        val logAns = MathUtils.findDiscreteLog(safeG, safeH, safeP)
                        Text(
                            text = "Step 4: Solve the Discrete Logarithm encryption puzzle\n" +
                                   "• Puzzle: Solve for secret exponent x: $safeG^x ≡ $safeH (mod $safeP).\n" +
                                   "• Look up target remainder $safeH in our power steps table above:\n" +
                                   if (logAns != null) {
                                       "🏆 Success! We found $safeG^$logAns ≡ $safeH (mod $safeP).\n  The secret discrete logarithm is x = $logAns!"
                                   } else {
                                       "❌ No solution! Since base $safeG is not a generator (primitive root), it never visits $safeH mod $safeP."
                                   },
                            fontSize = getScaledSp(10, fontSizePref),
                            color = activeTheme.onBackground.copy(alpha = 0.9f),
                            lineHeight = 14.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        // IF UNIT 8: Provide a detailed explanation of RSA, asymmetric cryptography, and interactive workbench!
        if (unitData.id == 8) {
            RSAPipelineVisualizer(
                fontSizePref = fontSizePref,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                color = if (isDark) Color(0xFF14221F) else Color(0xFFF1F8F6),
                border = BorderStroke(1.dp, activeTheme.glassBorder),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🔐 Expert Guide: Understanding Asymmetric Encryption & RSA",
                        fontSize = getScaledSp(14, fontSizePref),
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isDark) Color(0xFF80CBC4) else Color(0xFF00796B)
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "RSA is named after its creators (Rivest, Shamir, and Adleman). It is called 'Asymmetric' (unequal) because it uses TWO different keys: a Public Key to secure your messages, and a Private Key to open them! Let's understand this fascinating lock-and-key design simply:",
                        fontSize = getScaledSp(11, fontSizePref),
                        color = activeTheme.onBackground.copy(alpha = 0.9f),
                        lineHeight = 16.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Key concept cards
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1A00CBC4) else Color(0x0A00796B)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "🔑 Concept 1: The Prime Seed Principle",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Computers are incredibly fast, but there is one thing that puzzles even supercomputers: finding which secret prime numbers were multiplied together to make a huge number! This is the Prime Factorization Problem. Multiplying two numbers p and q to get n is instant. But if someone only knows n, working backward to find p and q is like trying to un-mix two glasses of milk!",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground,
                                lineHeight = 14.sp
                            )
                        }
                    }

                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1A00CBC4) else Color(0x0A00796B)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "⏳ Concept 2: Euler's Totient (Secret Mechanical Wheel)",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Using Euler's Totient function φ(n) = (p-1) × (q-1), we calculate the secret size of our key generator cycle. This value is kept confidential. It is used to generate the private key 'd' relative to the public key 'e' such that (e × d) ≡ 1 mod φ(n). Because only the receiver knows p and q, only they can compute φ(n), and thus only they can find the secret 'd'!",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground,
                                lineHeight = 14.sp
                            )
                        }
                    }

                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1A00CBC4) else Color(0x0A00796B)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "🛡️ Concept 3: The Asymmetric Lock and Key",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFF64B5F6) else Color(0xFF1565C0),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "• Public Key (e, n): This is like an open padlock. Anyone can snap it shut by calculating C = M^e mod n.\n" +
                                       "• Private Key (d): This is the secret physical key. Only the creator has d, and computes M = C^d mod n to reverse the encryption and retrieve the original message M.",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground,
                                lineHeight = 14.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // RSA INTERACTIVE WORKBENCH LAB
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "🛠️ Multi-Stage RSA Encryption Sandbox Workbench",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref),
                            color = if (isDark) Color(0xFF80CBC4) else Color(0xFF004D40)
                        )
                    }
                    Text(
                        text = "Customize the secret primes and see how the mathematical puzzle locks are constructed, signed, and solved step-by-step with real equations!",
                        fontSize = getScaledSp(10, fontSizePref),
                        color = activeTheme.onBackground.copy(alpha = 0.7f),
                        lineHeight = 13.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    var rsaP by remember { mutableStateOf("5") }
                    var rsaQ by remember { mutableStateOf("11") }
                    var rsaE by remember { mutableStateOf("3") }
                    var rsaM by remember { mutableStateOf("7") }

                    if (rsaP.isNotEmpty() || rsaQ.isNotEmpty() || rsaE.isNotEmpty() || rsaM.isNotEmpty()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            SectionClearAllButton(
                                onClear = {
                                    rsaP = ""
                                    rsaQ = ""
                                    rsaE = ""
                                    rsaM = ""
                                },
                                fontSizePref = fontSizePref,
                                modifier = Modifier.padding(bottom = 6.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = rsaP,
                            onValueChange = { if (it.all { char -> char.isDigit() }) rsaP = it },
                            label = { Text("Prime p", fontSize = 10.sp) },
                            trailingIcon = {
                                if (rsaP.isNotEmpty()) {
                                    IconButton(onClick = { rsaP = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = "Clear p", modifier = Modifier.size(16.dp))
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                        )
                        OutlinedTextField(
                            value = rsaQ,
                            onValueChange = { if (it.all { char -> char.isDigit() }) rsaQ = it },
                            label = { Text("Prime q", fontSize = 10.sp) },
                            trailingIcon = {
                                if (rsaQ.isNotEmpty()) {
                                    IconButton(onClick = { rsaQ = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = "Clear q", modifier = Modifier.size(16.dp))
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                        )
                        OutlinedTextField(
                            value = rsaE,
                            onValueChange = { if (it.all { char -> char.isDigit() }) rsaE = it },
                            label = { Text("Exponent e", fontSize = 10.sp) },
                            trailingIcon = {
                                if (rsaE.isNotEmpty()) {
                                    IconButton(onClick = { rsaE = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = "Clear e", modifier = Modifier.size(16.dp))
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                        )
                        OutlinedTextField(
                            value = rsaM,
                            onValueChange = { if (it.all { char -> char.isDigit() }) rsaM = it },
                            label = { Text("Message M", fontSize = 10.sp) },
                            trailingIcon = {
                                if (rsaM.isNotEmpty()) {
                                    IconButton(onClick = { rsaM = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = "Clear M", modifier = Modifier.size(16.dp))
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.weight(1.2f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(11, fontSizePref))
                        )
                    }

                    val pVal = rsaP.toLongOrNull() ?: 5L
                    val qVal = rsaQ.toLongOrNull() ?: 11L
                    val eVal = rsaE.toLongOrNull() ?: 3L
                    val mVal = rsaM.toLongOrNull() ?: 7L

                    val isPPrime = MathUtils.isPrime(pVal)
                    val isQPrime = MathUtils.isPrime(qVal)
                    val nVal = pVal * qVal
                    val phiVal = if (pVal > 1 && qVal > 1) (pVal - 1) * (qVal - 1) else 1L
                    val gcdEPhi = MathUtils.gcd(eVal, phiVal)
                    val isValidE = gcdEPhi == 1L
                    val dVal = if (isValidE) MathUtils.modInverse(eVal, phiVal) else null

                    val safeM = if (nVal > 1) mVal % nVal else 0L
                    val encryptedC = if (nVal > 1) MathUtils.modExponentiation(safeM, eVal, nVal) else 0L
                    val decryptedM = if (dVal != null && nVal > 1) MathUtils.modExponentiation(encryptedC, dVal, nVal) else null

                    Spacer(modifier = Modifier.height(10.dp))

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(if (isDark) Color(0xFF111D1A) else Color(0xFFE0F2F1), RoundedCornerShape(8.dp))
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Diagnostic Row with Tags
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            val badgeModifier = Modifier.weight(1f).padding(vertical = 2.dp)
                            
                            // Prime P tag
                            Surface(
                                color = if (isPPrime) Color(0x334CAF50) else Color(0x33F44336),
                                shape = RoundedCornerShape(4.dp),
                                modifier = badgeModifier
                            ) {
                                Text(
                                    text = if (isPPrime) "✓ p=$pVal is prime" else "✗ p=$pVal composite",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isPPrime) Color(0xFF2E7D32) else Color(0xFFC62828),
                                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                    modifier = Modifier.padding(4.dp)
                                )
                            }

                            // Prime Q tag
                            Surface(
                                color = if (isQPrime) Color(0x334CAF50) else Color(0x33F44336),
                                shape = RoundedCornerShape(4.dp),
                                modifier = badgeModifier
                            ) {
                                Text(
                                    text = if (isQPrime) "✓ q=$qVal is prime" else "✗ q=$qVal composite",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isQPrime) Color(0xFF2E7D32) else Color(0xFFC62828),
                                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                    modifier = Modifier.padding(4.dp)
                                )
                            }

                            // Exponent tag
                            Surface(
                                color = if (isValidE) Color(0x334CAF50) else Color(0x33F44336),
                                shape = RoundedCornerShape(4.dp),
                                modifier = badgeModifier
                            ) {
                                Text(
                                    text = if (isValidE) "✓ e=$eVal is coprime" else "✗ e=$eVal invalid",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isValidE) Color(0xFF2E7D32) else Color(0xFFC62828),
                                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                    modifier = Modifier.padding(4.dp)
                                )
                            }
                        }

                        // Stages breakdown
                        Text(
                            text = "Stage 1: Modulus & Totient Computations",
                            fontWeight = FontWeight.Bold,
                            color = activeTheme.primary,
                            fontSize = getScaledSp(10, fontSizePref)
                        )
                        Text(
                            text = "• Modulus n = p × q = $pVal × $qVal = $nVal. This is your public RSA clock size.\n" +
                                   "• Euler's Totient φ(n) = (p-1) × (q-1) = ${pVal - 1} × ${qVal - 1} = $phiVal.\n" +
                                   "  (Only someone knowing the secret p and q can find φ(n) quickly!)",
                            fontSize = getScaledSp(9, fontSizePref),
                            color = activeTheme.onBackground.copy(alpha = 0.9f),
                            lineHeight = 13.sp
                        )

                        Text(
                            text = "Stage 2: RSA Key Pairs Assembled",
                            fontWeight = FontWeight.Bold,
                            color = activeTheme.primary,
                            fontSize = getScaledSp(10, fontSizePref)
                        )
                        Text(
                            text = "• Public Key Lock = (e = $eVal, n = $nVal).\n" +
                                   "• Private Key d = modInverse($eVal, $phiVal) ≡ ${dVal ?: "N/A"}.\n" +
                                   "  Check: (e × d) = ($eVal × ${dVal ?: "N/A"}) = ${if (dVal != null) eVal * dVal else "N/A"} ≡ ${if (dVal != null) (eVal * dVal) % phiVal else "N/A"} (mod $phiVal).",
                            fontSize = getScaledSp(9, fontSizePref),
                            color = activeTheme.onBackground.copy(alpha = 0.9f),
                            lineHeight = 13.sp
                        )

                        Spacer(modifier = Modifier.height(2.dp))

                        // Visual encryption flow
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // Encryption side
                            Card(
                                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x3300CBC4) else Color(0x1F00796B)),
                                border = BorderStroke(1.dp, if (isDark) Color(0xFF00796B) else Color(0xFF80CBC4)),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(modifier = Modifier.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "🔒 Encryption Lock",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = getScaledSp(9, fontSizePref),
                                        color = if (isDark) Color(0xFF80CBC4) else Color(0xFF004D40)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Formula: M^e mod n = C\n" +
                                               "$safeM^$eVal mod $nVal\n" +
                                               "Ciphertext C = $encryptedC",
                                        fontSize = getScaledSp(8, fontSizePref),
                                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                        lineHeight = 12.sp,
                                        color = activeTheme.onBackground
                                    )
                                }
                            }

                            // Decryption side
                            Card(
                                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x334CAF50) else Color(0x1F81C784)),
                                border = BorderStroke(1.dp, if (isDark) Color(0xFF2E7D32) else Color(0xFF81C784)),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(modifier = Modifier.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "🗝️ Decryption Key",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = getScaledSp(9, fontSizePref),
                                        color = if (isDark) Color(0xFF81C784) else Color(0xFF1B5E20)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = if (dVal != null) {
                                            "Formula: C^d mod n = M'\n" +
                                            "$encryptedC^$dVal mod $nVal\n" +
                                            "Decrypted M' = $decryptedM"
                                        } else {
                                            "Awaiting a valid\ncoprime exponent\ne to find d."
                                        },
                                        fontSize = getScaledSp(8, fontSizePref),
                                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                        lineHeight = 12.sp,
                                        color = activeTheme.onBackground
                                    )
                                }
                            }
                        }

                        // Complete Verification Tag
                        if (dVal != null && decryptedM == safeM) {
                            Surface(
                                color = if (isDark) Color(0xFF1B3020) else Color(0xFFE8F5E9),
                                shape = RoundedCornerShape(4.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center
                                ) {
                                    Text(
                                        text = "🤝 The Magic of Asymmetric Cryptography: original message $safeM is perfectly decrypted!",
                                        fontSize = getScaledSp(8, fontSizePref),
                                        fontWeight = FontWeight.Bold,
                                        color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)
                                    )
                                }
                            }
                        } else if (dVal == null) {
                            Text(
                                text = "⚠️ Exponent e = $eVal is not coprime with φ(n) = $phiVal! Please try e = 3 or other divisors that share no factors with $phiVal.",
                                fontSize = getScaledSp(8, fontSizePref),
                                color = Color(0xFFD32F2F),
                                lineHeight = 11.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        // IF UNIT 9: Detailed educational guide on Diffie-Hellman Key Exchange with custom paint analogy & interactive engine!
        if (unitData.id == 9) {
            Surface(
                color = if (isDark) Color(0xFF161F30) else Color(0xFFF0F4F8),
                border = BorderStroke(1.dp, activeTheme.glassBorder),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🤝 Expert Guide: Diffie-Hellman Key Exchange (DH)",
                        fontSize = getScaledSp(14, fontSizePref),
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isDark) Color(0xFF90CAF9) else Color(0xFF1565C0)
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Imagine you and a friend want to share a secret color (or mathematical key) without anyone else eavesdropping, even if they see everything you send to each other! The Diffie-Hellman protocol solved this puzzle in 1976. Let's learn how it works with the famous Paint-Mixing Analogy and the real modular arithmetic used by smartphones today.",
                        fontSize = getScaledSp(11, fontSizePref),
                        color = activeTheme.onBackground.copy(alpha = 0.9f),
                        lineHeight = 16.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // 🎨 SECTION 1: THE PAINT MIXING ANALOGY (Visual Concept)
                    Text(
                        text = "🎨 The Classic Paint-Mixing Analogy",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(12, fontSizePref),
                        color = if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100)
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1590CAF9) else Color(0x0F1565C0)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "How color mixing models the math:",
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            // 5 steps in the color mixing analogy
                            val stepsText = listOf(
                                "1. Shared Base: Alice and Bob publicly agree on a starting common color (e.g., Yellow 🟡). Eavesdropper Eve also sees this.",
                                "2. Secret Colors: Alice picks a secret color (e.g., Red 🔴) and Bob picks a secret color (e.g., Blue 🔵). They never share these secrets!",
                                "3. First Mix: Alice mixes Yellow + Red to get Orange 🟠. Bob mixes Yellow + Blue to get Green 🟢.",
                                "4. The Exchange: They swap their mixtures publicly. Eve sees Orange 🟠 and Green 🟢, but cannot 'unmix' them to discover the secret Red or Blue!",
                                "5. Final Secret Key: Alice adds her secret Red 🔴 to Bob's Green 🟢 to get Brown 🟤. Bob adds his secret Blue 🔵 to Alice's Orange 🟠 to get Brown 🟤. Both have created the EXACT SAME SECRET COLOR without Eve ever knowing how!"
                            )

                            stepsText.forEach { step ->
                                Text(
                                    text = step,
                                    fontSize = getScaledSp(10, fontSizePref),
                                    color = activeTheme.onBackground.copy(alpha = 0.9f),
                                    lineHeight = 14.sp,
                                    modifier = Modifier.padding(vertical = 2.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // 🛡️ SECTION 2: THE MATHEMATICAL TRAPDOOR
                    Text(
                        text = "🛡️ The Mathematical Trapdoor Function",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(12, fontSizePref),
                        color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1590CAF9) else Color(0x0F1565C0)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "Instead of mixing paints, computers use modular powers! Here is how the mathematics guarantees security:",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground,
                                lineHeight = 14.sp
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "• Why is it secure? Powers in modular arithmetic dance randomly around the clock! Calculating g^x mod p is extremely fast (modular exponentiation). But if you only know public g, p, and the result, finding the secret exponent x is incredibly difficult. This is the Discrete Logarithm Problem!\n" +
                                       "• Why do the secrets match? Under modular powers: (g^a)^b ≡ g^(ab) ≡ (g^b)^a mod p. Mathematically, the order of scaling doesn't change the outcome, so both Alice and Bob arrive at the exact same secret key!",
                                fontSize = getScaledSp(10, fontSizePref),
                                color = activeTheme.onBackground.copy(alpha = 0.9f),
                                lineHeight = 14.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // 🛠️ SECTION 3: INTERACTIVE WORKBENCH LAB
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "🛠️ Interactive Diffie-Hellman Key Exchange Workbench",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref),
                            color = if (isDark) Color(0xFF90CAF9) else Color(0xFF0D47A1)
                        )
                    }
                    Text(
                        text = "Set up your own shared modulus, base, and secret keys to simulate a cryptographic session live! Trace how public keys are computed, swapped, and combined to generate identical matching secrets.",
                        fontSize = getScaledSp(10, fontSizePref),
                        color = activeTheme.onBackground.copy(alpha = 0.7f),
                        lineHeight = 13.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    var dhP by remember { mutableStateOf("17") }
                    var dhG by remember { mutableStateOf("3") }
                    var dhPrivAlice by remember { mutableStateOf("5") }
                    var dhPrivBob by remember { mutableStateOf("6") }

                    if (dhP.isNotEmpty() || dhG.isNotEmpty() || dhPrivAlice.isNotEmpty() || dhPrivBob.isNotEmpty()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            SectionClearAllButton(
                                onClear = {
                                    dhP = ""
                                    dhG = ""
                                    dhPrivAlice = ""
                                    dhPrivBob = ""
                                },
                                fontSizePref = fontSizePref,
                                modifier = Modifier.padding(bottom = 6.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = dhP,
                            onValueChange = { if (it.all { char -> char.isDigit() }) dhP = it },
                            label = { Text("Shared Prime p", fontSize = 9.sp) },
                            trailingIcon = {
                                if (dhP.isNotEmpty()) {
                                    IconButton(onClick = { dhP = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = "Clear p", modifier = Modifier.size(16.dp))
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.weight(1.2f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(10, fontSizePref))
                        )
                        OutlinedTextField(
                            value = dhG,
                            onValueChange = { if (it.all { char -> char.isDigit() }) dhG = it },
                            label = { Text("Shared Base g", fontSize = 9.sp) },
                            trailingIcon = {
                                if (dhG.isNotEmpty()) {
                                    IconButton(onClick = { dhG = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = "Clear g", modifier = Modifier.size(16.dp))
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(10, fontSizePref))
                        )
                        OutlinedTextField(
                            value = dhPrivAlice,
                            onValueChange = { if (it.all { char -> char.isDigit() }) dhPrivAlice = it },
                            label = { Text("Alice Secret a", fontSize = 9.sp) },
                            trailingIcon = {
                                if (dhPrivAlice.isNotEmpty()) {
                                    IconButton(onClick = { dhPrivAlice = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = "Clear a", modifier = Modifier.size(16.dp))
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(10, fontSizePref))
                        )
                        OutlinedTextField(
                            value = dhPrivBob,
                            onValueChange = { if (it.all { char -> char.isDigit() }) dhPrivBob = it },
                            label = { Text("Bob Secret b", fontSize = 9.sp) },
                            trailingIcon = {
                                if (dhPrivBob.isNotEmpty()) {
                                    IconButton(onClick = { dhPrivBob = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = "Clear b", modifier = Modifier.size(16.dp))
                                    }
                                }
                            },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(10, fontSizePref))
                        )
                    }

                    val pVal = dhP.toLongOrNull() ?: 17L
                    val safeP = pVal.coerceIn(3, 997) // Protect against extreme user input lag
                    val isPrimeP = MathUtils.isPrime(safeP)

                    val gVal = dhG.toLongOrNull() ?: 3L
                    val safeG = gVal.coerceIn(1, safeP - 1)

                    val aPriv = dhPrivAlice.toLongOrNull() ?: 5L
                    val bPriv = dhPrivBob.toLongOrNull() ?: 6L

                    val safeA = aPriv.coerceIn(1, safeP - 1)
                    val safeB = bPriv.coerceIn(1, safeP - 1)

                    // Computations
                    // 1. Public keys
                    val pubAlice = MathUtils.modExponentiation(safeG, safeA, safeP)
                    val pubBob = MathUtils.modExponentiation(safeG, safeB, safeP)

                    // 2. Shared secret
                    val secretAliceComp = MathUtils.modExponentiation(pubBob, safeA, safeP)
                    val secretBobComp = MathUtils.modExponentiation(pubAlice, safeB, safeP)

                    Spacer(modifier = Modifier.height(10.dp))

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(if (isDark) Color(0xFF0F1824) else Color(0xFFE8EAF6), RoundedCornerShape(8.dp))
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Math diagnostics row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            val badgeModifier = Modifier.weight(1f).padding(vertical = 2.dp)
                            
                            // Prime P diagnostic
                            Surface(
                                color = if (isPrimeP) Color(0x334CAF50) else Color(0x33F44336),
                                shape = RoundedCornerShape(4.dp),
                                modifier = badgeModifier
                            ) {
                                Text(
                                    text = if (isPrimeP) "✓ p=$safeP is prime" else "✗ p=$safeP is composite",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isPrimeP) Color(0xFF2E7D32) else Color(0xFFC62828),
                                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                    modifier = Modifier.padding(4.dp)
                                )
                            }

                            // Base prime gcd diagnostic
                            val isCoprimeG = MathUtils.gcd(safeG, safeP) == 1L
                            Surface(
                                color = if (isCoprimeG) Color(0x334CAF50) else Color(0x33F44336),
                                shape = RoundedCornerShape(4.dp),
                                modifier = badgeModifier
                            ) {
                                Text(
                                    text = if (isCoprimeG) "✓ GCD(g,p)=1" else "✗ Shared root error",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isCoprimeG) Color(0xFF2E7D32) else Color(0xFFC62828),
                                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                    modifier = Modifier.padding(4.dp)
                                )
                            }
                        }

                        // Complete exchange steps visual map
                        Text(
                            text = "Stage 1: Establishing Public Parameters",
                            fontWeight = FontWeight.Bold,
                            color = activeTheme.primary,
                            fontSize = getScaledSp(10, fontSizePref)
                        )
                        Text(
                            text = "• Modulus p = $safeP, Base g = $safeG.\n" +
                                   "• These are shared publicly. Anyone can see them.",
                            fontSize = getScaledSp(9, fontSizePref),
                            color = activeTheme.onBackground.copy(alpha = 0.9f),
                            lineHeight = 13.sp
                        )

                        Text(
                            text = "Stage 2: Key Generation & Exchange",
                            fontWeight = FontWeight.Bold,
                            color = activeTheme.primary,
                            fontSize = getScaledSp(10, fontSizePref)
                        )

                        // Dual Columns for Alice and Bob
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // Alice side
                            Card(
                                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x221565C0) else Color(0x151565C0)),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text(
                                        text = "👩‍💻 Alice's Session",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = getScaledSp(9, fontSizePref),
                                        color = if (isDark) Color(0xFF90CAF9) else Color(0xFF1565C0)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "• Private secret a = $safeA\n" +
                                               "• Computes Public A:\n" +
                                               "  A ≡ g^a mod p\n" +
                                               "  A ≡ $safeG^$safeA mod $safeP\n" +
                                               "  Public A = $pubAlice\n\n" +
                                               "• Swaps with Bob:\n" +
                                               "  Sends A ($pubAlice), gets B ($pubBob)",
                                        fontSize = getScaledSp(8, fontSizePref),
                                        lineHeight = 11.sp,
                                        color = activeTheme.onBackground
                                    )
                                }
                            }

                            // Bob side
                            Card(
                                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x22AD1457) else Color(0x15AD1457)),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text(
                                        text = "👨‍💻 Bob's Session",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = getScaledSp(9, fontSizePref),
                                        color = if (isDark) Color(0xFFF48FB1) else Color(0xFF880E4F)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "• Private secret b = $safeB\n" +
                                               "• Computes Public B:\n" +
                                               "  B ≡ g^b mod p\n" +
                                               "  B ≡ $safeG^$safeB mod $safeP\n" +
                                               "  Public B = $pubBob\n\n" +
                                               "• Swaps with Alice:\n" +
                                               "  Sends B ($pubBob), gets A ($pubAlice)",
                                        fontSize = getScaledSp(8, fontSizePref),
                                        lineHeight = 11.sp,
                                        color = activeTheme.onBackground
                                    )
                                }
                            }
                        }

                        Text(
                            text = "Stage 3: Shared Secret Computation",
                            fontWeight = FontWeight.Bold,
                            color = activeTheme.primary,
                            fontSize = getScaledSp(10, fontSizePref)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // Alice final calculation
                            Card(
                                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x221565C0) else Color(0x151565C0)),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text(
                                        text = "Alice computes:",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = getScaledSp(8, fontSizePref),
                                        color = activeTheme.onBackground
                                    )
                                    Text(
                                        text = "S ≡ B^a mod p\n" +
                                               "S ≡ $pubBob^$safeA mod $safeP\n" +
                                               "S = $secretAliceComp",
                                        fontSize = getScaledSp(8, fontSizePref),
                                        lineHeight = 11.sp,
                                        color = activeTheme.onBackground
                                    )
                                }
                            }

                            // Bob final calculation
                            Card(
                                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x22AD1457) else Color(0x15AD1457)),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text(
                                        text = "Bob computes:",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = getScaledSp(8, fontSizePref),
                                        color = activeTheme.onBackground
                                    )
                                    Text(
                                        text = "S ≡ A^b mod p\n" +
                                               "S ≡ $pubAlice^$safeB mod $safeP\n" +
                                               "S = $secretBobComp",
                                        fontSize = getScaledSp(8, fontSizePref),
                                        lineHeight = 11.sp,
                                        color = activeTheme.onBackground
                                    )
                                }
                            }
                        }

                        // Matching Verification Tag & Hacker context
                        if (secretAliceComp == secretBobComp) {
                            Surface(
                                color = if (isDark) Color(0xFF1B3020) else Color(0xFFE8F5E9),
                                shape = RoundedCornerShape(4.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(6.dp)) {
                                    Text(
                                        text = "🤝 Perfect Match! Both compute Shared Secret S = $secretAliceComp.",
                                        fontSize = getScaledSp(8, fontSizePref),
                                        fontWeight = FontWeight.Bold,
                                        color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "🕵️ Hacker Eve gets only the public values: (p=$safeP, g=$safeG, A=$pubAlice, B=$pubBob). Since she doesn't know 'a' or 'b', she would have to solve the extremely difficult Discrete Logarithm puzzle to find the shared secret key!",
                                        fontSize = 8.sp,
                                        color = activeTheme.onBackground.copy(alpha = 0.8f),
                                        lineHeight = 11.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        // IF UNIT 10: Include Caesar wheel and Affine cipher geometric shear visualizers
        if (unitData.id == 10) {
            AffineCipherVisualizer(
                fontSizePref = fontSizePref,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))
        }

        // IF UNIT 11: Totient φ(n) Inclusion-Exclusion & Coprime Density Sieve Visualizer
        if (unitData.id == 11) {
            EulerTotientVennVisualizer(
                fontSizePref = fontSizePref,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))
        }

        Surface(
            color = Color(0xFFE3F2FD), // Light blue box
            border = BorderStroke(1.dp, Color.Black),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = MathUtils.formatScientificMath(unitData.stepsHeader),
                    fontSize = getScaledSp(13, fontSizePref),
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))
                
                unitData.stepsList.forEachIndexed { idx, stepText ->
                    Row(
                        modifier = Modifier.padding(vertical = 4.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "${idx + 1}. ",
                            fontWeight = FontWeight.Bold,
                            color = Color.Black,
                            fontSize = getScaledSp(12, fontSizePref)
                        )
                        Text(
                            text = MathUtils.formatScientificMath(stepText),
                            color = Color.Black,
                            fontSize = getScaledSp(12, fontSizePref),
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }

        if (unitData.id == 10) {
            Spacer(modifier = Modifier.height(12.dp))
            ClassicalCipherUI(fontSizePref)
        }

        if (unitData.id == 11) {
            Spacer(modifier = Modifier.height(12.dp))
            EulerTotientVisualizerUI(fontSizePref)
        }

        if (unitData.id == 5) {
            Spacer(modifier = Modifier.height(12.dp))
            TilingVisualiserUI(fontSizePref)
        }

        if (unitData.id == 4) {
            Spacer(modifier = Modifier.height(12.dp))
            ModularCyclicDemonstratorInteractive(fontSizePref)
            Spacer(modifier = Modifier.height(12.dp))
            ISBNChecksumUI(fontSizePref)
            Spacer(modifier = Modifier.height(12.dp))
            ModularCalendarUI(fontSizePref)
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Why it matters takeaway
        Surface(
            color = Color(0xFFE8F5E9), // Light green box
            border = BorderStroke(1.dp, Color.Black),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 100.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "🚀 Real-World Modular Applications",
                    fontSize = getScaledSp(14, fontSizePref),
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = MathUtils.formatScientificMath(unitData.realWorldImpact),
                    fontSize = getScaledSp(12, fontSizePref),
                    color = Color.Black,
                    lineHeight = 18.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun PracticeTab(viewModel: MainViewModel, unitId: Int, fontSizePref: String) {
    val progressState by viewModel.userProgress.collectAsStateWithLifecycle()
    val isDark = progressState?.darkMode ?: false
    val activeTheme = remember(progressState?.themeName, isDark) {
        ModuMathsThemeSelector.getTheme(progressState?.themeName ?: "Frosted Glass", isDark)
    }

    var practicePartition by remember { mutableStateOf("sensing") }

    val steps by viewModel.currentPracticeSteps.collectAsStateWithLifecycle()
    val stepIndex by viewModel.currentPracticeStepIndex.collectAsStateWithLifecycle()
    val feedback by viewModel.practiceFeedback.collectAsStateWithLifecycle()
    val isCorrect by viewModel.practiceIsCorrect.collectAsStateWithLifecycle()
    val completedSteps by viewModel.completedPracticeSteps.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // If Unit 1: Partition Selector
        if (unitId == 1) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .background(
                        color = if (activeTheme.isDark) Color(0xFF1E1715) else Color(0xFFF5EBE6),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                val partitions = listOf(
                    "sensing" to "Number Sensing",
                    "primes" to "Primes & Factorization"
                )
                partitions.forEach { (partId, label) ->
                    val isPartSelected = practicePartition == partId
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .height(38.dp)
                            .background(
                                color = if (isPartSelected) activeTheme.primary else Color.Transparent,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { practicePartition = partId }
                    ) {
                        Text(
                            text = label,
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref),
                            color = if (isPartSelected) {
                                if (activeTheme.isDark) Color.Black else Color.White
                            } else {
                                activeTheme.onBackground.copy(alpha = 0.8f)
                            }
                        )
                    }
                }
            }
        }

        if (unitId == 1 && practicePartition == "sensing") {
            // first partition: custom interactive classification NumberSensingGame
            NumberSensingGame(viewModel, fontSizePref, activeTheme)
        } else {
            // second partition (Primes & Factorization) / or other units
            if (steps.isEmpty()) {
                Box(modifier = Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                    Text(text = "Initializing practice...", color = activeTheme.onBackground)
                }
            } else {
                val currentStep = steps.getOrNull(stepIndex) ?: steps.first()

                // Step progression tabs
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    for (i in 0..4) {
                        val isSelected = i == stepIndex
                        val isCompleted = completedSteps.contains(i)
                        
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(36.dp)
                                .background(
                                    color = when {
                                        isSelected -> Color(0xFFFFD54F) // active
                                        isCompleted -> Color(0xFFC8E6C9) // correct
                                        else -> Color(0xFFECEFF1)
                                    },
                                    shape = RoundedCornerShape(18.dp)
                                )
                                .border(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    color = Color.Black,
                                    shape = RoundedCornerShape(18.dp)
                                )
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { viewModel.selectPracticeStepDirectly(i) }
                        ) {
                            Text(
                                text = "${i + 1}",
                                color = Color.Black,
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(12, fontSizePref)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Question layout Card
                Surface(
                    color = Color.White,
                    border = BorderStroke(1.dp, Color.Black),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "PRACTICE STEP ${stepIndex + 1}",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref),
                            color = Color.Black
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = MathUtils.formatScientificMath(currentStep.questionText),
                            fontSize = getScaledSp(14, fontSizePref),
                            color = Color.Black,
                            lineHeight = 20.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Input Selector controls
                var inputVal by remember(stepIndex) { mutableStateOf("") }
                
                Text(
                    text = MathUtils.formatScientificMath(currentStep.inputLabel),
                    fontSize = getScaledSp(11, fontSizePref),
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 4.dp)
                )

                when (currentStep.inputType) {
                    PracticeInputType.YES_NO -> {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            listOf("Yes", "No").forEach { choice ->
                                Button(
                                    onClick = { inputVal = choice },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (inputVal == choice) Color(0xFFFFD54F) else Color.White,
                                        contentColor = Color.Black
                                    ),
                                    border = BorderStroke(1.dp, Color.Black),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                ) {
                                    Text(text = choice, color = Color.Black, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                    PracticeInputType.MULTIPLE_CHOICE -> {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            currentStep.multipleChoiceOptions.forEach { option ->
                                Button(
                                    onClick = { inputVal = option },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (inputVal == option) Color(0xFFFFD54F) else Color.White,
                                        contentColor = Color.Black
                                    ),
                                    border = BorderStroke(1.dp, Color.Black),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp),
                                    contentPadding = PaddingValues(horizontal = 16.dp)
                                ) {
                                    Text(
                                        text = option,
                                        color = Color.Black,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.fillMaxWidth(),
                                        textAlign = TextAlign.Start
                                    )
                                }
                            }
                        }
                    }
                    PracticeInputType.NUMBER, PracticeInputType.TEXT -> {
                        OutlinedTextField(
                            value = inputVal,
                            onValueChange = { inputVal = MathUtils.formatToSuperscripts(it) },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = if (currentStep.inputType == PracticeInputType.NUMBER) KeyboardType.Number else KeyboardType.Text
                            ),
                            placeholder = { Text("Type your result...", color = Color.Gray) },
                            shape = RoundedCornerShape(8.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.Black,
                                unfocusedBorderColor = Color.Black,
                                focusedTextColor = Color.Black,
                                unfocusedTextColor = Color.Black
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("practice_input")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Check Answer & Navigation buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = { viewModel.submitPracticeAnswer(stepIndex, inputVal) },
                        enabled = inputVal.isNotEmpty(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFFD54F),
                            contentColor = Color.Black
                        ),
                        border = BorderStroke(1.dp, Color.Black),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("submit_practice")
                    ) {
                        Text(text = "VALIDATE", fontWeight = FontWeight.Bold, color = Color.Black)
                    }

                    if (stepIndex < 4) {
                        Button(
                            onClick = { viewModel.nextPracticeStep() },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White,
                                contentColor = Color.Black
                            ),
                            border = BorderStroke(1.dp, Color.Black),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("next_practice")
                        ) {
                            Text(text = "NEXT ➔", fontWeight = FontWeight.Bold, color = Color.Black)
                        }
                    } else {
                        Button(
                            onClick = {
                                viewModel.getCompletedSessionReward(unitId)
                                Toast.makeText(viewModel.getApplication(), "🎉 Practice Completed! +20 XP +5 Coins!", Toast.LENGTH_SHORT).show()
                                viewModel.startNewPracticeSession(unitId)
                                inputVal = ""
                            },
                            enabled = completedSteps.size >= 4,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFC8E6C9),
                                contentColor = Color.Black
                            ),
                            border = BorderStroke(1.dp, Color.Black),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                        ) {
                            Text(text = "COMPLETED 🎉", fontWeight = FontWeight.Bold, color = Color.Black)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Hint overlay block
                AnimatedVisibility(visible = feedback == null && isCorrect == null) {
                    Surface(
                        color = Color(0xFFFFF3E0), // Soft orange callout
                        border = BorderStroke(1.dp, Color(0xFFF57C00)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = "Hint",
                                tint = Color(0xFFF57C00)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Hint: " + MathUtils.formatScientificMath(currentStep.hintText),
                                color = Color.Black,
                                fontSize = getScaledSp(12, fontSizePref)
                            )
                        }
                    }
                }

                // Dynamic prime composite assistant for any prime/composite question in Unit 1 Practice
                if (unitId == 1 && practicePartition == "primes") {
                    val numbersInQuestion = remember(currentStep.questionText) {
                        val regex = Regex("\\b(\\d+)\\b")
                        regex.findAll(currentStep.questionText)
                             .mapNotNull { it.groupValues[1].toIntOrNull() }
                             .filter { it in 1..36 }
                             .toList()
                    }
                    if (numbersInQuestion.isNotEmpty()) {
                        val targetNum = numbersInQuestion.first()
                        Spacer(modifier = Modifier.height(12.dp))
                        PrimeCompositeVisualizer(
                            initialNumVal = targetNum,
                            isDark = isDark,
                            activeTheme = activeTheme,
                            fontSizePref = fontSizePref,
                            interactive = false
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Result and explanation Feedback card
                AnimatedVisibility(visible = feedback != null) {
                    Surface(
                        color = if (isCorrect == true) Color(0xFFE8F5E9) else Color(0xFFFFEBEE),
                        border = BorderStroke(1.dp, if (isCorrect == true) Color(0xFF2E7D32) else Color(0xFFC62828)),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 100.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = if (isCorrect == true) "✓ EXCELLENT!" else "✗ INCORRECT HINT",
                                color = if (isCorrect == true) Color(0xFF2E7D32) else Color(0xFFC62828),
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(13, fontSizePref)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = MathUtils.formatScientificMath(feedback ?: ""),
                                color = Color.Black,
                                fontSize = getScaledSp(12, fontSizePref),
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ChallengeTab(viewModel: MainViewModel, unitId: Int, fontSizePref: String) {
    val progressState by viewModel.userProgress.collectAsStateWithLifecycle()
    val isDark = progressState?.darkMode ?: false
    val activeTheme = remember(progressState?.themeName, isDark) {
        ModuMathsThemeSelector.getTheme(progressState?.themeName ?: "Frosted Glass", isDark)
    }

    var challengePartition by remember { mutableStateOf("sensing") }

    if (unitId == 1 && challengePartition == "sensing") {
        NumberSensingChallengeTab(
            viewModel = viewModel,
            fontSizePref = fontSizePref,
            activeTheme = activeTheme,
            onPartitionChange = { challengePartition = it }
        )
        return
    }

    val questions by viewModel.currentChallengeQuestions.collectAsStateWithLifecycle()
    val answersChecked by viewModel.challengeAnswersChecked.collectAsStateWithLifecycle()
    val finished by viewModel.challengeFinished.collectAsStateWithLifecycle()
    val score by viewModel.challengeScore.collectAsStateWithLifecycle()
    val bonusEarned by viewModel.challengeEarnedBonus.collectAsStateWithLifecycle()

    if (questions.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = "Preparing challenge...", color = Color.Black)
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // If Unit 1: Partition Selector
        if (unitId == 1) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .background(
                        color = if (activeTheme.isDark) Color(0xFF1E1715) else Color(0xFFF5EBE6),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                val partitions = listOf(
                    "sensing" to "Number Sensing",
                    "primes" to "Primes & Factorization"
                )
                partitions.forEach { (partId, label) ->
                    val isPartSelected = challengePartition == partId
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .height(38.dp)
                            .background(
                                color = if (isPartSelected) activeTheme.primary else Color.Transparent,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { challengePartition = partId }
                    ) {
                        Text(
                            text = label,
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(12, fontSizePref),
                            color = if (isPartSelected) {
                                if (activeTheme.isDark) Color.Black else Color.White
                            } else {
                                activeTheme.onBackground.copy(alpha = 0.8f)
                            }
                        )
                    }
                }
            }
        }
        Surface(
            color = Color(0xFFFFEBEE), // Subtle red warning box
            border = BorderStroke(1.dp, Color.Black),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = "Attention",
                    tint = Color(0xFFC62828),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "UNIT QUIZ CHALLENGE: Answer at least 2 questions correctly to unlock the next unit!",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(11, fontSizePref)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Quiz items iteration
        questions.forEachIndexed { qIdx, question ->
            Surface(
                color = Color.White,
                border = BorderStroke(1.dp, Color.Black),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "QUESTION ${qIdx + 1} OF 3",
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        fontSize = getScaledSp(11, fontSizePref)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = MathUtils.formatScientificMath(question.questionText),
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(13, fontSizePref),
                        lineHeight = 18.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Options list
                    question.options.forEachIndexed { oIdx, optString ->
                        val isSelected = answersChecked[question.id] == oIdx
                        val isCorrectOption = oIdx == question.correctIndex
                        
                        val rowBgColor = when {
                            finished && isCorrectOption -> Color(0xFFC8E6C9) // highlight correct green
                            finished && isSelected && !isCorrectOption -> Color(0xFFFFCDD2) // highlight incorrect red
                            isSelected -> Color(0xFFFFF59D) // selected state
                            else -> Color.Transparent
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .background(rowBgColor, RoundedCornerShape(8.dp))
                                .clickable(enabled = !finished) {
                                    viewModel.selectChallengeOption(question.id, oIdx)
                                }
                                .padding(vertical = 8.dp, horizontal = 4.dp)
                        ) {
                            RadioButton(
                                selected = isSelected,
                                onClick = { viewModel.selectChallengeOption(question.id, oIdx) },
                                enabled = !finished,
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = Color.Black,
                                    unselectedColor = Color.Black
                                )
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = MathUtils.formatScientificMath(optString),
                                color = Color.Black,
                                fontSize = getScaledSp(12, fontSizePref),
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }

                    // Display explanation on finish
                    AnimatedVisibility(visible = finished) {
                        Surface(
                            color = Color(0xFFAAD8F4), // Muted explanation cyan color
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = "Explanation:",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(11, fontSizePref),
                                    color = Color.Black
                                )
                                Text(
                                    text = MathUtils.formatScientificMath(question.explanation),
                                    fontSize = getScaledSp(11, fontSizePref),
                                    color = Color.Black,
                                    lineHeight = 16.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Quiz Submit action buttons
        if (!finished) {
            val allAnswered = answersChecked.size == 3
            Button(
                onClick = { viewModel.submitChallengeSession(unitId) },
                enabled = allAnswered,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFD54F),
                    contentColor = Color.Black
                ),
                border = BorderStroke(1.dp, Color.Black),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("submit_challenge")
            ) {
                Text(text = "SUBMIT QUIZ", fontWeight = FontWeight.Bold, color = Color.Black)
            }
        } else {
            // Summary Card results
            Surface(
                color = if (score >= 2) Color(0xFFC8E6C9) else Color(0xFFFFCDD2),
                border = BorderStroke(1.dp, Color.Black),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (score >= 2) "🎉 UNIT COMPLETED" else "✗ RE-ATTEMPT NEEDED",
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        fontSize = getScaledSp(16, fontSizePref)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "You scored $score out of 3 questions correctly.",
                        color = Color.Black,
                        fontSize = getScaledSp(13, fontSizePref),
                        textAlign = TextAlign.Center
                    )
                    if (score >= 2) {
                        Text(
                            text = "Earned +${score * 10} XP and +${score * 2} Coins!",
                            color = Color.Black,
                            fontSize = getScaledSp(12, fontSizePref),
                            fontWeight = FontWeight.Bold
                        )
                        if (bonusEarned) {
                            Text(
                                text = "🏆 First-time Unlock Bonus: +50 XP and +10 Coins!",
                                color = Color(0xFF2E7D32),
                                fontSize = getScaledSp(12, fontSizePref),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        Text(
                            text = "Study the Learn materials again or practice steps and retry!",
                            color = Color.Black,
                            fontSize = getScaledSp(12, fontSizePref),
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { viewModel.startNewChallengeSession(unitId) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color.Black
                        ),
                        border = BorderStroke(1.dp, Color.Black),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Text(text = "TRY A NEW CHALLENGE", fontWeight = FontWeight.Bold, color = Color.Black)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(100.dp))
    }
}

@Composable
fun NumberSensingChallengeTab(
    viewModel: MainViewModel,
    fontSizePref: String,
    activeTheme: ModuMathsTheme,
    onPartitionChange: (String) -> Unit
) {
    val finished by viewModel.challengeFinished.collectAsStateWithLifecycle()
    val score by viewModel.challengeScore.collectAsStateWithLifecycle()
    val bonusEarned by viewModel.challengeEarnedBonus.collectAsStateWithLifecycle()

    val isDark = activeTheme.isDark
    val textColor = activeTheme.onBackground

    // Helper sensing number generator distribution
    fun generateRandomSensingNumber(): Double {
        val type = (0..3).random()
        return when (type) {
            0 -> (2..99).random().toDouble() // positive integer (prime or composite)
            1 -> 0.0 // zero
            2 -> (-30..-1).random().toDouble() // negative integer
            else -> { // decimal fraction
                val whole = (-15..45).random()
                val decimal = listOf(0.2, 0.5, 0.75).random()
                whole + decimal
            }
        }
    }

    // Since we want this challenge to persist across recompositions but reset properly,
    // we use a list of 3 challenge numbers. We regenerate them under resetState.
    var challengeNumbers by remember {
        mutableStateOf(listOf(
            generateRandomSensingNumber(),
            generateRandomSensingNumber(),
            generateRandomSensingNumber()
        ))
    }

    fun resetState() {
        challengeNumbers = listOf(
            generateRandomSensingNumber(),
            generateRandomSensingNumber(),
            generateRandomSensingNumber()
        )
    }

    // Trigger initial generation once if we are not finished
    LaunchedEffect(finished) {
        if (!finished) {
            resetState()
        }
    }

    var currentQuestionIdx by remember { mutableStateOf(0) }

    // User selections
    var selectedIsPositiveInteger by remember { mutableStateOf<Map<Int, Boolean>>(emptyMap()) }
    var selectedParity by remember { mutableStateOf<Map<Int, String>>(emptyMap()) } // "Even", "Odd", "Neither"
    var selectedPrimality by remember { mutableStateOf<Map<Int, String>>(emptyMap()) } // "Prime", "Composite", "Neither"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Partition Selector
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
                .background(
                    color = if (activeTheme.isDark) Color(0xFF1E1715) else Color(0xFFF5EBE6),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            val partitions = listOf(
                "sensing" to "Number Sensing",
                "primes" to "Primes & Factorization"
            )
            partitions.forEach { (partId, label) ->
                val isPartSelected = partId == "sensing"
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .weight(1f)
                        .height(38.dp)
                        .background(
                            color = if (isPartSelected) activeTheme.primary else Color.Transparent,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onPartitionChange(partId) }
                ) {
                    Text(
                        text = label,
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(12, fontSizePref),
                        color = if (isPartSelected) {
                            if (activeTheme.isDark) Color.Black else Color.White
                        } else {
                            activeTheme.onBackground.copy(alpha = 0.8f)
                        }
                    )
                }
            }
        }

        Surface(
            color = Color(0xFFFFEBEE), // Subtle red warning box
            border = BorderStroke(1.dp, Color.Black),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = "Attention",
                    tint = Color(0xFFC62828),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "UNIT QUIZ CHALLENGE: Answer at least 2 questions correctly to unlock the next unit!",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(11, fontSizePref)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (!finished) {
            // Quiz progress indicator
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                for (i in 0..2) {
                    val isSelected = i == currentQuestionIdx
                    val isAnswered = selectedIsPositiveInteger.containsKey(i) && 
                            selectedParity.containsKey(i) && 
                            selectedPrimality.containsKey(i)
                    
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .height(36.dp)
                            .padding(horizontal = 4.dp)
                            .background(
                                color = when {
                                    isSelected -> Color(0xFFFFD54F) // active
                                    isAnswered -> Color(0xFFC8E6C9) // classified
                                    else -> if (isDark) Color(0xFF332927) else Color(0xFFECEFF1)
                                },
                                shape = RoundedCornerShape(18.dp)
                            )
                            .border(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = textColor,
                                shape = RoundedCornerShape(18.dp)
                            )
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { currentQuestionIdx = i }
                    ) {
                        Text(
                            text = "NUMBER ${i + 1}",
                            color = if (isSelected || isAnswered) Color.Black else textColor,
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(11, fontSizePref)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            val currentNum = challengeNumbers.getOrNull(currentQuestionIdx) ?: 17.0

            // Number Display Card
            Surface(
                color = if (isDark) Color(0xFF1E1715) else Color(0xFFFAF6F5),
                border = BorderStroke(1.dp, activeTheme.glassBorder),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "CHALLENGE NUMBER ${currentQuestionIdx + 1} OF 3",
                        fontSize = getScaledSp(10, fontSizePref),
                        fontWeight = FontWeight.Bold,
                        color = textColor.copy(alpha = 0.5f)
                    )
                    Text(
                        text = if (currentNum == currentNum.toInt().toDouble()) "${currentNum.toInt()}" else "$currentNum",
                        fontSize = getScaledSp(36, fontSizePref),
                        fontWeight = FontWeight.Black,
                        color = activeTheme.primary,
                        modifier = Modifier.testTag("sensing_challenge_num_text")
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Task 1: Positive Integer Check
            Text(
                text = "1. Is this a Positive Integer (+Z)?",
                fontWeight = FontWeight.Bold,
                color = textColor,
                fontSize = getScaledSp(12, fontSizePref),
                modifier = Modifier.padding(bottom = 6.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ChoicePill(
                    text = "Yes, is positive integer",
                    isSelected = selectedIsPositiveInteger[currentQuestionIdx] == true,
                    activeTheme = activeTheme,
                    onClick = {
                        selectedIsPositiveInteger = selectedIsPositiveInteger + (currentQuestionIdx to true)
                    }
                )
                ChoicePill(
                    text = "No, negative/decimal/zero",
                    isSelected = selectedIsPositiveInteger[currentQuestionIdx] == false,
                    activeTheme = activeTheme,
                    onClick = {
                        selectedIsPositiveInteger = selectedIsPositiveInteger + (currentQuestionIdx to false)
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Task 2: Odd/Even/Neither
            Text(
                text = "2. Parity Status (Odd, Even, or Neither)?",
                fontWeight = FontWeight.Bold,
                color = textColor,
                fontSize = getScaledSp(12, fontSizePref),
                modifier = Modifier.padding(bottom = 6.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                ChoicePill(
                    text = "Even Integer",
                    isSelected = selectedParity[currentQuestionIdx] == "Even",
                    activeTheme = activeTheme,
                    onClick = {
                        selectedParity = selectedParity + (currentQuestionIdx to "Even")
                    }
                )
                ChoicePill(
                    text = "Odd Integer",
                    isSelected = selectedParity[currentQuestionIdx] == "Odd",
                    activeTheme = activeTheme,
                    onClick = {
                        selectedParity = selectedParity + (currentQuestionIdx to "Odd")
                    }
                )
                ChoicePill(
                    text = "Neither (Decimal)",
                    isSelected = selectedParity[currentQuestionIdx] == "Neither",
                    activeTheme = activeTheme,
                    onClick = {
                        selectedParity = selectedParity + (currentQuestionIdx to "Neither")
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Task 3: Primality Check
            Text(
                text = "3. Primality/Composite Structure",
                fontWeight = FontWeight.Bold,
                color = textColor,
                fontSize = getScaledSp(12, fontSizePref),
                modifier = Modifier.padding(bottom = 6.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                ChoicePill(
                    text = "Prime Number",
                    isSelected = selectedPrimality[currentQuestionIdx] == "Prime",
                    activeTheme = activeTheme,
                    onClick = {
                        selectedPrimality = selectedPrimality + (currentQuestionIdx to "Prime")
                    }
                )
                ChoicePill(
                    text = "Composite Number",
                    isSelected = selectedPrimality[currentQuestionIdx] == "Composite",
                    activeTheme = activeTheme,
                    onClick = {
                        selectedPrimality = selectedPrimality + (currentQuestionIdx to "Composite")
                    }
                )
                ChoicePill(
                    text = "Neither (<=1 or Decimal)",
                    isSelected = selectedPrimality[currentQuestionIdx] == "Neither",
                    activeTheme = activeTheme,
                    onClick = {
                        selectedPrimality = selectedPrimality + (currentQuestionIdx to "Neither")
                    }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Navigation and Submit controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (currentQuestionIdx > 0) {
                    Button(
                        onClick = { currentQuestionIdx-- },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isDark) Color(0xFF332927) else Color.White,
                            contentColor = textColor
                        ),
                        border = BorderStroke(1.dp, textColor),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f).height(48.dp)
                    ) {
                        Text(text = "← PREV", fontWeight = FontWeight.Bold)
                    }
                }

                if (currentQuestionIdx < 2) {
                    Button(
                        onClick = { currentQuestionIdx++ },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isDark) Color(0xFF332927) else Color.White,
                            contentColor = textColor
                        ),
                        border = BorderStroke(1.dp, textColor),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f).height(48.dp)
                    ) {
                        Text(text = "NEXT →", fontWeight = FontWeight.Bold)
                    }
                } else {
                    val allAnswered = selectedIsPositiveInteger.size == 3 &&
                            selectedParity.size == 3 &&
                            selectedPrimality.size == 3
                    
                    Button(
                        onClick = {
                            var computedScore = 0
                            for (i in 0..2) {
                                val N = challengeNumbers[i]
                                val userPos = selectedIsPositiveInteger[i]
                                val userParity = selectedParity[i]
                                val userPrimality = selectedPrimality[i]

                                val correctIsPositiveInteger = (N == N.toInt().toDouble() && N > 0)
                                val correctParity = if (N != N.toInt().toDouble()) "Neither" else (if (N.toInt() % 2 == 0) "Even" else "Odd")
                                val correctPrimality = if (N != N.toInt().toDouble() || N.toInt() <= 1) "Neither" else (if (MathUtils.isPrime(N.toInt().toLong())) "Prime" else "Composite")

                                if (userPos == correctIsPositiveInteger && userParity == correctParity && userPrimality == correctPrimality) {
                                    computedScore++
                                }
                            }
                            viewModel.submitCustomChallengeSession(1, computedScore)
                        },
                        enabled = allAnswered,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFFD54F),
                            contentColor = Color.Black
                        ),
                        border = BorderStroke(1.dp, Color.Black),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f).height(48.dp).testTag("submit_sensing_challenge")
                    ) {
                        Text(text = "SUBMIT CHALLENGE", fontWeight = FontWeight.Bold)
                    }
                }
            }
        } else {
            // Results Summary layout Card
            Surface(
                color = if (score >= 2) {
                    if (isDark) Color(0x331B5E20) else Color(0xFFC8E6C9)
                } else {
                    if (isDark) Color(0x33B71C1C) else Color(0xFFFFCDD2)
                },
                border = BorderStroke(1.dp, textColor),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (score >= 2) "🎉 UNIT COMPLETED" else "✗ RE-ATTEMPT NEEDED",
                        fontWeight = FontWeight.Bold,
                        color = textColor,
                        fontSize = getScaledSp(16, fontSizePref)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "You scored $score out of 3 questions correctly on Number Sensing.",
                        color = textColor,
                        fontSize = getScaledSp(13, fontSizePref),
                        textAlign = TextAlign.Center
                    )
                    
                    if (score >= 2) {
                        Text(
                            text = "Earned +${score * 10} XP and +${score * 2} Coins!",
                            color = textColor,
                            fontSize = getScaledSp(12, fontSizePref),
                            fontWeight = FontWeight.Bold
                        )
                        if (bonusEarned) {
                            Text(
                                text = "🏆 First-time Unlock Bonus: +50 XP and +10 Coins!",
                                color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32),
                                fontSize = getScaledSp(12, fontSizePref),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        Text(
                            text = "Study the Learn materials again or practice steps and retry!",
                            color = textColor,
                            fontSize = getScaledSp(12, fontSizePref),
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            selectedIsPositiveInteger = emptyMap()
                            selectedParity = emptyMap()
                            selectedPrimality = emptyMap()
                            currentQuestionIdx = 0
                            viewModel.startNewChallengeSession(1)
                            resetState()
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isDark) Color(0xFF332927) else Color.White,
                            contentColor = textColor
                        ),
                        border = BorderStroke(1.dp, textColor),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) {
                        Text(text = "TRY A NEW SENSING CHALLENGE", fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Detailed solutions for each of the 3 questions
            Text(
                text = "Challenge Review & Solutions",
                fontWeight = FontWeight.Bold,
                color = textColor,
                fontSize = getScaledSp(14, fontSizePref),
                modifier = Modifier.padding(bottom = 8.dp)
            )

            challengeNumbers.forEachIndexed { i, N ->
                val userPos = selectedIsPositiveInteger[i]
                val userParity = selectedParity[i]
                val userPrimality = selectedPrimality[i]

                val correctIsPositiveInteger = (N == N.toInt().toDouble() && N > 0)
                val correctParity = if (N != N.toInt().toDouble()) "Neither" else (if (N.toInt() % 2 == 0) "Even" else "Odd")
                val correctPrimality = if (N != N.toInt().toDouble() || N.toInt() <= 1) "Neither" else (if (MathUtils.isPrime(N.toInt().toLong())) "Prime" else "Composite")

                val isMatch = userPos == correctIsPositiveInteger && userParity == correctParity && userPrimality == correctPrimality

                Surface(
                    color = if (isDark) Color(0xFF241D1C) else Color(0xFFFAF6F5),
                    border = BorderStroke(1.dp, if (isMatch) Color(0xFF2E7D32) else Color(0xFFC62828)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Number ${i + 1}: ${if (N == N.toInt().toDouble()) "${N.toInt()}" else "$N"}",
                                fontWeight = FontWeight.Bold,
                                color = textColor,
                                fontSize = getScaledSp(13, fontSizePref)
                            )
                            Surface(
                                color = if (isMatch) Color(0xFFE8F5E9) else Color(0xFFFFEBEE),
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = if (isMatch) "✓ CORRECT" else "✗ INCORRECT",
                                    color = if (isMatch) Color(0xFF2E7D32) else Color(0xFFC62828),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(10, fontSizePref),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "• Is Positive Integer (+Z)? Correct: ${if (correctIsPositiveInteger) "Yes" else "No"} (You: ${if (userPos == true) "Yes" else "No"})",
                            fontSize = getScaledSp(11, fontSizePref),
                            color = textColor
                        )
                        Text(
                            text = "• Parity Status: Correct: $correctParity (You: $userParity)",
                            fontSize = getScaledSp(11, fontSizePref),
                            color = textColor
                        )
                        Text(
                            text = "• Primality/Structure: Correct: $correctPrimality (You: $userPrimality)",
                            fontSize = getScaledSp(11, fontSizePref),
                            color = textColor
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Explanation: ${
                                if (correctIsPositiveInteger) {
                                    val intVal = N.toInt()
                                    "Since $intVal is a whole number greater than 0, it is a positive integer. " +
                                    "Its parity is $correctParity, and structure is $correctPrimality because its factors include ${
                                        if (correctPrimality == "Prime") "only 1 and $intVal." else "more than just 1 and itself."
                                    }"
                                } else {
                                    "Since $N is ${if (N == 0.0) "Zero" else if (N < 0) "a negative number" else "a decimal/non-integer"}, " +
                                    "it is NOT a positive integer. Therefore, parity and primality metrics default to 'Neither'."
                                }
                            }",
                            fontSize = getScaledSp(10, fontSizePref),
                            lineHeight = 15.sp,
                            color = textColor.copy(alpha = 0.8f)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(100.dp))
    }
}

// -------------------------------------------------------------
// MATH TOOLKIT SCREEN
// -------------------------------------------------------------

@Composable
fun ToolkitScreen(viewModel: MainViewModel, fontSizePref: String, activeTheme: ModuMathsTheme, isDark: Boolean) {
    val operations = listOf(
        "Prime Checker",
        "Prime Factorisation",
        "HCF / GCD Solver",
        "LCM Calculator",
        "Modular Congruence Checker",
        "Modular Operations Evaluator",
        "Linear Congruence Solver",
        "Modular Multiplicative Inverse",
        "Modular Exponentiation",
        "Euler's Totient φ(n)",
        "ISBN Checksum Calculator (Mod 11 & 10)",
        "Modular Perpetual Calendar (Mod 7)",
        "Diffie-Hellman Simulator",
        "Classical Cipher (Caesar / Affine)",
        "RSA KeyGen (An Approach to Data Protection)"
    )

    var activeOpIndex by remember { mutableStateOf(0) }
    var menuExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Math Toolkit Pro",
            color = Color.Black,
            fontWeight = FontWeight.Bold,
            fontSize = getScaledSp(18, fontSizePref)
        )
        Text(
            text = "Unlock +2 Coins on discovering each solver for the first time!",
            color = Color.Black,
            fontSize = getScaledSp(11, fontSizePref)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Large dropdown selector wrapper
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = { menuExpanded = true },
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color.Black
                ),
                border = BorderStroke(1.dp, Color.Black),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("toolkit_selector_trigger")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = operations[activeOpIndex],
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "Dropdown")
                }
            }

            DropdownMenu(
                expanded = menuExpanded,
                onDismissRequest = { menuExpanded = false },
                modifier = Modifier
                    .background(Color.White)
                    .border(1.dp, Color.Black)
                    .fillMaxWidth(0.9f)
            ) {
                operations.forEachIndexed { idx, title ->
                    DropdownMenuItem(
                        text = { Text(text = title, color = Color.Black, fontWeight = FontWeight.Bold) },
                        onClick = {
                            activeOpIndex = idx
                            menuExpanded = false
                            viewModel.selectToolkitOperation(idx)
                        },
                        modifier = Modifier.testTag("op_select_$idx")
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tool detail card rendering
        Surface(
            color = Color.White,
            border = BorderStroke(1.dp, Color.Black),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 120.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = operations[activeOpIndex].uppercase(),
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.Black,
                    fontSize = getScaledSp(13, fontSizePref),
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Render matching calculator
                when (activeOpIndex) {
                    0 -> PrimeCheckerUI(viewModel, fontSizePref, activeTheme, isDark)
                    1 -> PrimeFactorizationUI(fontSizePref)
                    2 -> GCDSolverUI(fontSizePref)
                    3 -> LCMCalculatorUI(fontSizePref)
                    4 -> ModularCongruenceUI(fontSizePref)
                    5 -> ModularOperationsUI(fontSizePref)
                    6 -> LinearCongruenceSolverUI(fontSizePref)
                    7 -> ModularInverseUI(fontSizePref)
                    8 -> ModularExponentiationUI(fontSizePref)
                    9 -> EulerTotientUI(fontSizePref)
                    10 -> ISBNChecksumUI(fontSizePref)
                    11 -> ModularCalendarUI(fontSizePref)
                    12 -> DiffieHellmanSimulatorUI(fontSizePref)
                    13 -> ClassicalCipherUI(fontSizePref)
                    14 -> RSACalculatorUI(fontSizePref)
                }
            }
        }
    }
}

// -------------------------------------------------------------
// MATH TOOL PANEL SUB COMPONENTS
// -------------------------------------------------------------

@Composable
fun PrimeCheckerUI(viewModel: MainViewModel, fontSizePref: String, activeTheme: ModuMathsTheme, isDark: Boolean) {
    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<String?>(null) }
    var isPrimeResult by remember { mutableStateOf(false) }
    var computedNum by remember { mutableStateOf<Long?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SHSConceptExplainer(
            conceptTitle = "What is a Prime Number?",
            explanationText = "A prime number is a whole number greater than 1 that cannot be formed by multiplying two smaller whole numbers. In other words, it has exactly 2 divisors: 1 and itself. For example, 7 is prime (1 × 7), but 6 is not prime (2 × 3 = 6).",
            fontSizePref = fontSizePref
        )
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Enter Integer n ≥ 1", color = Color.Black) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color.Black,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val n = input.toLongOrNull()
                if (n == null || n < 1) {
                    result = "Error: Input must be an integer greater than or equal to 1."
                    isPrimeResult = false
                    computedNum = null
                } else if (n == 1L) {
                    result = "1 is not prime. A prime number must be greater than 1 and have exactly two divisors. 1 has only one divisor."
                    isPrimeResult = false
                    computedNum = 1L
                } else {
                    val status = MathUtils.isPrime(n)
                    isPrimeResult = status
                    result = if (status) {
                        "$n is prime! It has exactly two divisors: 1 and $n."
                    } else {
                        "$n is composite. Smallest prime divisor is ${MathUtils.getSmallestPrimeDivisor(n)}."
                    }
                    computedNum = n
                    viewModel.recordPrimeCheckedInToolkit(n)
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2)),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth().height(48.dp)
        ) {
            Text("COMPUTE", color = Color.White, fontWeight = FontWeight.Bold)
        }

        result?.let {
            Text(
                text = MathUtils.formatScientificMath(it),
                color = if (it.startsWith("Error")) Color.Red else if (isPrimeResult) Color(0xFF2E7D32) else Color(0xFFD84315),
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(13, fontSizePref),
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        computedNum?.let { n ->
            Spacer(modifier = Modifier.height(10.dp))
            
            // Safe factor finding using O(sqrt(n)) which handles very large numbers instantly
            val safeFactors = remember(n) {
                if (n in 1..10000000) {
                    val list = mutableListOf<Long>()
                    for (i in 1..kotlin.math.sqrt(n.toDouble()).toLong()) {
                        if (n % i == 0L) {
                            list.add(i)
                            if (n / i != i) {
                                list.add(n / i)
                            }
                        }
                    }
                    list.sorted()
                } else {
                    emptyList()
                }
            }

            val factorPairs = remember(n) {
                if (n in 1..10000000) {
                    val pairs = mutableListOf<Pair<Long, Long>>()
                    for (i in 1..kotlin.math.sqrt(n.toDouble()).toLong()) {
                        if (n % i == 0L) {
                            pairs.add(Pair(i, n / i))
                        }
                    }
                    pairs
                } else {
                    emptyList()
                }
            }

            Surface(
                color = if (isDark) Color(0xFF201A18) else Color(0xFFFFF7F2),
                border = BorderStroke(1.2.dp, activeTheme.primary.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "🔬 Structured Verification Breakdown",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = getScaledSp(12, fontSizePref),
                        color = if (isDark) Color(0xFFFFB74D) else Color(0xFFD84315)
                    )

                    // 1. FACTOR LIST APPROACH
                    Text(
                        text = "1. The Factor List Approach (Divisors)",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (isDark) Color.White else Color.Black
                    )

                    val factorDesc = if (n > 10000000L) {
                        "Because $n is extremely large (> 10 million), listing all of its divisors manually is impractical. However, our primality testing algorithm has verified its state."
                    } else {
                        "Factors of $n (all integers that divide $n with zero remainder):\n" +
                        "D = { ${safeFactors.joinToString(", ")} }\n\n" +
                        "Mathematical Rule:\n" +
                        "• Prime: Exactly 2 divisors (1 and itself).\n" +
                        "• Composite: 3 or more divisors.\n" +
                        "• Unit Element (1): Exactly 1 divisor (Neither).\n\n" +
                        "Conclusion:\n" +
                        "Since $n has ${safeFactors.size} divisor(s), it is verified as " +
                        when {
                            n == 1L -> "NEITHER Prime nor Composite."
                            safeFactors.size == 2 -> "PRIME."
                            else -> "COMPOSITE."
                        }
                    }

                    Text(
                        text = factorDesc,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (isDark) Color.White.copy(alpha = 0.85f) else Color.Black.copy(alpha = 0.8f),
                        lineHeight = 14.sp
                    )

                    // 2. MULTIPLICATION APPROACH
                    if (n <= 10000000L && factorPairs.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "2. The Multiplication Approach (Factor Pairs)",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(10, fontSizePref),
                            color = if (isDark) Color.White else Color.Black
                        )

                        val pairEquations = factorPairs.joinToString("\n") { "• ${it.first} × ${it.second} = $n" }
                        Text(
                            text = "A number is composite if it can be formed by multiplying two smaller whole numbers. Here are all possible ways to multiply to $n:\n$pairEquations\n\n" +
                                   if (safeFactors.size == 2) {
                                       "Because the only factor pair is 1 × $n, it cannot be decomposed into smaller multipliers, proving it is PRIME."
                                   } else if (n > 1) {
                                       "Because there are multiple factor pairs (such as ${factorPairs.filter { it.first > 1 }.getOrNull(0)?.let { "${it.first} × ${it.second}" } ?: ""}), we have a non-trivial multiplication, proving it is COMPOSITE."
                                   } else {
                                       "1 cannot be factored into two smaller positive integers, so it is NEITHER."
                                   },
                            fontSize = getScaledSp(10, fontSizePref),
                            color = if (isDark) Color.White.copy(alpha = 0.85f) else Color.Black.copy(alpha = 0.8f),
                            lineHeight = 14.sp
                        )
                    }

                    // 3. VISUAL EXPLANATION USING DOTS AND TILES
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "3. Visual Layout Explanation (Algebra Tiles & Dots)",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (isDark) Color.White else Color.Black
                    )

                    Text(
                        text = "• In Prime & Composite geometry:\n" +
                               "  - PRIME numbers are 'rigid'—they can only form a single straight column/row (1 × n) of dots/tiles. They CANNOT be assembled into a perfect, multi-row rectangular grid.\n" +
                               "  - COMPOSITE numbers are 'structured'—they can be rearranged into a perfect rectangular layout of rows and columns (R × C) where both sides are greater than 1. Each tile represents 1 unit, and the whole arrangement forms the total area.",
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (isDark) Color.White.copy(alpha = 0.85f) else Color.Black.copy(alpha = 0.8f),
                        lineHeight = 14.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    if (n <= 100L) {
                        Text(
                            text = "👇 Drag/Select interactive layouts to arrange $n dots/tiles:",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(9, fontSizePref),
                            color = activeTheme.primary
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        PrimeCompositeVisualizer(
                            initialNumVal = n.toInt(),
                            isDark = isDark,
                            activeTheme = activeTheme,
                            fontSizePref = fontSizePref,
                            interactive = true
                        )
                    } else {
                        Text(
                            text = "⚠️ Number is too large (> 100) to render comfortably. We have loaded a generic interactive Sandbox (N = 12) below so you can experiment with how visual structures rearrange!",
                            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                            fontSize = getScaledSp(9, fontSizePref),
                            color = if (isDark) Color(0xFFFFB74D) else Color(0xFFD84315)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        PrimeCompositeVisualizer(
                            initialNumVal = 12,
                            isDark = isDark,
                            activeTheme = activeTheme,
                            fontSizePref = fontSizePref,
                            interactive = true
                        )
                    }
                }
            }
        }
    }
}

data class FactorTreeNode(
    val value: Long,
    val isPrime: Boolean,
    val left: FactorTreeNode? = null,
    val right: FactorTreeNode? = null
)

fun buildFactorTree(n: Long): FactorTreeNode? {
    if (n <= 1) return null
    if (com.example.utils.MathUtils.isPrime(n)) {
        return FactorTreeNode(n, true)
    }
    val p = com.example.utils.MathUtils.getSmallestPrimeDivisor(n)
    val q = n / p
    return FactorTreeNode(
        value = n,
        isPrime = false,
        left = FactorTreeNode(p, true),
        right = buildFactorTree(q)
    )
}

@Composable
fun FactorTreeView(node: FactorTreeNode, isDark: Boolean, fontSizePref: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(4.dp)
    ) {
        if (node.isPrime) {
            Surface(
                color = if (isDark) Color(0xFF1B5E20) else Color(0xFFE8F5E9),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.5.dp, if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)),
                modifier = Modifier.padding(2.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Prime Node",
                        tint = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${node.value} (Prime)",
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) Color(0xFFC8E6C9) else Color(0xFF1B5E20),
                        fontSize = getScaledSp(10, fontSizePref)
                    )
                }
            }
        } else {
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF263238) else Color(0xFFECEFF1)),
                border = BorderStroke(1.dp, if (isDark) Color(0xFF37474F) else Color(0xFFCFD8DC)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.padding(2.dp)
            ) {
                Text(
                    text = "${node.value} (Composite)",
                    fontWeight = FontWeight.Bold,
                    color = if (isDark) Color.White else Color(0xFF263238),
                    fontSize = getScaledSp(10, fontSizePref),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            // Branch lines indicators
            Row(
                modifier = Modifier.padding(vertical = 2.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "↙", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                Spacer(modifier = Modifier.width(40.dp))
                Text(text = "↘", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
            }

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.Top
            ) {
                // Left is always the Prime leaf
                node.left?.let { leftChild ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(horizontal = 4.dp)
                    ) {
                        Surface(
                            color = if (isDark) Color(0xFF1B5E20) else Color(0xFFE8F5E9),
                            shape = androidx.compose.foundation.shape.CircleShape,
                            border = BorderStroke(1.5.dp, if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)),
                            modifier = Modifier.size(38.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = leftChild.value.toString(),
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDark) Color(0xFFC8E6C9) else Color(0xFF1B5E20),
                                    fontSize = getScaledSp(11, fontSizePref)
                                )
                            }
                        }
                        Text(
                            text = "prime",
                            fontSize = 7.sp,
                            color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Right is the Quotient tree (recursive)
                node.right?.let { rightChild ->
                    FactorTreeView(node = rightChild, isDark = isDark, fontSizePref = fontSizePref)
                }
            }
        }
    }
}

@Composable
fun PrimeFactorizationUI(fontSizePref: String) {
    val isDark = isSystemInDarkTheme()
    var selectedTab by remember { mutableIntStateOf(0) } // 0: Animated Diagrams, 1: Sieve of Eratosthenes, 2: Decomposer & Tree

    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<String?>(null) }
    var factorTreeRoot by remember { mutableStateOf<FactorTreeNode?>(null) }

    val tfLabelColor = if (isDark) Color(0xFFB0BEC5) else Color(0xFF37474F)
    val tfTxtColor = if (isDark) Color.White else Color.Black
    val tfBorderColor = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SHSConceptExplainer(
            conceptTitle = "What is Prime Factorization & Sieve of Eratosthenes?",
            explanationText = "Prime factorization breaks down any composite number into a unique footprint of prime numbers: N = p₁^k₁ × p₂^k₂ ... The ancient Sieve of Eratosthenes filters out composite multiples to illuminate all prime numbers. Explore both interactively below!",
            fontSizePref = fontSizePref
        )

        // Sub-Tab Switcher (Animated Diagrams, Sieve of Eratosthenes, Decomposer & Tree)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(if (isDark) Color(0xFF1E2430) else Color(0xFFE2E8F0))
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            // Tab 0: Animated Diagrams
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (selectedTab == 0) (if (isDark) Color(0xFF10B981) else Color(0xFF059669)) else Color.Transparent,
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { selectedTab = 0 }
                    .padding(vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.AccountTree,
                        contentDescription = null,
                        tint = if (selectedTab == 0) Color.White else (if (isDark) Color.LightGray else Color.DarkGray),
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Animated Diagrams",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (selectedTab == 0) Color.White else (if (isDark) Color.LightGray else Color.DarkGray)
                    )
                }
            }

            // Tab 1: Sieve of Eratosthenes
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (selectedTab == 1) (if (isDark) Color(0xFF3B82F6) else Color(0xFF2563EB)) else Color.Transparent,
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { selectedTab = 1 }
                    .padding(vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.FilterList,
                        contentDescription = null,
                        tint = if (selectedTab == 1) Color.White else (if (isDark) Color.LightGray else Color.DarkGray),
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Visual Sieve",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (selectedTab == 1) Color.White else (if (isDark) Color.LightGray else Color.DarkGray)
                    )
                }
            }

            // Tab 2: Custom Decomposer
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (selectedTab == 2) (if (isDark) Color(0xFFE65100) else Color(0xFFF57C00)) else Color.Transparent,
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { selectedTab = 2 }
                    .padding(vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Calculate,
                        contentDescription = null,
                        tint = if (selectedTab == 2) Color.White else (if (isDark) Color.LightGray else Color.DarkGray),
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Decomposer",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (selectedTab == 2) Color.White else (if (isDark) Color.LightGray else Color.DarkGray)
                    )
                }
            }
        }

        when (selectedTab) {
            0 -> {
                // Tab 0: Animated Factorization Diagrams & Division Ladder
                AnimatedFactorizationVisualizer(fontSizePref = fontSizePref)
            }
            1 -> {
                // Tab 1: Visual Sieve of Eratosthenes
                SieveOfEratosthenesVisualizer(fontSizePref = fontSizePref)
            }
            2 -> {
                // Tab 2: Static Decomposer & Tree
                Card(
                    colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1B2E24) else Color(0xFFE8F5E9)),
                    border = BorderStroke(1.dp, if (isDark) Color(0xFF2E7D32) else Color(0xFFA5D6A7)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Star, contentDescription = null, tint = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32), modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "🌳 The Factor Tree Approach",
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "A Factor Tree splits composite numbers stage-by-stage. At each step, we divide the composite number by its smallest prime factor (placed on the left branch) and carry down the remaining quotient (placed on the right branch) until all leaves are prime numbers!",
                            fontSize = getScaledSp(9, fontSizePref),
                            color = if (isDark) Color.LightGray else Color.DarkGray,
                            lineHeight = 13.sp
                        )
                    }
                }

                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    label = { Text("Enter an integer n ≥ 2", color = tfLabelColor) },
                    leadingIcon = { Icon(Icons.Default.Fingerprint, contentDescription = null, tint = tfBorderColor) },
                    trailingIcon = {
                        if (input.isNotEmpty()) {
                            IconButton(onClick = { input = ""; result = null; factorTreeRoot = null }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear input", tint = tfBorderColor)
                            }
                        }
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = tfBorderColor,
                        unfocusedBorderColor = tfBorderColor.copy(alpha = 0.5f),
                        focusedTextColor = tfTxtColor,
                        unfocusedTextColor = tfTxtColor,
                        focusedLabelColor = tfLabelColor,
                        unfocusedLabelColor = tfLabelColor
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    onClick = {
                        val n = input.toLongOrNull()
                        if (n == null || n < 1) {
                            result = "Error: Input integer must be greater than or equal to 2."
                            factorTreeRoot = null
                        } else if (n == 1L) {
                            result = "1 has no prime factorisation."
                            factorTreeRoot = null
                        } else if (n > 1000000L) {
                            result = "Error: Please enter a number ≤ 1,000,000 to compute real-time visual trees seamlessly."
                            factorTreeRoot = null
                        } else {
                            result = "Prime Factorization of $n:\n$n = ${MathUtils.getPrimeFactorization(n)}"
                            factorTreeRoot = buildFactorTree(n)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = if (isDark) Color(0xFF2E7D32) else Color(0xFF1B5E20)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Send, contentDescription = null, tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("DECOMPOSE", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }

                result?.let {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1B2E24) else Color(0xFFE8F5E9)),
                        border = BorderStroke(1.dp, if (isDark) Color(0xFF2E7D32) else Color(0xFF81C784)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "📜 Decomposed Prime Solution:",
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(10, fontSizePref),
                                color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = MathUtils.formatScientificMath(it),
                                color = if (it.contains("Error")) Color.Red else (if (isDark) Color(0xFFC8E6C9) else Color(0xFF1B5E20)),
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(13, fontSizePref),
                                lineHeight = 18.sp
                            )
                        }
                    }
                }

                factorTreeRoot?.let { rootNode ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1E272C) else Color(0xFFF5F7FA)),
                        border = BorderStroke(1.dp, if (isDark) Color(0xFF37474F) else Color(0xFFDFE2E6)),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "🌳 Generated Factor Tree (Scroll horizontally if needed)",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(11, fontSizePref),
                                    color = if (isDark) Color(0xFF90CAF9) else Color(0xFF0D47A1)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState())
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.Top
                            ) {
                                FactorTreeView(node = rootNode, isDark = isDark, fontSizePref = fontSizePref)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GCDSolverUI(fontSizePref: String) {
    var inputA by remember { mutableStateOf("") }
    var inputB by remember { mutableStateOf("") }
    var stepsEnabled by remember { mutableStateOf(false) }
    var resultText by remember { mutableStateOf<String?>(null) }
    var stepsList by remember { mutableStateOf<List<String>>(emptyList()) }
    var factorStepsList by remember { mutableStateOf<List<String>>(emptyList()) }
    var primeFactorStepsList by remember { mutableStateOf<List<String>>(emptyList()) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SHSConceptExplainer(
            conceptTitle = "What is the Highest Common Factor (HCF) or Greatest Common Divisor (GCD)?",
            explanationText = "The HCF or GCD of two numbers is the largest positive integer that divides both numbers exactly without leaving any remainder. For example, the factors of 12 are {1, 2, 3, 4, 6, 12} and the factors of 8 are {1, 2, 4, 8}. The highest factor they share in common is 4!",
            fontSizePref = fontSizePref
        )
        OutlinedTextField(
            value = inputA,
            onValueChange = { inputA = it },
            label = { Text("Value a", color = Color.Black) },
            trailingIcon = {
                if (inputA.isNotEmpty()) {
                    IconButton(onClick = { inputA = ""; resultText = null; stepsList = emptyList() }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear value a", tint = Color.Black)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = inputB,
            onValueChange = { inputB = it },
            label = { Text("Value b", color = Color.Black) },
            trailingIcon = {
                if (inputB.isNotEmpty()) {
                    IconButton(onClick = { inputB = ""; resultText = null; stepsList = emptyList() }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear value b", tint = Color.Black)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth()
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = stepsEnabled, onCheckedChange = { stepsEnabled = it })
            Text(text = "Show step-by-step explanations", color = Color.Black)
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val a = inputA.toLongOrNull()
                    val b = inputB.toLongOrNull()
                    if (a == null || b == null || a < 1 || b < 1) {
                        resultText = "Error: Input must be direct positive integers ≥ 1."
                        stepsList = emptyList()
                        factorStepsList = emptyList()
                        primeFactorStepsList = emptyList()
                    } else {
                        val (g, stps) = MathUtils.gcdWithSteps(a, b)
                        resultText = "HCF / GCD($a, $b) = $g"
                        stepsList = stps
                        factorStepsList = MathUtils.getGCDFactorListApproachSteps(a, b)
                        primeFactorStepsList = MathUtils.getGCDPrimeFactorizationSteps(a, b)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF57C00)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f).height(48.dp)
            ) {
                Text("COMPUTE", color = Color.White, fontWeight = FontWeight.Bold)
            }

            if (inputA.isNotEmpty() || inputB.isNotEmpty() || resultText != null) {
                OutlinedButton(
                    onClick = {
                        inputA = ""
                        inputB = ""
                        resultText = null
                        stepsList = emptyList()
                        factorStepsList = emptyList()
                        primeFactorStepsList = emptyList()
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(48.dp).testTag("clear_gcd_inputs_btn")
                ) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "Clear All")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("CLEAR ALL", fontWeight = FontWeight.Bold)
                }
            }
        }

        resultText?.let {
            Text(
                text = MathUtils.formatScientificMath(it),
                color = if (it.startsWith("Error")) Color.Red else Color(0xFF2E7D32),
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(14, fontSizePref)
            )
        }

        if (stepsEnabled && stepsList.isNotEmpty()) {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                // Euclidean Algorithm explanation block
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9)),
                    border = BorderStroke(1.dp, Color(0xFFC5E1A5)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "📐 Approach 1: Euclidean Algorithm",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF33691E),
                            fontSize = getScaledSp(12, fontSizePref)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        stepsList.forEach { step ->
                            Text(
                                text = MathUtils.formatScientificMath(step),
                                color = Color.Black,
                                fontSize = getScaledSp(11, fontSizePref),
                                lineHeight = 16.sp
                            )
                        }
                    }
                }

                // List of Factors explanation block
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
                    border = BorderStroke(1.dp, Color(0xFFB3E5FC)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "📋 Approach 2: List of Factors",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0D47A1),
                            fontSize = getScaledSp(12, fontSizePref)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        factorStepsList.forEach { step ->
                            Text(
                                text = MathUtils.formatScientificMath(step),
                                color = Color.Black,
                                fontSize = getScaledSp(11, fontSizePref),
                                lineHeight = 16.sp
                            )
                        }
                    }
                }

                // Prime Factorization explanation block
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                    border = BorderStroke(1.dp, Color(0xFFFFE0B2)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "⭐ Approach 3: Prime Factorization",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE65100),
                            fontSize = getScaledSp(12, fontSizePref)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        primeFactorStepsList.forEach { step ->
                            Text(
                                text = MathUtils.formatScientificMath(step),
                                color = Color.Black,
                                fontSize = getScaledSp(11, fontSizePref),
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }
        }

        // Interactive Visual Model: Euclidean Tiling
        EuclideanTilingVisualizer(
            fontSizePref = fontSizePref,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
fun LCMCalculatorUI(fontSizePref: String) {
    var inputA by remember { mutableStateOf("") }
    var inputB by remember { mutableStateOf("") }
    var stepsEnabled by remember { mutableStateOf(false) }
    var resultText by remember { mutableStateOf<String?>(null) }
    var stepsList by remember { mutableStateOf<List<String>>(emptyList()) }
    var multiplesList by remember { mutableStateOf<List<String>>(emptyList()) }
    var primeFactorList by remember { mutableStateOf<List<String>>(emptyList()) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SHSConceptExplainer(
            conceptTitle = "What is the Least Common Multiple (LCM)?",
            explanationText = "LCM is the smallest positive number that is a multiple of both 'a' and 'b'. For example, if you count in 4s (4, 8, 12, 16...) and in 6s (6, 12, 18, 24...), the very first number they both meet on is 12! Thus LCM(4, 6) = 12.",
            fontSizePref = fontSizePref
        )
        OutlinedTextField(
            value = inputA,
            onValueChange = { inputA = it },
            label = { Text("Value a", color = Color.Black) },
            trailingIcon = {
                if (inputA.isNotEmpty()) {
                    IconButton(onClick = { inputA = ""; resultText = null; stepsList = emptyList() }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear value a", tint = Color.Black)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = inputB,
            onValueChange = { inputB = it },
            label = { Text("Value b", color = Color.Black) },
            trailingIcon = {
                if (inputB.isNotEmpty()) {
                    IconButton(onClick = { inputB = ""; resultText = null; stepsList = emptyList() }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear value b", tint = Color.Black)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth()
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = stepsEnabled, onCheckedChange = { stepsEnabled = it })
            Text(text = "Show step-by-step math explanations", color = Color.Black)
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val a = inputA.toLongOrNull()
                    val b = inputB.toLongOrNull()
                    if (a == null || b == null || a < 1 || b < 1) {
                        resultText = "Error: Input values must be integers ≥ 1."
                        stepsList = emptyList()
                        multiplesList = emptyList()
                        primeFactorList = emptyList()
                    } else {
                        val (l, stps) = MathUtils.lcmWithSteps(a, b)
                        resultText = "LCM($a, $b) = $l"
                        stepsList = stps
                        val (mList, pList) = MathUtils.getLCMFactorsAndMultiplesApproachSteps(a, b)
                        multiplesList = mList
                        primeFactorList = pList
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f).height(48.dp)
            ) {
                Text("COMPUTE", color = Color.White, fontWeight = FontWeight.Bold)
            }

            if (inputA.isNotEmpty() || inputB.isNotEmpty() || resultText != null) {
                OutlinedButton(
                    onClick = {
                        inputA = ""
                        inputB = ""
                        resultText = null
                        stepsList = emptyList()
                        multiplesList = emptyList()
                        primeFactorList = emptyList()
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(48.dp).testTag("clear_lcm_inputs_btn")
                ) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "Clear All")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("CLEAR ALL", fontWeight = FontWeight.Bold)
                }
            }
        }

        resultText?.let {
            Text(
                text = MathUtils.formatScientificMath(it),
                color = if (it.startsWith("Error")) Color.Red else Color(0xFF2E7D32),
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(14, fontSizePref)
            )
        }

        if (stepsEnabled && stepsList.isNotEmpty()) {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                // Multiples Approach / List of multiples explanation block
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                    border = BorderStroke(1.dp, Color(0xFFFFB74D)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "📋 Approach 1: List of Multiples (List of Factors)",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE65100),
                            fontSize = getScaledSp(12, fontSizePref)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        multiplesList.forEach { step ->
                            Text(
                                text = MathUtils.formatScientificMath(step),
                                color = Color.Black,
                                fontSize = getScaledSp(11, fontSizePref),
                                lineHeight = 16.sp
                            )
                        }
                    }
                }

                // Prime Factors listing approach block
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                    border = BorderStroke(1.dp, Color(0xFFA5D6A7)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "🔬 Approach 2: List of Prime Factors (Max Exponents)",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B5E20),
                            fontSize = getScaledSp(12, fontSizePref)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        primeFactorList.forEach { step ->
                            Text(
                                text = MathUtils.formatScientificMath(step),
                                color = Color.Black,
                                fontSize = getScaledSp(11, fontSizePref),
                                lineHeight = 16.sp
                            )
                        }
                    }
                }

                // Formula / HCF approach block
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFEDE7F6)),
                    border = BorderStroke(1.dp, Color(0xFFD1C4E9)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "📐 Approach 3: HCF / GCD Formula Method",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF4A148C),
                            fontSize = getScaledSp(12, fontSizePref)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        stepsList.forEach { step ->
                            Text(
                                text = MathUtils.formatScientificMath(step),
                                color = Color.Black,
                                fontSize = getScaledSp(11, fontSizePref),
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ModularCyclicDemonstrator(
    modulus: Int,
    valueA: Long,
    valueB: Long? = null,
    label: String = "Circular Clock Arithmetic Visualizer",
    fontSizePref: String = "Medium"
) {
    ModularClockVisualizer(
        initialModulus = modulus,
        initialValueA = valueA,
        initialValueB = valueB,
        label = label,
        fontSizePref = fontSizePref,
        allowModeSwitch = true
    )
}

@Composable
fun ModularCyclicDemonstratorInteractive(fontSizePref: String) {
    ModularClockVisualizer(
        initialModulus = 5,
        initialValueA = 17L,
        label = "🔄 Interactive Cyclic Clock Arithmetic",
        fontSizePref = fontSizePref,
        allowModeSwitch = true,
        initialMode = ModularClockMode.CUSTOM_MODULO
    )
}

@Composable
fun SHSConceptExplainer(
    conceptTitle: String,
    explanationText: String,
    fontSizePref: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .background(Color(0xFFE0F2FE), RoundedCornerShape(8.dp))
            .border(1.dp, Color(0xFF0284C7), RoundedCornerShape(8.dp))
            .padding(10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "💡 Core Concept Explainer",
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF0369A1),
                fontSize = getScaledSp(11, fontSizePref)
            )
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = conceptTitle,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF064E3B),
            fontSize = getScaledSp(11, fontSizePref)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = explanationText,
            color = Color(0xFF0C4A6E),
            fontSize = getScaledSp(10, fontSizePref),
            lineHeight = 14.sp
        )
    }
}

@Composable
fun ModularCongruenceUI(fontSizePref: String) {
    var inputA by remember { mutableStateOf("") }
    var inputB by remember { mutableStateOf("") }
    var inputC by remember { mutableStateOf("") }
    var inputD by remember { mutableStateOf("") }
    var showExtraInputs by remember { mutableStateOf(false) }
    var inputN by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf<String?>(null) }
    var visMod by remember { mutableStateOf<Int?>(null) }
    var visValA by remember { mutableStateOf<Long?>(null) }
    var visValB by remember { mutableStateOf<Long?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SHSConceptExplainer(
            conceptTitle = "What does Congruence (≡) mean?",
            explanationText = "Two or more numbers are congruent modulo 'n' if they leave the EXACT same remainder when divided by 'n'. On our circular clock dial, all congruent numbers land on the exact same tick!\n\nFor example, 17 ≡ 5 (mod 12) because both 17 and 5 leave a remainder of 5 when divided by 12.",
            fontSizePref = fontSizePref
        )
        OutlinedTextField(
            value = inputA,
            onValueChange = { inputA = it },
            label = { Text("Value a", color = Color.Black) },
            trailingIcon = {
                if (inputA.isNotEmpty()) {
                    IconButton(onClick = { inputA = ""; resultText = null; visMod = null }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear value a", tint = Color.Black)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth().testTag("congruence_a")
        )
        OutlinedTextField(
            value = inputB,
            onValueChange = { inputB = it },
            label = { Text("Value b", color = Color.Black) },
            trailingIcon = {
                if (inputB.isNotEmpty()) {
                    IconButton(onClick = { inputB = ""; resultText = null; visMod = null }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear value b", tint = Color.Black)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth().testTag("congruence_b")
        )

        // Toggle for two additional sections of numbers
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Checkbox(
                checked = showExtraInputs,
                onCheckedChange = { showExtraInputs = it },
                colors = CheckboxDefaults.colors(checkedColor = Color(0xFFE91E63))
            )
            Text(
                text = "Compare additional numbers (c & d) (Optional)",
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(10, fontSizePref),
                color = Color.Black
            )
        }

        if (showExtraInputs) {
            OutlinedTextField(
                value = inputC,
                onValueChange = { inputC = it },
                label = { Text("Value c (Optional)", color = Color.Black) },
                trailingIcon = {
                    if (inputC.isNotEmpty()) {
                        IconButton(onClick = { inputC = "" }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear value c", tint = Color.Black)
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
                modifier = Modifier.fillMaxWidth().testTag("congruence_c")
            )
            OutlinedTextField(
                value = inputD,
                onValueChange = { inputD = it },
                label = { Text("Value d (Optional)", color = Color.Black) },
                trailingIcon = {
                    if (inputD.isNotEmpty()) {
                        IconButton(onClick = { inputD = "" }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear value d", tint = Color.Black)
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
                modifier = Modifier.fillMaxWidth().testTag("congruence_d")
            )
        }

        OutlinedTextField(
            value = inputN,
            onValueChange = { inputN = it },
            label = { Text("Modulus n ≥ 2", color = Color.Black) },
            trailingIcon = {
                if (inputN.isNotEmpty()) {
                    IconButton(onClick = { inputN = ""; resultText = null; visMod = null }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear modulus n", tint = Color.Black)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth().testTag("congruence_n")
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val a = inputA.toLongOrNull()
                    val b = inputB.toLongOrNull()
                    val n = inputN.toLongOrNull()
                    val c = if (showExtraInputs && inputC.isNotBlank()) inputC.toLongOrNull() else null
                    val d = if (showExtraInputs && inputD.isNotBlank()) inputD.toLongOrNull() else null

                    if (a == null || b == null || n == null || n < 2) {
                        resultText = "Error: Input parameters invalid. Modulus must be ≥ 2."
                        visMod = null
                        visValA = null
                        visValB = null
                    } else if (showExtraInputs && inputC.isNotBlank() && c == null) {
                        resultText = "Error: Entered value c is invalid."
                        visMod = null
                        visValA = null
                        visValB = null
                    } else if (showExtraInputs && inputD.isNotBlank() && d == null) {
                        resultText = "Error: Entered value d is invalid."
                        visMod = null
                        visValA = null
                        visValB = null
                    } else {
                        val remA = ((a % n) + n) % n
                        val remB = ((b % n) + n) % n
                        val remC = c?.let { ((it % n) + n) % n }
                        val remD = d?.let { ((it % n) + n) % n }

                        val allCongruent = (remA == remB) && (remC == null || remC == remA) && (remD == null || remD == remA)

                        if (allCongruent) {
                            val relationBuilder = StringBuilder()
                            relationBuilder.append("$a ≡ $b")
                            if (c != null) relationBuilder.append(" ≡ $c")
                            if (d != null) relationBuilder.append(" ≡ $d")
                            relationBuilder.append(" (mod $n)")

                            resultText = "✓ TRUE: All numbers are congruent modulo $n!\n\n" +
                                    "👉 Relation: ${relationBuilder.toString()}\n\n" +
                                    "💡 Classroom Explanation:\n" +
                                    "• $a mod $n = $remA\n" +
                                    "• $b mod $n = $remB" +
                                    (if (c != null) "\n• $c mod $n = $remC" else "") +
                                    (if (d != null) "\n• $d mod $n = $remD" else "") +
                                    "\n\nSince all values leave the exact same remainder of $remA, they all land on the same spot on our $n-hour clock dial!"
                        } else {
                            resultText = "✗ FALSE: The numbers are NOT all congruent modulo $n.\n\n" +
                                    "💡 Remainder Breakdown:\n" +
                                    "• $a mod $n = $remA\n" +
                                    "• $b mod $n = $remB" +
                                    (if (c != null) "\n• $c mod $n = $remC" else "") +
                                    (if (d != null) "\n• $d mod $n = $remD" else "") +
                                    "\n\nSince they do not all leave the exact same remainder, they land on different ticks on the clock dial!"
                        }

                        visMod = n.toInt()
                        visValA = a
                        visValB = b
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE91E63)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f).height(48.dp).testTag("congruence_btn")
            ) {
                Text("COMPUTE", color = Color.White, fontWeight = FontWeight.Bold)
            }

            if (inputA.isNotEmpty() || inputB.isNotEmpty() || inputC.isNotEmpty() || inputD.isNotEmpty() || inputN.isNotEmpty() || resultText != null) {
                OutlinedButton(
                    onClick = {
                        inputA = ""
                        inputB = ""
                        inputC = ""
                        inputD = ""
                        inputN = ""
                        resultText = null
                        visMod = null
                        visValA = null
                        visValB = null
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(48.dp).testTag("clear_congruence_inputs_btn")
                ) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "Clear All")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("CLEAR ALL", fontWeight = FontWeight.Bold)
                }
            }
        }

        resultText?.let {
            Text(
                text = MathUtils.formatScientificMath(it),
                color = if (it.startsWith("Error")) Color.Red else if (it.startsWith("✓")) Color(0xFF2E7D32) else Color.Red,
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(12, fontSizePref)
            )
        }

        visMod?.let { mod ->
            visValA?.let { valA ->
                Spacer(modifier = Modifier.height(4.dp))
                ModularCyclicDemonstrator(
                    modulus = mod,
                    valueA = valA,
                    valueB = visValB,
                    label = "Congruence Cyclic Demonstration",
                    fontSizePref = fontSizePref
                )
            }
        }
    }
}

@Composable
fun ModularOperationsUI(fontSizePref: String) {
    var inputExpr by remember { mutableStateOf("") }
    var inputMod by remember { mutableStateOf("") }
    var stepsEnabled by remember { mutableStateOf(false) }
    var resultText by remember { mutableStateOf<String?>(null) }
    var stepsList by remember { mutableStateOf<List<String>>(emptyList()) }
    var visMod by remember { mutableStateOf<Int?>(null) }
    var visVal by remember { mutableStateOf<Long?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SHSConceptExplainer(
            conceptTitle = "How do Modular Operations work?",
            explanationText = "When doing arithmetic modulo n, you don't need to calculate massive numbers and find the remainder at the very end! You can replace any large number with its simplified remainder (or modulus) at any step before or after doing the operation.\n\n• Addition Rule: (A + B) mod n = [(A mod n) + (B mod n)] mod n\n• Subtraction Rule: (A - B) mod n = [(A mod n) - (B mod n)] mod n\n• Multiplication Rule: (A × B) mod n = [(A mod n) × (B mod n)] mod n\n\nThis keeps your arithmetic numbers tiny, fast, and highly manageable!",
            fontSizePref = fontSizePref
        )
        OutlinedTextField(
            value = inputExpr,
            onValueChange = { inputExpr = it },
            label = { Text("Expression, e.g. (15+7-3)*4", color = Color.Black) },
            trailingIcon = {
                if (inputExpr.isNotEmpty()) {
                    IconButton(onClick = { inputExpr = ""; resultText = null; visMod = null; visVal = null; stepsList = emptyList() }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear expression", tint = Color.Black)
                    }
                }
            },
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = inputMod,
            onValueChange = { inputMod = it },
            label = { Text("Modulus n ≥ 2", color = Color.Black) },
            trailingIcon = {
                if (inputMod.isNotEmpty()) {
                    IconButton(onClick = { inputMod = ""; resultText = null; visMod = null; visVal = null; stepsList = emptyList() }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear modulus", tint = Color.Black)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth()
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = stepsEnabled, onCheckedChange = { stepsEnabled = it })
            Text(text = "Show operation reductions", color = Color.Black)
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val n = inputMod.toLongOrNull()
                    if (n == null || n < 2) {
                        resultText = "Error: Modulus must be ≥ 2."
                        stepsList = emptyList()
                        visMod = null
                        visVal = null
                    } else if (inputExpr.trim().isEmpty()) {
                        resultText = "Error: Expression cannot be empty."
                        stepsList = emptyList()
                        visMod = null
                        visVal = null
                    } else {
                        try {
                            val (res, stps) = MathUtils.evaluateExpressionModulo(inputExpr, n)
                            resultText = "Result = $res"
                            stepsList = stps
                            visMod = n.toInt()
                            visVal = res
                        } catch (e: Exception) {
                            resultText = "Error: " + e.message
                            stepsList = emptyList()
                            visMod = null
                            visVal = null
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF009688)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f).height(48.dp)
            ) {
                Text("COMPUTE", color = Color.White, fontWeight = FontWeight.Bold)
            }

            if (inputExpr.isNotEmpty() || inputMod.isNotEmpty() || resultText != null) {
                OutlinedButton(
                    onClick = {
                        inputExpr = ""
                        inputMod = ""
                        resultText = null
                        stepsList = emptyList()
                        visMod = null
                        visVal = null
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(48.dp).testTag("clear_modops_inputs_btn")
                ) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "Clear All")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("CLEAR ALL", fontWeight = FontWeight.Bold)
                }
            }
        }

        resultText?.let {
            Text(
                text = MathUtils.formatScientificMath(it),
                color = if (it.startsWith("Error")) Color.Red else Color(0xFF2E7D32),
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(13, fontSizePref)
            )
        }

        visMod?.let { mod ->
            visVal?.let { vVal ->
                Spacer(modifier = Modifier.height(4.dp))
                ModularCyclicDemonstrator(
                    modulus = mod,
                    valueA = vVal,
                    label = "Expression Result Cyclic Demonstration",
                    fontSizePref = fontSizePref
                )
            }
        }

        if (stepsEnabled && stepsList.isNotEmpty()) {
            Column(
                modifier = Modifier
                    .background(Color(0xFFEEEEEE), RoundedCornerShape(8.dp))
                    .padding(8.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "📋 Step-by-Step Modular Working:",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(11, fontSizePref),
                    color = Color.DarkGray,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                stepsList.forEach { step ->
                    Text(
                        text = MathUtils.formatScientificMath(step),
                        color = Color.Black,
                        fontSize = getScaledSp(10, fontSizePref),
                        lineHeight = 14.sp
                    )
                }
            }
        }

        ModularCayleyTableUI(fontSizePref)
    }
}


@Composable
fun ModularCayleyTableUI(fontSizePref: String) {
    val isDark = isSystemInDarkTheme()
    var tableModInput by remember { mutableStateOf("5") }
    var tableOp by remember { mutableStateOf("+") } // "+" or "×"
    var selectedCell by remember { mutableStateOf<Pair<Int, Int>?>(null) }

    val n = tableModInput.toIntOrNull()?.coerceIn(2, 12) ?: 5

    // Primary & Accent styling
    val primaryColor = if (isDark) Color(0xFF80CBC4) else Color(0xFF00796B)
    val cardBg = if (isDark) Color(0xFF1E262A) else Color(0xFFF4F7F6)
    val headerBg = if (isDark) Color(0xFF2E3B42) else Color(0xFFE0F2F1)
    val cellBgNormal = if (isDark) Color(0xFF273238) else Color(0xFFFFFFFF)
    val cellBgSelected = if (isDark) Color(0xFF004D40) else Color(0xFFB2DFDB)
    val cellBgRelated = if (isDark) Color(0xFF1E3A37) else Color(0xFFE0F2F1)
    
    val textPrimary = if (isDark) Color.White else Color.Black
    val textSecondary = if (isDark) Color.LightGray else Color.DarkGray

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Spacer(modifier = Modifier.height(12.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(if (isDark) Color(0x33FFFFFF) else Color(0x1F000000))
        )
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = "🔢 Construct Modular Cayley Tables",
            fontWeight = FontWeight.Bold,
            fontSize = getScaledSp(14, fontSizePref),
            color = primaryColor
        )
        Text(
            text = "Modular tables (Cayley tables) allow us to see the entire cyclic landscape for a given modulus. Toggle operations and click any cell to study its algebraic significance!",
            fontSize = getScaledSp(10, fontSizePref),
            color = textSecondary,
            lineHeight = 14.sp
        )

        // Selectors card
        Card(
            colors = CardDefaults.cardColors(containerColor = cardBg),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, if (isDark) Color(0x22FFFFFF) else Color(0x11000000)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                // Modulus Selection
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Modulus n (2 to 12):",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(11, fontSizePref),
                        color = textPrimary
                    )
                    
                    // Quick presets
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        listOf(4, 5, 7, 8, 12).forEach { preset ->
                            val isSelected = n == preset
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .background(
                                        color = if (isSelected) primaryColor else (if (isDark) Color(0x1AFFFFFF) else Color(0x0A000000)),
                                        shape = RoundedCornerShape(6.dp)
                                    )
                                    .clip(RoundedCornerShape(6.dp))
                                    .clickable { 
                                        tableModInput = preset.toString() 
                                        selectedCell = null
                                    }
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "n=$preset",
                                    fontSize = getScaledSp(9, fontSizePref),
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) Color.White else textSecondary
                                )
                            }
                        }
                    }
                }

                // Slider or input for modulus
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Slider(
                        value = n.toFloat(),
                        onValueChange = { 
                            tableModInput = it.toInt().toString() 
                            selectedCell = null
                        },
                        valueRange = 2f..12f,
                        steps = 9,
                        colors = SliderDefaults.colors(
                            thumbColor = primaryColor,
                            activeTrackColor = primaryColor,
                            inactiveTrackColor = if (isDark) Color(0x33FFFFFF) else Color(0x1F000000)
                        ),
                        modifier = Modifier.weight(1f)
                    )
                    
                    Text(
                        text = "n = $n",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = getScaledSp(12, fontSizePref),
                        color = primaryColor,
                        modifier = Modifier.width(44.dp)
                    )
                }

                // Operation Selector
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Operation:",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(11, fontSizePref),
                        color = textPrimary
                    )
                    
                    listOf("+" to "Addition (+)", "×" to "Multiplication (×)").forEach { (op, label) ->
                        val isSelected = tableOp == op
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .weight(1f)
                                .background(
                                    color = if (isSelected) primaryColor else (if (isDark) Color(0x10FFFFFF) else Color(0x06000000)),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .border(
                                    width = 1.dp,
                                    color = if (isSelected) primaryColor else (if (isDark) Color(0x22FFFFFF) else Color(0x11000000)),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { 
                                    tableOp = op 
                                    selectedCell = null
                                }
                                .padding(vertical = 8.dp)
                        ) {
                            Text(
                                text = label,
                                fontSize = getScaledSp(10, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else textPrimary
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Table Container with Horizontal Scroll
        Card(
            colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF12181B) else Color(0xFFFAFAFA)),
            border = BorderStroke(1.dp, if (isDark) Color(0x33FFFFFF) else Color(0xFFE0E0E0)),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                // Construct Grid Row by Row
                // Row 0: Header with operation symbol and columns 0 to n-1
                Row {
                    // Top-left cell
                    TableCell(
                        text = "$tableOp\u2099", // op with subscript n
                        isHeader = true,
                        bg = headerBg,
                        textColor = primaryColor,
                        fontSizePref = fontSizePref
                    )
                    for (c in 0 until n) {
                        TableCell(
                            text = c.toString(),
                            isHeader = true,
                            bg = headerBg,
                            textColor = textPrimary,
                            fontSizePref = fontSizePref
                        )
                    }
                }

                // Data Rows
                for (r in 0 until n) {
                    Row {
                        // Leftmost cell (row header)
                        TableCell(
                            text = r.toString(),
                            isHeader = true,
                            bg = headerBg,
                            textColor = textPrimary,
                            fontSizePref = fontSizePref
                        )
                        
                        // Body Cells
                        for (c in 0 until n) {
                            val result = if (tableOp == "+") {
                                (r + c) % n
                            } else {
                                (r * c) % n
                            }
                            
                            val isSelected = selectedCell?.first == r && selectedCell?.second == c
                            val isRelated = selectedCell != null && (selectedCell?.first == r || selectedCell?.second == c)
                            
                            val bg = when {
                                isSelected -> cellBgSelected
                                isRelated -> cellBgRelated
                                else -> cellBgNormal
                            }
                            
                            TableCell(
                                text = result.toString(),
                                isHeader = false,
                                bg = bg,
                                textColor = if (isSelected) (if (isDark) Color.White else Color(0xFF004D40)) else textPrimary,
                                fontSizePref = fontSizePref,
                                modifier = Modifier.clickable {
                                    selectedCell = Pair(r, c)
                                }
                            )
                        }
                    }
                }
            }
        }

        // Live Educational Explanation Box for selected cell
        selectedCell?.let { (r, c) ->
            val result = if (tableOp == "+") (r + c) % n else (r * c) % n
            val operationSymbol = if (tableOp == "+") "+" else "×"
            
            val analysisText = buildString {
                append("👉 **Selection Analysis:**\n")
                append("We calculated: **$r $operationSymbol $c ≡ $result (mod $n)**\n\n")
                
                if (tableOp == "×") {
                    if (result == 1) {
                        append("🔑 **Multiplicative Inverse!** Since $r × $c ≡ 1 (mod $n), the number **$r** is the modular multiplicative inverse of **$c** (and vice-versa). This means dividing by $r is equivalent to multiplying by $c modulo $n!")
                    } else if (r != 0 && c != 0 && result == 0) {
                        append("💥 **Zero Divisor Detected!** Even though neither $r nor $c is zero, their product is $r × $c = ${r * c} ≡ 0 (mod $n). In ordinary arithmetic, zero divisors cannot exist, but modular clock-faces allow them when factors multiply to a multiple of $n!")
                    } else {
                        append("Since the result is $result, they multiply cyclicly to wind around the clock dial of modulus $n, leaving remainder $result.")
                    }
                } else {
                    if (result == 0) {
                        append("🔄 **Additive Inverse!** Since $r + $c = ${r + c} ≡ 0 (mod $n), **$r** and **$c** are additive partners. Together, they complete a perfect circle on the mod $n clock-face!")
                    } else {
                        append("Adding $r and $c gives ${r + c}. Stepping cyclicly around a clock of size $n, we land exactly on tick-mark **$result**.")
                    }
                }
            }

            Surface(
                color = if (isDark) Color(0x1680CBC4) else Color(0x1000796B),
                border = BorderStroke(1.dp, primaryColor.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "💡 Interactive Classroom Explorer",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(11, fontSizePref),
                        color = primaryColor
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = MathUtils.formatScientificMath(analysisText),
                        fontSize = getScaledSp(10, fontSizePref),
                        color = textPrimary,
                        lineHeight = 14.sp
                    )
                }
            }
        } ?: run {
            // Hint for student
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(if (isDark) Color(0x08FFFFFF) else Color(0x05000000), RoundedCornerShape(8.dp))
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "💡 Student Tip: Click on any grid cell above to evaluate its unique modular properties and algebraic relationships!",
                    fontSize = getScaledSp(9, fontSizePref),
                    color = textSecondary,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun TableCell(
    text: String,
    isHeader: Boolean,
    bg: Color,
    textColor: Color,
    fontSizePref: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(36.dp)
            .background(bg, shape = RoundedCornerShape(4.dp))
            .border(0.5.dp, if (isHeader) Color.Gray.copy(alpha = 0.5f) else Color.LightGray.copy(alpha = 0.3f), shape = RoundedCornerShape(4.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontWeight = if (isHeader) FontWeight.ExtraBold else FontWeight.Bold,
            color = textColor,
            fontSize = getScaledSp(11, fontSizePref)
        )
    }
}


@Composable
fun LinearCongruenceSolverUI(fontSizePref: String) {
    var inputA by remember { mutableStateOf("") }
    var inputB by remember { mutableStateOf("") }
    var inputM by remember { mutableStateOf("") }
    
    var solvedResult by remember { mutableStateOf<MathUtils.LinearCongruenceStepResult?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SHSConceptExplainer(
            conceptTitle = "What is a Linear Congruence Equation?",
            explanationText = "In standard algebra, you solve equations like 3x = 12 by dividing by 3 (x = 4).\n\n" +
                    "A Linear Congruence is an algebraic equation on a circular clock dial: ax ≡ b (mod m). " +
                    "Here, we want to find all whole number clock ticks 'x' between 0 and m - 1 that satisfy the equation.\n\n" +
                    "Remember: fractions do NOT exist on our clock dial! Instead of dividing by 'a', we find its modular partner (called the Multiplicative Inverse) and multiply by it to isolate 'x'!",
            fontSizePref = fontSizePref
        )
        
        Text(
            text = "Form: ax ≡ b (mod m)",
            fontWeight = FontWeight.Bold,
            fontSize = getScaledSp(12, fontSizePref),
            color = Color.Black
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = inputA,
                onValueChange = { inputA = it },
                label = { Text("Multiplier a", color = Color.Black, fontSize = getScaledSp(10, fontSizePref)) },
                trailingIcon = {
                    if (inputA.isNotEmpty()) {
                        IconButton(onClick = { inputA = ""; errorMessage = null; solvedResult = null }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear a", tint = Color.Black)
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Black,
                    unfocusedBorderColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                ),
                modifier = Modifier.weight(1f).testTag("linear_solver_a")
            )
            OutlinedTextField(
                value = inputB,
                onValueChange = { inputB = it },
                label = { Text("Target b", color = Color.Black, fontSize = getScaledSp(10, fontSizePref)) },
                trailingIcon = {
                    if (inputB.isNotEmpty()) {
                        IconButton(onClick = { inputB = ""; errorMessage = null; solvedResult = null }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear b", tint = Color.Black)
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Black,
                    unfocusedBorderColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                ),
                modifier = Modifier.weight(1f).testTag("linear_solver_b")
            )
            OutlinedTextField(
                value = inputM,
                onValueChange = { inputM = it },
                label = { Text("Modulus m", color = Color.Black, fontSize = getScaledSp(10, fontSizePref)) },
                trailingIcon = {
                    if (inputM.isNotEmpty()) {
                        IconButton(onClick = { inputM = ""; errorMessage = null; solvedResult = null }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear m", tint = Color.Black)
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Black,
                    unfocusedBorderColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                ),
                modifier = Modifier.weight(1f).testTag("linear_solver_m")
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    errorMessage = null
                    solvedResult = null
                    val aVal = inputA.toLongOrNull()
                    val bVal = inputB.toLongOrNull()
                    val mVal = inputM.toLongOrNull()
                    if (aVal == null || bVal == null || mVal == null) {
                        errorMessage = "Please enter valid whole numbers for a, b, and m."
                    } else if (mVal < 2) {
                        errorMessage = "Modulus m must be greater than or equal to 2."
                    } else {
                        solvedResult = MathUtils.solveLinearCongruenceSteps(aVal, bVal, mVal)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black, contentColor = Color.White),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("linear_solver_btn")
            ) {
                Text(
                    text = "Solve Step-by-Step",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(12, fontSizePref)
                )
            }

            if (inputA.isNotEmpty() || inputB.isNotEmpty() || inputM.isNotEmpty() || solvedResult != null || errorMessage != null) {
                OutlinedButton(
                    onClick = {
                        inputA = ""
                        inputB = ""
                        inputM = ""
                        errorMessage = null
                        solvedResult = null
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(48.dp).testTag("clear_linear_solver_inputs_btn")
                ) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "Clear All")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("CLEAR ALL", fontWeight = FontWeight.Bold)
                }
            }
        }

        errorMessage?.let { msg ->
            Text(
                text = msg,
                color = Color.Red,
                fontWeight = FontWeight.SemiBold,
                fontSize = getScaledSp(11, fontSizePref),
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }

        solvedResult?.let { res ->
            Spacer(modifier = Modifier.height(8.dp))

            // Result Header
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = if (res.isSolvable) Color(0xFFE8F5E9) else Color(0xFFFFEBEE)
                ),
                border = BorderStroke(1.dp, if (res.isSolvable) Color(0xFF81C784) else Color(0xFFEF5350)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = if (res.isSolvable) "🎉 SOLVABLE" else "🚫 NO SOLUTION",
                        fontWeight = FontWeight.ExtraBold,
                        color = if (res.isSolvable) Color(0xFF2E7D32) else Color(0xFFC62828),
                        fontSize = getScaledSp(12, fontSizePref)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (res.isSolvable) {
                            "This equation is solvable because GCD(a, m) = ${res.gcdValue}, which divides target b = ${inputB.toLongOrNull() ?: 0L} perfectly. There are ${res.solutions.size} distinct solution(s) modulo ${inputM.toLongOrNull() ?: 2L}!"
                        } else {
                            "This equation is unsolvable because GCD(a, m) = ${res.gcdValue}, which does not divide target b = ${inputB.toLongOrNull() ?: 0L} perfectly."
                        },
                        fontSize = getScaledSp(10, fontSizePref),
                        color = Color.Black,
                        lineHeight = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Solutions List
            if (res.isSolvable && res.solutions.isNotEmpty()) {
                Text(
                    text = "Final Solutions:",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(12, fontSizePref),
                    color = Color.Black
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    res.solutions.forEachIndexed { idx, sol ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5)),
                            border = BorderStroke(1.dp, Color(0xFFCE93D8)),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(
                                modifier = Modifier.padding(8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "x$idx",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(9, fontSizePref),
                                    color = Color(0xFF7B1FA2)
                                )
                                Text(
                                    text = "$sol",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = getScaledSp(16, fontSizePref),
                                    color = Color(0xFF4A148C)
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            // Step-by-Step breakdown list
            Text(
                text = "Detailed Classroom Explanation:",
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(11, fontSizePref),
                color = Color.Black
            )
            
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                res.steps.forEach { stepText ->
                    val isHeading = stepText.startsWith("🔍") || stepText.startsWith("✅") || stepText.startsWith("❌")
                    val isHighlight = stepText.startsWith("👉")
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (isHighlight) Color(0xFFFFF9C4) else if (isHeading) Color(0xFFECEFF1) else Color.White
                        ),
                        border = BorderStroke(1.dp, if (isHighlight) Color(0xFFFFF59D) else if (isHeading) Color(0xFFCFD8DC) else Color(0xFFEEEEEE)),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(
                                text = stepText,
                                fontSize = getScaledSp(10, fontSizePref),
                                fontWeight = if (isHeading) FontWeight.Bold else FontWeight.Normal,
                                color = if (isHighlight) Color(0xFF5D4037) else Color.Black,
                                lineHeight = 13.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ModularInverseUI(fontSizePref: String) {
    var inputA by remember { mutableStateOf("") }
    var inputN by remember { mutableStateOf("") }
    var stepsEnabled by remember { mutableStateOf(false) }
    var stepsList by remember { mutableStateOf<List<String>>(emptyList()) }
    var resultText by remember { mutableStateOf<String?>(null) }
    var visMod by remember { mutableStateOf<Int?>(null) }
    var visVal by remember { mutableStateOf<Long?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SHSConceptExplainer(
            conceptTitle = "What is a Modular Multiplicative Inverse (MMI)?",
            explanationText = "In normal math, the inverse of 5 is 1/5 because 5 × 1/5 = 1. But in modular arithmetic, we ONLY use whole numbers (no fractions allowed!).\n\nThe modular inverse of 'a' mod 'n' is another whole number 'x' such that when they are multiplied, the remainder is 1:\n\n👉 (a × x) ≡ 1 (mod n)\n\nThis means (a × x) is exactly 1 more than a multiple of n. If you wrap this product on a clock dial of size n, it must land exactly on the 1 mark!",
            fontSizePref = fontSizePref
        )
        OutlinedTextField(
            value = inputA,
            onValueChange = { inputA = it },
            label = { Text("Base integer a", color = Color.Black) },
            trailingIcon = {
                if (inputA.isNotEmpty()) {
                    IconButton(onClick = { inputA = ""; resultText = null; stepsList = emptyList(); visMod = null; visVal = null }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear a", tint = Color.Black)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = inputN,
            onValueChange = { inputN = it },
            label = { Text("Modulus n ≥ 2", color = Color.Black) },
            trailingIcon = {
                if (inputN.isNotEmpty()) {
                    IconButton(onClick = { inputN = ""; resultText = null; stepsList = emptyList(); visMod = null; visVal = null }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear n", tint = Color.Black)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth()
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = stepsEnabled, onCheckedChange = { stepsEnabled = it })
            Text(text = "Show step-by-step search working", color = Color.Black)
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val a = inputA.toLongOrNull()
                    val n = inputN.toLongOrNull()
                    if (a == null || n == null || n < 2) {
                        resultText = "Error: Input parameters invalid."
                        stepsList = emptyList()
                        visMod = null
                        visVal = null
                    } else {
                        val inv = MathUtils.modInverse(a, n)
                        stepsList = MathUtils.getModInverseSteps(a, n)
                        if (inv != null) {
                            resultText = "Inverse = $inv because ($a × $inv) ≡ 1 (mod $n)."
                            visMod = n.toInt()
                            visVal = a * inv
                        } else {
                            resultText = "Error: Inverse does not exist because GCD($a, $n) = ${MathUtils.gcd(a, n)} ≠ 1."
                            visMod = null
                            visVal = null
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f).height(48.dp)
            ) {
                Text("COMPUTE", color = Color.White, fontWeight = FontWeight.Bold)
            }

            if (inputA.isNotEmpty() || inputN.isNotEmpty() || resultText != null) {
                OutlinedButton(
                    onClick = {
                        inputA = ""
                        inputN = ""
                        resultText = null
                        stepsList = emptyList()
                        visMod = null
                        visVal = null
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(48.dp).testTag("clear_modinv_inputs_btn")
                ) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "Clear All")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("CLEAR ALL", fontWeight = FontWeight.Bold)
                }
            }
        }

        resultText?.let {
            Text(
                text = MathUtils.formatScientificMath(it),
                color = if (it.startsWith("Error")) Color.Red else Color(0xFF2E7D32),
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(12, fontSizePref)
            )
        }

        visMod?.let { mod ->
            visVal?.let { vVal ->
                Spacer(modifier = Modifier.height(4.dp))
                ModularCyclicDemonstrator(
                    modulus = mod,
                    valueA = vVal,
                    label = "Inverse Circular Wrapping Proof (must land on 1)",
                    fontSizePref = fontSizePref
                )
            }
        }

        if (stepsEnabled && stepsList.isNotEmpty()) {
            Column(
                modifier = Modifier
                    .background(Color(0xFFEEEEEE), RoundedCornerShape(8.dp))
                    .padding(8.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "📋 Step-by-Step Search Working:",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(11, fontSizePref),
                    color = Color.DarkGray,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                stepsList.forEach { step ->
                    Text(
                        text = step,
                        color = Color.Black,
                        fontSize = getScaledSp(10, fontSizePref),
                        lineHeight = 14.sp
                    )
                }
            }
        }
    }
}

@Composable
fun ModularExponentiationUI(fontSizePref: String) {
    var inputBase by remember { mutableStateOf("") }
    var inputExp by remember { mutableStateOf("") }
    var inputMod by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf<String?>(null) }

    // State holding computed steps data for visual cards
    data class ExponentStep(
        val index: Int,
        val currentE: Long,
        val isOdd: Boolean,
        val baseBefore: Long,
        val resBefore: Long,
        val resAfter: Long,
        val multExpr: String,
        val baseAfter: Long,
        val sqExpr: String
    )

    var computedSteps by remember { mutableStateOf<List<ExponentStep>>(emptyList()) }
    var originalBase by remember { mutableStateOf(0L) }
    var originalExp by remember { mutableStateOf(0L) }
    var originalMod by remember { mutableStateOf(0L) }
    var finalResultValue by remember { mutableStateOf<Long?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SHSConceptExplainer(
            conceptTitle = "What is Modular Exponentiation?",
            explanationText = "Modular Exponentiation means raising a base 'b' to a power 'e' and finding the remainder modulo 'm' (written as b^e mod m).\n\nIf you try to calculate a giant power like 3^1000 first, the number will have hundreds of digits and crash your calculator! \n\nInstead, we use a brilliant shortcut called 'Repeated Squaring'. We split the exponent into powers of 2 (binary) and square our base at each step. By finding the remainder at each step, we keep the numbers small and extremely fast to calculate!",
            fontSizePref = fontSizePref
        )
        OutlinedTextField(
            value = inputBase,
            onValueChange = { inputBase = it },
            label = { Text("Base b", color = Color.Black) },
            trailingIcon = {
                if (inputBase.isNotEmpty()) {
                    IconButton(onClick = { inputBase = ""; resultText = null; computedSteps = emptyList(); finalResultValue = null }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear base", tint = Color.Black)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = inputExp,
            onValueChange = { inputExp = it },
            label = { Text("Exponent e", color = Color.Black) },
            trailingIcon = {
                if (inputExp.isNotEmpty()) {
                    IconButton(onClick = { inputExp = ""; resultText = null; computedSteps = emptyList(); finalResultValue = null }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear exponent", tint = Color.Black)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = inputMod,
            onValueChange = { inputMod = it },
            label = { Text("Modulus m ≥ 2", color = Color.Black) },
            trailingIcon = {
                if (inputMod.isNotEmpty()) {
                    IconButton(onClick = { inputMod = ""; resultText = null; computedSteps = emptyList(); finalResultValue = null }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear modulus", tint = Color.Black)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val b = inputBase.toLongOrNull()
                    val e = inputExp.toLongOrNull()
                    val m = inputMod.toLongOrNull()
                    if (b == null || e == null || m == null || m < 2 || e < 0) {
                        resultText = "Error: Input values invalid. Modulus must be ≥ 2, base and exponent positive."
                        computedSteps = emptyList()
                        finalResultValue = null
                    } else {
                        val ans = MathUtils.modExponentiation(b, e, m)
                        resultText = "$b^$e mod $m = $ans"
                        finalResultValue = ans
                        originalBase = b
                        originalExp = e
                        originalMod = m

                        val tempSteps = mutableListOf<ExponentStep>()
                        var stepIdx = 1
                        var res = 1L
                        var baseVal = b % m
                        var expVal = e

                        if (e == 0L) {
                            tempSteps.add(ExponentStep(
                                index = 1,
                                currentE = 0L,
                                isOdd = false,
                                baseBefore = baseVal,
                                resBefore = 1L,
                                resAfter = 1L % m,
                                multExpr = "Any number raised to the power of 0 is always 1.",
                                baseAfter = baseVal,
                                sqExpr = "No squaring needed since the exponent is 0."
                            ))
                        } else {
                            while (expVal > 0) {
                                val isOdd = expVal % 2L == 1L
                                val oldRes = res
                                val oldBase = baseVal
                                val resNext = if (isOdd) (res * baseVal) % m else res
                                
                                val multExpr = if (isOdd) {
                                    "💡 Because the current exponent ($expVal) is ODD, we 'pull out' one power of the base and multiply it into our Running Result:\n" +
                                    "Formula: New Result = (Running Result × Current Base) mod $m\n" +
                                    "Calculation: ($oldRes × $oldBase) mod $m = ${oldRes * oldBase} mod $m = $resNext.\n" +
                                    "Running Result is updated to: $resNext."
                                } else {
                                    "💡 Because the current exponent ($expVal) is EVEN, we don't multiply our Running Result this time.\n" +
                                    "Our Running Result stays as: $oldRes."
                                }

                                val nextBase = (baseVal * baseVal) % m
                                val sqExpr = "🔧 To prepare for the next step, we square our base power mod $m:\n" +
                                        "Formula: New Base = (Current Base × Current Base) mod $m\n" +
                                        "Calculation: ($oldBase × $oldBase) mod $m = ${oldBase * oldBase} mod $m = $nextBase.\n" +
                                        "This doubles our exponent power representation ($oldBase¹ ➔ $oldBase² ≡ $nextBase mod $m)."

                                tempSteps.add(ExponentStep(
                                    index = stepIdx++,
                                    currentE = expVal,
                                    isOdd = isOdd,
                                    baseBefore = oldBase,
                                    resBefore = oldRes,
                                    resAfter = resNext,
                                    multExpr = multExpr,
                                    baseAfter = nextBase,
                                    sqExpr = sqExpr
                                ))

                                res = resNext
                                baseVal = nextBase
                                expVal /= 2L
                            }
                        }
                        computedSteps = tempSteps
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f).height(48.dp)
            ) {
                Text("COMPUTE", color = Color.White, fontWeight = FontWeight.Bold)
            }

            if (inputBase.isNotEmpty() || inputExp.isNotEmpty() || inputMod.isNotEmpty() || resultText != null) {
                OutlinedButton(
                    onClick = {
                        inputBase = ""
                        inputExp = ""
                        inputMod = ""
                        resultText = null
                        computedSteps = emptyList()
                        finalResultValue = null
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(48.dp).testTag("clear_modexp_inputs_btn")
                ) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "Clear All")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("CLEAR ALL", fontWeight = FontWeight.Bold)
                }
            }
        }

        resultText?.let {
            Text(
                text = MathUtils.formatScientificMath(it),
                color = if (it.startsWith("Error")) Color.Red else Color(0xFF2E7D32),
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(14, fontSizePref),
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        // Beautiful Visual Walkthrough & Efficiency Comparison
        if (computedSteps.isNotEmpty() && finalResultValue != null) {
            val naiveMultiplications = if (originalExp > 0) originalExp - 1 else 0L
            val repeatedMultiplications = computedSteps.size.toLong()
            
            // Explanation of powers and binary breakdown
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1)),
                border = BorderStroke(1.dp, Color(0xFFFFD54F)),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth().padding(top = 6.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "💡 Key Concept: Why Repeated Squaring Wins",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE65100),
                        fontSize = getScaledSp(11, fontSizePref)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "• The Traditional (Naive) Method: You would have to multiply $originalBase by itself $naiveMultiplications times! For large exponents, this creates numbers so huge that they would quickly crash the system.\n" +
                               "• The Secret Mathematical Shortcut: Instead of calculating $originalBase^$originalExp entirely first, we square the base at each step and take the modulo remainder inside. This guarantees that numbers never exceed $originalMod × $originalMod!",
                        fontSize = getScaledSp(10, fontSizePref),
                        color = Color.Black,
                        lineHeight = 14.sp
                    )

                    if (originalExp > 2) {
                        Spacer(modifier = Modifier.height(6.dp))
                        val savingsPercentage = ((naiveMultiplications - repeatedMultiplications).toFloat() / naiveMultiplications * 100).toInt()
                        Surface(
                            color = Color(0xFFFFECB3),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "🚀 efficiency achievement: This shortcut saved ${savingsPercentage}% of computing effort ($repeatedMultiplications steps instead of $naiveMultiplications calculations)!",
                                fontSize = getScaledSp(9, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF5D4037),
                                modifier = Modifier.padding(8.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "⚙️ Interactive Step-by-Step Exponentiation Trace",
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(11, fontSizePref),
                color = Color.DarkGray
            )

            computedSteps.forEach { step ->
                val cardBorderColor = if (step.isOdd) Color(0xFF81C784) else Color(0xFF64B5F6)
                val cardColor = if (step.isOdd) Color(0xFFF1F8F6) else Color(0xFFEBF3F9)
                val titleColor = if (step.isOdd) Color(0xFF2E7D32) else Color(0xFF1565C0)

                Card(
                    colors = CardDefaults.cardColors(containerColor = cardColor),
                    border = BorderStroke(1.dp, cardBorderColor),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Step ${step.index} (Working Exponent e = ${step.currentE})",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = getScaledSp(11, fontSizePref),
                                color = titleColor
                            )
                            
                            Surface(
                                color = if (step.isOdd) Color(0xFFC8E6C9) else Color(0xFFBBDEFB),
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = if (step.isOdd) "ODD EXPONENT" else "EVEN EXPONENT",
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = titleColor,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // Column 1: Intermediate Result
                            Column(
                                modifier = Modifier
                                    .weight(1.3f)
                                    .background(Color.White, RoundedCornerShape(6.dp))
                                    .padding(8.dp)
                            ) {
                                Text(
                                    text = "🔒 CUMULATIVE RESULT R",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 8.sp,
                                    color = Color.Gray
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "• Before: R = ${step.resBefore}\n" +
                                           "• Action: ${if (step.isOdd) "Multiply R by Base mod $originalMod" else "No action (exponent is even)"}\n" +
                                           "• Now: R = ${step.resAfter}",
                                    fontSize = getScaledSp(10, fontSizePref),
                                    color = Color.Black,
                                    lineHeight = 13.sp
                                )
                            }

                            // Column 2: Base Power Multiplier
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .background(Color.White, RoundedCornerShape(6.dp))
                                    .padding(8.dp)
                            ) {
                                Text(
                                    text = "⚡ BASE POWER MULTIPLIER",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 8.sp,
                                    color = Color.Gray
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "• Before: Base = ${step.baseBefore}\n" +
                                           "• Action: base² mod $originalMod\n" +
                                           "• Now: Base = ${step.baseAfter}",
                                    fontSize = getScaledSp(10, fontSizePref),
                                    color = Color.Black,
                                    lineHeight = 13.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        // Arithmetic breakdown lines
                        Surface(
                            color = Color.White.copy(alpha = 0.5f),
                            shape = RoundedCornerShape(4.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(6.dp)) {
                                Text(
                                    text = "🧮 Mathematical Operation breakdown:",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 8.sp,
                                    color = Color.DarkGray
                                )
                                Text(
                                    text = "✔ Multiplier step: ${step.multExpr}\n" +
                                           "✔ Base square step: ${step.sqExpr}",
                                    fontSize = getScaledSp(9, fontSizePref),
                                    color = Color.Black,
                                    lineHeight = 12.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EulerTotientUI(fontSizePref: String) {
    var inputN by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf<String?>(null) }
    var stepsEnabled by remember { mutableStateOf(false) }
    var detailStepsResult by remember { mutableStateOf<MathUtils.EulerTotientStepsResult?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SHSConceptExplainer(
            conceptTitle = "What is Euler's Totient function φ(n)?",
            explanationText = "Euler's Totient function (represented by the symbol φ, read as 'phi') counts how many integers from 1 up to 'n' are coprime (share no common factors except 1) to 'n'. For example, φ(6) = 2 because only {1, 5} are coprime to 6. But for a prime number 'p', since none of the smaller numbers divide it, φ(p) is always simply p - 1! E.g. φ(7) = 6.",
            fontSizePref = fontSizePref
        )
        OutlinedTextField(
            value = inputN,
            onValueChange = { inputN = it },
            label = { Text("Enter Integer n ≥ 1", color = Color.Black) },
            trailingIcon = {
                if (inputN.isNotEmpty()) {
                    IconButton(onClick = { inputN = ""; resultText = null; detailStepsResult = null }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear n", tint = Color.Black)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Black, unfocusedBorderColor = Color.Black, focusedTextColor = Color.Black, unfocusedTextColor = Color.Black),
            modifier = Modifier.fillMaxWidth()
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = stepsEnabled, onCheckedChange = { stepsEnabled = it })
            Text(text = "Show step-by-step math explanations", color = Color.Black)
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val n = inputN.toLongOrNull()
                    if (n == null || n < 1) {
                        resultText = "Error: Input n must be positive."
                        detailStepsResult = null
                    } else {
                        val ans = MathUtils.eulerTotient(n)
                        resultText = "φ($n) = $ans (total integers ≤ $n coprime to $n)."
                        detailStepsResult = MathUtils.getEulerTotientSteps(n)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF5722)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f).height(48.dp)
            ) {
                Text("COMPUTE", color = Color.White, fontWeight = FontWeight.Bold)
            }

            if (inputN.isNotEmpty() || resultText != null) {
                OutlinedButton(
                    onClick = {
                        inputN = ""
                        resultText = null
                        detailStepsResult = null
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(48.dp).testTag("clear_totient_inputs_btn")
                ) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "Clear All")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("CLEAR ALL", fontWeight = FontWeight.Bold)
                }
            }
        }

        resultText?.let {
            Text(
                text = MathUtils.formatScientificMath(it),
                color = if (it.startsWith("Error")) Color.Red else Color(0xFF2E7D32),
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(13, fontSizePref)
            )
        }

        if (stepsEnabled && detailStepsResult != null) {
            val steps = detailStepsResult!!
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                // Method 1: Factors list and Coprime definition list
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F7FA)),
                    border = BorderStroke(1.dp, Color(0xFF4DD0E1)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "📋 Method 1: List of Factors & Coprime Definition",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF006064),
                            fontSize = getScaledSp(12, fontSizePref)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = MathUtils.formatScientificMath(steps.detailsExplanation),
                            color = Color.Black,
                            fontSize = getScaledSp(11, fontSizePref),
                            lineHeight = 16.sp
                        )
                    }
                }

                // Method 2: Euler's Product Formula
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                    border = BorderStroke(1.dp, Color(0xFFFFB74D)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "📐 Method 2: Euler's Product Formula",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE65100),
                            fontSize = getScaledSp(12, fontSizePref)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = MathUtils.formatScientificMath(steps.formulaExplanation),
                            color = Color.Black,
                            fontSize = getScaledSp(11, fontSizePref),
                            lineHeight = 16.sp
                        )
                    }
                }
            }
        }

        // Interactive Visual Model: Totient φ(n) Venn Sieve
        EulerTotientVennVisualizer(
            fontSizePref = fontSizePref,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
fun PaintPill(label: String, color: Color, isDark: Boolean) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .padding(vertical = 2.dp)
            .background(if (isDark) Color(0x33FFFFFF) else Color(0x11000000), RoundedCornerShape(12.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .background(color, androidx.compose.foundation.shape.CircleShape)
                .border(0.5.dp, if (isDark) Color.White else Color.Black, androidx.compose.foundation.shape.CircleShape)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = label, fontSize = 9.sp, fontWeight = FontWeight.Bold, color = if (isDark) Color.White else Color.Black)
    }
}

@Composable
fun DiffieHellmanSimulatorUI(fontSizePref: String) {
    val isDark = isSystemInDarkTheme()
    var pInput by remember { mutableStateOf("17") }
    var gInput by remember { mutableStateOf("3") }
    var aInput by remember { mutableStateOf("5") }
    var bInput by remember { mutableStateOf("7") }
    var resultText by remember { mutableStateOf<String?>(null) }

    var hasSimulated by remember { mutableStateOf(false) }
    var simP by remember { mutableStateOf(17L) }
    var simG by remember { mutableStateOf(3L) }
    var simA by remember { mutableStateOf(5L) }
    var simB by remember { mutableStateOf(7L) }
    var simPubA by remember { mutableStateOf(5L) }
    var simPubB by remember { mutableStateOf(14L) }
    var simSecA by remember { mutableStateOf(6L) }
    var simSecB by remember { mutableStateOf(6L) }

    val tfLabelColor = if (isDark) Color(0xFFB0BEC5) else Color(0xFF37474F)
    val tfTxtColor = if (isDark) Color.White else Color.Black
    val tfBorderColor = if (isDark) Color(0xFF90CAF9) else Color(0xFF3F51B5)

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SHSConceptExplainer(
            conceptTitle = "How does Diffie-Hellman establish a secret?",
            explanationText = "Diffie-Hellman allows two people to establish a shared secret key over an open public network safely. By raising public generator 'g' to their secret private keys (a and b) modulo a prime 'p', Alice and Bob compute public keys. Even though anyone can see public keys A and B, calculating the secret 'a' or 'b' is virtually impossible (Discrete Logarithm Problem). But combined, Alice calculates B^a mod p and Bob calculates A^b mod p—both get the exact same shared key value!",
            fontSizePref = fontSizePref
        )

        // Paint Analogy Educational Card for SHS Study
        Card(
            colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1B2E3C) else Color(0xFFE8F4F8)),
            border = BorderStroke(1.dp, if (isDark) Color(0xFF0D47A1) else Color(0xFF90CAF9)),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.ColorLens, contentDescription = null, tint = if (isDark) Color(0xFF90CAF9) else Color(0xFF0D47A1), modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "🎨 The Paint-Mixing Analogy (Visualized!)",
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) Color(0xFF90CAF9) else Color(0xFF0D47A1),
                        fontSize = getScaledSp(12, fontSizePref)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Understand Diffie-Hellman intuitively through mixing custom paints. Combining colors is simple (easy direct direction), but separating mixed colors back into exact individual constituents is impossible (hard inverse trapdoor problem):",
                    fontSize = getScaledSp(9, fontSizePref),
                    color = if (isDark) Color.LightGray else Color.DarkGray,
                    lineHeight = 13.sp
                )
                
                Spacer(modifier = Modifier.height(8.dp))

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("1. Agreed Base Paint (Public):", fontWeight = FontWeight.Bold, fontSize = 8.sp, color = Color.Gray)
                            PaintPill("Common Yellow Base", Color(0xFFFBC02D), isDark)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text("2. Hidden Primes (Secret):", fontWeight = FontWeight.Bold, fontSize = 8.sp, color = Color.Gray)
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                PaintPill("Alice Red", Color(0xFFD81B60), isDark)
                                PaintPill("Bob Blue", Color(0xFF1E88E5), isDark)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("3. Mixed Exponents (Swapped):", fontWeight = FontWeight.Bold, fontSize = 8.sp, color = Color.Gray)
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                PaintPill("Alice Orange (Y+R)", Color(0xFFF57C00), isDark)
                                PaintPill("Bob Green (Y+B)", Color(0xFF388E3C), isDark)
                            }
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text("4. Shared Common Key:", fontWeight = FontWeight.Bold, fontSize = 8.sp, color = Color.Gray)
                            PaintPill("Final Secret Brown", Color(0xFF8D6E63), isDark)
                        }
                    }
                }
            }
        }

        Text(
            text = "⚙️ Configure Shared Parameters",
            fontWeight = FontWeight.Bold,
            fontSize = getScaledSp(11, fontSizePref),
            color = if (isDark) Color(0xFF90CAF9) else Color(0xFF0D47A1),
            modifier = Modifier.padding(top = 4.dp)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = pInput, onValueChange = { pInput = it },
                label = { Text("Prime p (Modulo)", color = tfLabelColor) },
                leadingIcon = { Icon(Icons.Default.Fingerprint, contentDescription = null, tint = tfBorderColor) },
                trailingIcon = {
                    if (pInput.isNotEmpty()) {
                        IconButton(onClick = { pInput = ""; resultText = null; hasSimulated = false }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear p", tint = tfTxtColor)
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = tfBorderColor,
                    unfocusedBorderColor = tfBorderColor.copy(alpha = 0.5f),
                    focusedTextColor = tfTxtColor,
                    unfocusedTextColor = tfTxtColor,
                    focusedLabelColor = tfLabelColor,
                    unfocusedLabelColor = tfLabelColor
                ),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = gInput, onValueChange = { gInput = it },
                label = { Text("Base g (Generator)", color = tfLabelColor) },
                leadingIcon = { Icon(Icons.Default.Refresh, contentDescription = null, tint = tfBorderColor) },
                trailingIcon = {
                    if (gInput.isNotEmpty()) {
                        IconButton(onClick = { gInput = ""; resultText = null; hasSimulated = false }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear g", tint = tfTxtColor)
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = tfBorderColor,
                    unfocusedBorderColor = tfBorderColor.copy(alpha = 0.5f),
                    focusedTextColor = tfTxtColor,
                    unfocusedTextColor = tfTxtColor,
                    focusedLabelColor = tfLabelColor,
                    unfocusedLabelColor = tfLabelColor
                ),
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Alice's Side
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1F00838F) else Color(0x0F00838F)),
                border = BorderStroke(1.dp, if (isDark) Color(0xFF00ACC1) else Color(0xFF80DEEA)),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Person, contentDescription = null, tint = Color(0xFF00ACC1), modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Alice's Secret", fontWeight = FontWeight.Bold, fontSize = getScaledSp(10, fontSizePref), color = if (isDark) Color(0xFF80DEEA) else Color(0xFF00838F))
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = aInput, onValueChange = { aInput = it },
                        label = { Text("Secret 'a'", color = tfLabelColor) },
                        trailingIcon = {
                            if (aInput.isNotEmpty()) {
                                IconButton(onClick = { aInput = ""; resultText = null; hasSimulated = false }) {
                                    Icon(Icons.Default.Clear, contentDescription = "Clear a", tint = tfTxtColor)
                                }
                            }
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF00ACC1),
                            unfocusedBorderColor = Color(0xFF00ACC1).copy(alpha = 0.5f),
                            focusedTextColor = tfTxtColor,
                            unfocusedTextColor = tfTxtColor,
                            focusedLabelColor = tfLabelColor,
                            unfocusedLabelColor = tfLabelColor
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Bob's Side
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x1FC2185B) else Color(0x0FC2185B)),
                border = BorderStroke(1.dp, if (isDark) Color(0xFFE91E63) else Color(0xFFF48FB1)),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Person, contentDescription = null, tint = Color(0xFFE91E63), modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Bob's Secret", fontWeight = FontWeight.Bold, fontSize = getScaledSp(10, fontSizePref), color = if (isDark) Color(0xFFF48FB1) else Color(0xFFC2185B))
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = bInput, onValueChange = { bInput = it },
                        label = { Text("Secret 'b'", color = tfLabelColor) },
                        trailingIcon = {
                            if (bInput.isNotEmpty()) {
                                IconButton(onClick = { bInput = ""; resultText = null; hasSimulated = false }) {
                                    Icon(Icons.Default.Clear, contentDescription = "Clear b", tint = tfTxtColor)
                                }
                            }
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFE91E63),
                            unfocusedBorderColor = Color(0xFFE91E63).copy(alpha = 0.5f),
                            focusedTextColor = tfTxtColor,
                            unfocusedTextColor = tfTxtColor,
                            focusedLabelColor = tfLabelColor,
                            unfocusedLabelColor = tfLabelColor
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val p = pInput.toLongOrNull()
                    val g = gInput.toLongOrNull()
                    val a = aInput.toLongOrNull()
                    val b = bInput.toLongOrNull()

                    if (p == null || g == null || a == null || b == null || p < 2 || g < 2 || a < 1 || b < 1) {
                        resultText = "Error: Input values invalid. Inputs must be positive integers."
                        hasSimulated = false
                    } else if (!MathUtils.isPrime(p)) {
                        resultText = "Error: Modulus p must be a prime number for robust security."
                        hasSimulated = false
                    } else {
                        val pubA = MathUtils.modExponentiation(g, a, p)
                        val pubB = MathUtils.modExponentiation(g, b, p)
                        val secA = MathUtils.modExponentiation(pubB, a, p)
                        val secB = MathUtils.modExponentiation(pubA, b, p)

                        resultText = "Diffie-Hellman Simulation Completed Successfully!"
                        simP = p
                        simG = g
                        simA = a
                        simB = b
                        simPubA = pubA
                        simPubB = pubB
                        simSecA = secA
                        simSecB = secB
                        hasSimulated = true
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3F51B5)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f).height(48.dp)
            ) {
                Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Send, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("RUN SIMULATION", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }

            if (pInput.isNotEmpty() || gInput.isNotEmpty() || aInput.isNotEmpty() || bInput.isNotEmpty() || resultText != null) {
                OutlinedButton(
                    onClick = {
                        pInput = ""
                        gInput = ""
                        aInput = ""
                        bInput = ""
                        resultText = null
                        hasSimulated = false
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(48.dp).testTag("clear_diffie_inputs_btn")
                ) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "Clear All")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("CLEAR ALL", fontWeight = FontWeight.Bold)
                }
            }
        }

        resultText?.let {
            Text(
                text = MathUtils.formatScientificMath(it),
                color = if (it.startsWith("Error")) Color.Red else (if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)),
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(12, fontSizePref),
                lineHeight = 16.sp
            )
        }

        // Beautiful Visual Diffie-Hellman Flow map
        if (hasSimulated) {
            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "🗺️ Step-by-Step Simulation Flow Mapping",
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(12, fontSizePref),
                color = if (isDark) Color(0xFF90CAF9) else Color(0xFF0D47A1)
            )

            // Step 1 Layout
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1E272C) else Color(0xFFECEFF1)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Color(0xFF78909C), shape = RoundedCornerShape(4.dp)) {
                            Text("Step 1", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Established Public Parameters", fontWeight = FontWeight.Bold, fontSize = getScaledSp(10, fontSizePref), color = if (isDark) Color.White else Color.Black)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Both agreed publicly on: Prime modulus p = $simP, Base generator g = $simG.",
                        fontSize = getScaledSp(9, fontSizePref),
                        color = if (isDark) Color(0xFFB0BEC5) else Color(0xFF37474F)
                    )
                }
            }

            // Step 2 Layout (Dual Keys calculations)
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1E272C) else Color(0xFFECEFF1)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Color(0xFF3F51B5), shape = RoundedCornerShape(4.dp)) {
                            Text("Step 2", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Compute Public Keys (Discrete Mod Powers)", fontWeight = FontWeight.Bold, fontSize = getScaledSp(10, fontSizePref), color = if (isDark) Color.White else Color.Black)
                    }
                    Spacer(modifier = Modifier.height(6.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x331565C0) else Color(0x1A1565C0)),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text("👩‍💻 Alice", fontWeight = FontWeight.Bold, fontSize = 9.sp, color = if (isDark) Color(0xFF90CAF9) else Color(0xFF1565C0))
                                Text(
                                    text = MathUtils.formatScientificMath(
                                        "Secret key: a = $simA\n" +
                                        "Formula: g^a mod p\n" +
                                        "$simG^$simA mod $simP\n" +
                                        "🔑 Public key A = $simPubA"
                                    ),
                                    fontSize = 8.sp,
                                    lineHeight = 11.sp,
                                    color = if (isDark) Color.White else Color.Black
                                )
                            }
                        }

                        Card(
                            colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x33AD1457) else Color(0x1AAD1457)),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text("👨‍💻 Bob", fontWeight = FontWeight.Bold, fontSize = 9.sp, color = if (isDark) Color(0xFFF48FB1) else Color(0xFFAD1457))
                                Text(
                                    text = MathUtils.formatScientificMath(
                                        "Secret key: b = $simB\n" +
                                        "Formula: g^b mod p\n" +
                                        "$simG^$simB mod $simP\n" +
                                        "🔑 Public key B = $simPubB"
                                    ),
                                    fontSize = 8.sp,
                                    lineHeight = 11.sp,
                                    color = if (isDark) Color.White else Color.Black
                                )
                            }
                        }
                    }
                }
            }

            // Step 3 Layout (Swap Transmission)
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1E272C) else Color(0xFFECEFF1)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Color(0xFFF1C40F), shape = RoundedCornerShape(4.dp)) {
                            Text("Step 3", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("The Exchange & Security Check", fontWeight = FontWeight.Bold, fontSize = getScaledSp(10, fontSizePref), color = if (isDark) Color.White else Color.Black)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = MathUtils.formatScientificMath(
                            "Alice sends her public lock A ($simPubA) to Bob over the network. Bob sending public B ($simPubB) to Alice.\n" +
                            "🕵️ Eavesdropper Eve captures: (p=$simP, g=$simG, A=$simPubA, B=$simPubB).\n" +
                            "Because finding $simA from $simG^a ≡ $simPubA (mod $simP) is a mathematically hard Discrete Logarithm puzzle, Eve is completely locked out!"
                        ),
                        fontSize = getScaledSp(8, fontSizePref),
                        lineHeight = 12.sp,
                        color = if (isDark) Color(0xFFB0BEC5) else Color(0xFF37474F)
                    )
                }
            }

            // Step 4 Layout (Identity Proof & Secret Match)
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1B3020) else Color(0xFFE8F5E9)),
                border = BorderStroke(1.dp, if (isDark) Color(0xFF2E7D32) else Color(0xFF81C784)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Color(0xFF2E7D32), shape = RoundedCornerShape(4.dp)) {
                            Text("Step 4", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Matching Secrets Synthesized!", fontWeight = FontWeight.Bold, fontSize = getScaledSp(10, fontSizePref), color = if (isDark) Color.White else Color.Black)
                    }
                    Spacer(modifier = Modifier.height(6.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x331565C0) else Color(0x1B1565C0)),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text("Alice Calculates:", fontWeight = FontWeight.Bold, fontSize = 9.sp, color = if (isDark) Color(0xFF90CAF9) else Color(0xFF1565C0))
                                Text(
                                    text = MathUtils.formatScientificMath(
                                        "S = B^a mod p\n" +
                                        "S = $simPubB^$simA mod $simP\n" +
                                        "Shared S = $simSecA"
                                    ),
                                    fontSize = 8.sp,
                                    lineHeight = 11.sp,
                                    color = if (isDark) Color.White else Color.Black
                                )
                            }
                        }

                        Card(
                            colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x33AD1457) else Color(0x1BAD1457)),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text("Bob Calculates:", fontWeight = FontWeight.Bold, fontSize = 9.sp, color = if (isDark) Color(0xFFF48FB1) else Color(0xFFAD1457))
                                Text(
                                    text = MathUtils.formatScientificMath(
                                        "S = A^b mod p\n" +
                                        "S = $simPubA^$simB mod $simP\n" +
                                        "Shared S = $simSecB"
                                    ),
                                    fontSize = 8.sp,
                                    lineHeight = 11.sp,
                                    color = if (isDark) Color.White else Color.Black
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "🤝 Perfect Agreement! Both Alices and Bobs arrive at identical shared key: $simSecA. This key can now securely encrypt their subsequent text chats using classical or modern symmetric ciphers!",
                        fontSize = getScaledSp(9, fontSizePref),
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32),
                        lineHeight = 12.sp
                    )
                }
            }
        }
    }
}


@Composable
fun ClassicalCipherUI(fontSizePref: String) {
    val isDark = isSystemInDarkTheme()
    var selectedCipherTab by remember { mutableIntStateOf(0) } // 0: Caesar Wheel, 1: Full Calculator

    var rawText by remember { mutableStateOf("") }
    var caesarKey by remember { mutableStateOf("3") }
    var affineA by remember { mutableStateOf("5") }
    var affineB by remember { mutableStateOf("8") }
    var resultText by remember { mutableStateOf<String?>(null) }

    data class CipherCharacterStep(
        val originalChar: Char,
        val xVal: Int,
        val stepFormula: String,
        val resultVal: Int,
        val resultChar: Char
    )

    var letterSteps by remember { mutableStateOf<List<CipherCharacterStep>>(emptyList()) }

    val tfLabelColor = if (isDark) Color(0xFFB0BEC5) else Color(0xFF37474F)
    val tfTxtColor = if (isDark) Color.White else Color.Black
    val tfBorderColor = if (isDark) Color(0xFF90CAF9) else Color(0xFF3F51B5)

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SHSConceptExplainer(
            conceptTitle = "What are Classical Ciphers (Caesar & Affine)?",
            explanationText = "Classical ciphers use modular arithmetic to encrypt letters. We map letters A-Z to numbers 0-25. The Caesar Cipher rotates letters forward by a shift 'K': E(x) = (x + K) mod 26. The Affine Cipher scales and shifts letters using: E(x) = (a × x + b) mod 26 (where multiplier 'a' must be coprime to 26 for decryption to be possible). Explore both using the interactive visual wheel and algebraic tools below!",
            fontSizePref = fontSizePref
        )

        // Sub-Tab Switcher
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(if (isDark) Color(0xFF1E2430) else Color(0xFFE2E8F0))
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (selectedCipherTab == 0) (if (isDark) Color(0xFFE65100) else Color(0xFFFF9800)) else Color.Transparent,
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { selectedCipherTab = 0 }
                    .padding(vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = null,
                        tint = if (selectedCipherTab == 0) Color.White else (if (isDark) Color.LightGray else Color.DarkGray),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Caesar Wheel",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(11, fontSizePref),
                        color = if (selectedCipherTab == 0) Color.White else (if (isDark) Color.LightGray else Color.DarkGray)
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = if (selectedCipherTab == 1) (if (isDark) Color(0xFF1565C0) else Color(0xFF1E88E5)) else Color.Transparent,
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { selectedCipherTab = 1 }
                    .padding(vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Calculate,
                        contentDescription = null,
                        tint = if (selectedCipherTab == 1) Color.White else (if (isDark) Color.LightGray else Color.DarkGray),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Algebraic Tools",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(11, fontSizePref),
                        color = if (selectedCipherTab == 1) Color.White else (if (isDark) Color.LightGray else Color.DarkGray)
                    )
                }
            }
        }

        if (selectedCipherTab == 0) {
            // Visual Caesar Cipher Wheel
            CaesarCipherWheelVisualizer(fontSizePref = fontSizePref)
        } else {
            // Visual mapping reference of A-Z to numbers 0-25 (Beautified M3 strip)
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1E272C) else Color(0xFFECEFF1)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Fingerprint, contentDescription = null, tint = if (isDark) Color(0xFF90CAF9) else Color(0xFF0D47A1), modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "📋 Modular Alphabet Maps (A = 0 to Z = 25)",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(10, fontSizePref),
                            color = if (isDark) Color(0xFF90CAF9) else Color(0xFF0D47A1)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        ('A'..'Z').forEach { l ->
                            val num = l - 'A'
                            val isVowel = l in listOf('A', 'E', 'I', 'O', 'U')
                            Surface(
                                color = if (isDark) {
                                    if (isVowel) Color(0xFF263238) else Color(0xFF21272B)
                                } else {
                                    if (isVowel) Color(0xFFE3F2FD) else Color.White
                                },
                                shape = RoundedCornerShape(6.dp),
                                border = BorderStroke(1.dp, if (isVowel) Color(0xFF00ACC1) else (if (isDark) Color(0xFF37474F) else Color(0xFFCFD8DC)))
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(l.toString(), fontWeight = FontWeight.Bold, fontSize = 10.sp, color = if (isDark) Color.White else Color.Black)
                                    Text(num.toString(), fontSize = 8.sp, color = if (isVowel) Color(0xFF00838F) else Color.Gray, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }

        OutlinedTextField(
            value = rawText, onValueChange = { rawText = it },
            label = { Text("A-Z Text to encrypt/decrypt", color = tfLabelColor) },
            trailingIcon = {
                if (rawText.isNotEmpty()) {
                    IconButton(onClick = { rawText = ""; resultText = null; letterSteps = emptyList() }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear text", tint = tfTxtColor)
                    }
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = tfBorderColor,
                unfocusedBorderColor = tfBorderColor.copy(alpha = 0.5f),
                focusedTextColor = tfTxtColor,
                unfocusedTextColor = tfTxtColor,
                focusedLabelColor = tfLabelColor,
                unfocusedLabelColor = tfLabelColor
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = caesarKey, onValueChange = { caesarKey = it },
                label = { Text("Caesar Key", color = tfLabelColor) },
                trailingIcon = {
                    if (caesarKey.isNotEmpty()) {
                        IconButton(onClick = { caesarKey = ""; resultText = null; letterSteps = emptyList() }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear key", tint = tfTxtColor)
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = tfBorderColor,
                    unfocusedBorderColor = tfBorderColor.copy(alpha = 0.3f),
                    focusedTextColor = tfTxtColor,
                    unfocusedTextColor = tfTxtColor,
                    focusedLabelColor = tfLabelColor,
                    unfocusedLabelColor = tfLabelColor
                ),
                modifier = Modifier.weight(1.5f)
            )
            OutlinedTextField(
                value = affineA, onValueChange = { affineA = it },
                label = { Text("Affine Mult a", color = tfLabelColor) },
                trailingIcon = {
                    if (affineA.isNotEmpty()) {
                        IconButton(onClick = { affineA = ""; resultText = null; letterSteps = emptyList() }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear a", tint = tfTxtColor)
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = tfBorderColor,
                    unfocusedBorderColor = tfBorderColor.copy(alpha = 0.3f),
                    focusedTextColor = tfTxtColor,
                    unfocusedTextColor = tfTxtColor,
                    focusedLabelColor = tfLabelColor,
                    unfocusedLabelColor = tfLabelColor
                ),
                modifier = Modifier.weight(1.2f)
            )
            OutlinedTextField(
                value = affineB, onValueChange = { affineB = it },
                label = { Text("Affine Shift b", color = tfLabelColor) },
                trailingIcon = {
                    if (affineB.isNotEmpty()) {
                        IconButton(onClick = { affineB = ""; resultText = null; letterSteps = emptyList() }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear b", tint = tfTxtColor)
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = tfBorderColor,
                    unfocusedBorderColor = tfBorderColor.copy(alpha = 0.3f),
                    focusedTextColor = tfTxtColor,
                    unfocusedTextColor = tfTxtColor,
                    focusedLabelColor = tfLabelColor,
                    unfocusedLabelColor = tfLabelColor
                ),
                modifier = Modifier.weight(1.2f)
            )
        }

        // Cipher Actions grouped beautifully
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val k = caesarKey.toIntOrNull() ?: 3
                    val cipher = MathUtils.caesarEncrypt(rawText, k)
                    resultText = "Caesar Encrypt: $cipher"

                    val steps = mutableListOf<CipherCharacterStep>()
                    rawText.uppercase().forEach { char ->
                        if (char in 'A'..'Z') {
                            val x = char - 'A'
                            val offset = (x + k) % 26
                            val norm = if (offset < 0) offset + 26 else offset
                            val resChar = ('A' + norm)
                            steps.add(CipherCharacterStep(char, x, "($x + $k) mod 26 = $norm", norm, resChar))
                        }
                    }
                    letterSteps = steps
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("CAESAR ENC")
                }
            }
            Button(
                onClick = {
                    val a = affineA.toIntOrNull() ?: 5
                    val b = affineB.toIntOrNull() ?: 8
                    val cipher = MathUtils.affineEncrypt(rawText, a, b)
                    if (cipher != null) {
                        resultText = "Affine Encrypt: $cipher"
                        val steps = mutableListOf<CipherCharacterStep>()
                        rawText.uppercase().forEach { char ->
                            if (char in 'A'..'Z') {
                                val x = char - 'A'
                                val offset = (a * x + b) % 26
                                val norm = if (offset < 0) offset + 26 else offset
                                val resChar = ('A' + norm)
                                steps.add(CipherCharacterStep(char, x, "(($a × $x) + $b) mod 26 = $norm", norm, resChar))
                            }
                        }
                        letterSteps = steps
                    } else {
                        resultText = "Error: Multiplier 'a' ($a) must be coprime to 26 for correct Affine encryption!"
                        letterSteps = emptyList()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF5722)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("AFFINE ENC")
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val k = caesarKey.toIntOrNull() ?: 3
                    val plain = MathUtils.caesarDecrypt(rawText, k)
                    resultText = "Caesar Decrypt: $plain"

                    val steps = mutableListOf<CipherCharacterStep>()
                    rawText.uppercase().forEach { char ->
                        if (char in 'A'..'Z') {
                            val x = char - 'A'
                            val offset = (x - k) % 26
                            val norm = if (offset < 0) offset + 26 else offset
                            val resChar = ('A' + norm)
                            steps.add(CipherCharacterStep(char, x, "($x - $k) mod 26 = $norm", norm, resChar))
                        }
                    }
                    letterSteps = steps
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF57C00)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LockOpen, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("CAESAR DEC")
                }
            }
            Button(
                onClick = {
                    val a = affineA.toIntOrNull() ?: 5
                    val b = affineB.toIntOrNull() ?: 8
                    val plain = MathUtils.affineDecrypt(rawText, a, b)
                    if (plain != null) {
                        resultText = "Affine Decrypt: $plain"
                        val aInv = MathUtils.modInverse(a.toLong(), 26)?.toInt() ?: 1
                        val steps = mutableListOf<CipherCharacterStep>()
                        rawText.uppercase().forEach { char ->
                            if (char in 'A'..'Z') {
                                val x = char - 'A'
                                val offset = (aInv * (x - b)) % 26
                                val norm = if (offset < 0) offset + 26 else offset
                                val resChar = ('A' + norm)
                                steps.add(CipherCharacterStep(char, x, "$aInv × ($x - $b) mod 26 = $norm", norm, resChar))
                            }
                        }
                        letterSteps = steps
                    } else {
                        resultText = "Error: Multiplier 'a' ($a) is not coprime to 26. Decryption is mathematically impossible!"
                        letterSteps = emptyList()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE64A19)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LockOpen, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("AFFINE DEC")
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val list = MathUtils.affineBruteForceCrack(rawText)
                    resultText = "Brute-force crack possibilities (Prefix of top 5 matches):\n" + list.take(5).joinToString("\n")
                    letterSteps = emptyList()
                },
                colors = ButtonDefaults.buttonColors(containerColor = if (isDark) Color(0xFF37474F) else Color.Black),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f).height(44.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Refresh, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("BRUTE FORCE CRACK", fontWeight = FontWeight.Bold)
                }
            }

            if (rawText.isNotEmpty() || resultText != null) {
                OutlinedButton(
                    onClick = {
                        rawText = ""
                        caesarKey = "3"
                        affineA = "5"
                        affineB = "8"
                        resultText = null
                        letterSteps = emptyList()
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(44.dp).testTag("clear_cipher_inputs_btn")
                ) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "Clear All")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("CLEAR ALL", fontWeight = FontWeight.Bold)
                }
            }
        }

        resultText?.let {
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1E2D23) else Color(0xFFE8F5E9)),
                border = BorderStroke(1.dp, if (isDark) Color(0xFF2E7D32) else Color(0xFF81C784)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "📜 Cryptographic Result:",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = MathUtils.formatScientificMath(it),
                        color = if (it.startsWith("Error")) Color.Red else (if (isDark) Color(0xFFC8E6C9) else Color(0xFF1B5E20)),
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(12, fontSizePref)
                    )
                }
            }
        }

        // Horizontal computational walkthrough pipeline trace
        if (letterSteps.isNotEmpty()) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "💬 Character-by-Character Computational Walkthrough:",
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(11, fontSizePref),
                color = if (isDark) Color(0xFF90CAF9) else Color(0xFF0D47A1)
            )
            Row(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState())
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                letterSteps.forEachIndexed { idx, step ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF263238) else Color(0xFFF5F7FA)),
                        border = BorderStroke(1.dp, if (isDark) Color(0xFF37474F) else Color(0xFFDFE2E6)),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.width(160.dp)
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                Text(
                                    text = "Char #${idx + 1}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(9, fontSizePref),
                                    color = Color.Gray
                                )
                                Surface(
                                    color = if (isDark) Color(0xFF37474F) else Color(0xFFECEFF1),
                                    shape = RoundedCornerShape(4.dp),
                                    modifier = Modifier.padding(2.dp)
                                ) {
                                    Text(
                                        text = "${step.originalChar} ➔ ${step.resultChar}",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp,
                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "• Map: ${step.originalChar} ➡ ${step.xVal}\n" +
                                       "• Formula:\n  ${step.stepFormula}\n" +
                                       "• Output: ${step.resultChar} (${step.resultVal})",
                                fontSize = getScaledSp(9, fontSizePref),
                                color = if (isDark) Color.White else Color.Black,
                                lineHeight = 12.sp
                            )
                        }
                    }
                    if (idx < letterSteps.size - 1) {
                        Text(
                            text = "➔",
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) Color.DarkGray else Color.LightGray,
                            fontSize = 18.sp
                        )
                    }
                }
            }
        }

        // Interactive Visual Model: Affine Cipher Geometric Shear
        AffineCipherVisualizer(
            fontSizePref = fontSizePref,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}


@Composable
fun EulerTotientVisualizerUI(fontSizePref: String) {
    val isDark = isSystemInDarkTheme()
    var inputN by remember { mutableStateOf("12") }
    
    val n = inputN.toIntOrNull()?.coerceIn(2, 100) ?: 12
    
    val factors = remember(n) {
        (1..n).filter { n % it == 0 }
    }
    
    val primeFactors = remember(n) {
        val list = mutableListOf<Int>()
        var temp = n
        for (i in 2..temp) {
            if (MathUtils.isPrime(i.toLong()) && temp % i == 0) {
                list.add(i)
                while (temp % i == 0) {
                    temp /= i
                }
            }
        }
        list
    }
    
    val coprimes = remember(n) {
        (1..n).filter { MathUtils.gcd(it.toLong(), n.toLong()) == 1L }
    }
    
    val phiValue = coprimes.size
    
    val activeTheme = ModuMathsThemeSelector.getTheme("Frosted Glass", isDark)
    
    Surface(
        color = if (isDark) Color(0xFF1E1E24) else Color(0xFFF9F9FB),
        border = BorderStroke(1.dp, if (isDark) Color(0x33FFFFFF) else Color(0x1F000000)),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "📊 Interactive Euler Totient Sandbox",
                fontSize = getScaledSp(14, fontSizePref),
                fontWeight = FontWeight.Bold,
                color = if (isDark) Color(0xFFFFCC80) else Color(0xFFE65100)
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = "Enter any number from 2 to 100 to visualize the coprime spacing and watch the totient formula compute in real-time!",
                fontSize = getScaledSp(10, fontSizePref),
                color = if (isDark) Color.LightGray else Color.DarkGray,
                lineHeight = 14.sp
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Quick preset chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Presets:",
                    fontSize = getScaledSp(10, fontSizePref),
                    fontWeight = FontWeight.Bold,
                    color = if (isDark) Color.White else Color.Black
                )
                
                val presets = listOf(12, 17, 20, 25, 35)
                presets.forEach { p ->
                    val isSelected = n == p
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .background(
                                color = if (isSelected) (if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100)) else (if (isDark) Color(0x1AFFFFFF) else Color(0x0A000000)),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { inputN = p.toString() }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = p.toString(),
                            fontSize = getScaledSp(10, fontSizePref),
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else (if (isDark) Color.LightGray else Color.DarkGray)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Manual text input
            OutlinedTextField(
                value = inputN,
                onValueChange = { inputN = it },
                label = { Text("Target Number (n)", fontSize = getScaledSp(10, fontSizePref)) },
                textStyle = androidx.compose.ui.text.TextStyle(fontSize = getScaledSp(12, fontSizePref)),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100),
                    unfocusedBorderColor = if (isDark) Color(0x33FFFFFF) else Color(0x1F000000)
                )
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Computations Cards
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF2D2C35) else Color(0xFFF1F0F5)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "🧮 Mathematical Analysis for n = $n",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(11, fontSizePref),
                        color = if (isDark) Color.White else Color.Black
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = "• All Divisors: " + factors.joinToString(", "),
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (isDark) Color.LightGray else Color.DarkGray
                    )
                    
                    Text(
                        text = "• Unique Prime Factors: " + if (primeFactors.isEmpty()) "None" else primeFactors.joinToString(", "),
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (isDark) Color.LightGray else Color.DarkGray
                    )
                    
                    Spacer(modifier = Modifier.height(6.dp))
                    
                    // Classification-based formula explanation
                    val isPrime = MathUtils.isPrime(n.toLong())
                    val isPrimePower = !isPrime && primeFactors.size == 1
                    
                    val formulaText = when {
                        isPrime -> "Formula φ(p) = p - 1\nφ($n) = $n - 1 = $phiValue"
                        isPrimePower -> {
                            val p = primeFactors.first()
                            "Formula φ(p^k) = p^k × (1 - 1/p)\nφ($n) = $n × (1 - 1/$p) = $n × ${(p-1)}/$p = $phiValue"
                        }
                        else -> {
                            val factorsFormulaStr = primeFactors.joinToString(" × ") { "(1 - 1/$it)" }
                            val factorsFracStr = primeFactors.joinToString(" × ") { "${it-1}/$it" }
                            "Euler's Product Formula: φ(n) = n × ∏(1 - 1/p)\nφ($n) = $n × $factorsFormulaStr\nφ($n) = $n × $factorsFracStr = $phiValue"
                        }
                    }
                    
                    Surface(
                        color = if (isDark) Color(0x16FFB74D) else Color(0x10E65100),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(
                                text = "Mathematical Calculation:",
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(9, fontSizePref),
                                color = if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100)
                            )
                            Text(
                                text = MathUtils.formatScientificMath(formulaText),
                                fontSize = getScaledSp(10, fontSizePref),
                                color = if (isDark) Color.White else Color.Black,
                                lineHeight = 14.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Visual Grid Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "🎯 Coprime Grid Matrix",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(11, fontSizePref),
                    color = if (isDark) Color.White else Color.Black
                )
                Text(
                    text = "φ($n) = $phiValue Coprimes",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = getScaledSp(11, fontSizePref),
                    color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Visual Grid (wrap elements)
            val columns = 6
            val rows = (n + columns - 1) / columns
            
            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                for (r in 0 until rows) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        for (c in 0 until columns) {
                            val idx = r * columns + c + 1
                            if (idx <= n) {
                                val gcd = MathUtils.gcd(idx.toLong(), n.toLong())
                                val isCoprime = gcd == 1L
                                
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .background(
                                            color = when {
                                                isCoprime -> if (isDark) Color(0x3381C784) else Color(0xFFE8F5E9)
                                                else -> if (isDark) Color(0x13FFFFFF) else Color(0xFFF1F1F3)
                                            },
                                            shape = RoundedCornerShape(8.dp)
                                        )
                                        .border(
                                            width = if (isCoprime) 1.5.dp else 1.dp,
                                            color = when {
                                                isCoprime -> if (isDark) Color(0xFF81C784) else Color(0xFF4CAF50)
                                                else -> if (isDark) Color(0x1FFFFFFF) else Color(0xFFE0E0E0)
                                            },
                                            shape = RoundedCornerShape(8.dp)
                                        )
                                        .padding(2.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            text = idx.toString(),
                                            fontWeight = if (isCoprime) FontWeight.Black else FontWeight.Normal,
                                            fontSize = getScaledSp(12, fontSizePref),
                                            color = when {
                                                isCoprime -> if (isDark) Color(0xFFC8E6C9) else Color(0xFF1B5E20)
                                                else -> if (isDark) Color.Gray else Color.LightGray
                                            }
                                        )
                                        Text(
                                            text = "gcd=$gcd",
                                            fontSize = 7.sp,
                                            color = when {
                                                isCoprime -> if (isDark) Color(0x99C8E6C9) else Color(0x991B5E20)
                                                else -> if (isDark) Color(0x66FFFFFF) else Color(0x66000000)
                                            }
                                        )
                                    }
                                }
                            } else {
                                Box(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun RSACalculatorUI(fontSizePref: String) {
    val isDark = isSystemInDarkTheme()
    var pInput by remember { mutableStateOf("11") }
    var qInput by remember { mutableStateOf("13") }
    var mInput by remember { mutableStateOf("7") }
    var resultText by remember { mutableStateOf<String?>(null) }

    var hasSimulated by remember { mutableStateOf(false) }
    var simP by remember { mutableStateOf(11L) }
    var simQ by remember { mutableStateOf(13L) }
    var simM by remember { mutableStateOf(7L) }
    var simN by remember { mutableStateOf(143L) }
    var simPhi by remember { mutableStateOf(120L) }
    var simE by remember { mutableStateOf(7L) }
    var simD by remember { mutableStateOf(103L) }
    var simC by remember { mutableStateOf(0L) }
    var simDec by remember { mutableStateOf(0L) }

    val tfLabelColor = if (isDark) Color(0xFFB0BEC5) else Color(0xFF37474F)
    val tfTxtColor = if (isDark) Color.White else Color.Black
    val tfBorderColor = if (isDark) Color(0xFFB39DDB) else Color(0xFF673AB7)

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SHSConceptExplainer(
            conceptTitle = "How does RSA protect our files/data?",
            explanationText = "RSA is an asymmetric cipher pair: a Public Key (e, n) behaves like an open padlock which anyone can use to lock/encrypt a file, while the Private Key (d, n) is the secret physical key kept safely by the recipient to open/decrypt the file. Its security sits on the Prime Factorization Problem: combining two prime numbers is lightning fast, but splitting their product back into those exact primes is practically impossible for computers!",
            fontSizePref = fontSizePref
        )

        // Primes Selection Concept Card for SHS Study
        Card(
            colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF2E243A) else Color(0xFFF3E5F5)),
            border = BorderStroke(1.dp, if (isDark) Color(0xFF8E24AA) else Color(0xFFE1BEE7)),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = if (isDark) Color(0xFFE1BEE7) else Color(0xFF8E24AA), modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "🔐 Core RSA Principle: One-Way Trapdoors",
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) Color(0xFFE1BEE7) else Color(0xFF8E24AA),
                        fontSize = getScaledSp(12, fontSizePref)
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "• Why Primes? Primes (p, q) are the indivisible building blocks of arithmetic. Calculating their product (n = p × q) is simple, but factoring 'n' back into primes takes ages once n grows large.\n" +
                           "• Totient Mathematics: φ(n) counts numbers coprime to n. For prime products, this is exactly (p-1) × (q-1). This secret totient is critical for generating decryption keys.",
                    fontSize = getScaledSp(9, fontSizePref),
                    color = if (isDark) Color.LightGray else Color.DarkGray,
                    lineHeight = 13.sp
                )
            }
        }

        Text(
            text = "⚡ Key Generation Input Seeds",
            fontWeight = FontWeight.Bold,
            fontSize = getScaledSp(11, fontSizePref),
            color = if (isDark) Color(0xFFB39DDB) else Color(0xFF512DA8),
            modifier = Modifier.padding(top = 4.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = pInput, onValueChange = { pInput = it },
                label = { Text("Prime p", color = tfLabelColor) },
                leadingIcon = { Icon(Icons.Default.Fingerprint, contentDescription = null, tint = tfBorderColor) },
                trailingIcon = {
                    if (pInput.isNotEmpty()) {
                        IconButton(onClick = { pInput = ""; resultText = null; hasSimulated = false }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear p", tint = tfTxtColor)
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = tfBorderColor,
                    unfocusedBorderColor = tfBorderColor.copy(alpha = 0.5f),
                    focusedTextColor = tfTxtColor,
                    unfocusedTextColor = tfTxtColor,
                    focusedLabelColor = tfLabelColor,
                    unfocusedLabelColor = tfLabelColor
                ),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = qInput, onValueChange = { qInput = it },
                label = { Text("Prime q (Distinct)", color = tfLabelColor) },
                leadingIcon = { Icon(Icons.Default.Fingerprint, contentDescription = null, tint = tfBorderColor) },
                trailingIcon = {
                    if (qInput.isNotEmpty()) {
                        IconButton(onClick = { qInput = ""; resultText = null; hasSimulated = false }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear q", tint = tfTxtColor)
                        }
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = tfBorderColor,
                    unfocusedBorderColor = tfBorderColor.copy(alpha = 0.5f),
                    focusedTextColor = tfTxtColor,
                    unfocusedTextColor = tfTxtColor,
                    focusedLabelColor = tfLabelColor,
                    unfocusedLabelColor = tfLabelColor
                ),
                modifier = Modifier.weight(1f)
            )
        }

        OutlinedTextField(
            value = mInput, onValueChange = { mInput = it },
            label = { Text("Message value 'm' to encrypt (< modulus n)", color = tfLabelColor) },
            leadingIcon = { Icon(Icons.Default.MailOutline, contentDescription = null, tint = tfBorderColor) },
            trailingIcon = {
                if (mInput.isNotEmpty()) {
                    IconButton(onClick = { mInput = ""; resultText = null; hasSimulated = false }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear m", tint = tfTxtColor)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = tfBorderColor,
                unfocusedBorderColor = tfBorderColor.copy(alpha = 0.5f),
                focusedTextColor = tfTxtColor,
                unfocusedTextColor = tfTxtColor,
                focusedLabelColor = tfLabelColor,
                unfocusedLabelColor = tfLabelColor
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    val p = pInput.toLongOrNull()
                    val q = qInput.toLongOrNull()
                    val m = mInput.toLongOrNull()

                    if (p == null || q == null || m == null || p < 2 || q < 2 || m < 0) {
                        resultText = "Error: Invalid inputs. Elements must be positive integers."
                        hasSimulated = false
                    } else if (p == q) {
                        resultText = "Error: Primes p and q must be distinct numerical parameters."
                        hasSimulated = false
                    } else if (!MathUtils.isPrime(p) || !MathUtils.isPrime(q)) {
                        resultText = "Error: Both p and q must be certified Prime numbers."
                        hasSimulated = false
                    } else {
                        val n = p * q
                        val phi = (p - 1) * (q - 1)
                        var e = 3L
                        while (MathUtils.gcd(e, phi) != 1L) {
                            e += 2L
                        }
                        val d = MathUtils.modInverse(e, phi)

                        if (d != null) {
                            if (m >= n) {
                                resultText = "Error: Message m must be strictly smaller than public modulus n = $n."
                                hasSimulated = false
                            } else {
                                val c = MathUtils.modExponentiation(m, e, n)
                                val dec = MathUtils.modExponentiation(c, d, n)

                                resultText = "RSA Computation Completed Successfully!"
                                simP = p
                                simQ = q
                                simM = m
                                simN = n
                                simPhi = phi
                                simE = e
                                simD = d
                                simC = c
                                simDec = dec
                                hasSimulated = true
                            }
                        } else {
                            resultText = "Error: Failed to compute modular multiplicative decryption index d."
                            hasSimulated = false
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f).height(48.dp)
            ) {
                Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Send, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("RUN KEYGEN & CIPHER", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }

            if (pInput.isNotEmpty() || qInput.isNotEmpty() || mInput.isNotEmpty() || resultText != null) {
                OutlinedButton(
                    onClick = {
                        pInput = ""
                        qInput = ""
                        mInput = ""
                        resultText = null
                        hasSimulated = false
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(48.dp).testTag("clear_rsa_inputs_btn")
                ) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "Clear All")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("CLEAR ALL", fontWeight = FontWeight.Bold)
                }
            }
        }

        resultText?.let {
            Text(
                text = MathUtils.formatScientificMath(it),
                color = if (it.startsWith("Error")) Color.Red else (if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)),
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(12, fontSizePref),
                lineHeight = 16.sp,
                modifier = Modifier.padding(top = 2.dp)
            )
        }

        // Beautiful Visual Step-by-Step RSA Key Creation & Encrypt Flow mapping
        if (hasSimulated) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "⚡ Step-by-Step RSA Cryptographic Pipeline",
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(11, fontSizePref),
                color = if (isDark) Color(0xFFB39DDB) else Color(0xFF512DA8)
            )

            // Step 1: Prime Generation Card
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1E272C) else Color(0xFFECEFF1)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Color(0xFF9C27B0), shape = RoundedCornerShape(4.dp)) {
                            Text("Step 1", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Certified Prime Seed Values chosen", fontWeight = FontWeight.Bold, fontSize = getScaledSp(10, fontSizePref), color = if (isDark) Color.White else Color.Black)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "You entered Prime p = $simP and Prime q = $simQ. In real-world data security systems, p and q are chosen randomly to be hundreds of digits long!",
                        fontSize = getScaledSp(9, fontSizePref),
                        color = if (isDark) Color(0xFFB0BEC5) else Color(0xFF37474F)
                    )
                }
            }

            // Step 2: Compute Modulus and Totient Card
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1E272C) else Color(0xFFECEFF1)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Color(0xFF673AB7), shape = RoundedCornerShape(4.dp)) {
                            Text("Step 2", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Find System Modulus & Euler's Totient", fontWeight = FontWeight.Bold, fontSize = getScaledSp(10, fontSizePref), color = if (isDark) Color.White else Color.Black)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "• Modulus (n) = p × q = $simP × $simQ = $simN. This is the shared clock arithmetic modulus.\n" +
                               "• Totient φ(n) = (p-1) × (q-1) = ${simP - 1} × ${simQ - 1} = $simPhi. This counts numbers coprime to n and stays strictly hidden!",
                        fontSize = getScaledSp(9, fontSizePref),
                        color = if (isDark) Color(0xFFB0BEC5) else Color(0xFF37474F)
                    )
                }
            }

            // Step 3: Key Generation Card
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1E272C) else Color(0xFFECEFF1)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Color(0xFF009688), shape = RoundedCornerShape(4.dp)) {
                            Text("Step 3", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Generate Public & Private Keys", fontWeight = FontWeight.Bold, fontSize = getScaledSp(10, fontSizePref), color = if (isDark) Color.White else Color.Black)
                    }
                    Spacer(modifier = Modifier.height(6.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x3300897B) else Color(0x1A00897B)),
                            border = BorderStroke(1.dp, if (isDark) Color(0xFF009688) else Color(0xFF80CBC4)),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text("🔓 PUBLIC KEY", fontWeight = FontWeight.Bold, fontSize = 9.sp, color = if (isDark) Color(0xFF80CBC4) else Color(0xFF00796B))
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Modulus n = $simN\n" +
                                           "Exponent e = $simE\n" +
                                           "Used by anyone to encrypt logs safely.",
                                    fontSize = 8.sp,
                                    lineHeight = 11.sp,
                                    color = if (isDark) Color.White else Color.Black
                                )
                            }
                        }

                        Card(
                            colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x33D81B60) else Color(0x1AD81B60)),
                            border = BorderStroke(1.dp, if (isDark) Color(0xFFD81B60) else Color(0xFFF48FB1)),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text("🔒 PRIVATE KEY", fontWeight = FontWeight.Bold, fontSize = 9.sp, color = if (isDark) Color(0xFFF48FB1) else Color(0xFFC2185B))
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Modulus n = $simN\n" +
                                           "Exponent d = $simD\n" +
                                           "Must remain secret! Resolves: (e × d) ≡ 1 mod φ(n)",
                                    fontSize = 8.sp,
                                    lineHeight = 11.sp,
                                    color = if (isDark) Color.White else Color.Black
                                )
                            }
                        }
                    }
                }
            }

            // Step 4: Transmission & Encrypt/Decrypt
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1B3020) else Color(0xFFE8F5E9)),
                border = BorderStroke(1.dp, if (isDark) Color(0xFF2E7D32) else Color(0xFF81C784)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Color(0xFF2E7D32), shape = RoundedCornerShape(4.dp)) {
                            Text("Step 4", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Active Encryption & Decryption Trace", fontWeight = FontWeight.Bold, fontSize = getScaledSp(10, fontSizePref), color = if (isDark) Color.White else Color.Black)
                    }
                    Spacer(modifier = Modifier.height(6.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x261B3020) else Color(0x1A81C784)),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text("📡 ENCRYPTION", fontWeight = FontWeight.Bold, fontSize = 9.sp, color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32))
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = MathUtils.formatScientificMath(
                                        "• Input m = $simM\n" +
                                        "• Formula: m^e mod n\n" +
                                        "• $simM^$simE mod $simN\n" +
                                        "➡ Cipher c = $simC"
                                    ),
                                    fontSize = 8.sp,
                                    lineHeight = 11.sp,
                                    color = if (isDark) Color.White else Color.Black
                                )
                            }
                        }

                        Card(
                            colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0x261B3020) else Color(0x1A81C784)),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text("📡 DECRYPTION", fontWeight = FontWeight.Bold, fontSize = 9.sp, color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32))
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = MathUtils.formatScientificMath(
                                        "• Cipher c = $simC\n" +
                                        "• Formula: c^d mod n\n" +
                                        "• $simC^$simD mod $simN\n" +
                                        "➡ Decrypted m' = $simDec"
                                    ),
                                    fontSize = 8.sp,
                                    lineHeight = 11.sp,
                                    color = if (isDark) Color.White else Color.Black
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "🎉 Decryption fully restored message residue value: $simDec. Matching the original $simM perfectly!",
                        fontSize = getScaledSp(9, fontSizePref),
                        fontWeight = FontWeight.Bold,
                        color = if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32),
                        lineHeight = 12.sp
                    )
                }
            }
        }

        // Interactive Visual Model: RSA KeyGen & Trapdoor Pipeline
        RSAPipelineVisualizer(
            fontSizePref = fontSizePref,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

// -------------------------------------------------------------
// ISBN CHECKSUM & CALENDAR TOOLKIT COMPONENTS
// -------------------------------------------------------------

@Composable
fun ISBNChecksumUI(fontSizePref: String) {
    val isDark = isSystemInDarkTheme()
    var isIsbn13 by remember { mutableStateOf(true) }
    var inputIsbn by remember { mutableStateOf("978030640615") }
    
    val cleanInput = inputIsbn.filter { it.isDigit() || it == 'X' || it == 'x' }.uppercase()

    var checkDigitResult by remember { mutableStateOf("") }
    var fullIsbn by remember { mutableStateOf("") }
    var isValidIsbn by remember { mutableStateOf<Boolean?>(null) }
    var stepExplanation by remember { mutableStateOf("") }

    val themeBg = if (isDark) Color(0xFF1E1E2C) else Color(0xFFF8FAFC)
    val themeSurface = if (isDark) Color(0xFF2D2D3F) else Color.White
    val themeBorder = if (isDark) Color(0x33FFFFFF) else Color(0xFFE2E8F0)
    val themeText = if (isDark) Color.White else Color.Black
    val themePrimary = if (isDark) Color(0xFF805AD5) else Color(0xFF5A67D8)

    LaunchedEffect(cleanInput, isIsbn13) {
        if (isIsbn13) {
            if (cleanInput.length >= 12) {
                val digits = cleanInput.take(12).map { it.toString().toIntOrNull() ?: 0 }
                val weightedSum = digits.mapIndexed { idx, d -> if (idx % 2 == 0) d * 1 else d * 3 }.sum()
                val modVal = weightedSum % 10
                val calcCheck = (10 - modVal) % 10
                checkDigitResult = calcCheck.toString()
                fullIsbn = cleanInput.take(12) + checkDigitResult
                
                if (cleanInput.length >= 13) {
                    val actualCheck = cleanInput[12].toString()
                    isValidIsbn = (actualCheck == checkDigitResult)
                } else {
                    isValidIsbn = null
                }
                
                stepExplanation = "1. Weighted Sum S = " + digits.mapIndexed { idx, d -> 
                    "${d}×${if (idx % 2 == 0) 1 else 3}" 
                }.joinToString(" + ") + " = $weightedSum\n" +
                "2. Modular Reduction: $weightedSum ≡ $modVal (mod 10)\n" +
                "3. Check Digit c = (10 - $modVal) mod 10 = $checkDigitResult\n" +
                "4. Complete Verified ISBN-13: $fullIsbn\n" +
                "5. Verification Equation: $weightedSum + $checkDigitResult ≡ 0 (mod 10)"
            } else {
                checkDigitResult = "?"
                fullIsbn = cleanInput
                isValidIsbn = null
                stepExplanation = "Enter at least 12 digits to calculate the ISBN-13 checksum digit."
            }
        } else {
            if (cleanInput.length >= 9) {
                val digits = cleanInput.take(9).map { it.toString().toIntOrNull() ?: 0 }
                val weightedSum = digits.mapIndexed { idx, d -> (10 - idx) * d }.sum()
                val modVal = weightedSum % 11
                val calcCheck = (11 - modVal) % 11
                val checkChar = if (calcCheck == 10) "X" else calcCheck.toString()
                checkDigitResult = checkChar
                fullIsbn = cleanInput.take(9) + checkChar
                
                if (cleanInput.length >= 10) {
                    val actualCheck = cleanInput[9].toString()
                    isValidIsbn = (actualCheck == checkChar)
                } else {
                    isValidIsbn = null
                }

                stepExplanation = "1. Weighted Sum S = " + digits.mapIndexed { idx, d -> 
                    "${10 - idx}×$d" 
                }.joinToString(" + ") + " = $weightedSum\n" +
                "2. Modular Reduction: $weightedSum ≡ $modVal (mod 11)\n" +
                "3. Check Digit c = (11 - $modVal) mod 11 = $checkChar " + (if (checkChar == "X") "(since 10 is represented as X)" else "") + "\n" +
                "4. Complete Verified ISBN-10: $fullIsbn\n" +
                "5. Verification Equation: $weightedSum + $calcCheck ≡ 0 (mod 11)"
            } else {
                checkDigitResult = "?"
                fullIsbn = cleanInput
                isValidIsbn = null
                stepExplanation = "Enter at least 9 digits to calculate the ISBN-10 checksum digit."
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .border(1.5.dp, themePrimary, RoundedCornerShape(16.dp))
            .background(themeSurface, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "📚 ISBN Checksum & Barcode Verifier",
                fontWeight = FontWeight.ExtraBold,
                color = themePrimary,
                fontSize = getScaledSp(14, fontSizePref)
            )
            Spacer(modifier = Modifier.weight(1f))
            Surface(
                color = if (isIsbn13) Color(0xFFEBF8FF) else Color(0xFFFEFCBF),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = if (isIsbn13) "Mod 10" else "Mod 11",
                    color = if (isIsbn13) Color(0xFF2B6CB0) else Color(0xFF975A16),
                    fontWeight = FontWeight.Black,
                    fontSize = getScaledSp(9, fontSizePref),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Every published book uses modular arithmetic (Modulo 11 for ISBN-10 and Modulo 10 for ISBN-13) to calculate a checksum digit that instantly detects scanning errors!",
            fontSize = getScaledSp(11, fontSizePref),
            color = themeText.copy(alpha = 0.7f),
            lineHeight = 16.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    isIsbn13 = true
                    inputIsbn = "978030640615"
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isIsbn13) themePrimary else themePrimary.copy(alpha = 0.1f)
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "ISBN-13 (Mod 10)",
                    color = if (isIsbn13) Color.White else themePrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(11, fontSizePref)
                )
            }

            Button(
                onClick = {
                    isIsbn13 = false
                    inputIsbn = "030640615"
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (!isIsbn13) themePrimary else themePrimary.copy(alpha = 0.1f)
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "ISBN-10 (Mod 11)",
                    color = if (!isIsbn13) Color.White else themePrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(11, fontSizePref)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = inputIsbn,
            onValueChange = { inputIsbn = it },
            label = { Text(if (isIsbn13) "Enter 12 digits (or full 13-digit ISBN)" else "Enter 9 digits (or full 10-digit ISBN)") },
            trailingIcon = {
                if (inputIsbn.isNotEmpty()) {
                    IconButton(onClick = { inputIsbn = "" }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear ISBN", tint = themeText)
                    }
                }
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = themePrimary,
                unfocusedBorderColor = themeBorder
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Samples:",
                fontSize = getScaledSp(10, fontSizePref),
                fontWeight = FontWeight.Bold,
                color = themeText.copy(alpha = 0.6f),
                modifier = Modifier.align(Alignment.CenterVertically)
            )
            val samples = if (isIsbn13) {
                listOf("9780306406157", "9780131103627", "9780201835953")
            } else {
                listOf("0306406152", "0131103628", "0201835959")
            }
            samples.forEach { sample ->
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(themePrimary.copy(alpha = 0.1f))
                        .clickable { inputIsbn = sample }
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = sample,
                        fontSize = getScaledSp(9, fontSizePref),
                        fontWeight = FontWeight.Bold,
                        color = themePrimary
                    )
                }
            }

            if (inputIsbn.isNotEmpty()) {
                Spacer(modifier = Modifier.weight(1f))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color(0xFFFFEBEE))
                        .clickable { inputIsbn = "" }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.DeleteSweep, contentDescription = "Clear", tint = Color(0xFFC62828), modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = "CLEAR",
                            fontSize = getScaledSp(9, fontSizePref),
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFC62828)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = if (isValidIsbn == true) Color(0xFFF0FFF4) else if (isValidIsbn == false) Color(0xFFFFF5F5) else themeBg
            ),
            border = BorderStroke(1.dp, if (isValidIsbn == true) Color(0xFF38A169) else if (isValidIsbn == false) Color(0xFFE53E3E) else themeBorder),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Computed Check Digit: $checkDigitResult",
                        fontWeight = FontWeight.Black,
                        fontSize = getScaledSp(12, fontSizePref),
                        color = themePrimary
                    )
                    
                    if (isValidIsbn != null) {
                        Surface(
                            color = if (isValidIsbn == true) Color(0xFFC6F6D5) else Color(0xFFFED7D7),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = if (isValidIsbn == true) "✅ Valid Checksum" else "❌ Checksum Mismatch",
                                color = if (isValidIsbn == true) Color(0xFF22543D) else Color(0xFF742A2A),
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(9, fontSizePref),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Full Formatted ISBN: $fullIsbn",
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace,
                    fontSize = getScaledSp(11, fontSizePref),
                    color = themeText
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "📐 Step-by-Step Modular Breakdown:",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(10, fontSizePref),
                    color = themeText.copy(alpha = 0.8f)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = stepExplanation,
                    fontSize = getScaledSp(10, fontSizePref),
                    color = themeText.copy(alpha = 0.9f),
                    fontFamily = FontFamily.Monospace,
                    lineHeight = 15.sp
                )
            }
        }
    }
}

@Composable
fun ModularCalendarUI(fontSizePref: String) {
    val isDark = isSystemInDarkTheme()
    
    var year by remember { mutableStateOf(2026) }
    var month by remember { mutableStateOf(8) }
    var day by remember { mutableStateOf(1) }
    
    val daysOfWeek = listOf("Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday")
    val monthNames = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")

    val q = day
    val m = if (month <= 2) month + 12 else month
    val y = if (month <= 2) year - 1 else year
    val K = y % 100
    val J = y / 100

    val term1 = q
    val term2 = (13 * (m + 1)) / 5
    val term3 = K
    val term4 = K / 4
    val term5 = J / 4
    val term6 = 2 * J
    
    val rawH = (term1 + term2 + term3 + term4 + term5 - term6)
    val h = ((rawH % 7) + 7) % 7
    
    val dayName = daysOfWeek[h]

    val themeBg = if (isDark) Color(0xFF1E1E2C) else Color(0xFFF8FAFC)
    val themeSurface = if (isDark) Color(0xFF2D2D3F) else Color.White
    val themeBorder = if (isDark) Color(0x33FFFFFF) else Color(0xFFE2E8F0)
    val themeText = if (isDark) Color.White else Color.Black
    val themePrimary = if (isDark) Color(0xFF805AD5) else Color(0xFF5A67D8)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .border(1.5.dp, themePrimary, RoundedCornerShape(16.dp))
            .background(themeSurface, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "📅 Modular Perpetual Calendar (Mod 7)",
                fontWeight = FontWeight.ExtraBold,
                color = themePrimary,
                fontSize = getScaledSp(14, fontSizePref)
            )
            Spacer(modifier = Modifier.weight(1f))
            Surface(
                color = Color(0xFFEBF8FF),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Modulo 7",
                    color = Color(0xFF2B6CB0),
                    fontWeight = FontWeight.Black,
                    fontSize = getScaledSp(9, fontSizePref),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Because a week repeats strictly every 7 days, the calendar is governed by Modulo 7 arithmetic! Pick any date in history or the future to calculate its day of the week instantly.",
            fontSize = getScaledSp(11, fontSizePref),
            color = themeText.copy(alpha = 0.7f),
            lineHeight = 16.sp
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Day ($day)", fontSize = getScaledSp(10, fontSizePref), fontWeight = FontWeight.Bold, color = themeText)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Button(
                        onClick = { if (day > 1) day-- },
                        colors = ButtonDefaults.buttonColors(containerColor = themePrimary),
                        contentPadding = PaddingValues(0.dp),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.size(28.dp)
                    ) { Text("-", color = Color.White) }
                    Spacer(modifier = Modifier.width(4.dp))
                    Button(
                        onClick = { if (day < 31) day++ },
                        colors = ButtonDefaults.buttonColors(containerColor = themePrimary),
                        contentPadding = PaddingValues(0.dp),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.size(28.dp)
                    ) { Text("+", color = Color.White) }
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text("Month (${monthNames[month - 1]})", fontSize = getScaledSp(10, fontSizePref), fontWeight = FontWeight.Bold, color = themeText)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Button(
                        onClick = { if (month > 1) month-- },
                        colors = ButtonDefaults.buttonColors(containerColor = themePrimary),
                        contentPadding = PaddingValues(0.dp),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.size(28.dp)
                    ) { Text("-", color = Color.White) }
                    Spacer(modifier = Modifier.width(4.dp))
                    Button(
                        onClick = { if (month < 12) month++ },
                        colors = ButtonDefaults.buttonColors(containerColor = themePrimary),
                        contentPadding = PaddingValues(0.dp),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.size(28.dp)
                    ) { Text("+", color = Color.White) }
                }
            }

            Column(modifier = Modifier.weight(1.2f)) {
                Text("Year ($year)", fontSize = getScaledSp(10, fontSizePref), fontWeight = FontWeight.Bold, color = themeText)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Button(
                        onClick = { if (year > 1600) year-- },
                        colors = ButtonDefaults.buttonColors(containerColor = themePrimary),
                        contentPadding = PaddingValues(0.dp),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.size(28.dp)
                    ) { Text("-", color = Color.White) }
                    Spacer(modifier = Modifier.width(4.dp))
                    Button(
                        onClick = { if (year < 2200) year++ },
                        colors = ButtonDefaults.buttonColors(containerColor = themePrimary),
                        contentPadding = PaddingValues(0.dp),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.size(28.dp)
                    ) { Text("+", color = Color.White) }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Events:",
                fontSize = getScaledSp(10, fontSizePref),
                fontWeight = FontWeight.Bold,
                color = themeText.copy(alpha = 0.6f),
                modifier = Modifier.align(Alignment.CenterVertically)
            )
            listOf(
                "Today" to Triple(2026, 8, 1),
                "Moon Landing" to Triple(1969, 7, 20),
                "New Year 2030" to Triple(2030, 1, 1)
            ).forEach { (label, date) ->
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(themePrimary.copy(alpha = 0.1f))
                        .clickable {
                            year = date.first
                            month = date.second
                            day = date.third
                        }
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = label,
                        fontSize = getScaledSp(9, fontSizePref),
                        fontWeight = FontWeight.Bold,
                        color = themePrimary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Surface(
            color = if (isDark) Color(0xFF2C1C4D) else Color(0xFFF3E8FF),
            border = BorderStroke(1.5.dp, themePrimary),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${monthNames[month - 1]} $day, $year",
                    fontSize = getScaledSp(12, fontSizePref),
                    color = themeText.copy(alpha = 0.7f),
                    fontWeight = FontWeight.Bold
                )
                
                Text(
                    text = "🎉 $dayName",
                    fontSize = getScaledSp(20, fontSizePref),
                    fontWeight = FontWeight.Black,
                    color = themePrimary
                )

                Spacer(modifier = Modifier.height(6.dp))

                Surface(
                    color = themePrimary.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = "Modulo 7 Residue: $h ≡ $dayName (mod 7)",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = themePrimary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = themeBg),
            border = BorderStroke(1.dp, themeBorder),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "🧮 Zeller's Modulo 7 Derivation:",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(10, fontSizePref),
                    color = themeText
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "• Day q = $term1\n" +
                           "• Month term ⌊13(m+1)/5⌋ = $term2\n" +
                           "• Year term K + ⌊K/4⌋ = $term3 + $term4 = ${term3 + term4}\n" +
                           "• Century term ⌊J/4⌋ - 2J = $term5 - $term6 = ${term5 - term6}\n" +
                           "• Total Sum = $rawH\n" +
                           "• Modular Calculation: $rawH mod 7 = $h ➔ $dayName!",
                    fontSize = getScaledSp(10, fontSizePref),
                    color = themeText.copy(alpha = 0.85f),
                    fontFamily = FontFamily.Monospace,
                    lineHeight = 15.sp
                )
            }
        }
    }
}

// -------------------------------------------------------------
// PROGRESS SCREEN
// -------------------------------------------------------------

@Composable
fun ProgressScreen(progress: UserProgress, fontSizePref: String) {
    val badgesInfo = listOf(
        Pair("Prime Novice", "Correctly identified 10 distinct prime numbers."),
        Pair("Modular Master", "Passed the Unit 4 Challenge."),
        Pair("Data Protection Apprentice", "Used RSA Calculator and Diffie‑Hellman Simulator at least once each to study data protection."),
        Pair("Streak 7", "Hustled modular math for 7 consecutive days!"),
        Pair("Toolkit Explorer", "Used all 12 math toolkit operations."),
        Pair("Level 10", "Reached math Master status at level 10!")
    )

    val unitsTitles = listOf(
        "Number Sensing", "HCF & LCM", "Euclidean Algorithm",
        "Modular Arithmetic", "Linear Congruences", "Chinese Remainder Theorem",
        "Primitive Roots & Discrete Logs", "RSA: An Approach to Data Protection", "Diffie-Hellman Key Exchange",
        "Classical Ciphers", "Euler's Totient Function"
    )

    val isDark = progress.darkMode
    val activeTheme = ModuMathsThemeSelector.getTheme(progress.themeName, isDark)
    val textColor = activeTheme.onBackground

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Progress Report & Badges",
            color = textColor,
            fontWeight = FontWeight.Bold,
            fontSize = getScaledSp(18, fontSizePref)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Level & Streak Cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                color = if (isDark) activeTheme.surface else Color(0xFFE8F5E9),
                border = BorderStroke(1.dp, activeTheme.glassBorder),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "XP BALANCE", fontSize = getScaledSp(11, fontSizePref), color = textColor.copy(alpha = 0.7f), fontWeight = FontWeight.Bold)
                    Text(text = "${progress.xp} XP", fontSize = getScaledSp(22, fontSizePref), fontWeight = FontWeight.ExtraBold, color = textColor)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(text = "Next level in ${100 - (progress.xp % 100)} XP", fontSize = getScaledSp(10, fontSizePref), color = textColor.copy(alpha = 0.6f))
                }
            }

            Surface(
                color = if (isDark) activeTheme.surface else Color(0xFFFFF9C4),
                border = BorderStroke(1.dp, activeTheme.glassBorder),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "STREAK ACTIVE", fontSize = getScaledSp(11, fontSizePref), color = textColor.copy(alpha = 0.7f), fontWeight = FontWeight.Bold)
                    Text(text = "${progress.streakDays} Day${if (progress.streakDays != 1) "s" else ""}", fontSize = getScaledSp(22, fontSizePref), fontWeight = FontWeight.ExtraBold, color = textColor)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(text = "Keep completing daily!", fontSize = getScaledSp(10, fontSizePref), color = textColor.copy(alpha = 0.6f))
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Visual Performance Metrics section header
        Text(
            text = "Visual Performance Metrics",
            color = textColor,
            fontWeight = FontWeight.Bold,
            fontSize = getScaledSp(15, fontSizePref)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Circular mastery ring
        val passedCount = (1..unitsTitles.size).count { progress.passedUnit.getOrNull(it) == true }
        ModuleCompletionRing(
            passedCount = passedCount,
            totalCount = unitsTitles.size,
            textColor = textColor,
            activeTheme = activeTheme,
            fontSizePref = fontSizePref
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Performance radar chart
        PerformanceRadarChart(
            unitScores = progress.unitScores,
            unitsTitles = unitsTitles,
            textColor = textColor,
            activeTheme = activeTheme,
            fontSizePref = fontSizePref
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Playgrounds & Games Analysis Section
        Text(
            text = "🎮 Playgrounds & Games Analysis",
            color = textColor,
            fontWeight = FontWeight.Bold,
            fontSize = getScaledSp(15, fontSizePref)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Surface(
            color = if (isDark) activeTheme.surface else Color(0xFFF3E5F5),
            border = BorderStroke(1.dp, activeTheme.glassBorder),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Number Sensing Game Performance",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(12, fontSizePref),
                    color = textColor
                )
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Games Played Card
                    Surface(
                        color = if (isDark) Color(0x1AFFFFFF) else Color.White,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.Gamepad,
                                contentDescription = "Games Played",
                                tint = Color(0xFF9C27B0),
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Games Played",
                                fontSize = getScaledSp(9, fontSizePref),
                                color = textColor.copy(alpha = 0.7f),
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "${progress.gamesPlayed}",
                                fontSize = getScaledSp(16, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = textColor
                            )
                        }
                    }

                    // Correct Classifications Card
                    Surface(
                        color = if (isDark) Color(0x1AFFFFFF) else Color.White,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Correct Classifications",
                                tint = Color(0xFF4CAF50),
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Correct Senses",
                                fontSize = getScaledSp(9, fontSizePref),
                                color = textColor.copy(alpha = 0.7f),
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "${progress.gamesCorrectAnswers}",
                                fontSize = getScaledSp(16, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = textColor
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // XP Earned Card
                    Surface(
                        color = if (isDark) Color(0x1AFFFFFF) else Color.White,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = "XP Earned",
                                tint = Color(0xFFFFB300),
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "XP Accumulated",
                                fontSize = getScaledSp(9, fontSizePref),
                                color = textColor.copy(alpha = 0.7f),
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "+${progress.gamesXpEarned} XP",
                                fontSize = getScaledSp(16, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFFFB300)
                            )
                        }
                    }

                    // Coins Earned Card
                    Surface(
                        color = if (isDark) Color(0x1AFFFFFF) else Color.White,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.MonetizationOn,
                                contentDescription = "Coins Earned",
                                tint = Color(0xFFFFC107),
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Coins Collected",
                                fontSize = getScaledSp(9, fontSizePref),
                                color = textColor.copy(alpha = 0.7f),
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "+${progress.gamesCoinsEarned} Coins",
                                fontSize = getScaledSp(16, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFFFC107)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Badges Section
        Text(
            text = "Earned Trophies (${progress.badges.size}/6)",
            color = textColor,
            fontWeight = FontWeight.Bold,
            fontSize = getScaledSp(15, fontSizePref)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Display badges grid
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            badgesInfo.forEach { (name, desc) ->
                val isEarned = progress.badges.contains(name)
                Surface(
                    color = if (isEarned) {
                        if (isDark) activeTheme.primary.copy(alpha = 0.25f) else Color(0xFFE8F5E9)
                    } else {
                        if (isDark) activeTheme.surface.copy(alpha = 0.5f) else Color(0xFFEEEEEE)
                    },
                    border = BorderStroke(1.dp, activeTheme.glassBorder),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    color = if (isEarned) Color(0xFFFFD54F) else Color(0xFFBDBDBD),
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .border(1.dp, if (isDark) Color.White else Color.Black, RoundedCornerShape(20.dp))
                        ) {
                            Icon(
                                imageVector = if (isEarned) Icons.Default.EmojiEvents else Icons.Default.Lock,
                                contentDescription = name,
                                tint = Color.Black,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                text = name,
                                fontWeight = FontWeight.Bold,
                                color = textColor,
                                fontSize = getScaledSp(13, fontSizePref)
                            )
                            Text(
                                text = desc,
                                color = textColor.copy(alpha = 0.7f),
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Unit Scores list progress bars
        Text(
            text = "Syllabus Scores",
            color = textColor,
            fontWeight = FontWeight.Bold,
            fontSize = getScaledSp(15, fontSizePref)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.padding(bottom = 120.dp)
        ) {
            for (unitNum in 1..unitsTitles.size) {
                val score = progress.unitScores.getOrNull(unitNum) ?: 0
                val isPassed = progress.passedUnit.getOrNull(unitNum) ?: false
                
                Surface(
                    color = activeTheme.surface,
                    border = BorderStroke(1.dp, activeTheme.glassBorder),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Unit $unitNum: ${unitsTitles[unitNum - 1]}",
                                fontWeight = FontWeight.Bold,
                                color = textColor,
                                fontSize = getScaledSp(11, fontSizePref),
                                modifier = Modifier.weight(1f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "$score%",
                                fontWeight = FontWeight.Bold,
                                color = if (isPassed) (if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)) else textColor,
                                fontSize = getScaledSp(11, fontSizePref)
                            )
                        }
                        
                        LinearProgressIndicator(
                            progress = { score.toFloat() / 100f },
                            trackColor = if (isDark) Color(0xFF333333) else Color(0xFFEEEEEE),
                            color = if (isPassed) (if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)) else activeTheme.primary,
                            modifier = Modifier
                                .padding(top = 4.dp)
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                                .border(0.5.dp, activeTheme.glassBorder, RoundedCornerShape(3.dp))
                        )
                    }
                }
            }
        }
    }
}

// -------------------------------------------------------------
// SETTINGS SCREEN
// -------------------------------------------------------------

@Composable
fun SettingsScreen(
    viewModel: MainViewModel,
    progress: UserProgress,
    fontSizePref: String
) {
    val context = LocalContext.current
    var showDialog by remember { mutableStateOf(false) }
    val isDark = progress.darkMode
    val activeTheme = ModuMathsThemeSelector.getTheme(progress.themeName, isDark)
    val textColor = activeTheme.onBackground

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "App Settings",
            color = textColor,
            fontWeight = FontWeight.Bold,
            fontSize = getScaledSp(18, fontSizePref)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Dynamic theme picker
        Surface(
            color = activeTheme.surface,
            border = BorderStroke(1.dp, activeTheme.glassBorder),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Visual App Theme",
                    fontWeight = FontWeight.Bold,
                    color = textColor,
                    fontSize = getScaledSp(14, fontSizePref)
                )
                Text(
                    text = "Select from 4 unique styling signatures",
                    fontSize = getScaledSp(11, fontSizePref),
                    color = textColor.copy(alpha = 0.6f)
                )

                Spacer(modifier = Modifier.height(12.dp))

                val availableThemes = listOf("Frosted Glass", "Cosmic Dusk", "Sage Garden", "Ocean Breeze")
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    availableThemes.forEach { themeKey ->
                        val isSelected = progress.themeName == themeKey
                        val previewTheme = ModuMathsThemeSelector.getTheme(themeKey, isDark)
                        
                        Surface(
                            color = if (isSelected) previewTheme.primary.copy(alpha = if (isDark) 0.15f else 0.1f) else Color.Transparent,
                            border = BorderStroke(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) previewTheme.primary else activeTheme.glassBorder
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.setThemeName(themeKey) }
                                .testTag("theme_btn_${themeKey.replace(" ", "_").lowercase()}")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    // Visual color indicator dots
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        modifier = Modifier.padding(end = 12.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(16.dp)
                                                .background(previewTheme.background, RoundedCornerShape(8.dp))
                                                .border(0.5.dp, textColor.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                                        )
                                        Box(
                                            modifier = Modifier
                                                .size(16.dp)
                                                .background(previewTheme.primary, RoundedCornerShape(8.dp))
                                                .border(0.5.dp, textColor.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                                        )
                                    }
                                    
                                    Text(
                                        text = themeKey,
                                        fontWeight = if (isSelected) FontWeight.Black else FontWeight.Bold,
                                        color = textColor,
                                        fontSize = getScaledSp(13, fontSizePref)
                                    )
                                }
                                
                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = "Selected",
                                        tint = previewTheme.primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Font size picker
        Surface(
            color = activeTheme.surface,
            border = BorderStroke(1.dp, activeTheme.glassBorder),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Global Text Size",
                    fontWeight = FontWeight.Bold,
                    color = textColor,
                    fontSize = getScaledSp(14, fontSizePref)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("Small", "Medium", "Large").forEach { size ->
                        val isSelected = progress.fontSize == size
                        Button(
                            onClick = { viewModel.setFontSize(size) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isSelected) activeTheme.primary else (if (isDark) Color(0xFF333333) else Color(0xFFEEEEEE)),
                                contentColor = if (isSelected) (if (isDark) Color.Black else Color.White) else textColor
                            ),
                            border = BorderStroke(1.dp, if (isSelected) activeTheme.primary else activeTheme.glassBorder),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp)
                        ) {
                            Text(text = size, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Sound preferences
        Surface(
            color = activeTheme.surface,
            border = BorderStroke(1.dp, activeTheme.glassBorder),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Sound Effects",
                        fontWeight = FontWeight.Bold,
                        color = textColor,
                        fontSize = getScaledSp(14, fontSizePref)
                    )
                    Text(
                        text = "Play bleep and chime rewards",
                        fontSize = getScaledSp(11, fontSizePref),
                        color = textColor.copy(alpha = 0.7f)
                    )
                }

                Switch(
                    checked = progress.soundEnabled,
                    onCheckedChange = { viewModel.setSoundEnabled(it) },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = if (isDark) Color.Black else Color.White,
                        checkedTrackColor = activeTheme.primary
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Dark Mode preference
        Surface(
            color = activeTheme.surface,
            border = BorderStroke(1.dp, activeTheme.glassBorder),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Dark System Canvas",
                        fontWeight = FontWeight.Bold,
                        color = textColor,
                        fontSize = getScaledSp(14, fontSizePref)
                    )
                    Text(
                        text = "Toggle dim environment styling",
                        fontSize = getScaledSp(11, fontSizePref),
                        color = textColor.copy(alpha = 0.7f)
                    )
                }

                Switch(
                    checked = progress.darkMode,
                    onCheckedChange = { viewModel.setDarkModeEnabled(it) },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = if (isDark) Color.Black else Color.White,
                        checkedTrackColor = activeTheme.primary
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // App Developer & Version Information Card
        Surface(
            color = activeTheme.surface,
            border = BorderStroke(1.2.dp, activeTheme.primary.copy(alpha = 0.5f)),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Stars/Academy Badge Icon Container
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(activeTheme.primary.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                        .border(1.dp, activeTheme.primary.copy(alpha = 0.3f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Stars,
                        contentDescription = "Developer Information",
                        tint = activeTheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "ModuMath Syllabus Pro",
                        fontWeight = FontWeight.Black,
                        fontSize = getScaledSp(14, fontSizePref),
                        color = textColor
                    )
                    Text(
                        text = "Developer: Hafizdeen Mohammed",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(11, fontSizePref),
                        color = activeTheme.primary
                    )
                    Text(
                        text = "Official Academic Release • Version 1.1.0-Pro",
                        fontSize = getScaledSp(9, fontSizePref),
                        color = textColor.copy(alpha = 0.6f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Student User Manual Section
        Surface(
            color = activeTheme.surface,
            border = BorderStroke(1.dp, activeTheme.glassBorder),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "User Manual Icon",
                        tint = activeTheme.accentSecondary,
                        modifier = Modifier.size(20.dp)
                    )
                    Column {
                        Text(
                            text = "Student User Manual & Guide",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(14, fontSizePref),
                            color = textColor
                        )
                        Text(
                            text = "Everything you need to master modular math concepts",
                            fontSize = getScaledSp(10, fontSizePref),
                            color = textColor.copy(alpha = 0.6f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                var manualSec1Expanded by remember { mutableStateOf(false) }
                var manualSec2Expanded by remember { mutableStateOf(false) }
                var manualSec3Expanded by remember { mutableStateOf(false) }
                var manualSec4Expanded by remember { mutableStateOf(false) }

                // Accordion 1: Syllabus Guide
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (isDark) Color(0xFF1E1927) else Color(0x067C4DFF), RoundedCornerShape(8.dp))
                        .clickable { manualSec1Expanded = !manualSec1Expanded }
                        .padding(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "📚 1. Syllabus & Concept Modules",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(11, fontSizePref),
                            color = textColor
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = "Expand",
                            tint = textColor.copy(alpha = 0.6f),
                            modifier = Modifier.rotate(if (manualSec1Expanded) 180f else 0f)
                        )
                    }
                    if (manualSec1Expanded) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "ModuMath consists of 11 tailored educational modules covering advanced number theory topics:\n\n" +
                                   "1. Number Sensing & Primes: Learn primality, the definition of divisors, and prime testing.\n" +
                                   "2. HCF & LCM: Calculate factors, multiples, and common divisibility.\n" +
                                   "3. Euclidean Algorithm: Step-by-step division process to compute GCD instantly.\n" +
                                   "4. Modular Arithmetic: Master modular division, modulo clocks, and equivalent residues.\n" +
                                   "5. Linear Congruences: Solve intermediate linear equations with modular inverses.\n" +
                                   "6. Chinese Remainder Theorem: Compute multi-system congruence solutions using modular math.\n" +
                                   "7. Primitive Roots & Discrete Logs: Discover primitive root cycles and mathematical logs.\n" +
                                   "8. RSA Cryptosystem: See public/private key pairs and actual message encryption models.\n" +
                                   "9. Diffie-Hellman Key Exchange: Perform interactive key exchanges in real-time simulators.\n" +
                                   "10. Classical Ciphers: Encrypt or decrypt text messages using Caesar/Affine letter shifts.\n" +
                                   "11. Euler's Totient Function: Count and analyze coprimes up to n using modular factorization rules.",
                            fontSize = getScaledSp(10, fontSizePref),
                            color = textColor.copy(alpha = 0.8f),
                            lineHeight = 14.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Accordion 2: Learning & Testing
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (isDark) Color(0xFF1E1927) else Color(0x067C4DFF), RoundedCornerShape(8.dp))
                        .clickable { manualSec2Expanded = !manualSec2Expanded }
                        .padding(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "🧪 2. Learn, Practice & Challenge modes",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(11, fontSizePref),
                            color = textColor
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = "Expand",
                            tint = textColor.copy(alpha = 0.6f),
                            modifier = Modifier.rotate(if (manualSec2Expanded) 180f else 0f)
                        )
                    }
                    if (manualSec2Expanded) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "For every curricular module, students cycle through three high-yield learning formats:\n\n" +
                                   "• Learn Card: Features core theoretical guides, illustrative cheat sheets, and dynamic equations.\n" +
                                   "• Practice Room: Let you solve dynamically generated questions with step-by-step helpful hints, real-time validations, and detailed feedback logs.\n" +
                                   "• Challenge Mode: A timed, multi-question test designed to test your limits. Solve consecutive questions without error to earn special badges!",
                            fontSize = getScaledSp(10, fontSizePref),
                            color = textColor.copy(alpha = 0.8f),
                            lineHeight = 14.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Accordion 3: Interactive Math Toolkit
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (isDark) Color(0xFF1E1927) else Color(0x067C4DFF), RoundedCornerShape(8.dp))
                        .clickable { manualSec3Expanded = !manualSec3Expanded }
                        .padding(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "🧮 3. Math Toolkit Pro Features",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(11, fontSizePref),
                            color = textColor
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = "Expand",
                            tint = textColor.copy(alpha = 0.6f),
                            modifier = Modifier.rotate(if (manualSec3Expanded) 180f else 0f)
                        )
                    }
                    if (manualSec3Expanded) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "The integrated Toolkit tab offers exactly 12 specialized mathematical calculators and interactive solvers:\n\n" +
                                   "1. 🔍 Prime Checker & Inspector: Tests any positive integer for primality and displays interactive visual models (algebra/dot grids) and divisor lists.\n" +
                                   "2. 🌳 Prime Factorisation: Decomposes composite numbers into their unique prime factors with a responsive step-by-step visual Factor Tree.\n" +
                                   "3. ➗ HCF / GCD Solver: Computes the Highest Common Factor (Greatest Common Divisor) of up to three numbers with step-by-step Euclidean division displays.\n" +
                                   "4. ✖️ LCM Calculator: Finds the Least Common Multiple of up to three integers using listing or comparisons of prime exponents.\n" +
                                   "5. 🤝 Modular Congruence Checker: Checks whether two values are congruent under a specified modulus: a ≡ b (mod m).\n" +
                                   "6. 🧮 Modular Operations Evaluator: Evaluates positive/negative residues, runs arithmetic calculations (+, -, *), and constructs interactive Modular Cayley Tables with algebraic properties.\n" +
                                   "7. 🗝️ Modular Multiplicative Inverse (MMI): Searches for a solution coefficient x where (a × x) ≡ 1 (mod m) with interactive linear verification steps.\n" +
                                   "8. ⚡ Modular Exponentiation Solver: Safely calculates immense numbers of the form (b^e) mod m using fast power-remainder reduction patterns.\n" +
                                   "9. 🌐 Euler's Totient φ(n) Calculator: Evaluates coprime counts using prime maps and lists the complete set of lesser coprime integers.\n" +
                                   "10. 🔌 Diffie-Hellman Key Exchange: Simulates cryptographic key exchanges with generator values, private keys, and shared secret computations.\n" +
                                   "11. 📝 Classical Cipher (Caesar / Affine): Encrypts or decrypts text messages using classical key-shifting or dual-factor affine transformations.\n" +
                                   "12. 🔐 RSA KeyGen & Cryptography: Explains asymmetric structures using prime seeding, modulus n, totient, public key e, and secret private key d.",
                            fontSize = getScaledSp(10, fontSizePref),
                            color = textColor.copy(alpha = 0.8f),
                            lineHeight = 15.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Accordion 4: Streaks & Gamification
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (isDark) Color(0xFF1E1927) else Color(0x067C4DFF), RoundedCornerShape(8.dp))
                        .clickable { manualSec4Expanded = !manualSec4Expanded }
                        .padding(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "🎮 4. Gamified Progress, Streaks & Badges",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(11, fontSizePref),
                            color = textColor
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = "Expand",
                            tint = textColor.copy(alpha = 0.6f),
                            modifier = Modifier.rotate(if (manualSec4Expanded) 180f else 0f)
                        )
                    }
                    if (manualSec4Expanded) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "To make study engaging, ModuMath integrates a full gamification reward cycle:\n\n" +
                                   "• XP & Level Ups: Earn points for every correct interaction. Rank up your total academic level!\n" +
                                   "• Daily Streaks: Math practice must be done consistently. Practice daily to grow your streak!\n" +
                                   "• Badge Milestones: Unlock major badges such as 'Prime Novice' and showcase your mathematical expertise.",
                            fontSize = getScaledSp(10, fontSizePref),
                            color = textColor.copy(alpha = 0.8f),
                            lineHeight = 14.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Download / Export User Manual Action Button
                FilledTonalButton(
                    onClick = {
                        val manualText = """
# 📘 ModuMath — User Manual & Academic Field Guide
Version: 1.1.0-Pro | Developer: Hafizdeen Mohammed
Syllabus: WASSCE Core & Elective Mathematics / Discrete Mathematics

1. CURRICULUM UNITS:
• Unit 1: Number Sensing & Primes (Primality tests, dot arrays, Sieve of Eratosthenes)
• Unit 2: HCF & LCM Fundamentals (HCF(a,b) × LCM(a,b) = a × b, factor listing, prime powers)
• Unit 3: Euclid's Division Algorithm (a = b·q + r, Euclidean tiling)
• Unit 4: Modular Arithmetic (Clock arithmetic, equivalence classes, modulo operations)
• Unit 5: Linear Congruences (ax ≡ b (mod m), solvability theorem: gcd(a,m)|b)
• Unit 6: Chinese Remainder Theorem (Pairwise coprime moduli, CRT synchronizer)
• Unit 7: Primitive Roots & Discrete Logarithms (Cyclic generator cycles, discrete log problem)
• Unit 8: RSA Cryptosystem (p, q, n=p·q, phi(n), key pairs (e, d), C=M^e mod n, M=C^d mod n)
• Unit 9: Diffie-Hellman Key Exchange (Public base g, prime p, shared secret derivation)
• Unit 10: Classical Ciphers (Caesar shift, Affine cipher E(x)=(a·x+b) mod 26)
• Unit 11: Euler's Totient Function (Coprime counting, Euler's product formula phi(n)=n·∏(1-1/p))

2. MATH TOOLKIT SOLVERS:
• Prime Checker & Grid Inspector
• Prime Factorization Tree
• HCF / GCD Solver (with Euclid's Lemma steps)
• LCM Calculator (multiples & prime powers)
• Modular Congruence Checker
• Modular Operations & Interactive Cayley Tables
• Modular Multiplicative Inverse (MMI) Solver
• Fast Modular Exponentiation Solver
• Euler's Totient phi(n) Calculator
• Diffie-Hellman Key Exchange Simulator
• Classical Cipher Studio (Caesar & Affine)
• RSA KeyGen & Cryptography Pipeline
• Real-World Modulo (ISBN-10/13 & Modular Calendar)

3. STUDY MODES:
• Learn Mode: Theoretical notes, formula proofs, and illustrative visual explainers.
• Practice Sandbox: Unlimited dynamically generated questions with step-by-step hints.
• Challenge Mode: Timed tests to verify mastery and earn achievement badges.
                        """.trimIndent()

                        val sendIntent = Intent().apply {
                            action = Intent.ACTION_SEND
                            putExtra(Intent.EXTRA_TEXT, manualText)
                            putExtra(Intent.EXTRA_TITLE, "ModuMath_User_Manual.txt")
                            putExtra(Intent.EXTRA_SUBJECT, "ModuMath User Manual & Academic Field Guide")
                            type = "text/plain"
                        }
                        val shareIntent = Intent.createChooser(sendIntent, "Export / Download ModuMath User Manual")
                        context.startActivity(shareIntent)
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = activeTheme.primary.copy(alpha = 0.15f),
                        contentColor = activeTheme.primary
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "Export Manual",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Export / Download User Manual (.txt / .md)",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(11, fontSizePref)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Reset progress drawer
        Button(
            onClick = { showDialog = true },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isDark) Color(0x33C62828) else Color(0xFFFFCDD2),
                contentColor = Color(0xFFC62828)
            ),
            border = BorderStroke(1.dp, Color(0xFFC62828)),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = "Reset", tint = Color(0xFFC62828))
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = "RESET ALL PROGRESS", fontWeight = FontWeight.Bold)
            }
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text(text = "Reset ModuMath?", color = textColor, fontWeight = FontWeight.Bold) },
                text = { Text(text = "This will wipe out all unlocked units, streak counting, XP levels, coin wallets, and completed badge records. This cannot be undone.", color = textColor.copy(alpha = 0.8f)) },
                confirmButton = {
                    TextButton(
                        onClick = {
                            viewModel.resetAllProgress()
                            showDialog = false
                            Toast.makeText(viewModel.getApplication(), "Syllabus records reset successfully.", Toast.LENGTH_SHORT).show()
                        }
                    ) {
                        Text(text = "YES, RESET", color = Color(0xFFC62828), fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text(text = "CANCEL", color = textColor)
                    }
                },
                containerColor = activeTheme.surface,
                tonalElevation = 6.dp,
                modifier = Modifier.border(1.dp, activeTheme.glassBorder, RoundedCornerShape(28.dp))
            )
        }
    }
}


// =============================================================
// INTERACTIVE TILING VISUALISER (FINITE FIELDS & GAPS)
// =============================================================
@Composable
fun TilingVisualiserUI(fontSizePref: String) {
    val isDark = isSystemInDarkTheme()
    var modulus by remember { mutableStateOf(5) }
    var selectedResidue by remember { mutableStateOf<Int?>(null) }
    var visualizationMode by remember { mutableStateOf("full") } // "full", "inverses", "gcd"

    // Nice visual colors for residues to create the tiling pattern
    val residueColors = remember {
        listOf(
            Color(0xFFE57373), Color(0xFF64B5F6), Color(0xFF81C784), Color(0xFFFFD54F),
            Color(0xFFBA68C8), Color(0xFF4DB6AC), Color(0xFFFF8A65), Color(0xFFA1887F),
            Color(0xFF90A4AE), Color(0xFF9575CD), Color(0xFFFFD180), Color(0xFF80DEEA),
            Color(0xFFC5E1A5), Color(0xFFFFF59D), Color(0xFFF48FB1), Color(0xFFB39DDB),
            Color(0xFF80CBC4), Color(0xFFFFCC80)
        )
    }

    val themeBg = if (isDark) Color(0xFF1E1E2C) else Color(0xFFF5F7FA)
    val themeSurface = if (isDark) Color(0xFF2D2D3F) else Color.White
    val themeBorder = if (isDark) Color(0x33FFFFFF) else Color(0xFFE2E8F0)
    val themeText = if (isDark) Color.White else Color.Black
    val themeSubtext = if (isDark) Color(0xFFA0AEC0) else Color(0xFF718096)
    val themePrimary = if (isDark) Color(0xFF805AD5) else Color(0xFF5A67D8)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .border(1.5.dp, themePrimary, RoundedCornerShape(16.dp))
            .background(themeSurface, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        // Feature Header
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "🎯 Modular Tiling & Finite Fields",
                fontWeight = FontWeight.ExtraBold,
                color = themePrimary,
                fontSize = getScaledSp(14, fontSizePref)
            )
            Spacer(modifier = Modifier.weight(1f))
            Surface(
                color = if (MathUtils.isPrime(modulus.toLong())) Color(0xFFC6F6D5) else Color(0xFFFEEBC8),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.padding(start = 4.dp)
            ) {
                Text(
                    text = if (MathUtils.isPrime(modulus.toLong())) "Prime" else "Composite",
                    color = if (MathUtils.isPrime(modulus.toLong())) Color(0xFF22543D) else Color(0xFF744210),
                    fontWeight = FontWeight.Black,
                    fontSize = getScaledSp(9, fontSizePref),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
        }
        
        Spacer(modifier = Modifier.height(6.dp))
        
        Text(
            text = "Explore tiling multiplication patterns. Discover visually why Prime Moduli produce regular, complete residue tables without gaps (Finite Fields) while Composite Moduli create repeating cycles and empty gaps.",
            fontSize = getScaledSp(11, fontSizePref),
            color = themeSubtext,
            lineHeight = 16.sp
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Preset Moduli selection
        Text(
            text = "⚡ PRESETS (Compare Prime vs Composite):",
            fontSize = getScaledSp(10, fontSizePref),
            fontWeight = FontWeight.Bold,
            color = themeText.copy(alpha = 0.7f),
            modifier = Modifier.padding(bottom = 6.dp)
        )
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Primes (No Gaps)",
                    fontSize = getScaledSp(9, fontSizePref),
                    color = Color(0xFF38A169),
                    fontWeight = FontWeight.Bold
                )
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    listOf(3, 5, 7, 11, 13).forEach { p ->
                        val isSelected = modulus == p
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(24.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (isSelected) Color(0xFF38A169) else Color(0xFFE6FFFA))
                                .border(1.dp, Color(0xFF38A169), RoundedCornerShape(6.dp))
                                .clickable { 
                                    modulus = p 
                                    selectedResidue = null
                                }
                        ) {
                            Text(
                                text = p.toString(),
                                fontSize = getScaledSp(10, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else Color(0xFF234E52)
                            )
                        }
                    }
                }
            }
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Composites (With Gaps)",
                    fontSize = getScaledSp(9, fontSizePref),
                    color = Color(0xFFDD6B20),
                    fontWeight = FontWeight.Bold
                )
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    listOf(4, 6, 8, 12, 16).forEach { c ->
                        val isSelected = modulus == c
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(24.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (isSelected) Color(0xFFDD6B20) else Color(0xFFFFFAF0))
                                .border(1.dp, Color(0xFFDD6B20), RoundedCornerShape(6.dp))
                                .clickable { 
                                    modulus = c 
                                    selectedResidue = null
                                }
                        ) {
                            Text(
                                text = c.toString(),
                                fontSize = getScaledSp(10, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else Color(0xFF7B341E)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Modulus Adjuster Slider + Value
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Modulus (m): $modulus",
                fontWeight = FontWeight.ExtraBold,
                color = themeText,
                fontSize = getScaledSp(12, fontSizePref)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Button(
                    onClick = { if (modulus > 2) { modulus--; selectedResidue = null } },
                    colors = ButtonDefaults.buttonColors(containerColor = themePrimary),
                    contentPadding = PaddingValues(0.dp),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.size(32.dp)
                ) {
                    Text("-", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
                Button(
                    onClick = { if (modulus < 17) { modulus++; selectedResidue = null } },
                    colors = ButtonDefaults.buttonColors(containerColor = themePrimary),
                    contentPadding = PaddingValues(0.dp),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.size(32.dp)
                ) {
                    Text("+", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }
        
        Slider(
            value = modulus.toFloat(),
            onValueChange = { 
                modulus = it.toInt()
                selectedResidue = null
            },
            valueRange = 2f..17f,
            steps = 14,
            colors = SliderDefaults.colors(
                thumbColor = themePrimary,
                activeTrackColor = themePrimary,
                inactiveTrackColor = themePrimary.copy(alpha = 0.24f)
            ),
            modifier = Modifier.fillMaxWidth().height(32.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Mode selectors
        Text(
            text = "🎨 CHOOSE VISUAL FILTER MODE:",
            fontSize = getScaledSp(10, fontSizePref),
            fontWeight = FontWeight.Bold,
            color = themeText.copy(alpha = 0.7f),
            modifier = Modifier.padding(bottom = 6.dp)
        )
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            val modes = listOf(
                "full" to "Full Residues",
                "inverses" to "Inverses (ax ≡ 1)",
                "gcd" to "GCD / Coprimes"
            )
            modes.forEach { (modeId, label) ->
                val isSelected = visualizationMode == modeId
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .weight(1f)
                        .height(32.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isSelected) themePrimary else themePrimary.copy(alpha = 0.08f))
                        .border(1.dp, if (isSelected) themePrimary else themePrimary.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                        .clickable { 
                            visualizationMode = modeId
                            selectedResidue = null
                        }
                ) {
                    Text(
                        text = label,
                        fontSize = getScaledSp(9, fontSizePref),
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) Color.White else themePrimary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Interactivity Instruction
        Text(
            text = "💡 Tap any cell inside the matrix below to isolate and trace that specific Residue Class!",
            fontSize = getScaledSp(9, fontSizePref),
            color = themePrimary,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Matrix Tiling Grid Visualizer Box
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, themeBorder, RoundedCornerShape(12.dp))
                .background(themeBg, RoundedCornerShape(12.dp))
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Adaptive sizes
                val cellSize = when {
                    modulus <= 5 -> 36.dp
                    modulus <= 8 -> 28.dp
                    modulus <= 12 -> 22.dp
                    else -> 17.dp
                }
                val cellTextSize = when {
                    modulus <= 5 -> 12
                    modulus <= 8 -> 10
                    modulus <= 12 -> 8
                    else -> 6
                }
                
                // Column headers row
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Empty corner cell
                    Box(modifier = Modifier.size(cellSize), contentAlignment = Alignment.Center) {
                        Text(
                            text = "a\\x",
                            fontSize = getScaledSp(cellTextSize - 1, fontSizePref),
                            fontWeight = FontWeight.Bold,
                            color = themeSubtext
                        )
                    }
                    
                    for (x in 0 until modulus) {
                        Box(modifier = Modifier.size(cellSize), contentAlignment = Alignment.Center) {
                            Text(
                                text = x.toString(),
                                fontSize = getScaledSp(cellTextSize, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = themeText
                            )
                        }
                    }
                }

                // Grid rows
                for (a in 0 until modulus) {
                    val gcdVal = MathUtils.gcd(a.toLong(), modulus.toLong())
                    val isCoprimeRow = gcdVal == 1L
                    
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Row header
                        Box(modifier = Modifier.size(cellSize), contentAlignment = Alignment.Center) {
                            Text(
                                text = a.toString(),
                                fontSize = getScaledSp(cellTextSize, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = themeText
                            )
                        }

                        // Grid cells
                        for (x in 0 until modulus) {
                            val residue = ((a * x) % modulus + modulus) % modulus
                            
                            // Cell background coloring logic based on selected mode
                            val baseCellColor = when (visualizationMode) {
                                "inverses" -> {
                                    if (residue == 1) {
                                        Color(0xFFFBBF24) // Amber/Gold inverse
                                    } else {
                                        if (isDark) Color(0xFF2D2D3F) else Color(0xFFEDF2F7)
                                    }
                                }
                                "gcd" -> {
                                    if (isCoprimeRow) {
                                        residueColors[residue % residueColors.size].copy(alpha = 0.85f)
                                    } else {
                                        if (isDark) Color(0xFF3C2424) else Color(0xFFFED7D7) // light red shade for zero-divisor rows
                                    }
                                }
                                else -> {
                                    // "full" mode
                                    residueColors[residue % residueColors.size].copy(alpha = 0.85f)
                                }
                            }

                            // Dimming when residue isolate filter is active
                            val isDimmed = selectedResidue != null && selectedResidue != residue
                            val finalAlpha = if (isDimmed) 0.15f else 1.0f

                            // Glowing border for isolated residue
                            val isIsolated = selectedResidue != null && selectedResidue == residue
                            val borderStroke = when {
                                isIsolated -> BorderStroke(2.dp, if (isDark) Color(0xFFFF007F) else Color(0xFFD500F9))
                                visualizationMode == "inverses" && residue == 1 -> BorderStroke(1.5.dp, Color(0xFFD97706))
                                else -> BorderStroke(0.5.dp, themeBorder)
                            }

                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(cellSize)
                                    .padding(1.dp)
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(baseCellColor.copy(alpha = baseCellColor.alpha * finalAlpha))
                                    .border(borderStroke, RoundedCornerShape(3.dp))
                                    .clickable {
                                        selectedResidue = if (selectedResidue == residue) null else residue
                                    }
                            ) {
                                val textCol = when {
                                    visualizationMode == "inverses" && residue == 1 -> Color(0xFF78350F)
                                    isDimmed -> themeText.copy(alpha = 0.2f)
                                    else -> Color.Black
                                }
                                Text(
                                    text = residue.toString(),
                                    fontSize = getScaledSp(cellTextSize, fontSizePref),
                                    fontWeight = if (residue == 1 || isIsolated) FontWeight.Black else FontWeight.Bold,
                                    color = textCol
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Isolated Residue Indicator
        selectedResidue?.let { res ->
            Surface(
                color = if (isDark) Color(0x33FF007F) else Color(0xFFFFEFF7),
                border = BorderStroke(1.dp, if (isDark) Color(0xFFFF007F) else Color(0xFFF50057)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(residueColors[res % residueColors.size])
                                .border(1.dp, themeBorder, RoundedCornerShape(4.dp))
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Tracing Residue Class [$res]:",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(11, fontSizePref),
                            color = themeText
                        )
                    }
                    Text(
                        text = "CLEAR FILTER",
                        fontWeight = FontWeight.Black,
                        fontSize = getScaledSp(9, fontSizePref),
                        color = if (isDark) Color(0xFFFF4081) else Color(0xFFC2185B),
                        modifier = Modifier.clickable { selectedResidue = null }
                    )
                }
            }
        }

        // Live Concept Analysis Panel
        Surface(
            color = if (isDark) Color(0xFF262638) else Color(0xFFF7FAFC),
            border = BorderStroke(1.dp, themeBorder),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                val isPrime = MathUtils.isPrime(modulus.toLong())
                
                Text(
                    text = if (isPrime) "💎 PRIME MODULUS PROPERTIES" else "⚠️ COMPOSITE MODULUS PROPERTIES",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = getScaledSp(11, fontSizePref),
                    color = if (isPrime) Color(0xFF2F855A) else Color(0xFFC05621)
                )
                
                Spacer(modifier = Modifier.height(6.dp))
                
                Text(
                    text = if (isPrime) {
                        "Because modulus m = $modulus is prime, GCD(a, $modulus) = 1 for ALL non-zero inputs a. Every single row in the tiling grid (except a=0) is a complete permutation. That means every residue from 0 to ${modulus - 1} appears exactly once, leaving ZERO GAPS. Crucially, every row possesses exactly one cell with value 1, meaning every non-zero element possesses a unique modular multiplicative inverse. This regular, gapless system forms a Finite Field, denoted as F_$modulus."
                    } else {
                        val divisors = MathUtils.getFactors(modulus.toLong()).filter { it != 1L && it != modulus.toLong() }.joinToString(", ")
                        val zeroDivisors = (1 until modulus).filter { MathUtils.gcd(it.toLong(), modulus.toLong()) > 1L }.joinToString(", ")
                        "Because modulus m = $modulus is composite, it has divisors {$divisors}. Multipliers like {$zeroDivisors} share common factors with $modulus. They act as zero divisors, generating cyclic repetition and visual GAPS (blank rows where residues like 1 are completely missing!). No modular inverse can exist for these elements, breaking the field structure."
                    },
                    fontSize = getScaledSp(10, fontSizePref),
                    color = themeText.copy(alpha = 0.9f),
                    lineHeight = 15.sp
                )

                Spacer(modifier = Modifier.fillMaxWidth().height(1.dp).background(themeBorder).padding(vertical = 10.dp))

                // Math constants
                Text(
                    text = "• Modulus Factorization: $modulus = ${MathUtils.getPrimeFactorization(modulus.toLong())}",
                    fontSize = getScaledSp(10, fontSizePref),
                    fontWeight = FontWeight.Bold,
                    color = themeText
                )
                Text(
                    text = "• Euler's Totient φ($modulus) = ${MathUtils.eulerTotient(modulus.toLong())} (Total elements with inverses)",
                    fontSize = getScaledSp(10, fontSizePref),
                    fontWeight = FontWeight.Bold,
                    color = themeText
                )
                
                val inversesList = (1 until modulus).filter { MathUtils.gcd(it.toLong(), modulus.toLong()) == 1L }
                val zeroDivList = (1 until modulus).filter { MathUtils.gcd(it.toLong(), modulus.toLong()) > 1L }
                
                Text(
                    text = "• Elements with Inverses: { ${inversesList.joinToString(", ")} }",
                    fontSize = getScaledSp(10, fontSizePref),
                    color = Color(0xFF38A169),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "• Elements without Inverses (Gaps): { ${if (zeroDivList.isEmpty()) "None" else zeroDivList.joinToString(", ")} }",
                    fontSize = getScaledSp(10, fontSizePref),
                    color = if (zeroDivList.isEmpty()) Color(0xFF38A169) else Color(0xFFE53E3E),
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Element-by-Element detailed inverses list
        Text(
            text = "📋 ELEMENT-BY-ELEMENT INVERSES & CYCLES:",
            fontSize = getScaledSp(10, fontSizePref),
            fontWeight = FontWeight.Bold,
            color = themeText.copy(alpha = 0.7f),
            modifier = Modifier.padding(bottom = 6.dp)
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            for (a in 1 until modulus) {
                val gcdVal = MathUtils.gcd(a.toLong(), modulus.toLong())
                val isCoprime = gcdVal == 1L
                val inv = MathUtils.modInverse(a.toLong(), modulus.toLong())
                
                // Calculate residue cycle sequence: multiples a * x mod m
                val sequence = (0 until modulus).map { x -> (a * x) % modulus }
                
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCoprime) {
                            if (isDark) Color(0x1138A169) else Color(0x0C38A169)
                        } else {
                            if (isDark) Color(0x11E53E3E) else Color(0x0CE53E3E)
                        }
                    ),
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (isCoprime) Color(0xFFC6F6D5) else Color(0xFFFED7D7)
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(if (isCoprime) Color(0xFF48BB78) else Color(0xFFF56565))
                                ) {
                                    Text(
                                        text = a.toString(),
                                        color = Color.White,
                                        fontSize = getScaledSp(10, fontSizePref),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "GCD($a, $modulus) = $gcdVal",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(10, fontSizePref),
                                    color = themeText
                                )
                            }
                            
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                if (isCoprime) {
                                    Text(
                                        text = "Inverse: $a⁻¹ ≡ $inv (mod $modulus)",
                                        color = Color(0xFF2F855A),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = getScaledSp(10, fontSizePref)
                                    )
                                } else {
                                    Text(
                                        text = "None (GAP!)",
                                        color = Color(0xFFC53030),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = getScaledSp(10, fontSizePref)
                                    )
                                }
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(6.dp))
                        
                        // Display cyclic residue sequence
                        Text(
                            text = "Residue Cycle: { " + sequence.joinToString(", ") + " }",
                            fontSize = getScaledSp(9, fontSizePref),
                            color = themeText.copy(alpha = 0.8f),
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }
            }
        }
    }
}

