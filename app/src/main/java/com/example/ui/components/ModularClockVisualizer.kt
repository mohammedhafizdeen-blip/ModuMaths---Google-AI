package com.example.ui.components

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.getScaledSp
import com.example.utils.MathUtils
import kotlin.math.cos
import kotlin.math.sin

/**
 * Clock modes representing different cyclic domains to anchor modular arithmetic:
 * 1. CUSTOM_MODULO: Traditional 0..n-1 modulo clock for any n in 2..24.
 * 2. NORMAL_CLOCK: Standard 12-hour wall clock (1..12) showing 12 = 0 mod 12.
 * 3. DAYS_OF_WEEK: 7-day cyclical week (Sun..Sat, Mod 7).
 * 4. MONTHS_OF_YEAR: 12-month cyclical year (Jan..Dec, Mod 12).
 */
enum class ModularClockMode(val title: String, val subtitle: String, val icon: String) {
    CUSTOM_MODULO("Modulo Dial", "Custom n (0..n-1)", "🔢"),
    NORMAL_CLOCK("12-Hour Clock", "Wall Clock (1..12)", "🕒"),
    DAYS_OF_WEEK("Days of Week", "7-Day Cycle (Mod 7)", "📅"),
    MONTHS_OF_YEAR("Months of Year", "12-Month Cycle (Mod 12)", "🗓️")
}

