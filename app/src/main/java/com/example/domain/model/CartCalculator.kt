package com.example.domain.model

import java.text.NumberFormat
import java.util.Locale

data class CartPricingSummary(
    val lineItems: List<OrderItemSnapshot>,
    val totalUnits: Int,
    val grossSubtotalCop: Int,
    val completeCollectionsCount: Int,
    val collectionDiscountCop: Int,
    val productsTotalCop: Int,
    val shippingFeeCop: Int?,
    val grandTotalCop: Int,
    val missingForNextCollection: List<CandleProduct>
) {
    val isEmpty: Boolean get() = totalUnits == 0
    val hasCompleteCollection: Boolean get() = completeCollectionsCount > 0
}

object CartCalculator {

    /**
     * Calcula el resumen del carrito aplicando estrictamente el descuento de la Colección Completa
     * ($5.000 COP por cada juego completo que contenga los 5 aromas distintos de LUMINAR).
     *
     * Nunca aplica descuento promocional a combinaciones diferentes a la colección completa.
     */
    fun calculate(
        quantities: Map<CandleId, Int>,
        shippingFeeCop: Int?
    ): CartPricingSummary {
        val lineItems = LuminarCatalog.candles.mapNotNull { product ->
            val qty = quantities[product.id] ?: 0
            if (qty > 0) {
                OrderItemSnapshot(
                    candleId = product.id,
                    name = product.name,
                    unitPriceCop = product.priceCop,
                    quantity = qty
                )
            } else {
                null
            }
        }

        val totalUnits = lineItems.sumOf { it.quantity }
        val grossSubtotal = lineItems.sumOf { it.lineSubtotalCop }

        // Solo existe colección completa por cada unidad disponible simultáneamente de los 5 aromas
        val completeCollectionsCount = if (totalUnits == 0) {
            0
        } else {
            CandleId.entries.minOf { candleId -> quantities[candleId] ?: 0 }
        }

        val discount = completeCollectionsCount * LuminarCatalog.COLLECTION_DISCOUNT_COP
        val productsTotal = grossSubtotal - discount
        val grandTotal = productsTotal + (shippingFeeCop ?: 0)

        // Aromas faltantes para completar la siguiente colección completa (solo informativo si ya hay algo en carrito)
        val targetCollectionCount = completeCollectionsCount + 1
        val missingForNext = if (totalUnits == 0) {
            LuminarCatalog.candles
        } else {
            LuminarCatalog.candles.filter { (quantities[it.id] ?: 0) < targetCollectionCount }
        }

        return CartPricingSummary(
            lineItems = lineItems,
            totalUnits = totalUnits,
            grossSubtotalCop = grossSubtotal,
            completeCollectionsCount = completeCollectionsCount,
            collectionDiscountCop = discount,
            productsTotalCop = productsTotal,
            shippingFeeCop = shippingFeeCop,
            grandTotalCop = grandTotal,
            missingForNextCollection = missingForNext
        )
    }
}

fun formatCop(amount: Int): String {
    val formatter = NumberFormat.getIntegerInstance(Locale("es", "CO"))
    return "$${formatter.format(amount)} COP"
}
