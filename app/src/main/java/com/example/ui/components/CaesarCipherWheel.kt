package com.example.ui.components

import android.graphics.Paint
import android.graphics.Rect
import android.graphics.Typeface
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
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
 * An interactive, visual dual-ring Caesar Cipher Wheel.
 * Features:
 * - Outer Fixed Stator (Plaintext A-Z, numbered 0-25)
 * - Inner Rotatable Rotor (Ciphertext A-Z)
 * - Touch-and-drag rotation with physics snapping
 * - Quick shift presets (Caesar K=3, ROT-13, ROT-1, etc.)
 * - Letter selection & ray highlighter
 * - Live dynamic phrase encryption / decryption sandbox
 * - Step-by-step automated encoding visualizer
 */
@Composable
fun CaesarCipherWheelVisualizer(
    fontSizePref: String,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val scope = rememberCoroutineScope()

    // Core State
    var shiftKey by remember { mutableIntStateOf(3) }
    var selectedLetter by remember { mutableStateOf('A') }
    var inputMessage by remember { mutableStateOf("SECRET MESSAGE") }
    var isEncryptMode by remember { mutableStateOf(true) }
    var animatedCharIndex by remember { mutableIntStateOf(-1) }
    var isAnimating by remember { mutableStateOf(false) }

    // Drag angle management
    var dragAccumulatedAngle by remember { mutableFloatStateOf(0f) }
    var isDragging by remember { mutableStateOf(false) }

    val anglePerLetter = 360f / 26f // ~13.846 degrees

    // Target rotation angle for inner wheel based on current shiftKey
    val targetAngle = shiftKey * anglePerLetter
    val animatedWheelAngle by animateFloatAsState(
        targetValue = if (isDragging) dragAccumulatedAngle else targetAngle,
        animationSpec = if (isDragging) tween(0) else spring(dampingRatio = 0.75f, stiffness = 400f),
        label = "wheelRotation"
    )

    // Colors
    val primaryAccent = if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100) // Warm Gold / Amber
    val outerRingColor = if (isDark) Color(0xFF1E293B) else Color(0xFFE2E8F0)
    val innerRingColor = if (isDark) Color(0xFF0F172A) else Color(0xFFF1F5F9)
    val statorTextColor = if (isDark) Color(0xFF60A5FA) else Color(0xFF1D4ED8) // Blue for Plaintext
    val rotorTextColor = if (isDark) Color(0xFFF87171) else Color(0xFFDC2626) // Red/Coral for Ciphertext
    val highlightRayColor = if (isDark) Color(0xFFFBBF24) else Color(0xFFD97706)
    val cardBg = if (isDark) Color(0xFF1A1C23) else Color(0xFFFFFFFF)
    val cardBorder = if (isDark) Color(0xFF2E3440) else Color(0xFFE2E8F0)
    val textColor = if (isDark) Color(0xFFE2E8F0) else Color(0xFF1E293B)

    // Current output text computed via shiftKey
    val processedResult = remember(inputMessage, shiftKey, isEncryptMode) {
        if (isEncryptMode) {
            MathUtils.caesarEncrypt(inputMessage, shiftKey)
        } else {
            MathUtils.caesarDecrypt(inputMessage, shiftKey)
        }
    }

    // Selected letter mapped value
    val selectedLetterCode = selectedLetter.uppercaseChar() - 'A'
    val mappedCipherCode = if (isEncryptMode) {
        (selectedLetterCode + shiftKey) % 26
    } else {
        (selectedLetterCode - shiftKey + 26) % 26
    }
    val mappedCipherChar = ('A' + mappedCipherCode)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(cardBg)
            .border(1.5.dp, cardBorder, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header Banner
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = primaryAccent.copy(alpha = 0.15f),
                    modifier = Modifier.size(38.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            tint = primaryAccent,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "Caesar Cipher Wheel",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = getScaledSp(16, fontSizePref),
                        color = textColor
                    )
                    Text(
                        text = "Dual-Ring Mechanical Cryptographic Dial",
                        fontSize = getScaledSp(10, fontSizePref),
                        color = textColor.copy(alpha = 0.65f)
                    )
                }
            }

            // Mode Toggle Switch
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isEncryptMode) primaryAccent.copy(alpha = 0.15f) else Color(0xFF3B82F6).copy(alpha = 0.15f),
                border = BorderStroke(1.dp, if (isEncryptMode) primaryAccent else Color(0xFF3B82F6)),
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { isEncryptMode = !isEncryptMode }
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (isEncryptMode) Icons.Default.Lock else Icons.Default.LockOpen,
                        contentDescription = null,
                        tint = if (isEncryptMode) primaryAccent else Color(0xFF3B82F6),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (isEncryptMode) "ENCRYPT (+K)" else "DECRYPT (-K)",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(10, fontSizePref),
                        color = if (isEncryptMode) primaryAccent else Color(0xFF3B82F6)
                    )
                }
            }
        }

        // Educational Intro Badge
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = if (isDark) Color(0xFF1E293B) else Color(0xFFF8FAFC),
            border = BorderStroke(1.dp, if (isDark) Color(0xFF334155) else Color(0xFFE2E8F0)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = statorTextColor,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Rotate the inner disk to adjust the shift key (K). The outer blue ring represents Plaintext (A=0..Z=25) and the inner red ring represents Ciphertext!",
                    fontSize = getScaledSp(10, fontSizePref),
                    color = textColor.copy(alpha = 0.8f),
                    lineHeight = 14.sp
                )
            }
        }

        // ==========================================
        // INTERACTIVE CAESAR CIPHER WHEEL CANVAS
        // ==========================================
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(if (isDark) Color(0xFF11141A) else Color(0xFFF8FAFC))
                .border(1.dp, cardBorder, RoundedCornerShape(16.dp))
                .testTag("caesar_cipher_wheel_container"),
            contentAlignment = Alignment.Center
        ) {
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
                    .pointerInput(Unit) {
                        detectDragGestures(
                            onDragStart = { offset ->
                                isDragging = true
                                val centerX = size.width / 2f
                                val centerY = size.height / 2f
                                val touchAngleRad = atan2(offset.y - centerY, offset.x - centerX)
                                var touchAngleDeg = touchAngleRad * 180f / PI.toFloat()
                                if (touchAngleDeg < 0) touchAngleDeg += 360f
                                dragAccumulatedAngle = targetAngle
                            },
                            onDrag = { change, dragAmount ->
                                change.consume()
                                val centerX = size.width / 2f
                                val centerY = size.height / 2f
                                val currentPos = change.position
                                val prevPos = currentPos - dragAmount

                                val angle1 = atan2(prevPos.y - centerY, prevPos.x - centerX) * 180f / PI.toFloat()
                                val angle2 = atan2(currentPos.y - centerY, currentPos.x - centerX) * 180f / PI.toFloat()
                                var deltaAngle = angle2 - angle1
                                if (deltaAngle > 180f) deltaAngle -= 360f
                                if (deltaAngle < -180f) deltaAngle += 360f

                                dragAccumulatedAngle = (dragAccumulatedAngle + deltaAngle)
                            },
                            onDragEnd = {
                                isDragging = false
                                // Normalize and snap to nearest discrete key (0..25)
                                var normAngle = dragAccumulatedAngle % 360f
                                if (normAngle < 0) normAngle += 360f
                                val rawKey = (round(normAngle / anglePerLetter).toInt()) % 26
                                shiftKey = rawKey
                                dragAccumulatedAngle = shiftKey * anglePerLetter
                            },
                            onDragCancel = {
                                isDragging = false
                                dragAccumulatedAngle = shiftKey * anglePerLetter
                            }
                        )
                    }
            ) {
                val canvasWidth = size.width
                val canvasHeight = size.height
                val center = Offset(canvasWidth / 2f, canvasHeight / 2f)
                val minDim = min(canvasWidth, canvasHeight)

                val radiusOuterStator = minDim * 0.44f
                val radiusOuterText = minDim * 0.38f
                val radiusInnerRotor = minDim * 0.28f
                val radiusInnerText = minDim * 0.22f
                val radiusCenterHub = minDim * 0.12f

                // 1. Draw Outer Stator Ring (Fixed)
                drawCircle(
                    color = outerRingColor,
                    radius = radiusOuterStator,
                    center = center
                )
                drawCircle(
                    color = cardBorder,
                    radius = radiusOuterStator,
                    center = center,
                    style = Stroke(width = 2.dp.toPx())
                )

                // 2. Draw Highlight Slice / Beam for Selected Letter
                val selIndex = selectedLetterCode
                val selAngleDeg = -90f + selIndex * anglePerLetter
                val selAngleRad = selAngleDeg * PI.toFloat() / 180f

                val beamStartX = center.x + radiusCenterHub * cos(selAngleRad)
                val beamStartY = center.y + radiusCenterHub * sin(selAngleRad)
                val beamEndX = center.x + radiusOuterStator * cos(selAngleRad)
                val beamEndY = center.y + radiusOuterStator * sin(selAngleRad)

                drawLine(
                    color = highlightRayColor.copy(alpha = 0.4f),
                    start = Offset(beamStartX, beamStartY),
                    end = Offset(beamEndX, beamEndY),
                    strokeWidth = 24.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = highlightRayColor,
                    start = Offset(beamStartX, beamStartY),
                    end = Offset(beamEndX, beamEndY),
                    strokeWidth = 3.dp.toPx(),
                    cap = StrokeCap.Round
                )

                // Draw alignment arrow at 12 o'clock (Position 0 / Letter A)
                val arrowTop = center.y - radiusOuterStator - 4.dp.toPx()
                drawLine(
                    color = primaryAccent,
                    start = Offset(center.x, arrowTop),
                    end = Offset(center.x, arrowTop + 8.dp.toPx()),
                    strokeWidth = 3.dp.toPx(),
                    cap = StrokeCap.Round
                )

                // 3. Draw Outer Ring Letters (A-Z, Fixed)
                val outerPaint = Paint().apply {
                    color = statorTextColor.toArgb()
                    textSize = 13.sp.toPx()
                    typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                    textAlign = Paint.Align.CENTER
                    isAntiAlias = true
                }
                val outerIndexPaint = Paint().apply {
                    color = statorTextColor.copy(alpha = 0.6f).toArgb()
                    textSize = 8.sp.toPx()
                    typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
                    textAlign = Paint.Align.CENTER
                    isAntiAlias = true
                }

                drawIntoCanvas { canvas ->
                    for (i in 0 until 26) {
                        val angleDeg = -90f + i * anglePerLetter
                        val angleRad = angleDeg * PI.toFloat() / 180f
                        val char = ('A' + i).toString()
                        val posX = center.x + radiusOuterText * cos(angleRad)
                        val posY = center.y + radiusOuterText * sin(angleRad)

                        // Highlight selected letter text
                        if (i == selIndex) {
                            outerPaint.color = highlightRayColor.toArgb()
                            outerPaint.textSize = 15.sp.toPx()
                        } else {
                            outerPaint.color = statorTextColor.toArgb()
                            outerPaint.textSize = 12.sp.toPx()
                        }

                        val textBounds = Rect()
                        outerPaint.getTextBounds(char, 0, char.length, textBounds)
                        val yOffset = textBounds.height() / 2f
                        canvas.nativeCanvas.drawText(char, posX, posY + yOffset, outerPaint)

                        // Index number (0..25) slightly further out
                        val indexPosX = center.x + (radiusOuterStator - 7.dp.toPx()) * cos(angleRad)
                        val indexPosY = center.y + (radiusOuterStator - 7.dp.toPx()) * sin(angleRad)
                        canvas.nativeCanvas.drawText(i.toString(), indexPosX, indexPosY + 3.dp.toPx(), outerIndexPaint)
                    }
                }

                // 4. Draw Inner Rotor Ring (Rotatable)
                drawCircle(
                    color = innerRingColor,
                    radius = radiusInnerRotor,
                    center = center
                )
                drawCircle(
                    color = primaryAccent.copy(alpha = 0.5f),
                    radius = radiusInnerRotor,
                    center = center,
                    style = Stroke(width = 2.dp.toPx())
                )

                // 5. Draw Inner Ring Letters (Rotated by animatedWheelAngle)
                val innerPaint = Paint().apply {
                    color = rotorTextColor.toArgb()
                    textSize = 11.sp.toPx()
                    typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                    textAlign = Paint.Align.CENTER
                    isAntiAlias = true
                }

                drawIntoCanvas { canvas ->
                    for (j in 0 until 26) {
                        // Angle where letter j is drawn on the inner disk
                        val angleDeg = -90f + j * anglePerLetter - animatedWheelAngle
                        val angleRad = angleDeg * PI.toFloat() / 180f
                        val char = ('A' + j).toString()
                        val posX = center.x + radiusInnerText * cos(angleRad)
                        val posY = center.y + radiusInnerText * sin(angleRad)

                        // Highlight mapped inner char
                        val isMappedChar = (j == mappedCipherCode)
                        if (isMappedChar) {
                            innerPaint.color = highlightRayColor.toArgb()
                            innerPaint.textSize = 13.sp.toPx()
                        } else {
                            innerPaint.color = rotorTextColor.toArgb()
                            innerPaint.textSize = 10.5f.sp.toPx()
                        }

                        val textBounds = Rect()
                        innerPaint.getTextBounds(char, 0, char.length, textBounds)
                        val yOffset = textBounds.height() / 2f
                        canvas.nativeCanvas.drawText(char, posX, posY + yOffset, innerPaint)
                    }
                }

                // 6. Draw Center Rivet / Brass Hub
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(primaryAccent, primaryAccent.copy(alpha = 0.7f), if (isDark) Color(0xFF1E293B) else Color(0xFFCBD5E1)),
                        center = center,
                        radius = radiusCenterHub
                    ),
                    radius = radiusCenterHub,
                    center = center
                )
                drawCircle(
                    color = Color.White.copy(alpha = 0.4f),
                    radius = radiusCenterHub,
                    center = center,
                    style = Stroke(width = 1.5.dp.toPx())
                )

                // Center Hub Text: Key Number
                val hubTitlePaint = Paint().apply {
                    color = Color.White.toArgb()
                    textSize = 12.sp.toPx()
                    typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                    textAlign = Paint.Align.CENTER
                    isAntiAlias = true
                }
                val hubSubPaint = Paint().apply {
                    color = Color.White.copy(alpha = 0.85f).toArgb()
                    textSize = 8.sp.toPx()
                    typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
                    textAlign = Paint.Align.CENTER
                    isAntiAlias = true
                }

                drawIntoCanvas { canvas ->
                    canvas.nativeCanvas.drawText("K = $shiftKey", center.x, center.y - 1.dp.toPx(), hubTitlePaint)
                    canvas.nativeCanvas.drawText("mod 26", center.x, center.y + 11.dp.toPx(), hubSubPaint)
                }
            }

            // Drag Helper Floating Pill at bottom
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = (if (isDark) Color.Black else Color.White).copy(alpha = 0.85f),
                border = BorderStroke(1.dp, cardBorder),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.TouchApp,
                        contentDescription = null,
                        tint = primaryAccent,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Touch & Drag to Rotate Disk",
                        fontSize = getScaledSp(8, fontSizePref),
                        fontWeight = FontWeight.SemiBold,
                        color = textColor.copy(alpha = 0.8f)
                    )
                }
            }
        }

        // ==========================================
        // SHIFT KEY CONTROLLER & STEPPER
        // ==========================================
        Card(
            colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1E2430) else Color(0xFFF1F5F9)),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Shift Key: K = $shiftKey",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(13, fontSizePref),
                            color = primaryAccent
                        )
                        Text(
                            text = "Formula: E(x) = (x + $shiftKey) mod 26",
                            fontSize = getScaledSp(9, fontSizePref),
                            fontFamily = FontFamily.Monospace,
                            color = textColor.copy(alpha = 0.7f)
                        )
                    }

                    // Stepper Buttons
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { shiftKey = (shiftKey - 1 + 26) % 26 },
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(primaryAccent.copy(alpha = 0.15f))
                        ) {
                            Icon(Icons.Default.Remove, contentDescription = "Decrease Shift", tint = primaryAccent, modifier = Modifier.size(16.dp))
                        }

                        Surface(
                            color = if (isDark) Color(0xFF0F172A) else Color.White,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, cardBorder)
                        ) {
                            Text(
                                text = "$shiftKey",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = getScaledSp(13, fontSizePref),
                                color = primaryAccent,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }

                        IconButton(
                            onClick = { shiftKey = (shiftKey + 1) % 26 },
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(primaryAccent.copy(alpha = 0.15f))
                        ) {
                            Icon(Icons.Default.Add, contentDescription = "Increase Shift", tint = primaryAccent, modifier = Modifier.size(16.dp))
                        }
                    }
                }

                // Slider for fine tuning
                Slider(
                    value = shiftKey.toFloat(),
                    onValueChange = { shiftKey = it.roundToInt() },
                    valueRange = 0f..25f,
                    steps = 24,
                    colors = SliderDefaults.colors(
                        thumbColor = primaryAccent,
                        activeTrackColor = primaryAccent,
                        inactiveTrackColor = primaryAccent.copy(alpha = 0.2f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                // Quick Shift Presets
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val presets = listOf(
                        "Caesar (K=3)" to 3,
                        "ROT-13" to 13,
                        "ROT-1" to 1,
                        "ROT-5" to 5,
                        "ROT-7" to 7,
                        "Reset (K=0)" to 0
                    )
                    presets.forEach { (label, keyVal) ->
                        val isSelected = (shiftKey == keyVal)
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isSelected) primaryAccent else (if (isDark) Color(0xFF2A324B) else Color(0xFFE2E8F0)),
                            border = BorderStroke(1.dp, if (isSelected) primaryAccent else cardBorder),
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { shiftKey = keyVal }
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = label,
                                fontSize = getScaledSp(9, fontSizePref),
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else textColor
                            )
                        }
                    }
                }
            }
        }

        // ==========================================
        // LETTER INSPECTOR & MODULAR MATH RAY
        // ==========================================
        Card(
            colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF1E293B) else Color(0xFFF8FAFC)),
            border = BorderStroke(1.5.dp, highlightRayColor.copy(alpha = 0.5f)),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🔍 Single Letter Inspector",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(11, fontSizePref),
                        color = highlightRayColor
                    )
                    Text(
                        text = "Tap letter below to inspect alignment",
                        fontSize = getScaledSp(8, fontSizePref),
                        color = textColor.copy(alpha = 0.6f)
                    )
                }

                // Interactive Alphabet Tap Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    ('A'..'Z').forEach { ch ->
                        val isSel = (ch == selectedLetter)
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = if (isSel) highlightRayColor else (if (isDark) Color(0xFF0F172A) else Color.White),
                            border = BorderStroke(1.dp, if (isSel) highlightRayColor else cardBorder),
                            modifier = Modifier
                                .size(28.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .clickable { selectedLetter = ch }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = ch.toString(),
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = getScaledSp(10, fontSizePref),
                                    color = if (isSel) Color.White else textColor
                                )
                            }
                        }
                    }
                }

                // Step-by-step formula breakdown for selected letter
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (isDark) Color(0xFF0F172A) else Color.White,
                    border = BorderStroke(1.dp, cardBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .padding(10.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Left: Plaintext
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Plaintext",
                                fontSize = getScaledSp(8, fontSizePref),
                                color = statorTextColor,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "$selectedLetter (${selectedLetterCode})",
                                fontSize = getScaledSp(14, fontSizePref),
                                fontWeight = FontWeight.Black,
                                color = statorTextColor
                            )
                        }

                        // Middle: Mathematical Operator
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = if (isEncryptMode) "+ $shiftKey (mod 26)" else "- $shiftKey (mod 26)",
                                fontSize = getScaledSp(10, fontSizePref),
                                fontWeight = FontWeight.ExtraBold,
                                color = highlightRayColor
                            )
                            Text(
                                text = if (isEncryptMode) {
                                    "($selectedLetterCode + $shiftKey) % 26 = $mappedCipherCode"
                                } else {
                                    "($selectedLetterCode - $shiftKey + 26) % 26 = $mappedCipherCode"
                                },
                                fontSize = getScaledSp(9, fontSizePref),
                                fontFamily = FontFamily.Monospace,
                                color = textColor.copy(alpha = 0.75f)
                            )
                        }

                        // Right: Ciphertext
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Ciphertext",
                                fontSize = getScaledSp(8, fontSizePref),
                                color = rotorTextColor,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "$mappedCipherChar (${mappedCipherCode})",
                                fontSize = getScaledSp(14, fontSizePref),
                                fontWeight = FontWeight.Black,
                                color = rotorTextColor
                            )
                        }
                    }
                }
            }
        }

        // ==========================================
        // PHRASE ENCRYPTION & DECRYPTION SANDBOX
        // ==========================================
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "✍️ Live Message Sandbox",
                    fontWeight = FontWeight.Bold,
                    fontSize = getScaledSp(12, fontSizePref),
                    color = textColor
                )

                // Animate stepping button
                Button(
                    onClick = {
                        if (!isAnimating && inputMessage.isNotEmpty()) {
                            isAnimating = true
                            scope.launch {
                                for (idx in inputMessage.indices) {
                                    animatedCharIndex = idx
                                    val ch = inputMessage[idx].uppercaseChar()
                                    if (ch in 'A'..'Z') {
                                        selectedLetter = ch
                                    }
                                    delay(450)
                                }
                                isAnimating = false
                                animatedCharIndex = -1
                            }
                        }
                    },
                    enabled = !isAnimating && inputMessage.isNotEmpty(),
                    colors = ButtonDefaults.buttonColors(containerColor = primaryAccent),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    modifier = Modifier.height(30.dp)
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (isAnimating) "Encoding..." else "Animate Wheel",
                        fontSize = getScaledSp(9, fontSizePref),
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            OutlinedTextField(
                value = inputMessage,
                onValueChange = { inputMessage = it },
                label = { Text("Enter text to ${if (isEncryptMode) "encrypt" else "decrypt"}") },
                trailingIcon = {
                    if (inputMessage.isNotEmpty()) {
                        IconButton(onClick = { inputMessage = "" }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear text", tint = primaryAccent, modifier = Modifier.size(16.dp))
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = primaryAccent,
                    unfocusedBorderColor = cardBorder
                )
            )

            // Preset sample buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                val samples = listOf("VENI VIDI VICI", "HELLO WORLD", "MODULAR MATH", "SECRET CODE")
                samples.forEach { sample ->
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = primaryAccent.copy(alpha = 0.1f),
                        border = BorderStroke(1.dp, primaryAccent.copy(alpha = 0.3f)),
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .clickable { inputMessage = sample }
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = sample,
                            fontSize = getScaledSp(9, fontSizePref),
                            fontWeight = FontWeight.Bold,
                            color = primaryAccent
                        )
                    }
                }
            }

            // Output Card
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isDark) Color(0xFF0F172A) else Color(0xFFF1F5F9),
                border = BorderStroke(1.dp, if (isEncryptMode) rotorTextColor.copy(alpha = 0.5f) else statorTextColor.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isEncryptMode) "🔒 Output Ciphertext:" else "🔓 Output Plaintext:",
                            fontWeight = FontWeight.Bold,
                            fontSize = getScaledSp(10, fontSizePref),
                            color = if (isEncryptMode) rotorTextColor else statorTextColor
                        )
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = (if (isEncryptMode) rotorTextColor else statorTextColor).copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = "Shift $shiftKey",
                                fontWeight = FontWeight.Bold,
                                fontSize = getScaledSp(8, fontSizePref),
                                color = if (isEncryptMode) rotorTextColor else statorTextColor,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = processedResult.ifEmpty { "(No characters)" },
                        fontWeight = FontWeight.Black,
                        fontSize = getScaledSp(15, fontSizePref),
                        fontFamily = FontFamily.Monospace,
                        color = textColor,
                        lineHeight = 20.sp
                    )
                }
            }

            // Character Mapping Stream
            if (inputMessage.isNotEmpty()) {
                Text(
                    text = "Character Transformation Stream:",
                    fontSize = getScaledSp(10, fontSizePref),
                    fontWeight = FontWeight.Bold,
                    color = textColor.copy(alpha = 0.7f)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    inputMessage.forEachIndexed { idx, ch ->
                        val isCharHighlighted = (idx == animatedCharIndex)
                        val isLetter = ch.uppercaseChar() in 'A'..'Z'
                        val outChar = if (isLetter) {
                            val inCode = ch.uppercaseChar() - 'A'
                            val outCode = if (isEncryptMode) (inCode + shiftKey) % 26 else (inCode - shiftKey + 26) % 26
                            ('A' + outCode)
                        } else ch

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isCharHighlighted) highlightRayColor else (if (isDark) Color(0xFF1E293B) else Color.White),
                            border = BorderStroke(1.dp, if (isCharHighlighted) highlightRayColor else cardBorder),
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable {
                                    if (isLetter) selectedLetter = ch.uppercaseChar()
                                }
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = ch.toString(),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = getScaledSp(11, fontSizePref),
                                    color = if (isCharHighlighted) Color.White else statorTextColor
                                )
                                Text(
                                    text = "↓",
                                    fontSize = getScaledSp(8, fontSizePref),
                                    color = if (isCharHighlighted) Color.White.copy(alpha = 0.8f) else textColor.copy(alpha = 0.4f)
                                )
                                Text(
                                    text = outChar.toString(),
                                    fontWeight = FontWeight.Black,
                                    fontSize = getScaledSp(11, fontSizePref),
                                    color = if (isCharHighlighted) Color.White else rotorTextColor
                                )
                            }
                        }
                    }
                }
            }
        }

        // ==========================================
        // ALL 26 SHIFTS MATRIX (BRUTE-FORCE VIEWER)
        // ==========================================
        var showAllShifts by remember { mutableStateOf(false) }

        Surface(
            shape = RoundedCornerShape(12.dp),
            color = if (isDark) Color(0xFF1E293B) else Color(0xFFF1F5F9),
            border = BorderStroke(1.dp, cardBorder),
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .clickable { showAllShifts = !showAllShifts }
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Key,
                        contentDescription = null,
                        tint = primaryAccent,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (showAllShifts) "Hide All 25 Caesar Shifts" else "View All 25 Caesar Shifts (Cryptanalysis)",
                        fontWeight = FontWeight.Bold,
                        fontSize = getScaledSp(11, fontSizePref),
                        color = textColor
                    )
                }
                Icon(
                    imageVector = if (showAllShifts) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = textColor.copy(alpha = 0.6f),
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        AnimatedVisibility(visible = showAllShifts) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (isDark) Color(0xFF0F172A) else Color.White)
                    .border(1.dp, cardBorder, RoundedCornerShape(12.dp))
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Historical Cryptanalysis: An attacker only needs to test 25 shifts to crack any Caesar cipher!",
                    fontSize = getScaledSp(9, fontSizePref),
                    color = textColor.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(4.dp))

                (1..25).forEach { k ->
                    val candidate = MathUtils.caesarEncrypt(inputMessage.ifEmpty { "SAMPLE" }, k)
                    val isCurrent = (k == shiftKey)
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (isCurrent) primaryAccent.copy(alpha = 0.2f) else Color.Transparent,
                        border = if (isCurrent) BorderStroke(1.dp, primaryAccent) else null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(6.dp))
                            .clickable { shiftKey = k }
                            .padding(horizontal = 6.dp, vertical = 3.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "K = %02d:".format(k),
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace,
                                fontSize = getScaledSp(10, fontSizePref),
                                color = if (isCurrent) primaryAccent else textColor.copy(alpha = 0.7f)
                            )
                            Text(
                                text = candidate,
                                fontFamily = FontFamily.Monospace,
                                fontWeight = if (isCurrent) FontWeight.Black else FontWeight.Normal,
                                fontSize = getScaledSp(10, fontSizePref),
                                color = if (isCurrent) primaryAccent else textColor
                            )
                        }
                    }
                }
            }
        }
    }
}
