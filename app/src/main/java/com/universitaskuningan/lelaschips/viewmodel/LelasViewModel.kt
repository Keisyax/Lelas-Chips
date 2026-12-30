package com.universitaskuningan.lelaschips.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.universitaskuningan.lelaschips.data.dummy.DummyData
import com.universitaskuningan.lelaschips.data.model.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class LelasViewModel : ViewModel() {

    val products = DummyData.products

    // Keranjang Belanja (awal diisi 2 produk contoh agar langsung terlihat saat dicoba)
    val cartItems = mutableStateListOf(
        CartItem(product = products[0], quantity = 2, isSelected = true),
        CartItem(product = products[1], quantity = 1, isSelected = true)
    )

    // Daftar Alamat & Notifikasi
    val addresses = mutableStateListOf<Address>().apply { addAll(DummyData.addresses) }
    val notifications = mutableStateListOf<NotificationItem>().apply { addAll(DummyData.notifications) }

    // Daftar Riwayat Pesanan
    val orders = mutableStateListOf<Order>().apply {
        add(
            Order(
                id = "ord_001",
                orderNumber = "LC-20261214-001",
                date = "14 Des 2026",
                status = "Dikirim",
                items = listOf(CartItem(products[0], 2), CartItem(products[3], 1)),
                address = DummyData.addresses[0],
                courierName = "J&T Express (Reguler)",
                paymentMethod = "BCA Virtual Account",
                subtotal = 51000,
                shippingCost = 12000,
                serviceFee = 1000,
                totalPayment = 64000,
                timeline = listOf(
                    OrderTimelineStep("Pesanan Dibuat", "14 Des 2026, 09:15 WIB", true),
                    OrderTimelineStep("Pembayaran Dikonfirmasi", "14 Des 2026, 09:17 WIB", true),
                    OrderTimelineStep("Pesanan Dikemas Penjual", "14 Des 2026, 11:00 WIB", true),
                    OrderTimelineStep("Dalam Pengiriman Kurir", "14 Des 2026, 14:30 WIB", true),
                    OrderTimelineStep("Pesanan Tiba di Tujuan", "Estimasi tiba hari ini", false)
                )
            )
        )
    }

    // State Navigasi & Data Terpilih
    val selectedCategory = mutableStateOf("Semua")
    val selectedProduct = mutableStateOf<Product?>(null)
    val selectedOrder = mutableStateOf<Order?>(null)
    val checkoutItems = mutableStateOf<List<CartItem>>(emptyList())
    val lastCreatedOrder = mutableStateOf<Order?>(null)

    fun totalCartCount(): Int = cartItems.sumOf { it.quantity }

    fun unreadNotificationCount(): Int = notifications.count { !it.isRead }

    fun addToCart(product: Product, qty: Int = 1) {
        val index = cartItems.indexOfFirst { it.product.id == product.id }
        if (index != -1) {
            val current = cartItems[index]
            cartItems[index] = current.copy(quantity = current.quantity + qty, isSelected = true)
        } else {
            cartItems.add(CartItem(product = product, quantity = qty, isSelected = true))
        }
    }

    fun toggleSelectAll(selected: Boolean) {
        for (i in cartItems.indices) {
            cartItems[i] = cartItems[i].copy(isSelected = selected)
        }
    }

    fun toggleItemSelect(productId: String) {
        val index = cartItems.indexOfFirst { it.product.id == productId }
        if (index != -1) {
            cartItems[index] = cartItems[index].copy(isSelected = !cartItems[index].isSelected)
        }
    }

    fun increaseQty(productId: String) {
        val index = cartItems.indexOfFirst { it.product.id == productId }
        if (index != -1) {
            val current = cartItems[index]
            if (current.quantity < current.product.stock) {
                cartItems[index] = current.copy(quantity = current.quantity + 1)
            }
        }
    }

    fun decreaseQty(productId: String) {
        val index = cartItems.indexOfFirst { it.product.id == productId }
        if (index != -1) {
            val current = cartItems[index]
            if (current.quantity > 1) {
                cartItems[index] = current.copy(quantity = current.quantity - 1)
            } else {
                cartItems.removeAt(index)
            }
        }
    }

    fun removeFromCart(productId: String) {
        cartItems.removeAll { it.product.id == productId }
    }

    fun prepareCheckoutFromCart() {
        checkoutItems.value = cartItems.filter { it.isSelected }
    }

    fun prepareDirectBuy(product: Product, qty: Int) {
        checkoutItems.value = listOf(CartItem(product = product, quantity = qty, isSelected = true))
    }

    fun placeOrder(
        address: Address,
        courierName: String,
        paymentMethod: String,
        shippingCost: Int
    ): Order {
        val itemsToOrder = checkoutItems.value
        val subtotal = itemsToOrder.sumOf { it.product.price * it.quantity }
        val serviceFee = 1000
        val total = subtotal + shippingCost + serviceFee
        val today = SimpleDateFormat("dd MMM yyyy", Locale("id", "ID")).format(Date())
        val orderNum = "LC-${System.currentTimeMillis().toString().takeLast(6)}"

        val newOrder = Order(
            id = "ord_${System.currentTimeMillis()}",
            orderNumber = orderNum,
            date = today,
            status = "Dikemas",
            items = itemsToOrder,
            address = address,
            courierName = courierName,
            paymentMethod = paymentMethod,
            subtotal = subtotal,
            shippingCost = shippingCost,
            serviceFee = serviceFee,
            totalPayment = total,
            timeline = listOf(
                OrderTimelineStep("Pesanan Dibuat", "$today, Baru saja", true),
                OrderTimelineStep("Pembayaran Dikonfirmasi", "$today, Baru saja", true),
                OrderTimelineStep("Sedang Dikemas Penjual", "Tim Lela's Chips sedang menyiapkan pesananmu", true),
                OrderTimelineStep("Diserahkan ke Kurir", "Menunggu penjemputan kurir", false)
            )
        )

        orders.add(0, newOrder)
        lastCreatedOrder.value = newOrder

        // Hapus item yang sudah di-checkout dari keranjang
        val orderedIds = itemsToOrder.map { it.product.id }.toSet()
        cartItems.removeAll { it.product.id in orderedIds }

        // Tambah notifikasi baru
        notifications.add(
            0,
            NotificationItem(
                id = "notif_${System.currentTimeMillis()}",
                type = NotificationType.ORDER_SUCCESS,
                title = "Pesanan $orderNum Berhasil!",
                message = "Pesananmu senilai Rp $total sedang dikemas. Cek detail pesanan untuk memantau pengiriman.",
                time = "Baru saja",
                isRead = false
            )
        )

        return newOrder
    }

    fun markNotificationAsRead(id: String) {
        val index = notifications.indexOfFirst { it.id == id }
        if (index != -1) {
            notifications[index] = notifications[index].copy(isRead = true)
        }
    }

    fun addAddress(address: Address) {
        addresses.add(address)
    }
}