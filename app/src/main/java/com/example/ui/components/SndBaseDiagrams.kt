package com.example.ui.components

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.SndBaseGuide
import com.example.data.SndBasesData
import com.example.data.SndFormationKind
import com.example.ui.theme.BearRed
import com.example.ui.theme.BearRedBright
import com.example.ui.theme.BorderNavy
import com.example.ui.theme.BullGreen
import com.example.ui.theme.BullGreenBright
import com.example.ui.theme.DeepObsidian
import com.example.ui.theme.GridLineDark
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MutedSlateText
import com.example.ui.theme.SlateElevated
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.TradeBlue
import com.example.ui.theme.TradeBlueBright
import kotlin.math.max
import kotlin.math.min

private data class BaseCandle(
    val xFrac: Float,
    val open: Float,
    val high: Float,
    val low: Float,
    val close: Float
)

private fun DrawScope.baseText(
    text: String,
    x: Float,
    y: Float,
    color: Color,
    sizePx: Float = 19f,
    align: Paint.Align = Paint.Align.CENTER
) {
    val p = Paint().apply {
        this.color = color.toArgb()
        textSize = sizePx
        textAlign = align
        isAntiAlias = true
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }
    drawContext.canvas.nativeCanvas.drawText(text, x, y, p)
}

private fun DrawScope.basePill(
    text: String,
    cx: Float,
    cy: Float,
    bg: Color,
    fg: Color,
    sizePx: Float = 16f
) {
    val p = Paint().apply {
        color = fg.toArgb()
        textSize = sizePx
        textAlign = Paint.Align.CENTER
        isAntiAlias = true
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }
    val tw = p.measureText(text)
    val hw = tw / 2f + 10f
    val rh = sizePx + 10f
    drawRoundRect(
        color = bg,
        topLeft = Offset(cx - hw, cy - rh / 2f),
        size = Size(hw * 2f, rh),
        cornerRadius = CornerRadius(9f, 9f)
    )
    drawContext.canvas.nativeCanvas.drawText(text, cx, cy + sizePx * 0.35f, p)
}

private fun DrawScope.baseCandle(c: BaseCandle, bw: Float, border: Color? = null) {
    val w = size.width
    val h = size.height
    val cx = c.xFrac * w
    val isBull = c.close < c.open
    val color = if (isBull) BullGreen else BearRed
    drawLine(color, Offset(cx, c.high * h), Offset(cx, c.low * h), 3f, cap = StrokeCap.Round)
    val top = min(c.open, c.close) * h
    val bottom = max(c.open, c.close) * h
    drawRect(color, Offset(cx - bw / 2f, top), Size(bw, (bottom - top).coerceAtLeast(4f)))
    if (border != null) {
        drawRect(
            border,
            Offset(cx - bw / 2f - 2f, top - 2f),
            Size(bw + 4f, (bottom - top).coerceAtLeast(4f) + 4f),
            style = Stroke(2.2f)
        )
    }
}

