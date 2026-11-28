package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.model.CandleId
import com.example.domain.model.OrderItemSnapshot
import com.example.domain.model.OrderRecord
import com.example.domain.model.OrderStatus
import com.example.domain.model.PaymentMethod
import com.example.domain.model.StoreConfig
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.luminarDataStore: DataStore<Preferences> by preferencesDataStore(name = "luminar_store_prefs")

class StoreRepository(private val context: Context) {

    private object Keys {
        val CART_JSON = stringPreferencesKey("cart_quantities_json")
        val STORE_CONFIG_JSON = stringPreferencesKey("store_config_json")
        val ORDERS_JSON = stringPreferencesKey("local_orders_json")
    }

    val cartQuantitiesFlow: Flow<Map<CandleId, Int>> = context.luminarDataStore.data.map { prefs ->
        decodeCart(prefs[Keys.CART_JSON])
    }

    val storeConfigFlow: Flow<StoreConfig> = context.luminarDataStore.data.map { prefs ->
        decodeConfig(prefs[Keys.STORE_CONFIG_JSON])
    }

    val ordersFlow: Flow<List<OrderRecord>> = context.luminarDataStore.data.map { prefs ->
        decodeOrders(prefs[Keys.ORDERS_JSON])
    }

    suspend fun saveCartQuantities(quantities: Map<CandleId, Int>) {
        context.luminarDataStore.edit { prefs ->
            prefs[Keys.CART_JSON] = encodeCart(quantities)
        }
    }

    suspend fun saveStoreConfig(config: StoreConfig) {
        context.luminarDataStore.edit { prefs ->
            prefs[Keys.STORE_CONFIG_JSON] = encodeConfig(config)
        }
    }

    suspend fun appendOrder(order: OrderRecord) {
        context.luminarDataStore.edit { prefs ->
            val current = decodeOrders(prefs[Keys.ORDERS_JSON])
            val updated = listOf(order) + current
            prefs[Keys.ORDERS_JSON] = encodeOrders(updated)
        }
    }

    private fun encodeCart(quantities: Map<CandleId, Int>): String {
        val obj = JSONObject()
        quantities.forEach { (id, qty) ->
            if (qty > 0) obj.put(id.key, qty)
        }
        return obj.toString()
    }

    private fun decodeCart(raw: String?): Map<CandleId, Int> {
        if (raw.isNullOrBlank()) return emptyMap()
        return try {
            val obj = JSONObject(raw)
            val map = mutableMapOf<CandleId, Int>()
            CandleId.entries.forEach { id ->
                val qty = obj.optInt(id.key, 0)
                if (qty > 0) map[id] = qty
            }
            map
        } catch (_: Exception) {
            emptyMap()
        }
    }

    private fun encodeConfig(config: StoreConfig): String {
        return JSONObject().apply {
            put("nequiNumber", config.nequiNumber)
            put("nequiHolder", config.nequiHolder)
            put("bankName", config.bankName)
            put("bankAccountType", config.bankAccountType)
            put("bankAccountNumber", config.bankAccountNumber)
            put("bankAccountHolder", config.bankAccountHolder)
            put("shippingFeeCopText", config.shippingFeeCopText)
            put("shippingConditions", config.shippingConditions)
            put("whatsappNumber", config.whatsappNumber)
            put("instagramHandle", config.instagramHandle)
            put("facebookHandle", config.facebookHandle)
            put("tiktokHandle", config.tiktokHandle)
            put("brandHistory", config.brandHistory)
        }.toString()
    }