@Composable
fun ModularClockVisualizer(
    initialModulus: Int = 12,
    initialValueA: Long = 17L,
    initialValueB: Long? = null,
    label: String = "Circular Clock Arithmetic Visualizer",
    fontSizePref: String = "Medium",
    allowModeSwitch: Boolean = true,
    initialMode: ModularClockMode = ModularClockMode.CUSTOM_MODULO,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val focusManager = LocalFocusManager.current

    var selectedMode by remember { mutableStateOf(initialMode) }
    var customModulus by remember { mutableIntStateOf(initialModulus.coerceIn(2, 24)) }
    var startOffset by remember { mutableLongStateOf(0L) }
    var advanceValue by remember { mutableLongStateOf(initialValueA) }
    var compareValueB by remember { mutableStateOf(initialValueB) }
    var showNumbersAroundClock by remember { mutableStateOf(true) } // Concentric multi-wrap numbers
    var inputAdvText by remember { mutableStateOf(advanceValue.toString()) }

    // Sync input field when advanceValue changes externally
    LaunchedEffect(advanceValue) {
        inputAdvText = advanceValue.toString()
    }

    // Effective modulus and labels based on selected mode
    val (effectiveModulus, itemsList, zeroIndexed) = when (selectedMode) {
        ModularClockMode.CUSTOM_MODULO -> Triple(
            customModulus,
            (0 until customModulus).map { "$it" },
            true
        )
        ModularClockMode.NORMAL_CLOCK -> Triple(
            12,
            listOf("12", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"),
            false // 12 is at top (index 0), then 1, 2, 3...
        )
        ModularClockMode.DAYS_OF_WEEK -> Triple(
            7,
            listOf("Sun (0)", "Mon (1)", "Tue (2)", "Wed (3)", "Thu (4)", "Fri (5)", "Sat (6)"),
            true
        )
        ModularClockMode.MONTHS_OF_YEAR -> Triple(
            12,
            listOf("Jan (1)", "Feb (2)", "Mar (3)", "Apr (4)", "May (5)", "Jun (6)", "Jul (7)", "Aug (8)", "Sep (9)", "Oct (10)", "Nov (11)", "Dec (12)"),
            false
        )
    }

    val totalVal = startOffset + advanceValue
    val residueA = ((totalVal % effectiveModulus) + effectiveModulus) % effectiveModulus
    val fullWraps = totalVal / effectiveModulus

    val residueB = compareValueB?.let {
        ((it % effectiveModulus) + effectiveModulus) % effectiveModulus
    }

    // Target animation angles (in degrees, 0 deg = top)
    val handAngleA by animateFloatAsState(
        targetValue = (residueA.toFloat() / effectiveModulus.toFloat()) * 360f,
        animationSpec = spring(dampingRatio = 0.7f, stiffness = 300f),
        label = "handA"
    )

    // Palette Colors
    val cardBg = if (isDark) Color(0xFF1E1E2E) else Color(0xFFFAFAFE)
    val cardBorder = if (isDark) Color(0xFF4A4458) else Color(0xFFD0BCFF)
    val primaryColor = if (isDark) Color(0xFFD0BCFF) else Color(0xFF6750A4)
    val accentColor = if (isDark) Color(0xFFFFB787) else Color(0xFFE65100)
    val textColor = if (isDark) Color(0xFFE6E1E5) else Color(0xFF1C1B1F)
    val subtextColor = if (isDark) Color(0xFFCAC4D0) else Color(0xFF49454F)

    Card(
        colors = CardDefaults.cardColors(containerColor = cardBg),
        border = BorderStroke(1.5.dp, cardBorder),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .testTag("modular_clock_visualizer")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header with Icon and Title
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = selectedMode.icon,
                        fontSize = getScaledSp(18, fontSizePref)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = label,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = getScaledSp(13, fontSizePref),
                            color = primaryColor
                        )
                        Text(
                            text = "Modulo n = $effectiveModulus (${selectedMode.subtitle})",
                            fontSize = getScaledSp(10, fontSizePref),
                            color = subtextColor
                        )
                    }
                }

                // Mode indicator badge
                Surface(
                    color = primaryColor.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, primaryColor.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = "Mod $effectiveModulus",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(9, fontSizePref),
                        color = primaryColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Mode Selector Tabs (Switch between Modulo, 12-Hr Clock, Days, Months)
            if (allowModeSwitch) {
                Text(
                    text = "🎯 CHOOSE CLOCK MODEL:",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(10, fontSizePref),
                    color = subtextColor,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 6.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ModularClockMode.values().forEach { mode ->
                        val isSelected = selectedMode == mode
                        val btnBg by animateColorAsState(
                            if (isSelected) primaryColor else primaryColor.copy(alpha = 0.08f),
                            label = "btnBg"
                        )
                        val btnText = if (isSelected) Color.White else primaryColor

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = btnBg,
                            border = BorderStroke(
                                1.dp,
                                if (isSelected) primaryColor else primaryColor.copy(alpha = 0.25f)
                            ),
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { selectedMode = mode }
                                .testTag("clock_mode_${mode.name.lowercase()}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(text = mode.icon, fontSize = 12.sp)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = mode.title,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    fontSize = getScaledSp(10, fontSizePref),
                                    color = btnText
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
            }

            // Custom Modulo Picker if in CUSTOM_MODULO mode
            if (selectedMode == ModularClockMode.CUSTOM_MODULO) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Dial Modulus (n): $customModulus",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(11, fontSizePref),
                        color = textColor
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Button(
                            onClick = { if (customModulus > 2) customModulus-- },
                            colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier
                                .height(28.dp)
                                .width(36.dp)
                                .testTag("modulus_decrement_button")
                        ) {
                            Text("-", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        Button(
                            onClick = { if (customModulus < 24) customModulus++ },
                            colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier
                                .height(28.dp)
                                .width(36.dp)
                                .testTag("modulus_increment_button")
                        ) {
                            Text("+", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Presets:",
                        fontSize = getScaledSp(9, fontSizePref),
                        fontWeight = FontWeight.SemiBold,
                        color = subtextColor
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        listOf(4, 5, 7, 8, 10, 12, 16).forEach { preset ->
                            val isPresetSel = customModulus == preset
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (isPresetSel) primaryColor else primaryColor.copy(alpha = 0.1f))
                                    .border(1.dp, if (isPresetSel) primaryColor else primaryColor.copy(alpha = 0.3f), RoundedCornerShape(6.dp))
                                    .clickable { customModulus = preset }
                            ) {
                                Text(
                                    text = preset.toString(),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(9, fontSizePref),
                                    color = if (isPresetSel) Color.White else primaryColor
                                )
                            }
                        }
                    }
                }

                Slider(
                    value = customModulus.toFloat(),
                    onValueChange = { customModulus = it.toInt() },
                    valueRange = 2f..24f,
                    steps = 21,
                    colors = SliderDefaults.colors(
                        thumbColor = primaryColor,
                        activeTrackColor = primaryColor,
                        inactiveTrackColor = primaryColor.copy(alpha = 0.2f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(30.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))
            }

            // Multi-Wrap "Numbers Around Clock" Toggle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (showNumbersAroundClock) primaryColor.copy(alpha = 0.12f) else Color.Transparent)
                    .border(1.dp, if (showNumbersAroundClock) primaryColor.copy(alpha = 0.4f) else cardBorder, RoundedCornerShape(8.dp))
                    .clickable { showNumbersAroundClock = !showNumbersAroundClock }
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (showNumbersAroundClock) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                        contentDescription = null,
                        tint = if (showNumbersAroundClock) primaryColor else subtextColor,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Show Numbers Written Around Clock (Multi-Wrap Rings)",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (showNumbersAroundClock) primaryColor else textColor
                    )
                }
                Text(
                    text = if (showNumbersAroundClock) "ON" else "OFF",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(9, fontSizePref),
                    color = if (showNumbersAroundClock) primaryColor else subtextColor
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // CLOCK CANVAS DISPLAY WITH DIRECT +/- COUNT BUTTONS
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                // Decrement (-) Button for immediate hands-on dialing
                FilledTonalIconButton(
                    onClick = {
                        if (advanceValue > 0) {
                            advanceValue--
                            inputAdvText = advanceValue.toString()
                        }
                    },
                    modifier = Modifier
                        .size(38.dp)
                        .testTag("clock_canvas_decrement_button")
                ) {
                    Text("-", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = Color(0xFFE91E63))
                }

                Spacer(modifier = Modifier.width(6.dp))

                val canvasSize = if (showNumbersAroundClock) 240.dp else 190.dp
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(canvasSize)
                        .padding(4.dp)
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val center = Offset(size.width / 2f, size.height / 2f)
                        val baseRadius = (size.minDimension / 2f) - (if (showNumbersAroundClock) 42.dp.toPx() else 24.dp.toPx())

                        // Draw outer subtle background glow
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(primaryColor.copy(alpha = 0.08f), Color.Transparent),
                                center = center,
                                radius = baseRadius + 30.dp.toPx()
                            ),
                            radius = baseRadius + 30.dp.toPx(),
                            center = center
                        )

                        // Draw main circular track
                        drawCircle(
                            color = if (isDark) Color(0xFF3B384E) else Color(0xFFE0E0E6),
                            radius = baseRadius,
                            center = center,
                            style = Stroke(width = 3.dp.toPx())
                        )

                        // Draw concentric rings if multi-wrap is enabled
                        if (showNumbersAroundClock) {
                            for (ring in 1..2) {
                                val ringRadius = baseRadius + (ring * 16.dp.toPx())
                                drawCircle(
                                    color = if (isDark) Color(0x336750A4) else Color(0x226750A4),
                                    radius = ringRadius,
                                    center = center,
                                    style = Stroke(width = 1.dp.toPx(), pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))
                                )
                            }
                        }

                        // Paint for tick text labels
                        val textPaint = Paint().apply {
                            color = textColor.toArgb()
                            textSize = 9.5.dp.toPx()
                            textAlign = Paint.Align.CENTER
                            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                            isAntiAlias = true
                        }

                        val ringPaint = Paint().apply {
                            textSize = 7.5.dp.toPx()
                            textAlign = Paint.Align.CENTER
                            typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
                            isAntiAlias = true
                        }

                        // Draw ticks and labels around clock dial
                        for (i in 0 until effectiveModulus) {
                            // Angle in radians: top (12 o'clock) is -pi/2
                            val angleRad = (2.0 * Math.PI * i / effectiveModulus) - (Math.PI / 2.0)
                            val xTick = center.x + (baseRadius * cos(angleRad)).toFloat()
                            val yTick = center.y + (baseRadius * sin(angleRad)).toFloat()

                            val isHandTargetA = (i.toLong() == residueA)
                            val isHandTargetB = (residueB != null && i.toLong() == residueB)

                            // Draw tick mark circle
                            drawCircle(
                                color = when {
                                    isHandTargetA -> Color(0xFFE91E63)
                                    isHandTargetB -> Color(0xFF2196F3)
                                    else -> if (isDark) Color(0xFF938F99) else Color(0xFF79747E)
                                },
                                radius = if (isHandTargetA || isHandTargetB) 5.5.dp.toPx() else 2.5.dp.toPx(),
                                center = Offset(xTick, yTick)
                            )

                            // Highlight halo for active residue
                            if (isHandTargetA) {
                                drawCircle(
                                    color = Color(0xFFE91E63).copy(alpha = 0.25f),
                                    radius = 12.dp.toPx(),
                                    center = Offset(xTick, yTick)
                                )
                            }

                            // Determine primary label string for this tick
                            val labelStr = when (selectedMode) {
                                ModularClockMode.CUSTOM_MODULO -> i.toString()
                                ModularClockMode.NORMAL_CLOCK -> if (i == 0) "12" else i.toString()
                                ModularClockMode.DAYS_OF_WEEK -> listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")[i]
                                ModularClockMode.MONTHS_OF_YEAR -> listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")[i]
                            }

                            // Draw main label (slightly pushed inward or outward)
                            val mainLabelRadius = baseRadius - (if (selectedMode == ModularClockMode.DAYS_OF_WEEK || selectedMode == ModularClockMode.MONTHS_OF_YEAR) 16.dp.toPx() else 14.dp.toPx())
                            val xText = center.x + (mainLabelRadius * cos(angleRad)).toFloat()
                            val yText = center.y + (mainLabelRadius * sin(angleRad)).toFloat()

                            drawIntoCanvas { canvas ->
                                textPaint.color = when {
                                    isHandTargetA -> android.graphics.Color.parseColor("#E91E63")
                                    isHandTargetB -> android.graphics.Color.parseColor("#2196F3")
                                    else -> textColor.toArgb()
                                }
                                textPaint.textSize = when {
                                    effectiveModulus > 16 -> 7.dp.toPx()
                                    selectedMode == ModularClockMode.DAYS_OF_WEEK || selectedMode == ModularClockMode.MONTHS_OF_YEAR -> 7.5.dp.toPx()
                                    else -> 9.5.dp.toPx()
                                }
                                canvas.nativeCanvas.drawText(
                                    labelStr,
                                    xText,
                                    yText + (textPaint.textSize / 3f),
                                    textPaint
                                )
                            }

                            // Draw multi-wrap numbers written in concentric rings around clock
                            if (showNumbersAroundClock) {
                                for (ring in 1..2) {
                                    val ringVal = i + (ring * effectiveModulus)
                                    val ringRadius = baseRadius + (ring * 16.dp.toPx())
                                    val xRing = center.x + (ringRadius * cos(angleRad)).toFloat()
                                    val yRing = center.y + (ringRadius * sin(angleRad)).toFloat()

                                    val isExactNumber = (totalVal == ringVal.toLong())

                                    drawIntoCanvas { canvas ->
                                        ringPaint.color = if (isExactNumber) {
                                            android.graphics.Color.parseColor("#E91E63")
                                        } else {
                                            if (isDark) android.graphics.Color.parseColor("#A09CA8") else android.graphics.Color.parseColor("#6B7280")
                                        }
                                        ringPaint.typeface = if (isExactNumber) Typeface.create(Typeface.DEFAULT, Typeface.BOLD) else Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
                                        canvas.nativeCanvas.drawText(
                                            ringVal.toString(),
                                            xRing,
                                            yRing + (ringPaint.textSize / 3f),
                                            ringPaint
                                        )
                                    }
                                }
                            }
                        }

                        // Draw primary clock hand pointing to residueA
                        val handAngleRad = Math.toRadians((handAngleA - 90.0))
                        val handLength = baseRadius - 16.dp.toPx()
                        val xHand = center.x + (handLength * cos(handAngleRad)).toFloat()
                        val yHand = center.y + (handLength * sin(handAngleRad)).toFloat()

                        drawLine(
                            color = Color(0xFFE91E63),
                            start = center,
                            end = Offset(xHand, yHand),
                            strokeWidth = 3.5.dp.toPx(),
                            cap = StrokeCap.Round
                        )

                        // Draw secondary hand for residueB if present
                        if (residueB != null && residueB != residueA) {
                            val handAngleRadB = (2.0 * Math.PI * residueB / effectiveModulus) - (Math.PI / 2.0)
                            val xHandB = center.x + (handLength * cos(handAngleRadB)).toFloat()
                            val yHandB = center.y + (handLength * sin(handAngleRadB)).toFloat()

                            drawLine(
                                color = Color(0xFF2196F3),
                                start = center,
                                end = Offset(xHandB, yHandB),
                                strokeWidth = 2.5.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                        }

                        // Draw center pivot hub
                        drawCircle(
                            color = Color(0xFFE91E63),
                            radius = 5.dp.toPx(),
                            center = center
                        )
                        drawCircle(
                            color = Color.White,
                            radius = 2.dp.toPx(),
                            center = center
                        )
                    }
                }

                Spacer(modifier = Modifier.width(6.dp))

                // Increment (+) Button for immediate hands-on dialing
                FilledTonalIconButton(
                    onClick = {
                        if (advanceValue < 500) {
                            advanceValue++
                            inputAdvText = advanceValue.toString()
                        }
                    },
                    modifier = Modifier
                        .size(38.dp)
                        .testTag("clock_canvas_increment_button")
                ) {
                    Text("+", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = Color(0xFFE91E63))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Wrap-Around Result Badge
            Surface(
                color = if (isDark) Color(0xFF2A1C30) else Color(0xFFFCE4EC),
                border = BorderStroke(1.dp, Color(0xFFE91E63).copy(alpha = 0.5f)),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    val targetName = when (selectedMode) {
                        ModularClockMode.CUSTOM_MODULO -> "Residue $residueA"
                        ModularClockMode.NORMAL_CLOCK -> "${if (residueA == 0L) 12 else residueA} o'clock"
                        ModularClockMode.DAYS_OF_WEEK -> listOf("Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday")[residueA.toInt()]
                        ModularClockMode.MONTHS_OF_YEAR -> listOf("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December")[residueA.toInt()]
                    }

                    Text(
                        text = "🎯 Hand Lands On: $targetName",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = getScaledSp(12, fontSizePref),
                        color = Color(0xFFC2185B)
                    )

                    Spacer(modifier = Modifier.height(3.dp))

                    Text(
                        text = if (fullWraps > 0) {
                            "🔄 Loops: $fullWraps complete wrap-around cycle${if (fullWraps > 1) "s" else ""} ($fullWraps × $effectiveModulus = ${fullWraps * effectiveModulus}) + $residueA remainder steps"
                        } else {
                            "✨ 0 full wraps (value $totalVal is within the first cycle < $effectiveModulus)"
                        },
                        fontSize = getScaledSp(10, fontSizePref),
                        fontWeight = FontWeight.SemiBold,
                        color = if (isDark) Color(0xFFF48FB1) else Color(0xFF880E4F),
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Interactive Controls for Value & Advances
            Text(
                text = "⚡ VALUE & ADVANCE CONTROLS:",
                fontWeight = FontWeight.Bold,
                fontSize = getScaledSp(10, fontSizePref),
                color = subtextColor,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp)
            )

            // Direct Value Counter Row with - and + buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Value (x): $advanceValue",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(11, fontSizePref),
                    color = textColor
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Button(
                        onClick = {
                            if (advanceValue > 0) {
                                advanceValue--
                                inputAdvText = advanceValue.toString()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE91E63)),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier
                            .height(28.dp)
                            .width(36.dp)
                            .testTag("value_decrement_button")
                    ) {
                        Text("-", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                    Button(
                        onClick = {
                            if (advanceValue < 500) {
                                advanceValue++
                                inputAdvText = advanceValue.toString()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE91E63)),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier
                            .height(28.dp)
                            .width(36.dp)
                            .testTag("value_increment_button")
                    ) {
                        Text("+", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Direct input text field with CLEAR button
            OutlinedTextField(
                value = inputAdvText,
                onValueChange = {
                    inputAdvText = it
                    it.toLongOrNull()?.let { v -> advanceValue = v.coerceIn(0L, 500L) }
                },
                label = { Text("Total Value to Project / Advance on Clock") },
                leadingIcon = { Icon(Icons.Default.Timer, contentDescription = null, tint = primaryColor) },
                trailingIcon = {
                    if (inputAdvText.isNotEmpty()) {
                        IconButton(
                            onClick = {
                                inputAdvText = "0"
                                advanceValue = 0L
                            },
                            modifier = Modifier.testTag("clear_clock_input_button")
                        ) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear", tint = primaryColor)
                        }
                    }
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = primaryColor,
                    unfocusedBorderColor = cardBorder,
                    focusedLabelColor = primaryColor
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("clock_value_input")
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Quick Stepper Buttons (+1, +5, +7, +12, +24, Reset)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                listOf(
                    "-1" to -1L,
                    "+1" to 1L,
                    "+5" to 5L,
                    "+7 (Week)" to 7L,
                    "+12 (Yr/Clock)" to 12L
                ).forEach { (lbl, delta) ->
                    Button(
                        onClick = {
                            advanceValue = (advanceValue + delta).coerceIn(0L, 500L)
                            inputAdvText = advanceValue.toString()
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = primaryColor.copy(alpha = 0.12f)
                        ),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(34.dp)
                    ) {
                        Text(
                            text = lbl,
                            fontSize = getScaledSp(9, fontSizePref),
                            fontWeight = FontWeight.Bold,
                            color = primaryColor
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Pedagogical Division Algorithm Breakdown
            Surface(
                color = if (isDark) Color(0xFF232336) else Color(0xFFF1F5F9),
                border = BorderStroke(1.dp, cardBorder),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.School,
                            contentDescription = null,
                            tint = primaryColor,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Mathematical Proof & Wrap-Around Logic",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(11, fontSizePref),
                            color = primaryColor
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    val formulaExplanation = when (selectedMode) {
                        ModularClockMode.CUSTOM_MODULO -> buildString {
                            append("• Division Algorithm: A = (q × n) + r\n")
                            append("• $totalVal = ($fullWraps × $effectiveModulus) + $residueA\n")
                            append("• Congruence: $totalVal ≡ $residueA (mod $effectiveModulus)\n")
                            append("• Meaning: Advancing $totalVal units wraps $fullWraps times around the dial and stops at position $residueA.")
                        }
                        ModularClockMode.NORMAL_CLOCK -> buildString {
                            val clockHour = if (residueA == 0L) 12 else residueA
                            append("• Why Wall Clocks are Modulo 12:\n")
                            append("  A standard clock only has numbers 1 to 12. Position 12 acts mathematically as 0 (mod 12).\n")
                            append("• Hour Equation: $totalVal hours = ($fullWraps × 12) + $residueA\n")
                            append("• Clock Reading: $clockHour o'clock (${if (fullWraps > 0) "$fullWraps full 12-hr cycle(s) passed" else "within first half-day"})\n")
                            append("• Example: If it is 9 o'clock and you wait 7 hours: 9 + 7 = 16 ≡ 4 o'clock.")
                        }
                        ModularClockMode.DAYS_OF_WEEK -> buildString {
                            val dayName = listOf("Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday")[residueA.toInt()]
                            append("• Why Days of the Week are Modulo 7:\n")
                            append("  A week repeats in a closed cycle of 7 days: Sun(0), Mon(1), Tue(2), Wed(3), Thu(4), Fri(5), Sat(6).\n")
                            append("• Calendar Equation: $totalVal days = ($fullWraps × 7) + $residueA\n")
                            append("• Result: After $totalVal days, $fullWraps full weeks have elapsed and the day is $dayName ($residueA).\n")
                            append("• Takeaway: Adding any multiple of 7 (7, 14, 21, 70...) always leaves the day unchanged!")
                        }
                        ModularClockMode.MONTHS_OF_YEAR -> buildString {
                            val monthName = listOf("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December")[residueA.toInt()]
                            append("• Why the Calendar Year is Modulo 12:\n")
                            append("  The calendar cycle repeats every 12 months (Jan=0 or 1 through Dec=11 or 12).\n")
                            append("• Year Equation: $totalVal months = ($fullWraps × 12) + $residueA\n")
                            append("• Projected Month: $monthName (after $fullWraps full year${if (fullWraps > 1) "s" else ""}).\n")
                            append("• Example: If you start in October (index 9) and advance 5 months: 9 + 5 = 14 ≡ 2 mod 12 (March of the next year!).")
                        }
                    }

                    Text(
                        text = formulaExplanation,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = textColor.copy(alpha = 0.9f),
                        lineHeight = 15.sp,
                        fontFamily = FontFamily.Default
                    )
                }
            }
        }
    }
}
