package com.universitaskuningan.lelaschips.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.universitaskuningan.lelaschips.data.model.Address
import com.universitaskuningan.lelaschips.data.model.CartItem
import com.universitaskuningan.lelaschips.ui.components.*
import com.universitaskuningan.lelaschips.ui.theme.*

@Composable
fun CheckoutScreen(
    items: List<CartItem>,
    addresses: List<Address>,
    onBackClick: () -> Unit,
    onManageAddressClick: () -> Unit,
    onPlaceOrder: (Address, String, String, Int) -> Unit
) {
    var selectedAddress by remember(addresses) {
        mutableStateOf(addresses.firstOrNull { it.isPrimary } ?: addresses.firstOrNull() ?: Address())
    }
    var selectedCourier by remember { mutableStateOf("J&T Express (Reguler)") }
    var selectedPayment by remember { mutableStateOf("BCA Virtual Account") }
    var showCourierDialog by remember { mutableStateOf(false) }
    var showPaymentDialog by remember { mutableStateOf(false) }

    val couriers = listOf(
        "J&T Express (Reguler)" to 12000,
        "JNE REG" to 13000,
        "SiCepat BEST" to 15000,
        "Ambil di Toko (Kuningan)" to 0
    )
    val paymentMethods = listOf(
        "BCA Virtual Account",
        "BRI Virtual Account",
        "Mandiri Virtual Account",
        "QRIS (GoPay / OVO / DANA)",
        "COD (Bayar di Tempat)"
    )

    val shippingCost = couriers.firstOrNull { it.first == selectedCourier }?.second ?: 12000
    val serviceFee = 1000
    val subtotal = items.sumOf { it.product.price * it.quantity }
    val totalPayment = subtotal + shippingCost + serviceFee

    Scaffold(
        topBar = {
            LelasTopBar(title = "Checkout", onBackClick = onBackClick)
        },
        bottomBar = {
            Surface(color = PureWhite, shadowElevation = 10.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Total Tagihan", fontSize = 12.sp, color = SecondaryText)
                        Text(
                            text = formatRupiah(totalPayment),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaroonPrimary
                        )
                    }
                    Button(
                        onClick = { onPlaceOrder(selectedAddress, selectedCourier, selectedPayment, shippingCost) },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaroonPrimary,
                            contentColor = PureWhite
                        ),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Text("Buat Pesanan", fontSize = 14.sp, color = PureWhite, fontWeight = FontWeight.Bold)
                    }
                }
            }
        },
        containerColor = LightGrayBg
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, BorderGray),
                    modifier = Modifier.clickable { onManageAddressClick() }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.LocationOn, contentDescription = null, tint = MaroonPrimary, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Alamat Pengiriman", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText)
                            }
                            Text("Ubah", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaroonPrimary)
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "${selectedAddress.recipientName} (${selectedAddress.label}) • ${selectedAddress.phoneNumber}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = DarkText
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = selectedAddress.fullAddress,
                            fontSize = 12.sp,
                            color = SecondaryText,
                            lineHeight = 17.sp
                        )
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, BorderGray)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Produk Dipesan", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        Spacer(modifier = Modifier.height(12.dp))
                        items.forEachIndexed { index, item ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Image(
                                    painter = painterResource(id = getDrawableIdByName(item.product.imageResName)),
                                    contentDescription = item.product.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(56.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(LightGrayBg)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(item.product.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)
                                    Text("${item.quantity} x ${formatRupiah(item.product.price)}", fontSize = 12.sp, color = SecondaryText)
                                }
                                Text(
                                    text = formatRupiah(item.product.price * item.quantity),
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaroonPrimary
                                )
                            }
                            if (index < items.lastIndex) {
                                HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp), color = BorderGray)
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, BorderGray)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { showCourierDialog = true }
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.LocalShipping, contentDescription = null, tint = MaroonPrimary, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text("Opsi Pengiriman", fontSize = 12.sp, color = SecondaryText)
                                    Text(selectedCourier, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)
                                }
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(formatRupiah(shippingCost), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = MaroonPrimary)
                                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = SecondaryText)
                            }
                        }

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = BorderGray)

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { showPaymentDialog = true }
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Payment, contentDescription = null, tint = MaroonPrimary, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text("Metode Pembayaran", fontSize = 12.sp, color = SecondaryText)
                                    Text(selectedPayment, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)
                                }
                            }
                            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = SecondaryText)
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, BorderGray)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Rincian Pembayaran", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        Spacer(modifier = Modifier.height(10.dp))
                        SummaryRow("Subtotal Produk", formatRupiah(subtotal))
                        SummaryRow("Biaya Pengiriman", formatRupiah(shippingCost))
                        SummaryRow("Biaya Layanan", formatRupiah(serviceFee))
                        HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp), color = BorderGray)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Total Pembayaran", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText)
                            Text(formatRupiah(totalPayment), fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = MaroonPrimary)
                        }
                    }
                }
            }
        }
    }

    if (showCourierDialog) {
        AlertDialog(
            onDismissRequest = { showCourierDialog = false },
            title = { Text("Pilih Kurir Pengiriman", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    couriers.forEach { (name, cost) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedCourier = name
                                    showCourierDialog = false
                                }
                                .padding(vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(name, fontSize = 13.sp, color = DarkText)
                            Text(formatRupiah(cost), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = MaroonPrimary)
                        }
                    }
                }
            },
            confirmButton = {}
        )
    }

    if (showPaymentDialog) {
        AlertDialog(
            onDismissRequest = { showPaymentDialog = false },
            title = { Text("Pilih Metode Pembayaran", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    paymentMethods.forEach { method ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedPayment = method
                                    showPaymentDialog = false
                                }
                                .padding(vertical = 10.dp)
                        ) {
                            Text(method, fontSize = 13.sp, color = DarkText)
                        }
                    }
                }
            },
            confirmButton = {}
        )
    }
}

@Composable
private fun SummaryRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 13.sp, color = SecondaryText)
        Text(value, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = DarkText)
    }
}