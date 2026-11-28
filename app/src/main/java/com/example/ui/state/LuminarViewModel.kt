package com.example.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.StoreRepository
import com.example.domain.model.CandleId
import com.example.domain.model.CandleProduct
import com.example.domain.model.CartCalculator
import com.example.domain.model.CartPricingSummary
import com.example.domain.model.OrderRecord
import com.example.domain.model.OrderStatus
import com.example.domain.model.PaymentMethod
import com.example.domain.model.StoreConfig
import com.example.domain.model.formatCop
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class CheckoutFormState(
    val fullName: String = "",
    val phone: String = "",
    val department: String = "",
    val city: String = "",
    val address: String = "",
    val paymentMethod: PaymentMethod = PaymentMethod.NEQUI,
    val notes: String = "",
    val fullNameError: String? = null,
    val phoneError: String? = null,
    val departmentError: String? = null,
    val cityError: String? = null,
    val addressError: String? = null
)

data class LuminarUiState(
    val cartQuantities: Map<CandleId, Int> = emptyMap(),
    val storeConfig: StoreConfig = StoreConfig(),
    val pricing: CartPricingSummary = CartCalculator.calculate(emptyMap(), null),
    val selectedCandleForDetail: CandleProduct? = null,
    val checkoutForm: CheckoutFormState = CheckoutFormState(),
    val showOrderReviewDialog: Boolean = false,
    val latestOrderReceipt: OrderRecord? = null,
    val localOrders: List<OrderRecord> = emptyList()
)

