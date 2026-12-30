package com.universitaskuningan.lelaschips.ui.navigation

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.universitaskuningan.lelaschips.ui.components.LelasBottomNavBar
import com.universitaskuningan.lelaschips.ui.screens.*
import com.universitaskuningan.lelaschips.viewmodel.LelasViewModel

@Composable
fun LelasAppNavigation(
    lelasViewModel: LelasViewModel = viewModel()
) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route

    // Bottom Navigation Bar hanya tampil di 4 menu utama
    val bottomBarRoutes = setOf("home", "products", "orders", "profile")
    val showBottomBar = currentRoute in bottomBarRoutes

    // Helper agar navigasi antar tab utama selalu bersih dan tidak menumpuk
    fun navigateToTab(targetRoute: String) {
        if (targetRoute != currentRoute) {
            navController.navigate(targetRoute) {
                popUpTo("home") {
                    saveState = false
                }
                launchSingleTop = true
                restoreState = false
            }
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar && currentRoute != null) {
                LelasBottomNavBar(
                    currentRoute = currentRoute,
                    onNavigate = { targetRoute ->
                        navigateToTab(targetRoute)
                    }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            NavHost(
                navController = navController,
                startDestination = "splash"
            ) {
                // Halaman 1: Splash Screen
                composable("splash") {
                    SplashScreen(
                        onSplashFinished = {
                            navController.navigate("login") {
                                popUpTo("splash") { inclusive = true }
                            }
                        }
                    )
                }

                // Halaman 2: Login Screen
                composable("login") {
                    LoginScreen(
                        onLoginSuccess = {
                            navController.navigate("home") {
                                popUpTo("login") { inclusive = true }
                            }
                        },
                        onNavigateToRegister = { navController.navigate("register") },
                        onNavigateToForgotPassword = { navController.navigate("forgot_password") }
                    )
                }

                // Halaman 3: Register Screen
                composable("register") {
                    RegisterScreen(
                        onRegisterSuccess = {
                            Toast.makeText(context, "Pendaftaran berhasil!", Toast.LENGTH_SHORT).show()
                            navController.navigate("home") {
                                popUpTo("login") { inclusive = true }
                            }
                        },
                        onBackToLogin = { navController.popBackStack() }
                    )
                }

                // Halaman 4: Lupa Password
                composable("forgot_password") {
                    ForgotPasswordScreen(
                        onBackClick = { navController.popBackStack() }
                    )
                }

                // Halaman 5: Beranda (Home)
                composable("home") {
                    HomeScreen(
                        products = lelasViewModel.products,
                        cartItemCount = lelasViewModel.totalCartCount(),
                        unreadNotifCount = lelasViewModel.unreadNotificationCount(),
                        onProductClick = { product ->
                            lelasViewModel.selectedProduct.value = product
                            navController.navigate("product_detail")
                        },
                        onAddToCartClick = { product ->
                            lelasViewModel.addToCart(product, 1)
                            Toast.makeText(context, "${product.name} ditambahkan ke keranjang", Toast.LENGTH_SHORT).show()
                        },
                        onCategoryClick = { category ->
                            lelasViewModel.selectedCategory.value = category
                            navigateToTab("products")
                        },
                        onSeeAllProductsClick = {
                            lelasViewModel.selectedCategory.value = "Semua"
                            navigateToTab("products")
                        },
                        onCartClick = { navController.navigate("cart") },
                        onNotificationClick = { navController.navigate("notifications") }
                    )
                }

                // Halaman 6: Daftar Produk & Filter Kategori
                composable("products") {
                    ProductListScreen(
                        products = lelasViewModel.products,
                        initialCategory = lelasViewModel.selectedCategory.value,
                        cartItemCount = lelasViewModel.totalCartCount(),
                        onProductClick = { product ->
                            lelasViewModel.selectedProduct.value = product
                            navController.navigate("product_detail")
                        },
                        onAddToCartClick = { product ->
                            lelasViewModel.addToCart(product, 1)
                            Toast.makeText(context, "${product.name} ditambahkan ke keranjang", Toast.LENGTH_SHORT).show()
                        },
                        onCartClick = { navController.navigate("cart") }
                    )
                }

                // Halaman 7: Detail Produk
                composable("product_detail") {
                    val product = lelasViewModel.selectedProduct.value ?: lelasViewModel.products.first()
                    ProductDetailScreen(
                        product = product,
                        cartItemCount = lelasViewModel.totalCartCount(),
                        onBackClick = { navController.popBackStack() },
                        onCartClick = { navController.navigate("cart") },
                        onAddToCart = { prod, qty ->
                            lelasViewModel.addToCart(prod, qty)
                            Toast.makeText(context, "$qty ${prod.name} masuk keranjang", Toast.LENGTH_SHORT).show()
                        },
                        onBuyNow = { prod, qty ->
                            lelasViewModel.prepareDirectBuy(prod, qty)
                            navController.navigate("checkout")
                        }
                    )
                }

                // Halaman 8: Keranjang Belanja
                composable("cart") {
                    CartScreen(
                        cartItems = lelasViewModel.cartItems,
                        onBackClick = { navController.popBackStack() },
                        onToggleSelectAll = { lelasViewModel.toggleSelectAll(it) },
                        onToggleItemSelect = { lelasViewModel.toggleItemSelect(it) },
                        onIncreaseQty = { lelasViewModel.increaseQty(it) },
                        onDecreaseQty = { lelasViewModel.decreaseQty(it) },
                        onRemoveItem = { lelasViewModel.removeFromCart(it) },
                        onCheckoutClick = {
                            lelasViewModel.prepareCheckoutFromCart()
                            navController.navigate("checkout")
                        }
                    )
                }

                // Halaman 9: Checkout
                composable("checkout") {
                    CheckoutScreen(
                        items = lelasViewModel.checkoutItems.value,
                        addresses = lelasViewModel.addresses,
                        onBackClick = { navController.popBackStack() },
                        onManageAddressClick = { navController.navigate("addresses") },
                        onPlaceOrder = { address, courier, payment, shipping ->
                            lelasViewModel.placeOrder(address, courier, payment, shipping)
                            navController.navigate("order_success") {
                                popUpTo("home")
                            }
                        }
                    )
                }

                // Halaman 10: Pesanan Berhasil
                composable("order_success") {
                    val order = lelasViewModel.lastCreatedOrder.value
                    OrderSuccessScreen(
                        orderNumber = order?.orderNumber ?: "LC-2026001",
                        totalPayment = order?.totalPayment ?: 0,
                        paymentMethod = order?.paymentMethod ?: "BCA Virtual Account",
                        onViewOrdersClick = {
                            navigateToTab("orders")
                        },
                        onBackHomeClick = {
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                            }
                        }
                    )
                }

                // Halaman 11: Daftar Pesanan
                composable("orders") {
                    OrderListScreen(
                        orders = lelasViewModel.orders,
                        onOrderClick = { order ->
                            lelasViewModel.selectedOrder.value = order
                            navController.navigate("order_detail")
                        }
                    )
                }

                // Halaman 12: Detail & Lacak Pesanan
                composable("order_detail") {
                    val order = lelasViewModel.selectedOrder.value ?: lelasViewModel.orders.first()
                    OrderDetailScreen(
                        order = order,
                        onBackClick = { navController.popBackStack() }
                    )
                }

                // Halaman 13: Notifikasi
                composable("notifications") {
                    NotificationScreen(
                        notifications = lelasViewModel.notifications,
                        onBackClick = { navController.popBackStack() },
                        onNotificationClick = { lelasViewModel.markNotificationAsRead(it) }
                    )
                }

                // Halaman 14: Profil Pengguna
                composable("profile") {
                    ProfileScreen(
                        onAddressMenuClick = { navController.navigate("addresses") },
                        onOrdersMenuClick = { navigateToTab("orders") },
                        onNotificationsMenuClick = { navController.navigate("notifications") },
                        onLogoutClick = {
                            navController.navigate("login") {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    )
                }

                // Sub-Halaman 14: Manajemen Alamat Pengiriman
                composable("addresses") {
                    AddressListScreen(
                        addresses = lelasViewModel.addresses,
                        onBackClick = { navController.popBackStack() },
                        onAddAddress = { lelasViewModel.addAddress(it) }
                    )
                }
            }
        }
    }
}