@Composable
fun SndBaseCandleDiagram(
    kind: SndFormationKind,
    height: Dp = 218.dp,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(16.dp))
            .background(DeepObsidian)
            .border(1.dp, BorderNavy, RoundedCornerShape(16.dp))
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(horizontal = 8.dp, vertical = 6.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().height(height - 12.dp)) {
            val w = size.width
            val h = size.height
            val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 5f))
            val bw = (w / 24f).coerceIn(12f, 22f)

            for (i in 1..4) {
                val y = h * i / 5f
                drawLine(GridLineDark, Offset(0f, y), Offset(w, y), 1f)
            }

            when (kind) {
                SndFormationKind.DBR -> {
                    // Zone de Demande : Proximale = 0.62, Distale = 0.80
                    drawRect(BullGreen.copy(alpha = 0.22f), Offset(w * 0.25f, h * 0.62f), Size(w * 0.70f, h * 0.18f))
                    drawLine(BullGreenBright, Offset(w * 0.25f, h * 0.62f), Offset(w * 0.95f, h * 0.62f), 2f)
                    drawLine(BearRedBright, Offset(w * 0.25f, h * 0.80f), Offset(w * 0.95f, h * 0.80f), 1.8f, pathEffect = dash)

                    listOf(
                        BaseCandle(0.10f, 0.20f, 0.16f, 0.44f, 0.40f), // Drop 1
                        BaseCandle(0.19f, 0.40f, 0.37f, 0.68f, 0.64f), // Drop 2
                        BaseCandle(0.29f, 0.64f, 0.62f, 0.76f, 0.70f), // Base 1
                        BaseCandle(0.38f, 0.70f, 0.64f, 0.80f, 0.66f), // Base 2 (mèche distale)
                        BaseCandle(0.48f, 0.66f, 0.28f, 0.69f, 0.30f), // Leg-out Rally ERC !
                        BaseCandle(0.57f, 0.30f, 0.16f, 0.34f, 0.18f), // Suite Rally
                        BaseCandle(0.67f, 0.18f, 0.16f, 0.46f, 0.43f), // Retour
                        BaseCandle(0.76f, 0.43f, 0.40f, 0.64f, 0.56f), // 1er Retest Proximale !
                        BaseCandle(0.85f, 0.56f, 0.26f, 0.58f, 0.28f), // Départ
                        BaseCandle(0.93f, 0.28f, 0.08f, 0.30f, 0.10f)  // TP
                    ).forEachIndexed { idx, c ->
                        baseCandle(c, bw, if (idx == 4) BullGreenBright else if (idx == 2 || idx == 3) IceWhite else null)
                    }

                    baseText("DROP", w * 0.14f, h * 0.15f, BearRedBright, 17f)
                    baseText("BASE", w * 0.34f, h * 0.57f, IceWhite, 16f)
                    basePill("RALLY (ERC)", w * 0.52f, h * 0.11f, BullGreen, DeepObsidian, 15f)
                    basePill("ENTRÉE", w * 0.76f, h * 0.71f, TradeBlue, IceWhite, 15f)
                    baseText("SL (Distale)", w * 0.36f, h * 0.91f, BearRedBright, 16f)
                    basePill("TP", w * 0.91f, h * 0.06f, BullGreen, DeepObsidian, 15f)
                }

                SndFormationKind.RBR -> {
                    // Zone de Demande continuation : Proximale = 0.47, Distale = 0.63
                    drawRect(BullGreen.copy(alpha = 0.22f), Offset(w * 0.25f, h * 0.47f), Size(w * 0.70f, h * 0.16f))
                    drawLine(BullGreenBright, Offset(w * 0.25f, h * 0.47f), Offset(w * 0.95f, h * 0.47f), 2f)
                    drawLine(BearRedBright, Offset(w * 0.25f, h * 0.63f), Offset(w * 0.95f, h * 0.63f), 1.8f, pathEffect = dash)

                    listOf(
                        BaseCandle(0.10f, 0.88f, 0.68f, 0.92f, 0.70f), // Rally 1
                        BaseCandle(0.19f, 0.70f, 0.50f, 0.73f, 0.52f), // Rally 2
                        BaseCandle(0.29f, 0.52f, 0.47f, 0.61f, 0.56f), // Base 1
                        BaseCandle(0.38f, 0.56f, 0.49f, 0.63f, 0.52f), // Base 2
                        BaseCandle(0.48f, 0.52f, 0.22f, 0.54f, 0.24f), // Rally ERC !
                        BaseCandle(0.57f, 0.24f, 0.12f, 0.27f, 0.16f), // BOS !
                        BaseCandle(0.67f, 0.16f, 0.14f, 0.36f, 0.34f), // Retour
                        BaseCandle(0.76f, 0.34f, 0.31f, 0.50f, 0.42f), // 1er Retest Proximale !
                        BaseCandle(0.85f, 0.42f, 0.20f, 0.44f, 0.22f), // Reprise
                        BaseCandle(0.93f, 0.22f, 0.06f, 0.24f, 0.08f)  // TP
                    ).forEachIndexed { idx, c ->
                        baseCandle(c, bw, if (idx == 4) BullGreenBright else if (idx == 2 || idx == 3) IceWhite else null)
                    }

                    baseText("RALLY", w * 0.14f, h * 0.45f, BullGreenBright, 17f)
                    baseText("BASE", w * 0.34f, h * 0.42f, IceWhite, 16f)
                    basePill("RALLY (BOS)", w * 0.52f, h * 0.09f, BullGreen, DeepObsidian, 15f)
                    basePill("ENTRÉE", w * 0.76f, h * 0.56f, TradeBlue, IceWhite, 15f)
                    baseText("SL (Distale)", w * 0.36f, h * 0.75f, BearRedBright, 16f)
                    basePill("TP", w * 0.91f, h * 0.06f, BullGreen, DeepObsidian, 15f)
                }

                SndFormationKind.RBD -> {
                    // Zone d'Offre retournement : Distale = 0.18, Proximale = 0.36
                    drawRect(BearRed.copy(alpha = 0.22f), Offset(w * 0.25f, h * 0.18f), Size(w * 0.70f, h * 0.18f))
                    drawLine(BearRedBright, Offset(w * 0.25f, h * 0.36f), Offset(w * 0.95f, h * 0.36f), 2f)
                    drawLine(BearRedBright, Offset(w * 0.25f, h * 0.18f), Offset(w * 0.95f, h * 0.18f), 1.8f, pathEffect = dash)

                    listOf(
                        BaseCandle(0.10f, 0.82f, 0.54f, 0.86f, 0.58f), // Rally 1
                        BaseCandle(0.19f, 0.58f, 0.30f, 0.61f, 0.34f), // Rally 2
                        BaseCandle(0.29f, 0.34f, 0.22f, 0.36f, 0.28f), // Base 1
                        BaseCandle(0.38f, 0.28f, 0.18f, 0.35f, 0.32f), // Base 2 (mèche distale)
                        BaseCandle(0.48f, 0.32f, 0.30f, 0.72f, 0.69f), // Drop ERC !
                        BaseCandle(0.57f, 0.69f, 0.66f, 0.84f, 0.80f), // Suite Drop
                        BaseCandle(0.67f, 0.80f, 0.52f, 0.82f, 0.56f), // Retour
                        BaseCandle(0.76f, 0.56f, 0.34f, 0.59f, 0.44f), // 1er Retest Proximale !
                        BaseCandle(0.85f, 0.44f, 0.41f, 0.72f, 0.68f), // Chute
                        BaseCandle(0.93f, 0.68f, 0.66f, 0.92f, 0.88f)  // TP
                    ).forEachIndexed { idx, c ->
                        baseCandle(c, bw, if (idx == 4) BearRedBright else if (idx == 2 || idx == 3) IceWhite else null)
                    }

                    baseText("RALLY", w * 0.14f, h * 0.92f, BullGreenBright, 17f)
                    baseText("BASE", w * 0.34f, h * 0.44f, IceWhite, 16f)
                    baseText("SL (Distale)", w * 0.38f, h * 0.12f, BearRedBright, 16f)
                    basePill("DROP (ERC)", w * 0.53f, h * 0.91f, BearRed, IceWhite, 15f)
                    basePill("VENTE", w * 0.76f, h * 0.27f, TradeBlue, IceWhite, 15f)
                    basePill("TP", w * 0.91f, h * 0.94f, BullGreen, DeepObsidian, 15f)
                }

                SndFormationKind.DBD -> {
                    // Zone d'Offre continuation : Distale = 0.36, Proximale = 0.52
                    drawRect(BearRed.copy(alpha = 0.22f), Offset(w * 0.25f, h * 0.36f), Size(w * 0.70f, h * 0.16f))
                    drawLine(BearRedBright, Offset(w * 0.25f, h * 0.52f), Offset(w * 0.95f, h * 0.52f), 2f)
                    drawLine(BearRedBright, Offset(w * 0.25f, h * 0.36f), Offset(w * 0.95f, h * 0.36f), 1.8f, pathEffect = dash)

                    listOf(
                        BaseCandle(0.10f, 0.12f, 0.08f, 0.32f, 0.28f), // Drop 1
                        BaseCandle(0.19f, 0.28f, 0.25f, 0.50f, 0.46f), // Drop 2
                        BaseCandle(0.29f, 0.46f, 0.39f, 0.52f, 0.42f), // Base 1
                        BaseCandle(0.38f, 0.42f, 0.36f, 0.51f, 0.48f), // Base 2
                        BaseCandle(0.48f, 0.48f, 0.45f, 0.78f, 0.74f), // Drop ERC !
                        BaseCandle(0.57f, 0.74f, 0.70f, 0.88f, 0.84f), // BOS !
                        BaseCandle(0.67f, 0.84f, 0.62f, 0.86f, 0.66f), // Retour
                        BaseCandle(0.76f, 0.66f, 0.49f, 0.69f, 0.58f), // 1er Retest Proximale !
                        BaseCandle(0.85f, 0.58f, 0.55f, 0.80f, 0.76f), // Reprise baisse
                        BaseCandle(0.93f, 0.76f, 0.74f, 0.94f, 0.91f)  // TP
                    ).forEachIndexed { idx, c ->
                        baseCandle(c, bw, if (idx == 4) BearRedBright else if (idx == 2 || idx == 3) IceWhite else null)
                    }

                    baseText("DROP", w * 0.14f, h * 0.60f, BearRedBright, 17f)
                    baseText("BASE", w * 0.34f, h * 0.60f, IceWhite, 16f)
                    baseText("SL (Distale)", w * 0.36f, h * 0.28f, BearRedBright, 16f)
                    basePill("DROP (BOS)", w * 0.52f, h * 0.93f, BearRed, IceWhite, 15f)
                    basePill("VENTE", w * 0.76f, h * 0.44f, TradeBlue, IceWhite, 15f)
                    basePill("TP", w * 0.91f, h * 0.94f, BullGreen, DeepObsidian, 15f)
                }
            }
        }

        if (onClick != null) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(4.dp)
                    .clip(CircleShape)
                    .background(SlateSurface.copy(alpha = 0.85f))
                    .border(1.dp, BorderNavy, CircleShape)
                    .padding(5.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ZoomIn,
                    contentDescription = "Agrandir le schéma",
                    tint = TradeBlueBright,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
fun SndBaseAnatomyCard(modifier: Modifier = Modifier) {
    TerminalCard(
        modifier = modifier,
        borderColor = BullGreen.copy(alpha = 0.55f)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.Layers, contentDescription = null, tint = BullGreenBright)
                Column {
                    Text("Anatomie d'une zone SND", style = MaterialTheme.typography.titleMedium, color = IceWhite)
                    Text("Savoir tracer exactement la Proximale (Entrée) et la Distale (SL)", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(164.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(DeepObsidian)
                    .border(1.dp, BorderNavy, RoundedCornerShape(14.dp))
                    .padding(8.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxWidth().height(148.dp)) {
                    val w = size.width
                    val h = size.height
                    val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 5f))
                    // Exemple visuel sur un DBR propre
                    drawRect(BullGreen.copy(alpha = 0.22f), Offset(w * 0.26f, h * 0.58f), Size(w * 0.68f, h * 0.22f))
                    drawLine(TradeBlueBright, Offset(w * 0.26f, h * 0.58f), Offset(w * 0.94f, h * 0.58f), 2.4f)
                    drawLine(BearRedBright, Offset(w * 0.26f, h * 0.80f), Offset(w * 0.94f, h * 0.80f), 2.2f, pathEffect = dash)

                    listOf(
                        BaseCandle(0.14f, 0.20f, 0.14f, 0.60f, 0.56f), // Leg-In
                        BaseCandle(0.32f, 0.58f, 0.54f, 0.72f, 0.68f), // Base 1
                        BaseCandle(0.42f, 0.68f, 0.58f, 0.80f, 0.60f), // Base 2
                        BaseCandle(0.55f, 0.60f, 0.16f, 0.62f, 0.18f), // Leg-Out ERC !
                        BaseCandle(0.68f, 0.18f, 0.12f, 0.26f, 0.16f)  // Suite
                    ).forEachIndexed { idx, c ->
                        baseCandle(c, 22f, if (idx == 1 || idx == 2) IceWhite else null)
                    }

                    baseText("1. LEG-IN", w * 0.14f, h * 0.12f, BearRedBright, 16f)
                    baseText("2. BASE", w * 0.37f, h * 0.45f, IceWhite, 16f)
                    basePill("3. LEG-OUT (ERC)", w * 0.62f, h * 0.08f, BullGreen, DeepObsidian, 15f)
                    basePill("PROXIMALE = ENTRÉE", w * 0.78f, h * 0.51f, TradeBlue, IceWhite, 14f)
                    basePill("DISTALE = SL", w * 0.78f, h * 0.90f, BearRed, IceWhite, 14f)
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                SndBasesData.anatomyLegend.forEach { (term, desc) ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("• $term :", style = MaterialTheme.typography.labelSmall, color = TradeBlueBright, fontWeight = FontWeight.Bold)
                        Text(desc, style = MaterialTheme.typography.labelSmall, color = IceWhite, modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun ValidVsFakeBaseDiagram(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Surface(
            color = BearRed.copy(alpha = 0.10f),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, BearRed.copy(alpha = 0.55f)),
            modifier = Modifier.weight(1f)
        ) {
            Column(
                modifier = Modifier.padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    Icon(Icons.Default.Cancel, contentDescription = null, tint = BearRedBright, modifier = Modifier.size(16.dp))
                    Text("FAUSSE BASE", style = MaterialTheme.typography.labelLarge, color = BearRedBright)
                }
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(94.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(DeepObsidian)
                ) {
                    val w = size.width
                    val h = size.height
                    drawRect(BearRed.copy(alpha = 0.16f), Offset(w * 0.08f, h * 0.42f), Size(w * 0.84f, h * 0.24f))
                    // Long range lent déjà retesté
                    baseCandle(BaseCandle(0.16f, 0.46f, 0.40f, 0.62f, 0.56f), 11f)
                    baseCandle(BaseCandle(0.28f, 0.56f, 0.42f, 0.64f, 0.48f), 11f)
                    baseCandle(BaseCandle(0.40f, 0.48f, 0.40f, 0.60f, 0.54f), 11f)
                    baseCandle(BaseCandle(0.52f, 0.54f, 0.44f, 0.64f, 0.46f), 11f)
                    baseCandle(BaseCandle(0.65f, 0.46f, 0.34f, 0.66f, 0.58f), 11f)
                    baseCandle(BaseCandle(0.79f, 0.58f, 0.54f, 0.88f, 0.84f), 11f)
                    baseText("Cassée !", w * 0.76f, h * 0.94f, BearRedBright, 15f)
                }
                Text("Trop de bougies, départ mou, déjà testée.", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
            }
        }

        Surface(
            color = BullGreen.copy(alpha = 0.10f),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, BullGreen.copy(alpha = 0.55f)),
            modifier = Modifier.weight(1f)
        ) {
            Column(
                modifier = Modifier.padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = BullGreenBright, modifier = Modifier.size(16.dp))
                    Text("BASE A+", style = MaterialTheme.typography.labelLarge, color = BullGreenBright)
                }
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(94.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(DeepObsidian)
                ) {
                    val w = size.width
                    val h = size.height
                    drawRect(BullGreen.copy(alpha = 0.22f), Offset(w * 0.24f, h * 0.54f), Size(w * 0.68f, h * 0.24f))
                    baseCandle(BaseCandle(0.14f, 0.22f, 0.16f, 0.56f, 0.52f), 12f)
                    baseCandle(BaseCandle(0.30f, 0.54f, 0.52f, 0.72f, 0.64f), 12f, IceWhite)
                    baseCandle(BaseCandle(0.44f, 0.64f, 0.56f, 0.76f, 0.58f), 12f, IceWhite)
                    baseCandle(BaseCandle(0.58f, 0.58f, 0.18f, 0.60f, 0.20f), 12f, BullGreenBright)
                    baseCandle(BaseCandle(0.74f, 0.20f, 0.18f, 0.56f, 0.44f), 12f)
                    baseCandle(BaseCandle(0.86f, 0.44f, 0.12f, 0.46f, 0.14f), 12f)
                    baseText("1er Retest", w * 0.74f, h * 0.94f, BullGreenBright, 15f)
                }
                Text("1–3 bougies, départ ERC + FVG, vierge.", style = MaterialTheme.typography.labelSmall, color = MutedSlateText)
            }
        }
    }
}

@Composable
fun SndBaseFullscreenDialog(
    guide: SndBaseGuide,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(DeepObsidian.copy(alpha = 0.98f))
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        AccentPill(text = "${guide.zoneKind} • ${guide.patternType}", tone = guide.tone)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(guide.title, style = MaterialTheme.typography.headlineSmall, color = IceWhite)
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(SlateSurface)
                            .border(1.dp, BorderNavy, CircleShape)
                            .testTag("close_snd_dialog_button")
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Fermer le schéma", tint = IceWhite)
                    }
                }

                SndBaseCandleDiagram(kind = guide.kind, height = 272.dp)

                Surface(
                    color = SlateElevated,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = guide.diagramLegend,
                        style = MaterialTheme.typography.labelMedium,
                        color = guide.tone.brightColor(),
                        modifier = Modifier.padding(12.dp)
                    )
                }

                Surface(
                    color = SlateSurface,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, guide.tone.primaryColor().copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("En résumé simple", style = MaterialTheme.typography.titleSmall, color = IceWhite)
                        Text(guide.simpleAnalogy, style = MaterialTheme.typography.bodySmall, color = MutedSlateText)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text("Entrée : ${guide.entryRule}", style = MaterialTheme.typography.bodySmall, color = TradeBlueBright)
                        Text("Stop-Loss : ${guide.stopLossRule}", style = MaterialTheme.typography.bodySmall, color = BearRedBright)
                        Text("Take-Profit : ${guide.takeProfitRule} (R:R ${guide.typicalRr})", style = MaterialTheme.typography.bodySmall, color = BullGreenBright)
                    }
                }
            }
        }
    }
}
