package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.LuminarHandwritingFontFamily
import com.example.ui.theme.LuminarViolet

@Composable
fun DedicationPreviewCard(
    to: String,
    message: String,
    from: String,
    compact: Boolean = false,
    modifier: Modifier = Modifier
) {
    val cleanTo = to.trim()
    val cleanMsg = message.trim()
    val cleanFrom = from.trim()

    val displayTo = if (cleanTo.isNotEmpty()) "Para: $cleanTo" else "Para: [Nombre del destinatario]"
    val displayMsg = if (cleanMsg.isNotEmpty()) message else "[Tu mensaje personalizado aparecerá aquí]"
    val displayFrom = if (cleanFrom.isNotEmpty()) "De: $cleanFrom" else "De: [Tu nombre]"

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .semantics {
                contentDescription = "Vista previa de tarjeta de dedicatoria. $displayTo. $displayMsg. $displayFrom"
            }
            .testTag("dedication_preview_card"),
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.8.dp, Color(0xFF9F82C9)),
        shadowElevation = 5.dp,
        color = Color(0xFFFCF2DF)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = if (compact) 205.dp else 248.dp)
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xFFFCF2DF),
                            Color(0xFFF9E9CC),
                            Color(0xFFF5E0B9)
                        )
                    )
                )
        ) {
            // Botanical corner illustrations and stars inspired by LUMINAR dedication card
            Canvas(
                modifier = Modifier
                    .matchParentSize()
            ) {
                val scale = (size.minDimension / 260f).coerceIn(0.72f, 1.15f)
                drawLavenderSprig(
                    origin = Offset(14f * scale, 96f * scale),
                    scale = scale,
                    flipHorizontal = false
                )
                drawLotusFlower(
                    origin = Offset(10f * scale, size.height - 6f * scale),
                    scale = scale
                )
                drawLavenderSprig(
                    origin = Offset(size.width - 14f * scale, size.height - 8f * scale),
                    scale = scale,
                    flipHorizontal = true
                )

                // Decorative 4-point stars around the side margins
                drawFourPointStar(Offset(26f * scale, size.height * 0.43f), 8.5f * scale, Color(0xFFF5A623))
                drawFourPointStar(Offset(26f * scale, size.height * 0.57f), 6.5f * scale, Color(0xFF8C8CE8))
                drawFourPointStar(Offset(size.width - 30f * scale, size.height * 0.18f), 9.5f * scale, Color(0xFFF678AE))
                drawFourPointStar(Offset(size.width - 20f * scale, size.height * 0.34f), 7f * scale, Color(0xFF946AE8))
                drawFourPointStar(Offset(size.width - 22f * scale, size.height * 0.50f), 7.5f * scale, Color(0xFF67B6EE))
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = if (compact) 34.dp else 44.dp,
                        vertical = if (compact) 18.dp else 22.dp
                    ),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Top lavender divider with golden 4-point star
                Row(
                    modifier = Modifier.fillMaxWidth(0.78f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(2.dp)
                            .background(Color(0xFFA484CE).copy(alpha = 0.72f), RoundedCornerShape(50))
                    )
                    LuminarStarIsotipo(color = Color(0xFFF5A623), size = 20.dp)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(2.dp)
                            .background(Color(0xFFA484CE).copy(alpha = 0.72f), RoundedCornerShape(50))
                    )
                }

                Text(
                    text = displayTo,
                    fontFamily = LuminarHandwritingFontFamily,
                    fontWeight = FontWeight.Normal,
                    fontSize = if (compact) 17.sp else 19.sp,
                    lineHeight = if (compact) 22.sp else 24.sp,
                    color = LuminarViolet.copy(alpha = if (cleanTo.isNotEmpty()) 1f else 0.55f),
                    textAlign = TextAlign.Center
                )

                Text(
                    text = displayMsg,
                    fontFamily = LuminarHandwritingFontFamily,
                    fontWeight = FontWeight.Normal,
                    fontSize = if (compact) 19.sp else 22.sp,
                    lineHeight = if (compact) 25.sp else 29.sp,
                    color = LuminarViolet.copy(alpha = if (cleanMsg.isNotEmpty()) 1f else 0.55f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.defaultMinSize(minHeight = if (compact) 48.dp else 64.dp)
                )

                // Bottom lavender divider with hand-drawn heart
                Row(
                    modifier = Modifier.fillMaxWidth(0.78f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(2.dp)
                            .background(Color(0xFFA484CE).copy(alpha = 0.72f), RoundedCornerShape(50))
                    )
                    Canvas(modifier = Modifier.size(20.dp)) {
                        val w = size.width
                        val h = size.height
                        val heartPath = Path().apply {
                            moveTo(w * 0.5f, h * 0.88f)
                            cubicTo(w * 0.5f, h * 0.88f, w * 0.08f, h * 0.58f, w * 0.08f, h * 0.34f)
                            cubicTo(w * 0.08f, h * 0.16f, w * 0.24f, h * 0.08f, w * 0.36f, h * 0.08f)
                            cubicTo(w * 0.44f, h * 0.08f, w * 0.49f, h * 0.16f, w * 0.5f, h * 0.24f)
                            cubicTo(w * 0.51f, h * 0.16f, w * 0.56f, h * 0.08f, w * 0.64f, h * 0.08f)
                            cubicTo(w * 0.76f, h * 0.08f, w * 0.92f, h * 0.16f, w * 0.92f, h * 0.34f)
                            cubicTo(w * 0.92f, h * 0.58f, w * 0.5f, h * 0.88f, w * 0.5f, h * 0.88f)
                            close()
                        }
                        drawPath(
                            path = heartPath,
                            color = LuminarViolet,
                            style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(2.dp)
                            .background(Color(0xFFA484CE).copy(alpha = 0.72f), RoundedCornerShape(50))
                    )
                }

                Text(
                    text = displayFrom,
                    fontFamily = LuminarHandwritingFontFamily,
                    fontWeight = FontWeight.Normal,
                    fontSize = if (compact) 16.sp else 18.sp,
                    lineHeight = if (compact) 21.sp else 23.sp,
                    color = LuminarViolet.copy(alpha = if (cleanFrom.isNotEmpty()) 1f else 0.55f),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(2.dp))
            }
        }
    }
}

