package com.universitaskuningan.lelaschips.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.universitaskuningan.lelaschips.data.model.NotificationItem
import com.universitaskuningan.lelaschips.data.model.NotificationType
import com.universitaskuningan.lelaschips.ui.components.LelasTopBar
import com.universitaskuningan.lelaschips.ui.theme.*

@Composable
fun NotificationScreen(
    notifications: List<NotificationItem>,
    onBackClick: () -> Unit,
    onNotificationClick: (String) -> Unit
) {
    Scaffold(
        topBar = {
            LelasTopBar(title = "Notifikasi", onBackClick = onBackClick)
        },
        containerColor = LightGrayBg
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(notifications, key = { it.id }) { notif ->
                val (icon, iconBg, iconTint) = when (notif.type) {
                    NotificationType.ORDER_SUCCESS -> Triple(Icons.Default.CheckCircle, SoftGreenBg, SuccessGreen)
                    NotificationType.PAYMENT_SUCCESS -> Triple(Icons.Default.Payments, SoftBlueBg, InfoBlue)
                    NotificationType.ORDER_SHIPPED -> Triple(Icons.Default.LocalShipping, SoftYellowBg, MaroonPrimary)
                    NotificationType.PROMO -> Triple(Icons.Default.LocalOffer, SoftPinkBg, MaroonPrimary)
                }

                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (notif.isRead) PureWhite else SoftPinkBg
                    ),
                    border = BorderStroke(1.dp, BorderGray),
                    modifier = Modifier.clickable { onNotificationClick(notif.id) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(iconBg),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(22.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(notif.title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = DarkText)
                                Text(notif.time, fontSize = 11.sp, color = SecondaryText)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(notif.message, fontSize = 12.sp, color = SecondaryText, lineHeight = 17.sp)
                        }
                    }
                }
            }
        }
    }
}