class LuminarViewModel(
    private val repository: StoreRepository
) : ViewModel() {

    private val cartQuantitiesState = MutableStateFlow<Map<CandleId, Int>>(emptyMap())
    private val storeConfigState = MutableStateFlow(StoreConfig())
    private val localOrdersState = MutableStateFlow<List<OrderRecord>>(emptyList())
    private val selectedCandleState = MutableStateFlow<CandleProduct?>(null)
    private val checkoutFormState = MutableStateFlow(CheckoutFormState())
    private val showReviewDialogState = MutableStateFlow(false)
    private val latestOrderReceiptState = MutableStateFlow<OrderRecord?>(null)

    private val _snackbarEvents = MutableSharedFlow<String>()
    val snackbarEvents: SharedFlow<String> = _snackbarEvents.asSharedFlow()

    init {
        viewModelScope.launch {
            repository.cartQuantitiesFlow.collect { savedCart ->
                cartQuantitiesState.value = savedCart
            }
        }
        viewModelScope.launch {
            repository.storeConfigFlow.collect { savedConfig ->
                storeConfigState.value = savedConfig
            }
        }
        viewModelScope.launch {
            repository.ordersFlow.collect { savedOrders ->
                localOrdersState.value = savedOrders
            }
        }
    }

    val uiState: StateFlow<LuminarUiState> = combine(
        cartQuantitiesState,
        storeConfigState,
        selectedCandleState,
        checkoutFormState,
        showReviewDialogState,
        latestOrderReceiptState,
        localOrdersState
    ) { values ->
        @Suppress("UNCHECKED_CAST")
        val quantities = values[0] as Map<CandleId, Int>
        val config = values[1] as StoreConfig
        val selectedCandle = values[2] as CandleProduct?
        val form = values[3] as CheckoutFormState
        val showReview = values[4] as Boolean
        val receipt = values[5] as OrderRecord?
        @Suppress("UNCHECKED_CAST")
        val orders = values[6] as List<OrderRecord>

        LuminarUiState(
            cartQuantities = quantities,
            storeConfig = config,
            pricing = CartCalculator.calculate(quantities, config.shippingFeeCopOrNull),
            selectedCandleForDetail = selectedCandle,
            checkoutForm = form,
            showOrderReviewDialog = showReview,
            latestOrderReceipt = receipt,
            localOrders = orders
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = LuminarUiState()
    )

    fun addCandle(id: CandleId) {
        updateCart { current ->
            val next = (current[id] ?: 0) + 1
            current + (id to next)
        }
        viewModelScope.launch {
            _snackbarEvents.emit("Vela agregada al carrito")
        }
    }

    fun incrementCandle(id: CandleId) {
        updateCart { current ->
            current + (id to ((current[id] ?: 0) + 1))
        }
    }

    fun decrementCandle(id: CandleId) {
        updateCart { current ->
            val currentQty = current[id] ?: 0
            if (currentQty <= 1) {
                current - id
            } else {
                current + (id to (currentQty - 1))
            }
        }
    }

    fun removeCandle(id: CandleId) {
        updateCart { current -> current - id }
    }

    fun addCompleteCollection() {
        updateCart { current ->
            val mutable = current.toMutableMap()
            CandleId.entries.forEach { id ->
                mutable[id] = (mutable[id] ?: 0) + 1
            }
            mutable.toMap()
        }
        viewModelScope.launch {
            _snackbarEvents.emit("Colección Completa (5 velas · $70.000 COP) agregada al carrito")
        }
    }

    fun clearCart() {
        updateCart { emptyMap() }
    }

    private fun updateCart(transform: (Map<CandleId, Int>) -> Map<CandleId, Int>) {
        val updated = transform(cartQuantitiesState.value)
        cartQuantitiesState.value = updated
        viewModelScope.launch {
            repository.saveCartQuantities(updated)
        }
    }

    fun selectCandleForDetail(candle: CandleProduct?) {
        selectedCandleState.value = candle
    }

    fun updateFullName(value: String) {
        checkoutFormState.update { it.copy(fullName = value, fullNameError = null) }
    }

    fun updatePhone(value: String) {
        checkoutFormState.update { it.copy(phone = value, phoneError = null) }
    }

    fun updateDepartment(value: String) {
        checkoutFormState.update { it.copy(department = value, departmentError = null) }
    }

    fun updateCity(value: String) {
        checkoutFormState.update { it.copy(city = value, cityError = null) }
    }

    fun updateAddress(value: String) {
        checkoutFormState.update { it.copy(address = value, addressError = null) }
    }

    fun updatePaymentMethod(method: PaymentMethod) {
        checkoutFormState.update { it.copy(paymentMethod = method) }
    }

    fun updateOrderNotes(value: String) {
        checkoutFormState.update { it.copy(notes = value) }
    }

    fun requestOrderReview() {
        val pricing = uiState.value.pricing
        if (pricing.isEmpty) {
            viewModelScope.launch {
                _snackbarEvents.emit("Tu carrito está vacío. Agrega al menos una vela.")
            }
            return
        }

        val form = checkoutFormState.value
        val cleanName = form.fullName.trim()
        val cleanPhone = form.phone.filter { it.isDigit() }
        val cleanDepartment = form.department.trim()
        val cleanCity = form.city.trim()
        val cleanAddress = form.address.trim()

        val nameError = if (cleanName.length < 3) "Ingresa tu nombre completo" else null
        val phoneError = if (cleanPhone.length < 7) "Ingresa un número de teléfono válido" else null
        val deptError = if (cleanDepartment.isEmpty()) "Selecciona un departamento" else null
        val cityError = if (cleanCity.length < 2) "Ingresa tu ciudad o municipio" else null
        val addrError = if (cleanAddress.length < 5) "Ingresa tu dirección de entrega" else null

        checkoutFormState.value = form.copy(
            fullNameError = nameError,
            phoneError = phoneError,
            departmentError = deptError,
            cityError = cityError,
            addressError = addrError
        )

        if (listOf(nameError, phoneError, deptError, cityError, addrError).all { it == null }) {
            showReviewDialogState.value = true
        } else {
            viewModelScope.launch {
                _snackbarEvents.emit("Por favor completa todos los campos obligatorios del envío.")
            }
        }
    }

    fun dismissOrderReview() {
        showReviewDialogState.value = false
    }

    fun confirmOrder() {
        val currentState = uiState.value
        val pricing = currentState.pricing
        if (pricing.isEmpty) return

        val form = currentState.checkoutForm
        val now = Date()
        val numberSuffix = SimpleDateFormat("MMddHHmm", Locale.getDefault()).format(now)
        val formattedDate = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale("es", "CO")).format(now)

        val record = OrderRecord(
            orderNumber = "LUM-$numberSuffix",
            createdAtFormatted = formattedDate,
            customerName = form.fullName.trim(),
            customerPhone = form.phone.trim(),
            department = form.department.trim(),
            city = form.city.trim(),
            address = form.address.trim(),
            items = pricing.lineItems,
            grossSubtotalCop = pricing.grossSubtotalCop,
            completeCollectionsCount = pricing.completeCollectionsCount,
            collectionDiscountCop = pricing.collectionDiscountCop,
            productsTotalCop = pricing.productsTotalCop,
            shippingFeeCop = pricing.shippingFeeCop,
            paymentMethod = form.paymentMethod,
            status = OrderStatus.PENDIENTE_DE_PAGO,
            notes = form.notes.trim()
        )

        showReviewDialogState.value = false
        latestOrderReceiptState.value = record
        cartQuantitiesState.value = emptyMap()
        checkoutFormState.value = CheckoutFormState()

        viewModelScope.launch {
            repository.appendOrder(record)
            repository.saveCartQuantities(emptyMap())
            _snackbarEvents.emit("Pedido ${record.orderNumber} registrado con estado Pendiente de pago")
        }
    }

    fun dismissOrderReceipt() {
        latestOrderReceiptState.value = null
    }

    fun updateStoreConfig(newConfig: StoreConfig) {
        storeConfigState.value = newConfig
        viewModelScope.launch {
            repository.saveStoreConfig(newConfig)
            _snackbarEvents.emit("Configuración de LUMINAR guardada en este dispositivo")
        }
    }

    fun buildOrderShareText(order: OrderRecord): String {
        val itemsText = order.items.joinToString("\n") {
            "- ${it.quantity}x ${it.name}: ${formatCop(it.lineSubtotalCop)}"
        }
        val discountLine = if (order.collectionDiscountCop > 0) {
            "\nDescuento Colección Completa (${order.completeCollectionsCount}): -${formatCop(order.collectionDiscountCop)}"
        } else {
            ""
        }
        val shippingLine = if (order.shippingFeeCop != null) {
            formatCop(order.shippingFeeCop)
        } else {
            "Por confirmar"
        }
        return buildString {
            appendLine("PEDIDO ${order.orderNumber} — LUMINAR")
            appendLine("Estado: ${order.status.label}")
            appendLine("Fecha: ${order.createdAtFormatted}")
            appendLine()
            appendLine("Productos:")
            appendLine(itemsText)
            appendLine("Subtotal productos: ${formatCop(order.grossSubtotalCop)}$discountLine")
            appendLine("Total productos: ${formatCop(order.productsTotalCop)}")
            appendLine("Envío (${order.city}, ${order.department}): $shippingLine")
            if (order.shippingFeeCop != null) {
                appendLine("Total con envío: ${formatCop(order.grandTotalCop)}")
            }
            appendLine()
            appendLine("Cliente: ${order.customerName}")
            appendLine("Teléfono: ${order.customerPhone}")
            appendLine("Dirección: ${order.address}, ${order.city}, ${order.department}")
            appendLine("Método de pago: ${order.paymentMethod.displayName}")
            if (order.notes.isNotBlank()) {
                appendLine("Notas: ${order.notes}")
            }
        }
    }

    class Factory(private val repository: StoreRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return LuminarViewModel(repository) as T
        }
    }
}