private fun DrawScope.drawFourPointStar(center: Offset, radius: Float, color: Color) {
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        cubicTo(center.x + radius * 0.14f, center.y - radius * 0.18f, center.x + radius * 0.18f, center.y - radius * 0.14f, center.x + radius, center.y)
        cubicTo(center.x + radius * 0.18f, center.y + radius * 0.14f, center.x + radius * 0.14f, center.y + radius * 0.18f, center.x, center.y + radius)
        cubicTo(center.x - radius * 0.14f, center.y + radius * 0.18f, center.x - radius * 0.18f, center.y + radius * 0.14f, center.x - radius, center.y)
        cubicTo(center.x - radius * 0.18f, center.y - radius * 0.14f, center.x - radius * 0.14f, center.y - radius * 0.18f, center.x, center.y - radius)
        close()
    }
    drawPath(path, color = color)
}

private fun DrawScope.drawLavenderSprig(origin: Offset, scale: Float, flipHorizontal: Boolean) {
    val dir = if (flipHorizontal) -1f else 1f
    val stemPath = Path().apply {
        moveTo(origin.x, origin.y)
        cubicTo(
            origin.x + 8f * scale * dir,
            origin.y - 32f * scale,
            origin.x + 22f * scale * dir,
            origin.y - 58f * scale,
            origin.x + 48f * scale * dir,
            origin.y - 84f * scale
        )
    }
    drawPath(
        path = stemPath,
        color = Color(0xFF5E7B47),
        style = Stroke(width = 2.2f * scale, cap = StrokeCap.Round)
    )

    val leaf1 = Path().apply {
        moveTo(origin.x + 6f * scale * dir, origin.y - 8f * scale)
        cubicTo(origin.x - 6f * scale * dir, origin.y - 22f * scale, origin.x - 4f * scale * dir, origin.y - 36f * scale, origin.x + 4f * scale * dir, origin.y - 44f * scale)
        cubicTo(origin.x + 12f * scale * dir, origin.y - 32f * scale, origin.x + 12f * scale * dir, origin.y - 18f * scale, origin.x + 6f * scale * dir, origin.y - 8f * scale)
        close()
    }
    drawPath(leaf1, color = Color(0xFF7D9B5B))

    val leaf2 = Path().apply {
        moveTo(origin.x + 12f * scale * dir, origin.y - 12f * scale)
        cubicTo(origin.x + 26f * scale * dir, origin.y - 18f * scale, origin.x + 34f * scale * dir, origin.y - 28f * scale, origin.x + 36f * scale * dir, origin.y - 38f * scale)
        cubicTo(origin.x + 24f * scale * dir, origin.y - 34f * scale, origin.x + 14f * scale * dir, origin.y - 22f * scale, origin.x + 12f * scale * dir, origin.y - 12f * scale)
        close()
    }
    drawPath(leaf2, color = Color(0xFF6F8E50))

    val florets = listOf(
        Triple(18f, -52f, -26f),
        Triple(26f, -62f, -20f),
        Triple(36f, -72f, -15f),
        Triple(45f, -80f, 18f),
        Triple(28f, -48f, 34f),
        Triple(37f, -58f, 36f),
        Triple(46f, -69f, 40f)
    )
    florets.forEachIndexed { idx, (dx, dy, angle) ->
        val center = Offset(origin.x + dx * scale * dir, origin.y + dy * scale)
        val floretColor = if (idx % 2 == 0) Color(0xFF6D4EC2) else Color(0xFF8464D6)
        rotate(degrees = angle * dir, pivot = center) {
            drawOval(
                color = floretColor,
                topLeft = Offset(center.x - 4.2f * scale, center.y - 7.5f * scale),
                size = Size(8.4f * scale, 15f * scale)
            )
        }
    }
}

