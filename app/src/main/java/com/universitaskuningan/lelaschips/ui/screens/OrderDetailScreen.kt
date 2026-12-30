package com.universitaskuningan.lelaschips.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
fun OrderDetailScreen(
    order: Order,
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            LelasTopBar(title = "Detail Pesanan", onBackClick = onBackClick)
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
                    colors = CardDefaults.cardColors(containerColor = MaroonPrimary)
                ) {
                    Column(modifier = Modifier.padding(18.dp).fillMaxWidth()) {
                        Text("Status: ${order.status}", color = GoldenYellow, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("No. Pesanan: ${order.orderNumber} • ${order.date}", color = PureWhite.copy(alpha = 0.9f), fontSize = 12.sp)
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, BorderGray)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text("Status Pengiriman", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        Spacer(modifier = Modifier.height(12.dp))
                        order.timeline.forEach { step ->
                            Row(
                                modifier = Modifier.padding(vertical = 6.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(22.dp)
                                        .clip(CircleShape)
                                        .background(if (step.isCompleted) SuccessGreen else BorderGray),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (step.isCompleted) {
                                        Icon(Icons.Default.Check, contentDescription = null, tint = PureWhite, modifier = Modifier.size(14.dp))
                                    }
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(step.title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)
                                    Text(step.subtitle, fontSize = 12.sp, color = SecondaryText)
                                }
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
                        Text("Info Pengiriman", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Kurir: ${order.courierName}", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = MaroonPrimary)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("${order.address.recipientName} (${order.address.phoneNumber})", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        Text(order.address.fullAddress, fontSize = 12.sp, color = SecondaryText, lineHeight = 17.sp)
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
                        Text("Rincian Produk", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        Spacer(modifier = Modifier.height(10.dp))
                        order.items.forEach { item ->
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Image(
                                    painter = painterResource(id = getDrawableIdByName(item.product.imageResName)),
                                    contentDescription = item.product.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.size(50.dp).clip(RoundedCornerShape(8.dp))
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(item.product.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)
                                    Text("${item.quantity} x ${formatRupiah(item.product.price)}", fontSize = 12.sp, color = SecondaryText)
                                }
                                Text(formatRupiah(item.product.price * item.quantity), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)
                            }
                        }
                        HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp), color = BorderGray)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Metode Pembayaran", fontSize = 12.sp, color = SecondaryText)
                            Text(order.paymentMethod, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = DarkText)
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Total Pembayaran", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText)
                            Text(formatRupiah(order.totalPayment), fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = MaroonPrimary)
                        }
                    }
                }
            }
        }
    }
}