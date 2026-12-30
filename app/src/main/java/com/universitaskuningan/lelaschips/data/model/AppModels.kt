package com.universitaskuningan.lelaschips.data.model

data class Product(
    val id: String = "",
    val name: String = "",
    val category: String = "",
    val subtitle: String = "",
    val weight: String = "200gr",
    val price: Int = 0,
    val originalPrice: Int? = null,
    val discountPercent: Int? = null,
    val rating: Double = 4.9,
    val soldCount: String = "1rb+",
    val stock: Int = 100,
    val badge: String? = null,
    val description: String = "",
    val specification: String = "",
    val imageResName: String = ""
)

data class CartItem(
    val product: Product,
    val quantity: Int = 1,
    val isSelected: Boolean = true
)

data class Address(
    val id: String = "",
    val recipientName: String = "",
    val label: String = "Rumah",
    val phoneNumber: String = "",
    val fullAddress: String = "",
    val isPrimary: Boolean = false
)

data class OrderTimeline(
    val title: String,
    val subtitle: String,
    val isCompleted: Boolean,
    val isCurrent: Boolean = false
)

typealias OrderTimelineStep = OrderTimeline

data class Order(
    val id: String = "",
    val orderNumber: String = "",
    val date: String = "",
    val status: String = "Dikemas",
    val items: List<CartItem> = emptyList(),
    val address: Address = Address(),
    val courierName: String = "J&T Express (Reguler)",
    val shippingCost: Int = 12000,
    val serviceFee: Int = 1000,
    val discountVoucher: Int = 0,
    val paymentMethod: String = "BCA Virtual Account",
    val subtotal: Int = 0,
    val totalPayment: Int = 0,
    val timeline: List<OrderTimeline> = emptyList()
)

enum class NotificationType {
    ORDER_SUCCESS,
    PAYMENT_SUCCESS,
    ORDER_SHIPPED,
    PROMO
}

data class NotificationItem(
    val id: String = "",
    val type: NotificationType,
    val title: String,
    val message: String,
    val time: String,
    val isRead: Boolean = false
)