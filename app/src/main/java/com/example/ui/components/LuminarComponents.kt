package com.example.ui.components

import android.graphics.SurfaceTexture
import android.media.MediaPlayer
import android.net.Uri
import android.view.Surface
import android.view.TextureView
import androidx.annotation.DrawableRes
import androidx.annotation.RawRes
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.CandleProduct
import com.example.domain.model.LuminarCatalog
import com.example.domain.model.formatCop
import com.example.ui.theme.LuminarCream
import com.example.ui.theme.LuminarGold
import com.example.ui.theme.LuminarInk
import com.example.ui.theme.LuminarMutedInk
import com.example.ui.theme.LuminarOrange
import com.example.ui.theme.LuminarSand
import com.example.ui.theme.LuminarViolet
import com.example.ui.theme.LuminarVioletDeep
import com.example.ui.theme.LuminarVioletSoft

/**
 * Official LUMINAR 4-point star isotipo rendered cleanly via Compose Canvas.
 */
@Composable
fun LuminarStarIsotipo(
    color: Color,
    modifier: Modifier = Modifier,
    size: Dp = 20.dp
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f
        val cy = h / 2f
        val path = Path().apply {
            moveTo(cx, 0f)
            cubicTo(cx + w * 0.06f, cy - h * 0.14f, cx + w * 0.14f, cy - h * 0.06f, w, cy)
            cubicTo(cx + w * 0.14f, cy + h * 0.06f, cx + w * 0.06f, cy + h * 0.14f, cx, h)
            cubicTo(cx - w * 0.06f, cy + h * 0.14f, cx - w * 0.14f, cy + h * 0.06f, 0f, cy)
            cubicTo(cx - w * 0.14f, cy - h * 0.06f, cx - w * 0.06f, cy - h * 0.14f, cx, 0f)
            close()
        }
        drawPath(path = path, color = color)
    }
}

