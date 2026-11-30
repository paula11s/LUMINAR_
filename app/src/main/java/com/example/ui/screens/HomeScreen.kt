package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.domain.model.CandleId
import com.example.domain.model.CandleProduct
import com.example.domain.model.FaqItem
import com.example.domain.model.LuminarCatalog
import com.example.domain.model.StoreConfig
import com.example.ui.components.CandleProductCard
import com.example.ui.components.CompleteCollectionPromoCard
import com.example.ui.components.LuminarFeedVideoCard
import com.example.ui.components.LuminarStarIsotipo
import com.example.ui.components.LuminarVideoPlayer
import com.example.ui.components.SectionHeader
import com.example.ui.theme.LuminarCream
import com.example.ui.theme.LuminarDisplayFontFamily
import com.example.ui.theme.LuminarGold
import com.example.ui.theme.LuminarInk
import com.example.ui.theme.LuminarMutedInk
import com.example.ui.theme.LuminarSand
import com.example.ui.theme.LuminarViolet
import com.example.ui.theme.LuminarVioletDeep
import com.example.ui.theme.LuminarVioletSoft
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    cartQuantities: Map<CandleId, Int>,
    storeConfig: StoreConfig,
    onAddCandle: (CandleId) -> Unit,
    onIncrementCandle: (CandleId) -> Unit,
    onDecrementCandle: (CandleId) -> Unit,
    onAddCollection: () -> Unit,
    onOpenCandleDetail: (CandleProduct) -> Unit,
    onNavigateToCart: () -> Unit,
    onNavigateToConfig: () -> Unit,
    modifier: Modifier = Modifier
) {
    val listState: LazyListState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    var expandedFaqId by remember { mutableStateOf<String?>("pedido") }
    var activeVideoKey by remember { mutableStateOf<String?>(null) }

    // Item index constants in LazyColumn for smooth section jumps
    val idxCollection = 2
    val idxAromas = 4
    val idxPromo = 6
    val idxPhilosophy = 7
    val idxFaq = 8
    val idxCampaigns = 9
    val idxSocial = 10

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val isWide = maxWidth >= 680.dp

        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 960.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Sticky-style Top Section Navigation Strip
            item {
                SectionQuickNavBar(
                    onJumpTo = { targetIdx ->
                        coroutineScope.launch { listState.animateScrollToItem(targetIdx) }
                    },
                    idxCollection = idxCollection,
                    idxAromas = idxAromas,
                    idxPromo = idxPromo,
                    idxPhilosophy = idxPhilosophy,
                    idxFaq = idxFaq,
                    idxCampaigns = idxCampaigns,
                    idxSocial = idxSocial
                )
            }

            // A. Inicio / Hero Banner
            item {
                HeroBannerSection(
                    activeVideoKey = activeVideoKey,
                    onActivateVideo = { key -> activeVideoKey = key },
                    onDiscoverClick = {
                        coroutineScope.launch { listState.animateScrollToItem(idxCollection) }
                    },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // B. Nuestra Colección (Header)
            item {
                SectionHeader(
                    eyebrow = "Nuestra colección",
                    title = "Cinco aromas artesanales",
                    subtitle = "Velas de 180 g en recipiente hexagonal reutilizable · $15.000 COP c/u.",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // B. Nuestra Colección (Product Grid / List)
            item {
                val candles = LuminarCatalog.candles
                if (isWide) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.padding(horizontal = 16.dp)
                    ) {
                        candles.chunked(2).forEach { pair ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                pair.forEach { product ->
                                    CandleProductCard(
                                        product = product,
                                        quantityInCart = cartQuantities[product.id] ?: 0,
                                        onAddClick = { onAddCandle(product.id) },
                                        onIncrementClick = { onIncrementCandle(product.id) },
                                        onDecrementClick = { onDecrementCandle(product.id) },
                                        onDetailsClick = { onOpenCandleDetail(product) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                if (pair.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                } else {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.padding(horizontal = 16.dp)
                    ) {
                        candles.forEach { product ->
                            CandleProductCard(
                                product = product,
                                quantityInCart = cartQuantities[product.id] ?: 0,
                                onAddClick = { onAddCandle(product.id) },
                                onIncrementClick = { onIncrementCandle(product.id) },
                                onDecrementClick = { onDecrementCandle(product.id) },
                                onDetailsClick = { onOpenCandleDetail(product) }
                            )
                        }
                    }
                }
            }

            // C. Conoce Nuestros Aromas (Header)
            item {
                SectionHeader(
                    eyebrow = "Conoce nuestros aromas",
                    title = "Aromas pensados para cada momento",
                    subtitle = "Explora la colección en video y siente la calidez de cada aroma artesanal LUMINAR.",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // C. Conoce Nuestros Aromas (Visual showcase)
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    LuminarFeedVideoCard(
                        videoKey = "coleccion_cinco_aromas",
                        activeVideoKey = activeVideoKey,
                        onActivate = { activeVideoKey = it },
                        videoRes = R.raw.video_presentacion_coleccion,
                        posterRes = R.drawable.foto_hero_coleccion,
                        aspectRatio = 9f / 16f,
                        title = "Presentación de los 5 aromas",
                        subtitle = "Energía (Cítricos) · Calma (Lavanda y Vainilla) · Libertad (Mar) · Equilibrio (Flor de Loto) · Conexión (Bosque).",
                        accentColor = LuminarViolet
                    )

                    val lavanda = LuminarCatalog.byId(CandleId.LAVANDA_Y_VAINILLA)
                    val lavandaVideo = lavanda.presentationVideoRes
                    if (lavandaVideo != null) {
                        LuminarFeedVideoCard(
                            videoKey = "lavanda_presentacion",
                            activeVideoKey = activeVideoKey,
                            onActivate = { activeVideoKey = it },
                            videoRes = lavandaVideo,
                            posterRes = lavanda.photoRes,
                            aspectRatio = lavanda.presentationVideoAspectRatio,
                            title = "Presentación · Lavanda y Vainilla",
                            subtitle = lavanda.labelDescription ?: "",
                            accentColor = lavanda.accentColor
                        )
                    }

                    val mar = LuminarCatalog.byId(CandleId.MAR)
                    val marVideo = mar.presentationVideoRes
                    if (marVideo != null) {
                        LuminarFeedVideoCard(
                            videoKey = "mar_presentacion",
                            activeVideoKey = activeVideoKey,
                            onActivate = { activeVideoKey = it },
                            videoRes = marVideo,
                            posterRes = mar.photoRes,
                            aspectRatio = mar.presentationVideoAspectRatio,
                            title = "Presentación · Mar",
                            subtitle = "Una brisa fresca en tu hogar · Todo cambia, pero su esencia permanece.",
                            accentColor = mar.accentColor
                        )
                    }

                    LuminarCatalog.candles.forEach { product ->
                        AromaShowcaseRowCard(
                            product = product,
                            onClick = { onOpenCandleDetail(product) }
                        )
                    }
                }
            }

            // D. Promoción Especial — Colección Completa
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    SectionHeader(
                        eyebrow = "Promoción especial",
                        title = "Colección completa con ahorro",
                        subtitle = "Las cinco velas individuales suman $75.000 COP. Lleva la colección completa por $70.000 COP."
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    CompleteCollectionPromoCard(
                        onAddCollectionClick = onAddCollection
                    )
                }
            }

            // E. Nuestra Filosofía
            item {
                PhilosophySection(
                    customBrandHistory = storeConfig.brandHistory,
                    activeVideoKey = activeVideoKey,
                    onActivateVideo = { activeVideoKey = it },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // F. Preguntas Frecuentes
            item {
                FaqSection(
                    faqs = LuminarCatalog.faqs,
                    expandedFaqId = expandedFaqId,
                    onToggleFaq = { id ->
                        expandedFaqId = if (expandedFaqId == id) null else id
                    },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // G. Publicidad Estratégica y Campañas
            item {
                StrategicCampaignsSection(
                    onAddCollection = onAddCollection,
                    onOpenCandleDetail = onOpenCandleDetail,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // H. Comunidad y Redes Sociales (No clicable / Informativo)
            item {
                SocialCommunitySection(
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // I. Pie de Página (Footer)
            item {
                LuminarFooterSection(
                    storeConfig = storeConfig,
                    onNavigateToSection = { idx ->
                        coroutineScope.launch { listState.animateScrollToItem(idx) }
                    },
                    onNavigateToCart = onNavigateToCart,
                    onNavigateToConfig = onNavigateToConfig,
                    idxCollection = idxCollection,
                    idxAromas = idxAromas,
                    idxPromo = idxPromo,
                    idxPhilosophy = idxPhilosophy,
                    idxFaq = idxFaq,
                    idxCampaigns = idxCampaigns,
                    idxSocial = idxSocial,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}

@Composable
private fun SectionQuickNavBar(
    onJumpTo: (Int) -> Unit,
    idxCollection: Int,
    idxAromas: Int,
    idxPromo: Int,
    idxPhilosophy: Int,
    idxFaq: Int,
    idxCampaigns: Int,
    idxSocial: Int
) {
    val scrollState = rememberScrollState()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        val sections = listOf(
            "Colección" to idxCollection,
            "Aromas" to idxAromas,
            "Promoción" to idxPromo,
            "Historia" to idxPhilosophy,
            "Preguntas" to idxFaq,
            "Campañas" to idxCampaigns,
            "Redes" to idxSocial
        )
        sections.forEach { (label, idx) ->
            FilterChip(
                selected = false,
                onClick = { onJumpTo(idx) },
                label = { Text(label, style = MaterialTheme.typography.labelMedium) },
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    labelColor = LuminarInk
                ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            )
        }
    }
}

@Composable
private fun HeroBannerSection(
    activeVideoKey: String?,
    onActivateVideo: (String?) -> Unit,
    onDiscoverClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val showHeroVideo = activeVideoKey == "hero_transforma"

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_luminar_brand_icon),
                    contentDescription = "Icono oficial LUMINAR",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
                Column {
                    Text(
                        text = LuminarCatalog.BRAND_NAME,
                        fontFamily = LuminarDisplayFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 28.sp,
                        letterSpacing = 0.5.sp,
                        color = LuminarViolet
                    )
                    Text(
                        text = LuminarCatalog.SLOGAN.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = LuminarMutedInk
                    )
                }
            }

            if (showHeroVideo) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(LuminarVioletDeep.copy(alpha = 0.08f))
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    LuminarVideoPlayer(
                        videoRes = R.raw.video_vela_citricos,
                        posterRes = R.drawable.foto_vela_citricos,
                        contentDescription = "Enciende LUMINAR — Transforma tu espacio",
                        startMuted = true,
                        modifier = Modifier
                            .widthIn(max = 260.dp)
                            .aspectRatio(9f / 16f)
                    )
                }
            } else {
                Image(
                    painter = painterResource(id = R.drawable.banner_luminar_hero),
                    contentDescription = "Banner oficial LUMINAR · Todo cambia, algo permanece · Enciende momentos, transforma espacios",
                    contentScale = ContentScale.FillWidth,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(2560f / 960f)
                        .clickable { onDiscoverClick() }
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = if (!showHeroVideo) LuminarViolet else LuminarSand,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .clickable { onActivateVideo(null) }
                        .testTag("hero_mode_photo")
                ) {
                    Text(
                        text = "Banner colección",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (!showHeroVideo) Color.White else LuminarInk,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Surface(
                    color = if (showHeroVideo) LuminarViolet else LuminarSand,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .clickable { onActivateVideo("hero_transforma") }
                        .testTag("hero_mode_video")
                ) {
                    Text(
                        text = "Video · Transforma tu espacio",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (showHeroVideo) Color.White else LuminarInk,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = onDiscoverClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .testTag("discover_candles_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = LuminarViolet,
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "Descubre los cinco aromas",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null
                    )
                }
            }
        }
    }
}

@Composable
private fun AromaShowcaseRowCard(
    product: CandleProduct,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("aroma_showcase_${product.id.key}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, product.accentColor.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Image(
                painter = painterResource(id = product.photoRes),
                contentDescription = "Fotografía ${product.name}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(88.dp)
                    .clip(RoundedCornerShape(14.dp))
            )

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    LuminarStarIsotipo(color = product.accentColor, size = 14.dp)
                    Text(
                        text = product.name,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = product.labelDescription
                        ?: "Vela artesanal de 180 g · Cera vegetal, fragancia y aceites esenciales.",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (product.labelDescription != null) {
                        MaterialTheme.colorScheme.onSurface
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }
        }
    }
}

@Composable
private fun PhilosophySection(
    customBrandHistory: String,
    activeVideoKey: String?,
    onActivateVideo: (String?) -> Unit,
    modifier: Modifier = Modifier
) {
    val bosque = LuminarCatalog.byId(CandleId.BOSQUE)
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = LuminarSand.copy(alpha = 0.65f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            SectionHeader(
                eyebrow = "Nuestra filosofía",
                title = LuminarCatalog.SLOGAN
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "LUMINAR nace para acompañar tus espacios con calidez, tranquilidad, bienestar, delicadeza y conexión con los pequeños momentos cotidianos.",
                style = MaterialTheme.typography.bodyLarge,
                color = LuminarInk
            )
            Spacer(modifier = Modifier.height(14.dp))
            LuminarFeedVideoCard(
                videoKey = "filosofia_ritual_bosque",
                activeVideoKey = activeVideoKey,
                onActivate = onActivateVideo,
                videoRes = R.raw.video_vela_bosque,
                posterRes = bosque.photoRes,
                aspectRatio = 16f / 9f,
                title = "El ritual de encender LUMINAR",
                subtitle = "Bosque · Cera vegetal de 180 g.",
                accentColor = bosque.accentColor
            )
            Spacer(modifier = Modifier.height(14.dp))
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Dale una nueva vida a tu envase",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Portalápices · Macetas · Joyeros",
                        style = MaterialTheme.typography.labelLarge,
                        color = LuminarInk
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Image(
                        painter = painterResource(id = R.drawable.infografia_segunda_vida),
                        contentDescription = "Infografía LUMINAR: Envases con nueva vida",
                        contentScale = ContentScale.FillWidth,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            LuminarFeedVideoCard(
                videoKey = "segunda_vida_envase",
                activeVideoKey = activeVideoKey,
                onActivate = onActivateVideo,
                videoRes = R.raw.video_segunda_vida,
                posterRes = bosque.photoRes,
                aspectRatio = 9f / 16f,
                title = "Segunda vida del envase LUMINAR",
                subtitle = "¿Y qué pasa cuando se termina una vela LUMINAR? Crea otra historia.",
                accentColor = LuminarViolet
            )
            Spacer(modifier = Modifier.height(14.dp))
            LuminarFeedVideoCard(
                videoKey = "opinion_cliente_bosque",
                activeVideoKey = activeVideoKey,
                onActivate = onActivateVideo,
                videoRes = R.raw.video_opinion_cliente,
                posterRes = bosque.photoRes,
                aspectRatio = 9f / 16f,
                title = "Opiniones reales · Experiencia Bosque",
                subtitle = "\"¡Llegó mi pedido! El diseño hexagonal es hermoso. Queda increíble con mis plantas.\"",
                accentColor = bosque.accentColor
            )
            Spacer(modifier = Modifier.height(12.dp))
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SectionHeader(
                        eyebrow = "LUMINAR · Todo cambia, algo permanece",
                        title = "Nuestra historia"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    val isOfficial = customBrandHistory.isBlank()
                    val paragraphs = if (!isOfficial) {
                        customBrandHistory.split("\n").filter { it.isNotBlank() }
                    } else {
                        LuminarCatalog.officialStoryParagraphs
                    }
                    paragraphs.forEachIndexed { index, paragraph ->
                        val isBold = (isOfficial && (index == 0 || index == paragraphs.lastIndex)) ||
                            paragraph.trim().equals("LUMINAR: todo cambia, algo permanece.", ignoreCase = true)
                        Text(
                            text = paragraph,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal,
                            color = if (isBold && index == paragraphs.lastIndex) LuminarViolet else LuminarInk
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Elaborado por ${LuminarCatalog.ORIGIN_LABEL}",
                        style = MaterialTheme.typography.labelMedium,
                        color = LuminarInk
                    )
                }
            }
        }
    }
}

@Composable
private fun FaqSection(
    faqs: List<FaqItem>,
    expandedFaqId: String?,
    onToggleFaq: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        SectionHeader(
            eyebrow = "Preguntas frecuentes",
            title = "Resolvemos tus dudas",
            subtitle = "Información transparente según los datos confirmados de LUMINAR."
        )
        Spacer(modifier = Modifier.height(14.dp))
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            faqs.forEach { faq ->
                val isExpanded = expandedFaqId == faq.id
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onToggleFaq(faq.id) }
                        .testTag("faq_item_${faq.id}"),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(
                        1.dp,
                        if (isExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 32.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = faq.question,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(
                                imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                contentDescription = if (isExpanded) "Contraer respuesta" else "Expandir respuesta",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        AnimatedVisibility(visible = isExpanded) {
                            Column {
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = faq.answer,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                if (faq.isPendingConfirmation) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Surface(
                                        color = LuminarVioletSoft,
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = "Pendiente de confirmación comercial",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = LuminarVioletDeep,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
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

@Composable
private fun StrategicCampaignsSection(
    onAddCollection: () -> Unit,
    onOpenCandleDetail: (CandleProduct) -> Unit,
    modifier: Modifier = Modifier
) {
    val mar = LuminarCatalog.byId(CandleId.MAR)
    val lavanda = LuminarCatalog.byId(CandleId.LAVANDA_Y_VAINILLA)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("strategic_campaigns_section"),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = LuminarCream),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SectionHeader(
                eyebrow = "Campañas LUMINAR",
                title = "Publicidad e inspiración para cada espacio",
                subtitle = "Piezas editoriales pensadas para acompañar tus momentos de enfoque, calma y celebración."
            )

            StrategicCampaignCard(
                imageRes = R.drawable.post_luminar_cinco_aromas,
                imageDescription = "Campaña LUMINAR: Cinco aromas, cinco experiencias",
                badgeText = "Colección completa · 5 experiencias",
                title = "Cinco aromas, cinco experiencias",
                description = "Lleva los cinco aromas artesanales en su empaque oficial por $70.000 COP y ahorra $5.000 COP.",
                ctaLabel = "Agregar colección · $70.000 COP",
                ctaContainerColor = LuminarGold,
                ctaContentColor = LuminarVioletDeep,
                testTag = "campaign_cta_collection",
                onCtaClick = onAddCollection
            )

            StrategicCampaignCard(
                imageRes = R.drawable.post_luminar_ideas_mar,
                imageDescription = "Campaña LUMINAR Mar: Una luz que acompaña tus ideas",
                badgeText = "Enfoque creativo · Aroma Mar",
                title = "Una luz que acompaña tus ideas",
                description = "Enciende calma en cada momento de estudio, diseño o trabajo. Pequeñas acciones, gran impacto.",
                ctaLabel = "Explorar vela Mar · $15.000 COP",
                ctaContainerColor = mar.accentColor,
                ctaContentColor = Color.White,
                testTag = "campaign_cta_mar",
                onCtaClick = { onOpenCandleDetail(mar) }
            )

            StrategicCampaignCard(
                imageRes = R.drawable.post_luminar_calma_lavanda,
                imageDescription = "Campaña LUMINAR Lavanda y Vainilla: Calma que se queda",
                badgeText = "Ritual nocturno · Lavanda y Vainilla",
                title = "Calma que se queda",
                description = "Una combinación delicada, dulce y reconfortante para encender bienestar al final del día.",
                ctaLabel = "Explorar Lavanda y Vainilla",
                ctaContainerColor = LuminarViolet,
                ctaContentColor = Color.White,
                testTag = "campaign_cta_lavanda",
                onCtaClick = { onOpenCandleDetail(lavanda) }
            )
        }
    }
}

@Composable
private fun StrategicCampaignCard(
    imageRes: Int,
    imageDescription: String,
    badgeText: String,
    title: String,
    description: String,
    ctaLabel: String,
    ctaContainerColor: Color,
    ctaContentColor: Color,
    testTag: String,
    onCtaClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(LuminarSand.copy(alpha = 0.55f))
                    .padding(10.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = imageDescription,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(4f / 5f)
                        .clip(RoundedCornerShape(14.dp))
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    color = LuminarVioletSoft,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = badgeText.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = LuminarVioletDeep,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = LuminarVioletDeep
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = LuminarMutedInk
                )
                Spacer(modifier = Modifier.height(2.dp))
                Button(
                    onClick = onCtaClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag(testTag),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ctaContainerColor,
                        contentColor = ctaContentColor
                    )
                ) {
                    Text(
                        text = ctaLabel,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SocialCommunitySection(
    modifier: Modifier = Modifier
) {
    val channels = remember {
        listOf(
            SocialChannelSpec("Instagram", "@luminar.velas", SocialPlatformKind.INSTAGRAM),
            SocialChannelSpec("Facebook", "LUMINAR Velas Artesanales", SocialPlatformKind.FACEBOOK),
            SocialChannelSpec("TikTok", "@luminar.velas", SocialPlatformKind.TIKTOK),
            SocialChannelSpec("YouTube", "LUMINAR Velas", SocialPlatformKind.YOUTUBE)
        )
    }
    val highlights = remember {
        listOf(
            "Nuevos aromas y colecciones",
            "Promociones y descuentos especiales",
            "Lanzamientos de productos",
            "Ideas para reutilizar tus envases",
            "Mundo de las velas artesanales"
        )
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("social_community_section"),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(1.dp, LuminarViolet.copy(alpha = 0.25f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xFFFFFDF9),
                            Color(0xFFF6EEFA),
                            LuminarCream
                        )
                    )
                )
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                color = LuminarVioletSoft,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, LuminarViolet.copy(alpha = 0.2f))
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    LuminarStarIsotipo(color = LuminarViolet, size = 14.dp)
                    Text(
                        text = "Conecta con LUMINAR",
                        style = MaterialTheme.typography.labelLarge,
                        color = LuminarVioletDeep
                    )
                }
            }

            Text(
                text = "¡Sigamos iluminando juntos!",
                style = MaterialTheme.typography.displayMedium,
                color = LuminarVioletDeep,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Síguenos en nuestras redes sociales y descubre nuevos aromas, lanzamientos, promociones especiales e ideas para darle una nueva vida a tus envases.",
                style = MaterialTheme.typography.bodyMedium,
                color = LuminarMutedInk,
                textAlign = TextAlign.Center
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                channels.forEach { channel ->
                    // Tarjeta puramente informativa (no clicable y sin enlaces externos)
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                        ) {
                            SocialPlatformIcon(kind = channel.kind)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = channel.platform.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = LuminarMutedInk
                                )
                                Text(
                                    text = channel.handle,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = LuminarVioletDeep
                                )
                            }
                        }
                    }
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                highlights.forEach { item ->
                    Surface(
                        color = Color.White.copy(alpha = 0.9f),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Text(
                            text = "✦ $item",
                            style = MaterialTheme.typography.labelMedium,
                            color = LuminarInk,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            Text(
                text = "Canales previstos de LUMINAR · Próximamente activos para compartir novedades y comunidad.",
                style = MaterialTheme.typography.bodySmall,
                color = LuminarMutedInk,
                textAlign = TextAlign.Center
            )
        }
    }
}

private enum class SocialPlatformKind {
    INSTAGRAM,
    FACEBOOK,
    TIKTOK,
    YOUTUBE
}

private data class SocialChannelSpec(
    val platform: String,
    val handle: String,
    val kind: SocialPlatformKind
)

@Composable
private fun SocialPlatformIcon(
    kind: SocialPlatformKind,
    modifier: Modifier = Modifier
) {
    val bgBrush = when (kind) {
        SocialPlatformKind.INSTAGRAM -> Brush.linearGradient(
            colors = listOf(Color(0xFFF58529), Color(0xFFDD2A7B), Color(0xFF8134AF))
        )
        SocialPlatformKind.FACEBOOK -> Brush.linearGradient(
            colors = listOf(Color(0xFF3B5998), Color(0xFF1877F2))
        )
        SocialPlatformKind.TIKTOK -> Brush.linearGradient(
            colors = listOf(Color(0xFF25203A), Color(0xFF111111))
        )
        SocialPlatformKind.YOUTUBE -> Brush.linearGradient(
            colors = listOf(Color(0xFFE62117), Color(0xFFB8140D))
        )
    }

    Box(
        modifier = modifier
            .size(44.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(bgBrush),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(22.dp)) {
            val w = size.width
            val h = size.height
            when (kind) {
                SocialPlatformKind.INSTAGRAM -> {
                    drawRoundRect(
                        color = Color.White,
                        topLeft = Offset(w * 0.12f, h * 0.12f),
                        size = Size(w * 0.76f, h * 0.76f),
                        cornerRadius = CornerRadius(w * 0.22f, h * 0.22f),
                        style = Stroke(width = w * 0.1f)
                    )
                    drawCircle(
                        color = Color.White,
                        radius = w * 0.19f,
                        center = Offset(w * 0.5f, h * 0.5f),
                        style = Stroke(width = w * 0.1f)
                    )
                    drawCircle(
                        color = Color.White,
                        radius = w * 0.06f,
                        center = Offset(w * 0.72f, h * 0.28f)
                    )
                }
                SocialPlatformKind.FACEBOOK -> {
                    val path = Path().apply {
                        moveTo(w * 0.62f, h * 0.88f)
                        lineTo(w * 0.62f, h * 0.54f)
                        lineTo(w * 0.75f, h * 0.54f)
                        lineTo(w * 0.78f, h * 0.38f)
                        lineTo(w * 0.62f, h * 0.38f)
                        lineTo(w * 0.62f, h * 0.29f)
                        cubicTo(w * 0.62f, h * 0.22f, w * 0.66f, h * 0.2f, w * 0.78f, h * 0.2f)
                        lineTo(w * 0.78f, h * 0.08f)
                        cubicTo(w * 0.6f, h * 0.06f, w * 0.45f, h * 0.12f, w * 0.45f, h * 0.28f)
                        lineTo(w * 0.45f, h * 0.38f)
                        lineTo(w * 0.31f, h * 0.38f)
                        lineTo(w * 0.31f, h * 0.54f)
                        lineTo(w * 0.45f, h * 0.54f)
                        lineTo(w * 0.45f, h * 0.88f)
                        close()
                    }
                    drawPath(path = path, color = Color.White)
                }
                SocialPlatformKind.TIKTOK -> {
                    drawCircle(
                        color = Color.White,
                        radius = w * 0.2f,
                        center = Offset(w * 0.38f, h * 0.68f),
                        style = Stroke(width = w * 0.12f)
                    )
                    drawLine(
                        color = Color.White,
                        start = Offset(w * 0.52f, h * 0.68f),
                        end = Offset(w * 0.52f, h * 0.16f),
                        strokeWidth = w * 0.12f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = Color.White,
                        start = Offset(w * 0.52f, h * 0.18f),
                        end = Offset(w * 0.78f, h * 0.32f),
                        strokeWidth = w * 0.12f,
                        cap = StrokeCap.Round
                    )
                }
                SocialPlatformKind.YOUTUBE -> {
                    val path = Path().apply {
                        moveTo(w * 0.34f, h * 0.24f)
                        lineTo(w * 0.78f, h * 0.5f)
                        lineTo(w * 0.34f, h * 0.76f)
                        close()
                    }
                    drawPath(path = path, color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun LuminarFooterSection(
    storeConfig: StoreConfig,
    onNavigateToSection: (Int) -> Unit,
    onNavigateToCart: () -> Unit,
    onNavigateToConfig: () -> Unit,
    idxCollection: Int,
    idxAromas: Int,
    idxPromo: Int,
    idxPhilosophy: Int,
    idxFaq: Int,
    idxCampaigns: Int,
    idxSocial: Int,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = LuminarVioletDeep)
    ) {
        Column(modifier = Modifier.padding(22.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_luminar_brand_icon),
                    contentDescription = "Icono oficial LUMINAR",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                )
                Column {
                    Text(
                        text = LuminarCatalog.BRAND_NAME,
                        fontFamily = LuminarDisplayFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = LuminarCream
                    )
                    Text(
                        text = LuminarCatalog.SLOGAN,
                        style = MaterialTheme.typography.bodySmall,
                        color = LuminarCream.copy(alpha = 0.8f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))
            HorizontalDivider(color = LuminarCream.copy(alpha = 0.16f))
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Navegación",
                style = MaterialTheme.typography.titleSmall,
                color = LuminarGold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    FooterLink("Nuestra colección") { onNavigateToSection(idxCollection) }
                    FooterLink("Conoce nuestros aromas") { onNavigateToSection(idxAromas) }
                    FooterLink("Promoción especial") { onNavigateToSection(idxPromo) }
                }
                Column(modifier = Modifier.weight(1f)) {
                    FooterLink("Nuestra historia") { onNavigateToSection(idxPhilosophy) }
                    FooterLink("Preguntas frecuentes") { onNavigateToSection(idxFaq) }
                    FooterLink("Campañas LUMINAR") { onNavigateToSection(idxCampaigns) }
                    FooterLink("Conecta con LUMINAR") { onNavigateToSection(idxSocial) }
                    FooterLink("Ir al carrito") { onNavigateToCart() }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = LuminarCream.copy(alpha = 0.16f))
            Spacer(modifier = Modifier.height(14.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Filled.Payments, contentDescription = null, tint = LuminarGold, modifier = Modifier.size(18.dp))
                Text(
                    text = "Métodos de pago: Nequi · Transferencia bancaria",
                    style = MaterialTheme.typography.bodySmall,
                    color = LuminarCream
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Filled.LocalShipping, contentDescription = null, tint = LuminarGold, modifier = Modifier.size(18.dp))
                Text(
                    text = "Cobertura nacional: ${LuminarCatalog.NATIONAL_COVERAGE}",
                    style = MaterialTheme.typography.bodySmall,
                    color = LuminarCream
                )
            }

            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Contacto y canales digitales",
                style = MaterialTheme.typography.titleSmall,
                color = LuminarGold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Origen: ${LuminarCatalog.ORIGIN_LABEL}",
                style = MaterialTheme.typography.bodySmall,
                color = LuminarCream.copy(alpha = 0.9f)
            )
            if (storeConfig.hasAnyContactChannelConfigured) {
                if (storeConfig.whatsappNumber.isNotBlank()) {
                    Text(
                        text = "WhatsApp: ${storeConfig.whatsappNumber}",
                        style = MaterialTheme.typography.bodySmall,
                        color = LuminarCream
                    )
                }
                if (storeConfig.instagramHandle.isNotBlank()) {
                    Text(
                        text = "Instagram: ${storeConfig.instagramHandle}",
                        style = MaterialTheme.typography.bodySmall,
                        color = LuminarCream
                    )
                }
                if (storeConfig.facebookHandle.isNotBlank()) {
                    Text(
                        text = "Facebook: ${storeConfig.facebookHandle}",
                        style = MaterialTheme.typography.bodySmall,
                        color = LuminarCream
                    )
                }
                if (storeConfig.tiktokHandle.isNotBlank()) {
                    Text(
                        text = "TikTok: ${storeConfig.tiktokHandle}",
                        style = MaterialTheme.typography.bodySmall,
                        color = LuminarCream
                    )
                }
            } else {
                Text(
                    text = "WhatsApp comercial y redes sociales oficiales: espacios preparados para su publicación cuando estén disponibles.",
                    style = MaterialTheme.typography.bodySmall,
                    color = LuminarCream.copy(alpha = 0.78f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onNavigateToConfig,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("footer_config_button"),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, LuminarCream.copy(alpha = 0.45f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = LuminarCream)
                ) {
                    Icon(Icons.Filled.Settings, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Configurar tienda", style = MaterialTheme.typography.labelMedium)
                }
                Button(
                    onClick = onNavigateToCart,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("footer_cart_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = LuminarGold,
                        contentColor = LuminarVioletDeep
                    )
                ) {
                    Icon(Icons.Filled.ShoppingCart, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Ver carrito", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun FooterLink(
    label: String,
    onClick: () -> Unit
) {
    TextButton(
        onClick = onClick,
        contentPadding = PaddingValues(horizontal = 0.dp, vertical = 4.dp),
        modifier = Modifier.minimumInteractiveComponentSize()
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = LuminarCream.copy(alpha = 0.9f)
        )
    }
}
