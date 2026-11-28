package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.CandleId
import com.example.domain.model.CartPricingSummary
import com.example.domain.model.LuminarCatalog
import com.example.domain.model.OrderItemSnapshot
import com.example.domain.model.OrderRecord
import com.example.domain.model.PaymentMethod
import com.example.domain.model.StoreConfig
import com.example.domain.model.formatCop
import com.example.ui.components.DedicationPreviewCard
import com.example.ui.components.LuminarStarIsotipo
import com.example.ui.components.SectionHeader
import com.example.ui.state.CheckoutFormState
import com.example.ui.theme.LuminarForest
import com.example.ui.theme.LuminarForestSoft
import com.example.ui.theme.LuminarGold
import com.example.ui.theme.LuminarGoldSoft
import com.example.ui.theme.LuminarInk
import com.example.ui.theme.LuminarMutedInk
import com.example.ui.theme.LuminarOrange
import com.example.ui.theme.LuminarSand
import com.example.ui.theme.LuminarViolet
import com.example.ui.theme.LuminarVioletDeep
import com.example.ui.theme.LuminarVioletSoft

@Composable
fun CartCheckoutScreen(
    pricing: CartPricingSummary,
    storeConfig: StoreConfig,
    checkoutForm: CheckoutFormState,
    showOrderReviewDialog: Boolean,
    latestOrderReceipt: OrderRecord?,
    onIncrementCandle: (CandleId) -> Unit,
    onDecrementCandle: (CandleId) -> Unit,
    onRemoveCandle: (CandleId) -> Unit,
    onAddCollection: () -> Unit,
    onClearCart: () -> Unit,
    onExploreCatalog: () -> Unit,
    onFullNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onDepartmentChange: (String) -> Unit,
    onCityChange: (String) -> Unit,
    onAddressChange: (String) -> Unit,
    onPaymentMethodChange: (PaymentMethod) -> Unit,
    onNotesChange: (String) -> Unit,
    onToggleGiftDedication: (Boolean) -> Unit,
    onDedicationToChange: (String) -> Unit,
    onDedicationMessageChange: (String) -> Unit,
    onDedicationFromChange: (String) -> Unit,
    onClearDedicationMessage: () -> Unit,
    onRequestOrderReview: () -> Unit,
    onDismissOrderReview: () -> Unit,
    onConfirmOrder: () -> Unit,
    onDismissReceipt: () -> Unit,
    buildOrderShareText: (OrderRecord) -> String,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val clipboardManager = LocalClipboardManager.current

    if (showOrderReviewDialog) {
        OrderPreConfirmationDialog(
            pricing = pricing,
            form = checkoutForm,
            storeConfig = storeConfig,
            onDismiss = onDismissOrderReview,
            onConfirm = onConfirmOrder
        )
    }

    if (latestOrderReceipt != null) {
        OrderConfirmedDialog(
            order = latestOrderReceipt,
            storeConfig = storeConfig,
            onCopySummary = {
                clipboardManager.setText(AnnotatedString(buildOrderShareText(latestOrderReceipt)))
                onShowMessage("Resumen del pedido copiado al portapapeles")
            },
            onDismiss = onDismissReceipt
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (pricing.isEmpty) {
            EmptyCartView(
                onExploreCatalog = onExploreCatalog,
                onAddCollection = onAddCollection,
                modifier = Modifier
                    .align(Alignment.Center)
                    .widthIn(max = 560.dp)
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 820.dp)
                    .align(Alignment.TopCenter),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SectionHeader(
                            eyebrow = "Tu carrito LUMINAR",
                            title = "${pricing.totalUnits} ${if (pricing.totalUnits == 1) "vela seleccionada" else "velas seleccionadas"}",
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(
                            onClick = onClearCart,
                            modifier = Modifier.testTag("clear_cart_button")
                        ) {
                            Text("Vaciar")
                        }
                    }
                }

                // Collection Status Banner
                item {
                    CollectionDetectionBanner(
                        pricing = pricing,
                        onAddMissing = onIncrementCandle
                    )
                }

                // Line items
                items(pricing.lineItems, key = { it.candleId.key }) { item ->
                    CartLineItemCard(
                        item = item,
                        onIncrement = { onIncrementCandle(item.candleId) },
                        onDecrement = { onDecrementCandle(item.candleId) },
                        onRemove = { onRemoveCandle(item.candleId) }
                    )
                }

                // Totals Card (Products + Discount + Separate Shipping)
                item {
                    PricingTotalsCard(
                        pricing = pricing,
                        storeConfig = storeConfig
                    )
                }

                // Checkout Form
                item {
                    CheckoutFormCard(
                        form = checkoutForm,
                        storeConfig = storeConfig,
                        onFullNameChange = onFullNameChange,
                        onPhoneChange = onPhoneChange,
                        onDepartmentChange = onDepartmentChange,
                        onCityChange = onCityChange,
                        onAddressChange = onAddressChange,
                        onPaymentMethodChange = onPaymentMethodChange,
                        onNotesChange = onNotesChange,
                        onToggleGiftDedication = onToggleGiftDedication,
                        onDedicationToChange = onDedicationToChange,
                        onDedicationMessageChange = onDedicationMessageChange,
                        onDedicationFromChange = onDedicationFromChange,
                        onClearDedicationMessage = onClearDedicationMessage,
                        onReviewClick = onRequestOrderReview
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyCartView(
    onExploreCatalog: () -> Unit,
    onAddCollection: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.foto_empaque_coleccion_completa),
            contentDescription = "Empaque oficial Colección Completa LUMINAR",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1.82f)
                .clip(RoundedCornerShape(20.dp))
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Tu carrito está esperando",
            style = MaterialTheme.typography.displayMedium,
            color = LuminarInk,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Elige tus aromas favoritos a $15.000 COP c/u o lleva la Colección Completa de 5 velas en su empaque oficial por $70.000 COP.",
            style = MaterialTheme.typography.bodyMedium,
            color = LuminarMutedInk,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(22.dp))
        Button(
            onClick = onAddCollection,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
                .testTag("empty_cart_add_collection_button"),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = LuminarGold,
                contentColor = LuminarVioletDeep
            )
        ) {
            Icon(Icons.Filled.AutoAwesome, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Agregar Colección Completa ($70.000 COP)",
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedButton(
            onClick = onExploreCatalog,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("empty_cart_explore_button"),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Explorar aromas individuales")
        }
    }
}

@Composable
private fun CollectionDetectionBanner(
    pricing: CartPricingSummary,
    onAddMissing: (CandleId) -> Unit
) {
    if (pricing.hasCompleteCollection) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("collection_discount_banner"),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = LuminarForestSoft),
            border = BorderStroke(1.dp, LuminarForest.copy(alpha = 0.45f))
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.foto_empaque_coleccion_completa),
                    contentDescription = "Empaque Colección Completa LUMINAR",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(width = 84.dp, height = 52.dp)
                        .clip(RoundedCornerShape(10.dp))
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (pricing.completeCollectionsCount == 1) {
                            "¡Colección Completa aplicada!"
                        } else {
                            "¡${pricing.completeCollectionsCount} Colecciones Completas aplicadas!"
                        },
                        style = MaterialTheme.typography.titleSmall,
                        color = LuminarInk
                    )
                    Text(
                        text = "5 velas individuales: ${formatCop(LuminarCatalog.COLLECTION_REGULAR_PRICE_COP)} → Colección completa: ${formatCop(LuminarCatalog.COLLECTION_PROMO_PRICE_COP)}. Ahorro aplicado: -${formatCop(pricing.collectionDiscountCop)}.",
                        style = MaterialTheme.typography.bodySmall,
                        color = LuminarInk
                    )
                }
            }
        }
    } else if (pricing.missingForNextCollection.size in 1..4) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = LuminarGoldSoft),
            border = BorderStroke(1.dp, LuminarOrange.copy(alpha = 0.45f))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    LuminarStarIsotipo(color = LuminarOrange, size = 16.dp)
                    Text(
                        text = "Completa los 5 aromas para ahorrar $5.000 COP",
                        style = MaterialTheme.typography.titleSmall,
                        color = LuminarInk
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "El descuento aplica únicamente al reunir los cinco aromas distintos de la colección. Te faltan: ${pricing.missingForNextCollection.joinToString { it.name }}.",
                    style = MaterialTheme.typography.bodySmall,
                    color = LuminarMutedInk
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    pricing.missingForNextCollection.take(2).forEach { missing ->
                        OutlinedButton(
                            onClick = { onAddMissing(missing.id) },
                            modifier = Modifier.heightIn(min = 40.dp),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text("+ ${missing.name}", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CartLineItemCard(
    item: OrderItemSnapshot,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    onRemove: () -> Unit
) {
    val product = remember(item.candleId) { LuminarCatalog.byId(item.candleId) }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("cart_item_${item.candleId.key}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(id = product.photoRes),
                contentDescription = product.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(14.dp))
            )

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = LuminarInk
                )
                Text(
                    text = "${formatCop(item.unitPriceCop)} c/u · ${product.netWeight}",
                    style = MaterialTheme.typography.bodySmall,
                    color = LuminarMutedInk
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Subtotal: ${formatCop(item.lineSubtotalCop)}",
                    style = MaterialTheme.typography.titleSmall,
                    color = LuminarViolet
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                IconButton(
                    onClick = onRemove,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("remove_item_${item.candleId.key}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.DeleteOutline,
                        contentDescription = "Eliminar ${product.name}",
                        tint = LuminarMutedInk
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    IconButton(
                        onClick = onDecrement,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("cart_dec_${item.candleId.key}")
                    ) {
                        Icon(Icons.Filled.Remove, contentDescription = "Disminuir ${product.name}")
                    }
                    Text(
                        text = item.quantity.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        color = LuminarInk
                    )
                    IconButton(
                        onClick = onIncrement,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("cart_inc_${item.candleId.key}")
                    ) {
                        Icon(Icons.Filled.Add, contentDescription = "Aumentar ${product.name}")
                    }
                }
            }
        }
    }
}

@Composable
private fun PricingTotalsCard(
    pricing: CartPricingSummary,
    storeConfig: StoreConfig
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("pricing_totals_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = LuminarSand.copy(alpha = 0.65f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Resumen de valores",
                style = MaterialTheme.typography.titleLarge,
                color = LuminarInk
            )
            Spacer(modifier = Modifier.height(10.dp))
            SummaryAmountRow(
                label = "Subtotal productos (${pricing.totalUnits} velas)",
                value = formatCop(pricing.grossSubtotalCop)
            )
            if (pricing.collectionDiscountCop > 0) {
                Spacer(modifier = Modifier.height(6.dp))
                SummaryAmountRow(
                    label = "Descuento Colección Completa (${pricing.completeCollectionsCount})",
                    value = "-${formatCop(pricing.collectionDiscountCop)}",
                    valueColor = LuminarForest
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(8.dp))
            SummaryAmountRow(
                label = "Total productos",
                value = formatCop(pricing.productsTotalCop),
                isBold = true
            )
            Spacer(modifier = Modifier.height(10.dp))
            // Shipping shown SEPARATELY as required
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocalShipping,
                                contentDescription = null,
                                tint = LuminarViolet,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Costo de envío (por separado)",
                                style = MaterialTheme.typography.titleSmall,
                                color = LuminarInk
                            )
                        }
                        Text(
                            text = pricing.shippingFeeCop?.let { formatCop(it) } ?: "Por confirmar",
                            style = MaterialTheme.typography.titleSmall,
                            color = LuminarViolet
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = storeConfig.shippingConditions.ifBlank {
                            "Cobertura en toda Colombia. Tarifas, transportadora y tiempos de entrega pendientes de confirmación (editables en Ajustes)."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = LuminarMutedInk
                    )
                }
            }
            if (pricing.shippingFeeCop != null) {
                Spacer(modifier = Modifier.height(10.dp))
                SummaryAmountRow(
                    label = "Total estimado (productos + envío)",
                    value = formatCop(pricing.grandTotalCop),
                    isBold = true,
                    valueColor = LuminarViolet
                )
            }
        }
    }
}

