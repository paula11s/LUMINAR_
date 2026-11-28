package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.domain.model.OrderRecord
import com.example.domain.model.StoreConfig
import com.example.domain.model.formatCop
import com.example.ui.components.SectionHeader
import com.example.ui.theme.LuminarGoldSoft
import com.example.ui.theme.LuminarInk
import com.example.ui.theme.LuminarMutedInk
import com.example.ui.theme.LuminarOrange
import com.example.ui.theme.LuminarSand
import com.example.ui.theme.LuminarViolet

@Composable
fun StoreConfigScreen(
    storeConfig: StoreConfig,
    localOrders: List<OrderRecord>,
    onSaveConfig: (StoreConfig) -> Unit,
    modifier: Modifier = Modifier
) {
    var nequiNumber by remember { mutableStateOf(storeConfig.nequiNumber) }
    var nequiHolder by remember { mutableStateOf(storeConfig.nequiHolder) }
    var bankName by remember { mutableStateOf(storeConfig.bankName) }
    var bankAccountType by remember { mutableStateOf(storeConfig.bankAccountType) }
    var bankAccountNumber by remember { mutableStateOf(storeConfig.bankAccountNumber) }
    var bankAccountHolder by remember { mutableStateOf(storeConfig.bankAccountHolder) }
    var shippingFeeText by remember { mutableStateOf(storeConfig.shippingFeeCopText) }
    var shippingConditions by remember { mutableStateOf(storeConfig.shippingConditions) }
    var whatsappNumber by remember { mutableStateOf(storeConfig.whatsappNumber) }
    var instagramHandle by remember { mutableStateOf(storeConfig.instagramHandle) }
    var facebookHandle by remember { mutableStateOf(storeConfig.facebookHandle) }
    var tiktokHandle by remember { mutableStateOf(storeConfig.tiktokHandle) }
    var brandHistory by remember { mutableStateOf(storeConfig.brandHistory) }

    LaunchedEffect(storeConfig) {
        nequiNumber = storeConfig.nequiNumber
        nequiHolder = storeConfig.nequiHolder
        bankName = storeConfig.bankName
        bankAccountType = storeConfig.bankAccountType
        bankAccountNumber = storeConfig.bankAccountNumber
        bankAccountHolder = storeConfig.bankAccountHolder
        shippingFeeText = storeConfig.shippingFeeCopText
        shippingConditions = storeConfig.shippingConditions
        whatsappNumber = storeConfig.whatsappNumber
        instagramHandle = storeConfig.instagramHandle
        facebookHandle = storeConfig.facebookHandle
        tiktokHandle = storeConfig.tiktokHandle
        brandHistory = storeConfig.brandHistory
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 820.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                SectionHeader(
                    eyebrow = "Configuración editable",
                    title = "Ajustes de tienda LUMINAR",
                    subtitle = "Espacios preparados para ingresar datos bancarios, tarifas de envío, historia y canales cuando estén disponibles."
                )
            }

            // Payment accounts card
            item {
                ConfigCard(title = "Datos de pago (Nequi y Transferencia)") {
                    Text(
                        text = "Nequi",
                        style = MaterialTheme.typography.titleSmall,
                        color = LuminarViolet
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = nequiNumber,
                        onValueChange = { nequiNumber = it },
                        label = { Text("Número Nequi (pendiente)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = nequiHolder,
                        onValueChange = { nequiHolder = it },
                        label = { Text("Titular cuenta Nequi (pendiente)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    HorizontalDivider()
                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "Transferencia bancaria",
                        style = MaterialTheme.typography.titleSmall,
                        color = LuminarViolet
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = bankName,
                        onValueChange = { bankName = it },
                        label = { Text("Banco (pendiente)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = bankAccountType,
                        onValueChange = { bankAccountType = it },
                        label = { Text("Tipo de cuenta (Ahorros / Corriente)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = bankAccountNumber,
                        onValueChange = { bankAccountNumber = it },
                        label = { Text("Número de cuenta (pendiente)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = bankAccountHolder,
                        onValueChange = { bankAccountHolder = it },
                        label = { Text("Titular de la cuenta (pendiente)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Shipping Config
            item {
                ConfigCard(title = "Configuración de envíos (Colombia)") {
                    OutlinedTextField(
                        value = shippingFeeText,
                        onValueChange = { input -> shippingFeeText = input.filter { it.isDigit() } },
                        label = { Text("Tarifa de envío en COP (dejar vacío si es por confirmar)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("config_shipping_fee_input")
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = shippingConditions,
                        onValueChange = { shippingConditions = it },
                        label = { Text("Condiciones y tiempos de envío (pendiente)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Future Channels & Brand Story
            item {
                ConfigCard(title = "Canales futuros e historia") {
                    OutlinedTextField(
                        value = whatsappNumber,
                        onValueChange = { whatsappNumber = it },
                        label = { Text("Número comercial de WhatsApp (cuando esté disponible)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = instagramHandle,
                        onValueChange = { instagramHandle = it },
                        label = { Text("Usuario oficial de Instagram (opcional)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = facebookHandle,
                        onValueChange = { facebookHandle = it },
                        label = { Text("Página de Facebook (opcional)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = tiktokHandle,
                        onValueChange = { tiktokHandle = it },
                        label = { Text("Usuario de TikTok (opcional)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = brandHistory,
                        onValueChange = { brandHistory = it },
                        label = { Text("Historia de la marca LUMINAR (opcional)") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            item {
                Button(
                    onClick = {
                        onSaveConfig(
                            StoreConfig(
                                nequiNumber = nequiNumber.trim(),
                                nequiHolder = nequiHolder.trim(),
                                bankName = bankName.trim(),
                                bankAccountType = bankAccountType.trim(),
                                bankAccountNumber = bankAccountNumber.trim(),
                                bankAccountHolder = bankAccountHolder.trim(),
                                shippingFeeCopText = shippingFeeText.trim(),
                                shippingConditions = shippingConditions.trim(),
                                whatsappNumber = whatsappNumber.trim(),
                                instagramHandle = instagramHandle.trim(),
                                facebookHandle = facebookHandle.trim(),
                                tiktokHandle = tiktokHandle.trim(),
                                brandHistory = brandHistory.trim()
                            )
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .testTag("save_store_config_button"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Filled.Check, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Guardar configuración local")
                }
            }

            // Local Orders History
            item {
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Filled.ReceiptLong, contentDescription = null, tint = LuminarViolet)
                    Text(
                        text = "Pedidos registrados en este dispositivo (${localOrders.size})",
                        style = MaterialTheme.typography.titleLarge,
                        color = LuminarInk
                    )
                }
            }

            if (localOrders.isEmpty()) {
                item {
                    Surface(
                        color = LuminarSand.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Aún no has registrado pedidos en esta sesión/dispositivo.",
                            style = MaterialTheme.typography.bodySmall,
                            color = LuminarMutedInk,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            } else {
                items(localOrders, key = { it.orderNumber }) { order ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = order.orderNumber,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = LuminarViolet
                                )
                                Surface(
                                    color = LuminarGoldSoft,
                                    shape = RoundedCornerShape(50),
                                    border = BorderStroke(1.dp, LuminarOrange.copy(alpha = 0.4f))
                                ) {
                                    Text(
                                        text = order.status.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = LuminarInk,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${order.customerName} · ${order.city}, ${order.department}",
                                style = MaterialTheme.typography.bodySmall,
                                color = LuminarInk
                            )
                            Text(
                                text = "Productos: ${formatCop(order.productsTotalCop)} · Envío: ${order.shippingFeeCop?.let { formatCop(it) } ?: "Por confirmar"} · ${order.paymentMethod.displayName}",
                                style = MaterialTheme.typography.bodySmall,
                                color = LuminarMutedInk
                            )
                            val ded = order.dedication
                            if (ded != null) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = buildString {
                                        append("Dedicatoria: ")
                                        if (ded.to.isNotBlank()) append("Para ${ded.to} · ")
                                        append(ded.message)
                                        if (ded.from.isNotBlank()) append(" (De: ${ded.from})")
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = LuminarViolet
                                )
                            }
                        }
                    }
                }
            }

            // Honest technical note on future integrations
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = LuminarSand.copy(alpha = 0.65f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Filled.Settings, contentDescription = null, tint = LuminarViolet)
                            Text(
                                text = "Estado técnico y futuras integraciones",
                                style = MaterialTheme.typography.titleSmall,
                                color = LuminarInk
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Esta tienda guarda el carrito, pedidos y configuración localmente en el dispositivo mediante DataStore. Para operar en línea con sincronización entre dispositivos, faltaría conectar:\n" +
                                "• Base de datos en la nube (por ejemplo Firebase Firestore) para pedidos e inventario.\n" +
                                "• Número comercial de WhatsApp para enviar el resumen automático del pedido.\n" +
                                "• Tabla o servicio de tarifas de envío por departamento/ciudad en Colombia.",
                            style = MaterialTheme.typography.bodySmall,
                            color = LuminarMutedInk
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ConfigCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = LuminarInk
            )
            Spacer(modifier = Modifier.height(10.dp))
            content()
        }
    }
}
