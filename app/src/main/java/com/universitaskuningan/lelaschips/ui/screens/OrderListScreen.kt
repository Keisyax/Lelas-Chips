package com.universitaskuningan.lelaschips.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ReceiptLong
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
import com.universitaskuningan.lelaschips.data.model.Order
import com.universitaskuningan.lelaschips.ui.components.LelasTopBar
import com.universitaskuningan.lelaschips.ui.components.formatRupiah
import com.universitaskuningan.lelaschips.ui.components.getDrawableIdByName
import com.universitaskuningan.lelaschips.ui.theme.*

@Composable
fun OrderListScreen(
    orders: List<Order>,
    onOrderClick: (Order) -> Unit
) {
    var selectedTab by remember { mutableStateOf("Semua") }
    val tabs = listOf("Semua", "Dikemas", "Dikirim", "Selesai")

    val filteredOrders = remember(selectedTab, orders) {
        if (selectedTab == "Semua") orders
        else orders.filter { it.status.equals(selectedTab, ignoreCase = true) }
    }

    Scaffold(
        topBar = {
            LelasTopBar(title = "Pesanan Saya")
        },
        containerColor = LightGrayBg
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(PureWhite)
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                tabs.forEach { tab ->
                    val isSelected = selectedTab == tab
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(if (isSelected) MaroonPrimary else LightGrayBg)
                            .clickable { selectedTab = tab }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = tab,
                            color = if (isSelected) PureWhite else DarkText,
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                        )
                    }
                }
            }

            if (filteredOrders.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Outlined.ReceiptLong, contentDescription = null, tint = SecondaryText, modifier = Modifier.size(64.dp))
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Belum ada pesanan di status ini", fontSize = 14.sp, color = SecondaryText)
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredOrders, key = { it.id }) { order ->
                        val firstItem = order.items.firstOrNull()
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = PureWhite),
                            border = BorderStroke(1.dp, BorderGray),
                            modifier = Modifier.clickable { onOrderClick(order) }
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(order.orderNumber, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)
                                        Text(order.date, fontSize = 11.sp, color = SecondaryText)
                                    }
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(SoftYellowBg)
                                            .padding(horizontal = 10.dp, vertical = 4.dp)
                                    ) {
                                        Text(order.status, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaroonPrimary)
                                    }
                                }

                                HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp), color = BorderGray)

                                if (firstItem != null) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Image(
                                            painter = painterResource(id = getDrawableIdByName(firstItem.product.imageResName)),
                                            contentDescription = firstItem.product.name,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .size(56.dp)
                                                .clip(RoundedCornerShape(10.dp))
                                                .background(LightGrayBg)
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(firstItem.product.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)
                                            Text(
                                                text = if (order.items.size > 1) "${firstItem.quantity} bungkus (+${order.items.size - 1} produk lainnya)"
                                                else "${firstItem.quantity} bungkus",
                                                fontSize = 12.sp,
                                                color = SecondaryText
                                            )
                                        }
                                    }
                                }

                                HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp), color = BorderGray)

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text("Total Belanja", fontSize = 11.sp, color = SecondaryText)
                                        Text(formatRupiah(order.totalPayment), fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = MaroonPrimary)
                                    }
                                    OutlinedButton(
                                        onClick = { onOrderClick(order) },
                                        shape = RoundedCornerShape(10.dp),
                                        border = BorderStroke(1.dp, MaroonPrimary),
                                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                                        modifier = Modifier.height(34.dp)
                                    ) {
                                        Text("Detail Pesanan", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaroonPrimary)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}