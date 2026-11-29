package com.example

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalFlorist
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.CandleDetailBottomSheet
import com.example.ui.screens.CartCheckoutScreen
import com.example.ui.screens.CatalogScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.StoreConfigScreen
import com.example.ui.state.LuminarViewModel
import com.example.ui.theme.LuminarCream
import com.example.ui.theme.LuminarCreamSurface
import com.example.ui.theme.LuminarDisplayFontFamily
import com.example.ui.theme.LuminarViolet
import com.example.ui.theme.LuminarVioletSoft
import kotlinx.coroutines.launch

enum class LuminarTab(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
) {
    INICIO("Inicio", Icons.Filled.Home, Icons.Outlined.Home, "nav_inicio"),
    AROMAS("Aromas", Icons.Filled.LocalFlorist, Icons.Outlined.LocalFlorist, "nav_aromas"),
    CARRITO("Carrito", Icons.Filled.ShoppingCart, Icons.Outlined.ShoppingCart, "nav_carrito"),
    AJUSTES("Ajustes", Icons.Filled.Settings, Icons.Outlined.Settings, "nav_ajustes")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LuminarApp(
    viewModel: LuminarViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var currentTab by rememberSaveable { mutableStateOf(LuminarTab.INICIO) }
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(viewModel) {
        viewModel.snackbarEvents.collect { message ->
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(message)
        }
    }

    if (currentTab != LuminarTab.INICIO) {
        BackHandler {
            currentTab = LuminarTab.INICIO
        }
    }

    val selectedCandle = uiState.selectedCandleForDetail
    if (selectedCandle != null) {
        CandleDetailBottomSheet(
            product = selectedCandle,
            quantityInCart = uiState.cartQuantities[selectedCandle.id] ?: 0,
            onDismiss = { viewModel.selectCandleForDetail(null) },
            onAddToCart = { viewModel.addCandle(selectedCandle.id) },
            onIncrement = { viewModel.incrementCandle(selectedCandle.id) },
            onDecrement = { viewModel.decrementCandle(selectedCandle.id) }
        )
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 680.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = LuminarCream,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                CenterAlignedTopAppBar(
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = LuminarCreamSurface
                    ),
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.ic_luminar_brand_icon),
                                contentDescription = "Icono oficial LUMINAR",
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(RoundedCornerShape(9.dp))
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "LUMINAR",
                                fontFamily = LuminarDisplayFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 23.sp,
                                letterSpacing = 0.5.sp,
                                color = LuminarViolet
                            )
                        }
                    },
                    actions = {
                        IconButton(
                            onClick = { currentTab = LuminarTab.CARRITO },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("topbar_cart_button")
                        ) {
                            BadgedBox(
                                badge = {
                                    if (uiState.pricing.totalUnits > 0) {
                                        Badge {
                                            Text(uiState.pricing.totalUnits.toString())
                                        }
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ShoppingCart,
                                    contentDescription = "Ir al carrito (${uiState.pricing.totalUnits} velas)",
                                    tint = LuminarViolet
                                )
                            }
                        }
                    }
                )
            },
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar(
                        containerColor = LuminarCreamSurface
                    ) {
                        LuminarTab.entries.forEach { tab ->
                            val selected = currentTab == tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { currentTab = tab },
                                modifier = Modifier.testTag(tab.testTag),
                                colors = NavigationBarItemDefaults.colors(
                                    indicatorColor = LuminarVioletSoft,
                                    selectedIconColor = LuminarViolet,
                                    selectedTextColor = LuminarViolet
                                ),
                                icon = {
                                    TabIconWithOptionalBadge(
                                        tab = tab,
                                        selected = selected,
                                        cartUnits = uiState.pricing.totalUnits
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.label,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        containerColor = LuminarCreamSurface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        Spacer(modifier = Modifier.height(12.dp))
                        LuminarTab.entries.forEach { tab ->
                            val selected = currentTab == tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { currentTab = tab },
                                modifier = Modifier.testTag("rail_${tab.testTag}"),
                                icon = {
                                    TabIconWithOptionalBadge(
                                        tab = tab,
                                        selected = selected,
                                        cartUnits = uiState.pricing.totalUnits
                                    )
                                },
                                label = { Text(tab.label) }
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    when (currentTab) {
                        LuminarTab.INICIO -> {
                            HomeScreen(
                                cartQuantities = uiState.cartQuantities,
                                storeConfig = uiState.storeConfig,
                                onAddCandle = viewModel::addCandle,
                                onIncrementCandle = viewModel::incrementCandle,
                                onDecrementCandle = viewModel::decrementCandle,
                                onAddCollection = viewModel::addCompleteCollection,
                                onOpenCandleDetail = viewModel::selectCandleForDetail,
                                onNavigateToCart = { currentTab = LuminarTab.CARRITO },
                                onNavigateToConfig = { currentTab = LuminarTab.AJUSTES }
                            )
                        }
                        LuminarTab.AROMAS -> {
                            CatalogScreen(
                                cartQuantities = uiState.cartQuantities,
                                onAddCandle = viewModel::addCandle,
                                onIncrementCandle = viewModel::incrementCandle,
                                onDecrementCandle = viewModel::decrementCandle,
                                onAddCollection = viewModel::addCompleteCollection,
                                onOpenCandleDetail = viewModel::selectCandleForDetail
                            )
                        }
                        LuminarTab.CARRITO -> {
                            CartCheckoutScreen(
                                pricing = uiState.pricing,
                                storeConfig = uiState.storeConfig,
                                checkoutForm = uiState.checkoutForm,
                                showOrderReviewDialog = uiState.showOrderReviewDialog,
                                latestOrderReceipt = uiState.latestOrderReceipt,
                                onIncrementCandle = viewModel::incrementCandle,
                                onDecrementCandle = viewModel::decrementCandle,
                                onRemoveCandle = viewModel::removeCandle,
                                onAddCollection = viewModel::addCompleteCollection,
                                onClearCart = viewModel::clearCart,
                                onExploreCatalog = { currentTab = LuminarTab.AROMAS },
                                onFullNameChange = viewModel::updateFullName,
                                onPhoneChange = viewModel::updatePhone,
                                onDepartmentChange = viewModel::updateDepartment,
                                onCityChange = viewModel::updateCity,
                                onAddressChange = viewModel::updateAddress,
                                onPaymentMethodChange = viewModel::updatePaymentMethod,
                                onNotesChange = viewModel::updateOrderNotes,
                                onToggleGiftDedication = viewModel::toggleGiftDedication,
                                onDedicationToChange = viewModel::updateDedicationTo,
                                onDedicationMessageChange = viewModel::updateDedicationMessage,
                                onDedicationFromChange = viewModel::updateDedicationFrom,
                                onClearDedicationMessage = viewModel::clearDedicationMessage,
                                onRequestOrderReview = viewModel::requestOrderReview,
                                onDismissOrderReview = viewModel::dismissOrderReview,
                                onConfirmOrder = viewModel::confirmOrder,
                                onDismissReceipt = viewModel::dismissOrderReceipt,
                                buildOrderShareText = viewModel::buildOrderShareText,
                                onShowMessage = { msg ->
                                    coroutineScope.launch { snackbarHostState.showSnackbar(msg) }
                                }
                            )
                        }
                        LuminarTab.AJUSTES -> {
                            StoreConfigScreen(
                                storeConfig = uiState.storeConfig,
                                localOrders = uiState.localOrders,
                                onSaveConfig = viewModel::updateStoreConfig
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TabIconWithOptionalBadge(
    tab: LuminarTab,
    selected: Boolean,
    cartUnits: Int
) {
    val icon = if (selected) tab.selectedIcon else tab.unselectedIcon
    if (tab == LuminarTab.CARRITO && cartUnits > 0) {
        BadgedBox(
            badge = {
                Badge {
                    Text(cartUnits.toString())
                }
            }
        ) {
            Icon(imageVector = icon, contentDescription = tab.label)
        }
    } else {
        Icon(imageVector = icon, contentDescription = tab.label)
    }
}
