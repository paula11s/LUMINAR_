package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.CandleId
import com.example.domain.model.CandleProduct
import com.example.domain.model.LuminarCatalog
import com.example.ui.components.CandleProductCard
import com.example.ui.components.CompleteCollectionPromoCard
import com.example.ui.components.LuminarFeedVideoCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.LuminarInk
import com.example.ui.theme.LuminarSand
import com.example.ui.theme.LuminarViolet

@Composable
fun CatalogScreen(
    cartQuantities: Map<CandleId, Int>,
    onAddCandle: (CandleId) -> Unit,
    onIncrementCandle: (CandleId) -> Unit,
    onDecrementCandle: (CandleId) -> Unit,
    onAddCollection: () -> Unit,
    onOpenCandleDetail: (CandleProduct) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedFilter by remember { mutableStateOf<CandleId?>(null) }
    var activeCatalogVideoKey by remember { mutableStateOf<String?>(null) }
    val filteredCandles = remember(selectedFilter) {
        if (selectedFilter == null) {
            LuminarCatalog.candles
        } else {
            LuminarCatalog.candles.filter { it.id == selectedFilter }
        }
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val isWide = maxWidth >= 680.dp

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 960.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                SectionHeader(
                    eyebrow = "Catálogo oficial",
                    title = "Explora cada aroma",
                    subtitle = "Todas nuestras velas contienen 180 g de cera vegetal, fragancia y aceites esenciales · $15.000 COP c/u."
                )
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedFilter == null,
                        onClick = { selectedFilter = null },
                        label = { Text("Todos (5)") },
                        modifier = Modifier.testTag("filter_all"),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                    LuminarCatalog.candles.forEach { candle ->
                        FilterChip(
                            selected = selectedFilter == candle.id,
                            onClick = {
                                selectedFilter = if (selectedFilter == candle.id) null else candle.id
                            },
                            label = { Text(candle.name) },
                            modifier = Modifier.testTag("filter_${candle.id.key}"),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = candle.accentColor,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                }
            }

            if (isWide) {
                items(filteredCandles.chunked(2)) { pair ->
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
            } else {
                items(filteredCandles, key = { it.id.key }) { product ->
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

            item {
                LuminarFeedVideoCard(
                    videoKey = "catalogo_coleccion",
                    activeVideoKey = activeCatalogVideoKey,
                    onActivate = { activeCatalogVideoKey = it },
                    videoRes = R.raw.video_presentacion_coleccion,
                    posterRes = R.drawable.foto_hero_coleccion,
                    aspectRatio = 9f / 16f,
                    title = "Luminar · Descubre tu momento",
                    subtitle = "Conoce los cinco aromas: Energía, Calma, Libertad, Equilibrio y Conexión.",
                    accentColor = LuminarViolet
                )
            }

            item {
                CompleteCollectionPromoCard(onAddCollectionClick = onAddCollection)
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = LuminarSand.copy(alpha = 0.6f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Cuidados e información de etiqueta",
                            style = MaterialTheme.typography.titleLarge,
                            color = LuminarInk
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Ingredientes: ${LuminarCatalog.DECLARED_INGREDIENTS}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = LuminarInk
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Image(
                            painter = painterResource(id = R.drawable.etiqueta_reverso),
                            contentDescription = "Etiqueta posterior oficial LUMINAR",
                            contentScale = ContentScale.FillWidth,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                        )
                    }
                }
            }
        }
    }
}