    private fun decodeConfig(raw: String?): StoreConfig {
        if (raw.isNullOrBlank()) return StoreConfig()
        return try {
            val obj = JSONObject(raw)
            StoreConfig(
                nequiNumber = obj.optString("nequiNumber", ""),
                nequiHolder = obj.optString("nequiHolder", ""),
                bankName = obj.optString("bankName", ""),
                bankAccountType = obj.optString("bankAccountType", ""),
                bankAccountNumber = obj.optString("bankAccountNumber", ""),
                bankAccountHolder = obj.optString("bankAccountHolder", ""),
                shippingFeeCopText = obj.optString("shippingFeeCopText", ""),
                shippingConditions = obj.optString("shippingConditions", ""),
                whatsappNumber = obj.optString("whatsappNumber", ""),
                instagramHandle = obj.optString("instagramHandle", ""),
                facebookHandle = obj.optString("facebookHandle", ""),
                tiktokHandle = obj.optString("tiktokHandle", ""),
                brandHistory = obj.optString("brandHistory", "")
            )
        } catch (_: Exception) {
            StoreConfig()
        }
    }

    private fun encodeOrders(orders: List<OrderRecord>): String {
        val arr = JSONArray()
        orders.forEach { order ->
            val itemsArr = JSONArray()
            order.items.forEach { item ->
                itemsArr.put(
                    JSONObject().apply {
                        put("candleId", item.candleId.key)
                        put("name", item.name)
                        put("unitPriceCop", item.unitPriceCop)
                        put("quantity", item.quantity)
                    }
                )
            }
            arr.put(
                JSONObject().apply {
                    put("orderNumber", order.orderNumber)
                    put("createdAtFormatted", order.createdAtFormatted)
                    put("customerName", order.customerName)
                    put("customerPhone", order.customerPhone)
                    put("department", order.department)
                    put("city", order.city)
                    put("address", order.address)
                    put("items", itemsArr)
                    put("grossSubtotalCop", order.grossSubtotalCop)
                    put("completeCollectionsCount", order.completeCollectionsCount)
                    put("collectionDiscountCop", order.collectionDiscountCop)
                    put("productsTotalCop", order.productsTotalCop)
                    if (order.shippingFeeCop != null) {
                        put("shippingFeeCop", order.shippingFeeCop)
                    } else {
                        put("shippingFeeCop", JSONObject.NULL)
                    }
                    put("paymentMethod", order.paymentMethod.name)
                    put("status", order.status.name)
                    put("notes", order.notes)
                }
            )
        }
        return arr.toString()
    }

    private fun decodeOrders(raw: String?): List<OrderRecord> {
        if (raw.isNullOrBlank()) return emptyList()
        return try {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val itemsArr = obj.getJSONArray("items")
                    val items = buildList {
                        for (j in 0 until itemsArr.length()) {
                            val itemObj = itemsArr.getJSONObject(j)
                            val candleId = CandleId.fromKey(itemObj.optString("candleId")) ?: continue
                            add(
                                OrderItemSnapshot(
                                    candleId = candleId,
                                    name = itemObj.getString("name"),
                                    unitPriceCop = itemObj.getInt("unitPriceCop"),
                                    quantity = itemObj.getInt("quantity")
                                )
                            )
                        }
                    }
                    val shippingFee = if (obj.isNull("shippingFeeCop")) {
                        null
                    } else {
                        obj.optInt("shippingFeeCop")
                    }
                    val method = runCatching {
                        PaymentMethod.valueOf(obj.optString("paymentMethod"))
                    }.getOrDefault(PaymentMethod.NEQUI)
                    val status = runCatching {
                        OrderStatus.valueOf(obj.optString("status"))
                    }.getOrDefault(OrderStatus.PENDIENTE_DE_PAGO)

                    add(
                        OrderRecord(
                            orderNumber = obj.getString("orderNumber"),
                            createdAtFormatted = obj.getString("createdAtFormatted"),
                            customerName = obj.getString("customerName"),
                            customerPhone = obj.getString("customerPhone"),
                            department = obj.getString("department"),
                            city = obj.getString("city"),
                            address = obj.getString("address"),
                            items = items,
                            grossSubtotalCop = obj.getInt("grossSubtotalCop"),
                            completeCollectionsCount = obj.getInt("completeCollectionsCount"),
                            collectionDiscountCop = obj.getInt("collectionDiscountCop"),
                            productsTotalCop = obj.getInt("productsTotalCop"),
                            shippingFeeCop = shippingFee,
                            paymentMethod = method,
                            status = status,
                            notes = obj.optString("notes", "")
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }
}
