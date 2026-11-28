package com.example.domain.model

import androidx.annotation.DrawableRes
import androidx.annotation.RawRes
import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.ui.theme.LuminarBlue
import com.example.ui.theme.LuminarBlueSoft
import com.example.ui.theme.LuminarForest
import com.example.ui.theme.LuminarForestSoft
import com.example.ui.theme.LuminarOrange
import com.example.ui.theme.LuminarOrangeSoft
import com.example.ui.theme.LuminarRose
import com.example.ui.theme.LuminarRoseSoft
import com.example.ui.theme.LuminarViolet
import com.example.ui.theme.LuminarVioletSoft

enum class CandleId(val key: String) {
    CITRICOS("citricos"),
    LAVANDA_Y_VAINILLA("lavanda_y_vainilla"),
    MAR("mar"),
    FLOR_DE_LOTO("flor_de_loto"),
    BOSQUE("bosque");

    companion object {
        fun fromKey(key: String): CandleId? = entries.firstOrNull { it.key == key }
    }
}

data class CandleProduct(
    val id: CandleId,
    val name: String,
    val priceCop: Int,
    val netWeight: String,
    @DrawableRes val photoRes: Int,
    @DrawableRes val labelRes: Int,
    @DrawableRes val careCardRes: Int,
    val accentColor: Color,
    val softContainerColor: Color,
    val labelDescription: String? = null,
    @RawRes val presentationVideoRes: Int? = null,
    val presentationVideoAspectRatio: Float = 16f / 9f
)

data class FaqItem(
    val id: String,
    val question: String,
    val answer: String,
    val isPendingConfirmation: Boolean = false
)

enum class PaymentMethod(val displayName: String) {
    NEQUI("Nequi"),
    TRANSFERENCIA_BANCARIA("Transferencia bancaria")
}

enum class OrderStatus(val label: String) {
    PENDIENTE_DE_PAGO("Pendiente de pago")
}

data class StoreConfig(
    val nequiNumber: String = "",
    val nequiHolder: String = "",
    val bankName: String = "",
    val bankAccountType: String = "",
    val bankAccountNumber: String = "",
    val bankAccountHolder: String = "",
    val shippingFeeCopText: String = "",
    val shippingConditions: String = "",
    val whatsappNumber: String = "",
    val instagramHandle: String = "",
    val facebookHandle: String = "",
    val tiktokHandle: String = "",
    val brandHistory: String = ""
) {
    val shippingFeeCopOrNull: Int?
        get() = shippingFeeCopText.filter { it.isDigit() }.toIntOrNull()

    val hasNequiConfigured: Boolean
        get() = nequiNumber.isNotBlank() && nequiHolder.isNotBlank()

    val hasBankConfigured: Boolean
        get() = bankName.isNotBlank() && bankAccountNumber.isNotBlank() && bankAccountHolder.isNotBlank()

    val hasAnyContactChannelConfigured: Boolean
        get() = whatsappNumber.isNotBlank() ||
            instagramHandle.isNotBlank() ||
            facebookHandle.isNotBlank() ||
            tiktokHandle.isNotBlank()
}

data class OrderItemSnapshot(
    val candleId: CandleId,
    val name: String,
    val unitPriceCop: Int,
    val quantity: Int
) {
    val lineSubtotalCop: Int get() = unitPriceCop * quantity
}

data class GiftDedication(
    val to: String = "",
    val message: String = "",
    val from: String = ""
)

data class OrderRecord(
    val orderNumber: String,
    val createdAtFormatted: String,
    val customerName: String,
    val customerPhone: String,
    val department: String,
    val city: String,
    val address: String,
    val items: List<OrderItemSnapshot>,
    val grossSubtotalCop: Int,
    val completeCollectionsCount: Int,
    val collectionDiscountCop: Int,
    val productsTotalCop: Int,
    val shippingFeeCop: Int?,
    val paymentMethod: PaymentMethod,
    val status: OrderStatus = OrderStatus.PENDIENTE_DE_PAGO,
    val notes: String = "",
    val dedication: GiftDedication? = null
) {
    val grandTotalCop: Int get() = productsTotalCop + (shippingFeeCop ?: 0)
}