@Composable
fun SectionHeader(
    eyebrow: String,
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            LuminarStarIsotipo(color = MaterialTheme.colorScheme.secondary, size = 14.dp)
            Text(
                text = eyebrow.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        if (!subtitle.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun CandleProductCard(
    product: CandleProduct,
    quantityInCart: Int,
    onAddClick: () -> Unit,
    onIncrementClick: () -> Unit,
    onDecrementClick: () -> Unit,
    onDetailsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("candle_card_${product.id.key}"),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.22f)
                    .clickable(onClick = onDetailsClick)
            ) {
                Image(
                    painter = painterResource(id = product.photoRes),
                    contentDescription = "Vela artesanal LUMINAR aroma ${product.name}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                // Net content pill matching exact label spec
                Surface(
                    color = LuminarCream.copy(alpha = 0.94f),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, product.accentColor.copy(alpha = 0.45f)),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                ) {
                    Text(
                        text = "Cont. Neto ${product.netWeight}",
                        style = MaterialTheme.typography.labelSmall,
                        color = LuminarInk,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }

                // Accent star badge top-right
                Surface(
                    color = product.softContainerColor.copy(alpha = 0.95f),
                    shape = CircleShape,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        LuminarStarIsotipo(color = product.accentColor, size = 16.dp)
                    }
                }

                // Presentation video pill bottom-left if available
                if (product.presentationVideoRes != null) {
                    Surface(
                        color = LuminarVioletDeep.copy(alpha = 0.88f),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PlayCircle,
                                contentDescription = null,
                                tint = LuminarGold,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "Ver presentación",
                                style = MaterialTheme.typography.labelSmall,
                                color = LuminarCream
                            )
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = product.name,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = formatCop(product.priceCop),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = product.labelDescription ?: "Vela artesanal · ${LuminarCatalog.DECLARED_INGREDIENTS}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onDetailsClick,
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("view_details_${product.id.key}"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, product.accentColor.copy(alpha = 0.6f)),
                        contentPadding = PaddingValues(horizontal = 12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = null,
                            tint = product.accentColor,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Detalles",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    AnimatedContent(
                        targetState = quantityInCart > 0,
                        label = "cart_button_state",
                        modifier = Modifier.weight(1f)
                    ) { inCart ->
                        if (!inCart) {
                            Button(
                                onClick = onAddClick,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .testTag("add_to_cart_${product.id.key}"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = Color.White
                                ),
                                contentPadding = PaddingValues(horizontal = 12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AddShoppingCart,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Agregar al carrito",
                                    style = MaterialTheme.typography.labelLarge,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        } else {
                            QuantityStepperRow(
                                quantity = quantityInCart,
                                onDecrement = onDecrementClick,
                                onIncrement = onIncrementClick,
                                accentColor = product.accentColor,
                                candleKey = product.id.key
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun QuantityStepperRow(
    quantity: Int,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit,
    accentColor: Color,
    candleKey: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp),
        shape = RoundedCornerShape(14.dp),
        color = LuminarVioletSoft,
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.5f))
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.padding(horizontal = 4.dp)
        ) {
            IconButton(
                onClick = onDecrement,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("decrement_$candleKey")
            ) {
                Icon(
                    imageVector = Icons.Filled.Remove,
                    contentDescription = "Disminuir cantidad",
                    tint = LuminarVioletDeep
                )
            }
            Text(
                text = "$quantity en carrito",
                style = MaterialTheme.typography.labelLarge,
                color = LuminarVioletDeep
            )
            IconButton(
                onClick = onIncrement,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("increment_$candleKey")
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Aumentar cantidad",
                    tint = LuminarVioletDeep
                )
            }
        }
    }
}

@Composable
fun CompleteCollectionPromoCard(
    onAddCollectionClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showEmptyPackaging by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("complete_collection_promo_card"),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            LuminarViolet,
                            LuminarVioletDeep
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        color = LuminarGold,
                        shape = RoundedCornerShape(50)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            LuminarStarIsotipo(color = LuminarVioletDeep, size = 12.dp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "PROMOCIÓN ESPECIAL",
                                style = MaterialTheme.typography.labelSmall,
                                color = LuminarVioletDeep,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Surface(
                        color = LuminarOrange,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "Ahorra ${formatCop(LuminarCatalog.COLLECTION_DISCOUNT_COP)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Colección Completa LUMINAR",
                    style = MaterialTheme.typography.displayMedium,
                    color = LuminarCream
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Presentación oficial de los 5 aromas de 180 g en su empaque expositor: Lavanda y Vainilla, Cítricos, Mar, Flor de Loto y Bosque.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = LuminarCream.copy(alpha = 0.88f)
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Official packaging showcase with toggle between full set and empty tray
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.82f)
                        .clip(RoundedCornerShape(18.dp))
                        .border(1.5.dp, LuminarCream.copy(alpha = 0.35f), RoundedCornerShape(18.dp))
                ) {
                    Image(
                        painter = painterResource(
                            id = if (showEmptyPackaging) {
                                R.drawable.foto_empaque_coleccion_vacio
                            } else {
                                R.drawable.foto_empaque_coleccion_completa
                            }
                        ),
                        contentDescription = if (showEmptyPackaging) {
                            "Empaque expositor oficial de la Colección Completa LUMINAR"
                        } else {
                            "Colección Completa LUMINAR con sus cinco velas en el empaque oficial"
                        },
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = if (!showEmptyPackaging) LuminarGold else Color.White.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .clickable { showEmptyPackaging = false }
                            .testTag("packaging_toggle_full")
                    ) {
                        Text(
                            text = "Con las 5 velas",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (!showEmptyPackaging) LuminarVioletDeep else LuminarCream,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                        )
                    }
                    Surface(
                        color = if (showEmptyPackaging) LuminarGold else Color.White.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .clickable { showEmptyPackaging = true }
                            .testTag("packaging_toggle_box")
                    ) {
                        Text(
                            text = "Ver empaque",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (showEmptyPackaging) LuminarVioletDeep else LuminarCream,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Surface(
                    color = Color.White.copy(alpha = 0.12f),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, LuminarCream.copy(alpha = 0.22f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Precio anterior (5 individuales)",
                                style = MaterialTheme.typography.labelSmall,
                                color = LuminarCream.copy(alpha = 0.78f)
                            )
                            Text(
                                text = formatCop(LuminarCatalog.COLLECTION_REGULAR_PRICE_COP),
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    textDecoration = TextDecoration.LineThrough
                                ),
                                color = LuminarCream.copy(alpha = 0.78f)
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "Precio colección",
                                style = MaterialTheme.typography.labelSmall,
                                color = LuminarGold
                            )
                            Text(
                                text = formatCop(LuminarCatalog.COLLECTION_PROMO_PRICE_COP),
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onAddCollectionClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .testTag("add_collection_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = LuminarGold,
                        contentColor = LuminarVioletDeep
                    )
                ) {
                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Agregar las 5 velas (${formatCop(LuminarCatalog.COLLECTION_PROMO_PRICE_COP)})",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CandleDetailBottomSheet(
    product: CandleProduct,
    quantityInCart: Int,
    onDismiss: () -> Unit,
    onAddToCart: () -> Unit,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    LuminarStarIsotipo(color = product.accentColor, size = 18.dp)
                    Text(
                        text = product.name,
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Cerrar detalle"
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            val videoRes = product.presentationVideoRes
            var showVideoInSheet by remember(product.id) { mutableStateOf(videoRes != null) }

            if (videoRes != null) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp)
                ) {
                    Surface(
                        color = if (showVideoInSheet) LuminarViolet else LuminarSand,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .clickable { showVideoInSheet = true }
                            .testTag("detail_toggle_video")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PlayCircle,
                                contentDescription = null,
                                tint = if (showVideoInSheet) LuminarGold else LuminarInk,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Presentación en video",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (showVideoInSheet) Color.White else LuminarInk
                            )
                        }
                    }
                    Surface(
                        color = if (!showVideoInSheet) LuminarViolet else LuminarSand,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .clickable { showVideoInSheet = false }
                            .testTag("detail_toggle_photo")
                    ) {
                        Text(
                            text = "Fotografía",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (!showVideoInSheet) Color.White else LuminarInk,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            if (videoRes != null && showVideoInSheet) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    val isPortrait = product.presentationVideoAspectRatio < 1f
                    LuminarVideoPlayer(
                        videoRes = videoRes,
                        posterRes = product.photoRes,
                        contentDescription = "Presentación oficial en video de la vela LUMINAR ${product.name}",
                        startMuted = false,
                        modifier = Modifier
                            .then(
                                if (isPortrait) Modifier.widthIn(max = 260.dp) else Modifier.fillMaxWidth()
                            )
                            .aspectRatio(product.presentationVideoAspectRatio)
                    )
                }
            } else {
                ClippedPhotoCard(product = product)
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = formatCop(product.priceCop),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                AssistChip(
                    onClick = {},
                    enabled = false,
                    label = { Text("Cont. Neto ${product.netWeight}") },
                    colors = AssistChipDefaults.assistChipColors(
                        disabledContainerColor = product.softContainerColor,
                        disabledLabelColor = LuminarInk
                    )
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Descripción del aroma",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = product.labelDescription
                    ?: "Espacio preparado para la descripción oficial de este aroma (pendiente de confirmación por LUMINAR).",
                style = MaterialTheme.typography.bodyMedium,
                color = if (product.labelDescription != null) {
                    MaterialTheme.colorScheme.onSurface
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Surface(
                color = LuminarSand.copy(alpha = 0.55f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Ingredientes y cuidados",
                        style = MaterialTheme.typography.titleSmall,
                        color = LuminarInk
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Ingredientes: ${LuminarCatalog.DECLARED_INGREDIENTS}",
                        style = MaterialTheme.typography.bodySmall,
                        color = LuminarInk
                    )
                    Text(
                        text = "Elaborado por: ${LuminarCatalog.ORIGIN_LABEL}",
                        style = MaterialTheme.typography.bodySmall,
                        color = LuminarMutedInk
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Tarjeta de uso y cuidado incluida:",
                        style = MaterialTheme.typography.labelLarge,
                        color = LuminarInk
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Image(
                        painter = painterResource(id = product.careCardRes),
                        contentDescription = "Tarjeta de uso y cuidado ${product.name}",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .widthIn(max = 160.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Cuidados recomendados:",
                        style = MaterialTheme.typography.labelLarge,
                        color = LuminarInk
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    LuminarCatalog.careInstructionsFromLabel.forEach { tip ->
                        Text(
                            text = "• $tip",
                            style = MaterialTheme.typography.bodySmall,
                            color = LuminarInk
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            if (quantityInCart == 0) {
                Button(
                    onClick = onAddToCart,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .testTag("sheet_add_to_cart_${product.id.key}"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Filled.AddShoppingCart, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Agregar al carrito · ${formatCop(product.priceCop)}")
                }
            } else {
                QuantityStepperRow(
                    quantity = quantityInCart,
                    onDecrement = onDecrement,
                    onIncrement = onIncrement,
                    accentColor = product.accentColor,
                    candleKey = "sheet_${product.id.key}"
                )
            }
        }
    }
}

@Composable
private fun ClippedPhotoCard(product: CandleProduct) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(230.dp)
            .clip(RoundedCornerShape(20.dp))
            .border(1.dp, product.accentColor.copy(alpha = 0.4f), RoundedCornerShape(20.dp))
    ) {
        Image(
            painter = painterResource(id = product.photoRes),
            contentDescription = "Fotografía original de vela LUMINAR ${product.name}",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun LuminarFeedVideoCard(
    videoKey: String,
    activeVideoKey: String?,
    onActivate: (String?) -> Unit,
    @RawRes videoRes: Int,
    @DrawableRes posterRes: Int,
    aspectRatio: Float,
    title: String,
    subtitle: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    val isSoundActive = activeVideoKey == videoKey
    val isPortrait = aspectRatio < 1f

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("feed_video_card_$videoKey"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.45f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                LuminarStarIsotipo(color = accentColor, size = 16.dp)
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = LuminarInk
                )
            }
            if (subtitle.isNotBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = LuminarMutedInk
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                val frameModifier = Modifier
                    .then(if (isPortrait) Modifier.widthIn(max = 260.dp) else Modifier.fillMaxWidth())
                    .aspectRatio(aspectRatio)

                LuminarVideoPlayer(
                    videoRes = videoRes,
                    posterRes = posterRes,
                    contentDescription = title,
                    startMuted = true,
                    externalMutedState = !isSoundActive,
                    onDirectActivateSound = { onActivate(videoKey) },
                    onDirectMuteSound = { if (isSoundActive) onActivate(null) },
                    modifier = frameModifier.testTag("play_feed_video_$videoKey")
                )
            }
        }
    }
}

@Composable
fun LuminarVideoPlayer(
    @RawRes videoRes: Int,
    @DrawableRes posterRes: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    startMuted: Boolean = true,
    externalMutedState: Boolean? = null,
    onDirectActivateSound: (() -> Unit)? = null,
    onDirectMuteSound: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val localView = LocalView.current
    var isPlaying by remember(videoRes) { mutableStateOf(true) }
    var isMuted by remember(videoRes) { mutableStateOf(externalMutedState ?: startMuted) }
    var isSurfaceReady by remember(videoRes) { mutableStateOf(false) }
    var wasVisibleInViewport by remember(videoRes) { mutableStateOf(false) }

    val mediaPlayer = remember(videoRes) { MediaPlayer() }

    LaunchedEffect(externalMutedState) {
        if (externalMutedState != null) {
            isMuted = externalMutedState
            val vol = if (externalMutedState) 0f else 1f
            runCatching {
                if (isSurfaceReady) {
                    mediaPlayer.setVolume(vol, vol)
                    if (!externalMutedState && !mediaPlayer.isPlaying) {
                        mediaPlayer.start()
                        isPlaying = true
                    }
                }
            }
        }
    }

    DisposableEffect(videoRes) {
        onDispose {
            runCatching {
                if (mediaPlayer.isPlaying) {
                    mediaPlayer.stop()
                }
                mediaPlayer.release()
            }
        }
    }

    Box(
        modifier = modifier
            .onGloballyPositioned { coordinates ->
                if (!coordinates.isAttached) {
                    if (wasVisibleInViewport && !isMuted) {
                        isMuted = true
                        runCatching { mediaPlayer.setVolume(0f, 0f) }
                        onDirectMuteSound?.invoke()
                    }
                    return@onGloballyPositioned
                }
                val viewWidth = localView.width.toFloat()
                val viewHeight = localView.height.toFloat()
                val bounds = coordinates.boundsInWindow()
                val totalArea = bounds.width * bounds.height
                if (viewWidth > 0f && viewHeight > 0f && totalArea > 0f) {
                    val visibleW = (bounds.right.coerceAtMost(viewWidth) - bounds.left.coerceAtLeast(0f)).coerceAtLeast(0f)
                    val visibleH = (bounds.bottom.coerceAtMost(viewHeight) - bounds.top.coerceAtLeast(0f)).coerceAtLeast(0f)
                    val visibleFraction = (visibleW * visibleH) / totalArea
                    if (visibleFraction >= 0.15f) {
                        wasVisibleInViewport = true
                    } else if (wasVisibleInViewport && !isMuted) {
                        isMuted = true
                        runCatching { mediaPlayer.setVolume(0f, 0f) }
                        onDirectMuteSound?.invoke()
                    }
                }
            }
            .clip(RoundedCornerShape(20.dp))
            .background(Color.Black)
            .border(1.dp, LuminarViolet.copy(alpha = 0.45f), RoundedCornerShape(20.dp))
            .clickable {
                if (isMuted) {
                    isMuted = false
                    onDirectActivateSound?.invoke()
                    runCatching {
                        if (isSurfaceReady) {
                            mediaPlayer.setVolume(1f, 1f)
                            if (!mediaPlayer.isPlaying) {
                                mediaPlayer.start()
                                isPlaying = true
                            }
                        }
                    }
                } else if (isSurfaceReady) {
                    runCatching {
                        if (mediaPlayer.isPlaying) {
                            mediaPlayer.pause()
                            isPlaying = false
                        } else {
                            mediaPlayer.start()
                            isPlaying = true
                        }
                    }
                }
            }
    ) {
        Image(
            painter = painterResource(id = posterRes),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { ctx ->
                TextureView(ctx).apply {
                    surfaceTextureListener = object : TextureView.SurfaceTextureListener {
                        override fun onSurfaceTextureAvailable(
                            surfaceTexture: SurfaceTexture,
                            width: Int,
                            height: Int
                        ) {
                            runCatching {
                                mediaPlayer.reset()
                                val uri = Uri.parse("android.resource://${context.packageName}/$videoRes")
                                mediaPlayer.setDataSource(context, uri)
                                mediaPlayer.setSurface(Surface(surfaceTexture))
                                mediaPlayer.isLooping = true
                                mediaPlayer.setOnPreparedListener { mp ->
                                    val vol = if (isMuted) 0f else 1f
                                    mp.setVolume(vol, vol)
                                    isSurfaceReady = true
                                    if (isPlaying) mp.start()
                                }
                                mediaPlayer.prepareAsync()
                            }
                        }

                        override fun onSurfaceTextureSizeChanged(
                            surfaceTexture: SurfaceTexture,
                            width: Int,
                            height: Int
                        ) = Unit

                        override fun onSurfaceTextureDestroyed(surfaceTexture: SurfaceTexture): Boolean {
                            if (!isMuted) {
                                isMuted = true
                                onDirectMuteSound?.invoke()
                            }
                            runCatching {
                                mediaPlayer.setVolume(0f, 0f)
                                if (mediaPlayer.isPlaying) mediaPlayer.pause()
                                mediaPlayer.setSurface(null)
                            }
                            return true
                        }

                        override fun onSurfaceTextureUpdated(surfaceTexture: SurfaceTexture) = Unit
                    }
                }
            }
        )

        Surface(
            color = if (isMuted) Color.Black.copy(alpha = 0.68f) else LuminarViolet.copy(alpha = 0.9f),
            shape = RoundedCornerShape(50),
            border = BorderStroke(1.dp, if (isMuted) LuminarCream.copy(alpha = 0.35f) else LuminarGold),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(10.dp)
                .clickable {
                    if (isMuted) {
                        isMuted = false
                        onDirectActivateSound?.invoke()
                        runCatching {
                            mediaPlayer.setVolume(1f, 1f)
                            if (isSurfaceReady && !mediaPlayer.isPlaying) {
                                mediaPlayer.start()
                                isPlaying = true
                            }
                        }
                    } else {
                        isMuted = true
                        onDirectMuteSound?.invoke()
                        runCatching { mediaPlayer.setVolume(0f, 0f) }
                    }
                }
        ) {
            Text(
                text = if (isMuted) "Sin audio · Toca para escuchar" else "Audio activo",
                style = MaterialTheme.typography.labelSmall,
                color = if (isMuted) LuminarCream else LuminarGold,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
            )
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = Color.Black.copy(alpha = 0.62f),
                shape = CircleShape
            ) {
                IconButton(
                    onClick = {
                        if (!isSurfaceReady) return@IconButton
                        runCatching {
                            if (mediaPlayer.isPlaying) {
                                mediaPlayer.pause()
                                isPlaying = false
                            } else {
                                mediaPlayer.start()
                                isPlaying = true
                            }
                        }
                    },
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("video_play_pause_button")
                ) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                        contentDescription = if (isPlaying) "Pausar video" else "Reproducir video",
                        tint = LuminarCream
                    )
                }
            }

            Surface(
                color = Color.Black.copy(alpha = 0.62f),
                shape = CircleShape
            ) {
                IconButton(
                    onClick = {
                        isMuted = !isMuted
                        if (!isMuted) {
                            onDirectActivateSound?.invoke()
                        } else {
                            onDirectMuteSound?.invoke()
                        }
                        val vol = if (isMuted) 0f else 1f
                        runCatching { mediaPlayer.setVolume(vol, vol) }
                    },
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("video_mute_button")
                ) {
                    Icon(
                        imageVector = if (isMuted) {
                            Icons.AutoMirrored.Filled.VolumeOff
                        } else {
                            Icons.AutoMirrored.Filled.VolumeUp
                        },
                        contentDescription = if (isMuted) "Activar sonido" else "Silenciar video",
                        tint = LuminarCream
                    )
                }
            }
        }
    }
}