private fun DrawScope.drawLotusFlower(origin: Offset, scale: Float) {
    val leftLeaf = Path().apply {
        moveTo(origin.x + 28f * scale, origin.y - 10f * scale)
        cubicTo(origin.x + 6f * scale, origin.y - 12f * scale, origin.x - 2f * scale, origin.y - 28f * scale, origin.x + 4f * scale, origin.y - 44f * scale)
        cubicTo(origin.x + 16f * scale, origin.y - 36f * scale, origin.x + 26f * scale, origin.y - 24f * scale, origin.x + 28f * scale, origin.y - 10f * scale)
        close()
    }
    drawPath(leftLeaf, color = Color(0xFF4C6E3B))

    val rightLeaf = Path().apply {
        moveTo(origin.x + 62f * scale, origin.y - 10f * scale)
        cubicTo(origin.x + 82f * scale, origin.y - 12f * scale, origin.x + 92f * scale, origin.y - 24f * scale, origin.x + 90f * scale, origin.y - 38f * scale)
        cubicTo(origin.x + 76f * scale, origin.y - 34f * scale, origin.x + 66f * scale, origin.y - 22f * scale, origin.x + 62f * scale, origin.y - 10f * scale)
        close()
    }
    drawPath(rightLeaf, color = Color(0xFF5B7E47))

    val leftOuterPetal = Path().apply {
        moveTo(origin.x + 42f * scale, origin.y - 10f * scale)
        cubicTo(origin.x + 20f * scale, origin.y - 12f * scale, origin.x + 8f * scale, origin.y - 28f * scale, origin.x + 12f * scale, origin.y - 46f * scale)
        cubicTo(origin.x + 26f * scale, origin.y - 40f * scale, origin.x + 38f * scale, origin.y - 26f * scale, origin.x + 42f * scale, origin.y - 10f * scale)
        close()
    }
    drawPath(leftOuterPetal, color = Color(0xFFF693B1))

    val rightOuterPetal = Path().apply {
        moveTo(origin.x + 52f * scale, origin.y - 10f * scale)
        cubicTo(origin.x + 74f * scale, origin.y - 12f * scale, origin.x + 84f * scale, origin.y - 28f * scale, origin.x + 82f * scale, origin.y - 46f * scale)
        cubicTo(origin.x + 68f * scale, origin.y - 40f * scale, origin.x + 56f * scale, origin.y - 26f * scale, origin.x + 52f * scale, origin.y - 10f * scale)
        close()
    }
    drawPath(rightOuterPetal, color = Color(0xFFF693B1))

    val leftInnerPetal = Path().apply {
        moveTo(origin.x + 46f * scale, origin.y - 10f * scale)
        cubicTo(origin.x + 28f * scale, origin.y - 20f * scale, origin.x + 24f * scale, origin.y - 44f * scale, origin.x + 34f * scale, origin.y - 62f * scale)
        cubicTo(origin.x + 44f * scale, origin.y - 48f * scale, origin.x + 48f * scale, origin.y - 28f * scale, origin.x + 46f * scale, origin.y - 10f * scale)
        close()
    }
    drawPath(leftInnerPetal, color = Color(0xFFFAA9C1))

    val rightInnerPetal = Path().apply {
        moveTo(origin.x + 48f * scale, origin.y - 10f * scale)
        cubicTo(origin.x + 66f * scale, origin.y - 20f * scale, origin.x + 70f * scale, origin.y - 44f * scale, origin.x + 60f * scale, origin.y - 62f * scale)
        cubicTo(origin.x + 50f * scale, origin.y - 48f * scale, origin.x + 46f * scale, origin.y - 28f * scale, origin.x + 48f * scale, origin.y - 10f * scale)
        close()
    }
    drawPath(rightInnerPetal, color = Color(0xFFF99DB8))

    val centerPetal = Path().apply {
        moveTo(origin.x + 47f * scale, origin.y - 10f * scale)
        cubicTo(origin.x + 36f * scale, origin.y - 32f * scale, origin.x + 38f * scale, origin.y - 54f * scale, origin.x + 47f * scale, origin.y - 68f * scale)
        cubicTo(origin.x + 56f * scale, origin.y - 54f * scale, origin.x + 58f * scale, origin.y - 32f * scale, origin.x + 47f * scale, origin.y - 10f * scale)
        close()
    }
    drawPath(centerPetal, color = Color(0xFFFBBBD0))

    drawOval(
        color = Color(0xFFF5C242),
        topLeft = Offset(origin.x + 37f * scale, origin.y - 23f * scale),
        size = Size(20f * scale, 10f * scale)
    )
}