@Composable
private fun SummaryAmountRow(
    label: String,
    value: String,
    isBold: Boolean = false,
    valueColor: Color = LuminarInk
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = if (isBold) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyMedium,
            color = LuminarInk,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = value,
            style = if (isBold) MaterialTheme.typography.titleLarge else MaterialTheme.typography.bodyMedium,
            color = valueColor,
            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Medium
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CheckoutFormCard(
    form: CheckoutFormState,
    storeConfig: StoreConfig,
    onFullNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onDepartmentChange: (String) -> Unit,
    onCityChange: (String) -> Unit,
    onAddressChange: (String) -> Unit,
    onPaymentMethodChange: (PaymentMethod) -> Unit,
    onNotesChange: (String) -> Unit,
    onToggleGiftDedication: (Boolean) -> Unit,
    onDedicationToChange: (String) -> Unit,
    onDedicationMessageChange: (String) -> Unit,
    onDedicationFromChange: (String) -> Unit,
    onClearDedicationMessage: () -> Unit,
    onReviewClick: () -> Unit
) {
    var departmentDropdownExpanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            SectionHeader(
                eyebrow = "Formulario de pedido",
                title = "Datos de entrega en Colombia",
                subtitle = "Revisa tu resumen antes de confirmar. El estado inicial del pedido será \"Pendiente de pago\"."
            )

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = form.fullName,
                onValueChange = onFullNameChange,
                label = { Text("Nombre completo *") },
                isError = form.fullNameError != null,
                supportingText = form.fullNameError?.let { { Text(it) } },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("checkout_name_input")
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = form.phone,
                onValueChange = onPhoneChange,
                label = { Text("Número de teléfono *") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                isError = form.phoneError != null,
                supportingText = form.phoneError?.let { { Text(it) } },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("checkout_phone_input")
            )

            Spacer(modifier = Modifier.height(8.dp))

            ExposedDropdownMenuBox(
                expanded = departmentDropdownExpanded,
                onExpandedChange = { departmentDropdownExpanded = !departmentDropdownExpanded },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = form.department,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Departamento *") },
                    placeholder = { Text("Selecciona tu departamento") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = departmentDropdownExpanded)
                    },
                    isError = form.departmentError != null,
                    supportingText = form.departmentError?.let { { Text(it) } },
                    modifier = Modifier
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        .fillMaxWidth()
                        .testTag("checkout_department_input")
                )
                ExposedDropdownMenu(
                    expanded = departmentDropdownExpanded,
                    onDismissRequest = { departmentDropdownExpanded = false }
                ) {
                    LuminarCatalog.colombianDepartments.forEach { dept ->
                        DropdownMenuItem(
                            text = { Text(dept) },
                            onClick = {
                                onDepartmentChange(dept)
                                departmentDropdownExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = form.city,
                onValueChange = onCityChange,
                label = { Text("Ciudad o municipio *") },
                isError = form.cityError != null,
                supportingText = form.cityError?.let { { Text(it) } },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("checkout_city_input")
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = form.address,
                onValueChange = onAddressChange,
                label = { Text("Dirección de entrega *") },
                placeholder = { Text("Calle / Carrera / Barrio / Referencia") },
                isError = form.addressError != null,
                supportingText = form.addressError?.let { { Text(it) } },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("checkout_address_input")
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = form.notes,
                onValueChange = onNotesChange,
                label = { Text("Indicaciones adicionales (opcional)") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("checkout_notes_input")
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Dedicatoria especial (Gift card builder)
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = LuminarVioletSoft.copy(alpha = 0.42f),
                border = BorderStroke(1.dp, LuminarViolet.copy(alpha = 0.28f))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CardGiftcard,
                            contentDescription = null,
                            tint = LuminarViolet
                        )
                        Text(
                            text = "¿Quieres enviar esta vela como regalo?",
                            style = MaterialTheme.typography.titleMedium,
                            color = LuminarVioletDeep
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onToggleGiftDedication(!form.isGiftDedicationEnabled) },
                        shape = RoundedCornerShape(14.dp),
                        color = if (form.isGiftDedicationEnabled) LuminarVioletSoft else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            1.dp,
                            if (form.isGiftDedicationEnabled) LuminarViolet else MaterialTheme.colorScheme.outlineVariant
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Agregar una dedicatoria",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = LuminarInk
                                )
                                Text(
                                    text = "Personaliza tu tarjeta con vista previa en vivo.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = LuminarMutedInk
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Switch(
                                checked = form.isGiftDedicationEnabled,
                                onCheckedChange = onToggleGiftDedication,
                                modifier = Modifier.testTag("dedication_toggle_switch")
                            )
                        }
                    }

                    AnimatedVisibility(visible = form.isGiftDedicationEnabled) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedTextField(
                                value = form.dedicationTo,
                                onValueChange = onDedicationToChange,
                                label = { Text("Para:") },
                                placeholder = { Text("Ej. Sofía, Mamá, Carlos...") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("dedication_to_input")
                            )

                            Column {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Tu mensaje:",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = LuminarInk
                                    )
                                    TextButton(
                                        onClick = onClearDedicationMessage,
                                        modifier = Modifier.testTag("dedication_clear_button")
                                    ) {
                                        Text("Limpiar mensaje")
                                    }
                                }
                                OutlinedTextField(
                                    value = form.dedicationMessage,
                                    onValueChange = onDedicationMessageChange,
                                    placeholder = { Text("Escribe libremente tu dedicatoria...") },
                                    minLines = 3,
                                    maxLines = 6,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("dedication_message_input")
                                )
                            }

                            OutlinedTextField(
                                value = form.dedicationFrom,
                                onValueChange = onDedicationFromChange,
                                label = { Text("De:") },
                                placeholder = { Text("Tu nombre o firma") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("dedication_from_input")
                            )

                            Text(
                                text = "Vista previa en tiempo real de tu tarjeta LUMINAR:",
                                style = MaterialTheme.typography.labelMedium,
                                color = LuminarMutedInk
                            )
                            DedicationPreviewCard(
                                to = form.dedicationTo,
                                message = form.dedicationMessage,
                                from = form.dedicationFrom
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Filled.Payments, contentDescription = null, tint = LuminarViolet)
                Text(
                    text = "Método de pago *",
                    style = MaterialTheme.typography.titleMedium,
                    color = LuminarInk
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            PaymentMethod.entries.forEach { method ->
                val selected = form.paymentMethod == method
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { onPaymentMethodChange(method) }
                        .testTag("payment_option_${method.name.lowercase()}"),
                    shape = RoundedCornerShape(14.dp),
                    color = if (selected) LuminarVioletSoft else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        1.dp,
                        if (selected) LuminarViolet else MaterialTheme.colorScheme.outlineVariant
                    )
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(
                                selected = selected,
                                onClick = { onPaymentMethodChange(method) }
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = method.displayName,
                                style = MaterialTheme.typography.titleSmall,
                                color = LuminarInk
                            )
                        }
                        if (selected) {
                            Spacer(modifier = Modifier.height(4.dp))
                            when (method) {
                                PaymentMethod.NEQUI -> {
                                    Text(
                                        text = if (storeConfig.hasNequiConfigured) {
                                            "Nequi: ${storeConfig.nequiNumber} · Titular: ${storeConfig.nequiHolder}"
                                        } else {
                                            "Número de Nequi y titular pendientes de configuración por LUMINAR (puedes editarlos en Ajustes)."
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = LuminarMutedInk,
                                        modifier = Modifier.padding(start = 12.dp)
                                    )
                                }
                                PaymentMethod.TRANSFERENCIA_BANCARIA -> {
                                    Text(
                                        text = if (storeConfig.hasBankConfigured) {
                                            "${storeConfig.bankName} (${storeConfig.bankAccountType.ifBlank { "Cuenta" }}): ${storeConfig.bankAccountNumber} · Titular: ${storeConfig.bankAccountHolder}"
                                        } else {
                                            "Banco, número de cuenta y titular pendientes de configuración por LUMINAR (puedes editarlos en Ajustes)."
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = LuminarMutedInk,
                                        modifier = Modifier.padding(start = 12.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onReviewClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 52.dp)
                    .testTag("submit_order_review_button"),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = "Revisar resumen del pedido",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Composable
private fun OrderPreConfirmationDialog(
    pricing: CartPricingSummary,
    form: CheckoutFormState,
    storeConfig: StoreConfig,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Resumen antes de confirmar",
                style = MaterialTheme.typography.headlineSmall
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Productos",
                    style = MaterialTheme.typography.titleSmall,
                    color = LuminarViolet
                )
                pricing.lineItems.forEach { item ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "${item.quantity}x ${item.name}",
                            style = MaterialTheme.typography.bodySmall
                        )
                        Text(
                            text = formatCop(item.lineSubtotalCop),
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                if (pricing.collectionDiscountCop > 0) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Descuento Colección Completa", style = MaterialTheme.typography.bodySmall, color = LuminarForest)
                        Text("-${formatCop(pricing.collectionDiscountCop)}", style = MaterialTheme.typography.bodySmall, color = LuminarForest)
                    }
                }
                HorizontalDivider()
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Total productos", style = MaterialTheme.typography.titleSmall)
                    Text(formatCop(pricing.productsTotalCop), style = MaterialTheme.typography.titleSmall, color = LuminarViolet)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Envío (por separado)", style = MaterialTheme.typography.bodySmall)
                    Text(
                        text = pricing.shippingFeeCop?.let { formatCop(it) } ?: "Por confirmar",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                HorizontalDivider()
                Text("Entrega", style = MaterialTheme.typography.titleSmall, color = LuminarViolet)
                Text("${form.fullName} · ${form.phone}", style = MaterialTheme.typography.bodySmall)
                Text("${form.address}, ${form.city}, ${form.department}", style = MaterialTheme.typography.bodySmall)
                Text("Método de pago: ${form.paymentMethod.displayName}", style = MaterialTheme.typography.bodySmall)
                val previewDedication = form.normalizedDedicationOrNull()
                if (previewDedication != null) {
                    HorizontalDivider()
                    Text("Dedicatoria especial", style = MaterialTheme.typography.titleSmall, color = LuminarViolet)
                    DedicationPreviewCard(
                        to = previewDedication.to,
                        message = previewDedication.message,
                        from = previewDedication.from,
                        compact = true
                    )
                }
                if (storeConfig.whatsappNumber.isBlank()) {
                    Surface(
                        color = LuminarSand,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "Estado inicial: Pendiente de pago. No se simula verificación ni cobro en línea.",
                            style = MaterialTheme.typography.labelSmall,
                            color = LuminarInk,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                modifier = Modifier.testTag("confirm_order_button")
            ) {
                Text("Confirmar pedido")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Volver a editar")
            }
        }
    )
}

@Composable
private fun OrderConfirmedDialog(
    order: OrderRecord,
    storeConfig: StoreConfig,
    onCopySummary: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                LuminarStarIsotipo(color = LuminarViolet, size = 20.dp)
                Text(
                    text = "Pedido ${order.orderNumber}",
                    style = MaterialTheme.typography.headlineSmall
                )
            }
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    color = LuminarGoldSoft,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, LuminarOrange.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = "Estado: ${order.status.label}",
                        style = MaterialTheme.typography.labelMedium,
                        color = LuminarInk,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
                Text(
                    text = "Tu pedido quedó registrado localmente en este dispositivo. El pago no se ha verificado aún y permanece en estado \"Pendiente de pago\".",
                    style = MaterialTheme.typography.bodySmall,
                    color = LuminarMutedInk
                )
                HorizontalDivider()
                Text(
                    text = "Total productos: ${formatCop(order.productsTotalCop)}",
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = "Envío (${order.city}, ${order.department}): ${order.shippingFeeCop?.let { formatCop(it) } ?: "Por confirmar"}",
                    style = MaterialTheme.typography.bodySmall
                )
                Text(
                    text = "Método seleccionado: ${order.paymentMethod.displayName}",
                    style = MaterialTheme.typography.bodySmall
                )
                val orderDedication = order.dedication
                if (orderDedication != null) {
                    HorizontalDivider()
                    Text(
                        text = "Dedicatoria especial incluida",
                        style = MaterialTheme.typography.titleSmall,
                        color = LuminarViolet
                    )
                    DedicationPreviewCard(
                        to = orderDedication.to,
                        message = orderDedication.message,
                        from = orderDedication.from,
                        compact = true
                    )
                }
                if (order.paymentMethod == PaymentMethod.NEQUI && !storeConfig.hasNequiConfigured) {
                    Text(
                        text = "Nota: Los datos de cuenta Nequi aún están pendientes de publicación por LUMINAR.",
                        style = MaterialTheme.typography.labelSmall,
                        color = LuminarMutedInk
                    )
                }
                if (order.paymentMethod == PaymentMethod.TRANSFERENCIA_BANCARIA && !storeConfig.hasBankConfigured) {
                    Text(
                        text = "Nota: Los datos bancarios aún están pendientes de publicación por LUMINAR.",
                        style = MaterialTheme.typography.labelSmall,
                        color = LuminarMutedInk
                    )
                }
                OutlinedButton(
                    onClick = onCopySummary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("copy_order_summary_button")
                ) {
                    Icon(Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Copiar resumen del pedido")
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                modifier = Modifier.testTag("close_receipt_button")
            ) {
                Text("Listo")
            }
        }
    )
}
