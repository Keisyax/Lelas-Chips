package com.universitaskuningan.lelaschips.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.universitaskuningan.lelaschips.ui.components.MaroonOutlineButton
import com.universitaskuningan.lelaschips.ui.components.MaroonPrimaryButton
import com.universitaskuningan.lelaschips.ui.components.formatRupiah
import com.universitaskuningan.lelaschips.ui.theme.*

@Composable
fun OrderSuccessScreen(
    orderNumber: String,
    totalPayment: Int,
    paymentMethod: String,
    onViewOrdersClick: () -> Unit,
    onBackHomeClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureWhite)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(SoftGreenBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = SuccessGreen,
                modifier = Modifier.size(64.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Pesanan Berhasil Dibuat!",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = DarkText
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Terima kasih telah berbelanja di Lela's Chips. Pesanan Anda segera kami proses dan siapkan.",
            fontSize = 13.sp,
            color = SecondaryText,
            textAlign = TextAlign.Center,
            lineHeight = 19.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = LightGrayBg),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("No. Pesanan", fontSize = 13.sp, color = SecondaryText)
                    Text(orderNumber, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Metode Pembayaran", fontSize = 13.sp, color = SecondaryText)
                    Text(paymentMethod, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = DarkText)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Total Pembayaran", fontSize = 13.sp, color = SecondaryText)
                    Text(formatRupiah(totalPayment), fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = MaroonPrimary)
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        MaroonPrimaryButton(
            text = "Lihat Pesanan Saya",
            onClick = onViewOrdersClick
        )
        Spacer(modifier = Modifier.height(12.dp))
        MaroonOutlineButton(
            text = "Kembali ke Beranda",
            onClick = onBackHomeClick
        )
    }
}