package com.universitaskuningan.lelaschips.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.universitaskuningan.lelaschips.data.model.Address
import com.universitaskuningan.lelaschips.ui.components.LelasTopBar
import com.universitaskuningan.lelaschips.ui.components.MaroonPrimaryButton
import com.universitaskuningan.lelaschips.ui.components.getDrawableIdByName
import com.universitaskuningan.lelaschips.ui.theme.*

@Composable
fun ProfileScreen(
    userName: String = "Siti Aminah",
    userEmail: String = "siti.aminah@email.com",
    userPhone: String = "0813-9876-5432",
    onAddressMenuClick: () -> Unit,
    onOrdersMenuClick: () -> Unit,
    onNotificationsMenuClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    var showHelpDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LightGrayBg)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
                .background(MaroonPrimary)
                .statusBarsPadding()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                    painter = painterResource(id = getDrawableIdByName("img_profile_default")),
                    contentDescription = "Foto Profil",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(84.dp)
                        .clip(CircleShape)
                        .background(GoldenYellow)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(userName, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = PureWhite)
                Text("$userEmail • $userPhone", fontSize = 12.sp, color = PureWhite.copy(alpha = 0.85f))
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                border = BorderStroke(1.dp, BorderGray)
            ) {
                Column {
                    ProfileMenuItem(Icons.Default.LocationOn, "Daftar Alamat Pengiriman", onAddressMenuClick)
                    HorizontalDivider(color = BorderGray)
                    ProfileMenuItem(Icons.Default.ReceiptLong, "Riwayat Pesanan Saya", onOrdersMenuClick)
                    HorizontalDivider(color = BorderGray)
                    ProfileMenuItem(Icons.Default.Notifications, "Notifikasi", onNotificationsMenuClick)
                    HorizontalDivider(color = BorderGray)
                    ProfileMenuItem(Icons.Default.HelpOutline, "Pusat Bantuan Lela's Chips") {
                        showHelpDialog = true
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = onLogoutClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.2.dp, MaroonPrimary),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = PureWhite,
                    contentColor = MaroonPrimary
                )
            ) {
                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Keluar Akun", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        }
    }

    // Pop-up Pusat Bantuan Lela's Chips
    if (showHelpDialog) {
        AlertDialog(
            onDismissRequest = { showHelpDialog = false },
            containerColor = PureWhite,
            title = {
                Text(
                    text = "Pusat Bantuan Lela's Chips",
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = MaroonPrimary
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Butuh bantuan seputar pesanan, pembayaran, atau produk kami? Silakan hubungi admin:",
                        fontSize = 13.sp,
                        color = DarkText
                    )
                    Text(
                        text = "• WhatsApp: 0812-3456-7890\n• Email: cs@lelaschips.com\n• Jam Layanan: Senin - Sabtu (08.00 - 17.00 WIB)",
                        fontSize = 13.sp,
                        color = SecondaryText,
                        lineHeight = 20.sp
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = { showHelpDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = MaroonPrimary)
                ) {
                    Text("Tutup", color = PureWhite, fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

@Composable
private fun ProfileMenuItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = MaroonPrimary, modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = DarkText)
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = SecondaryText)
    }
}

@Composable
fun AddressListScreen(
    addresses: List<Address>,
    onBackClick: () -> Unit,
    onAddAddress: (Address) -> Unit
) {
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            LelasTopBar(title = "Alamat Pengiriman", onBackClick = onBackClick)
        },
        bottomBar = {
            Surface(color = PureWhite, shadowElevation = 8.dp) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(16.dp)
                ) {
                    MaroonPrimaryButton(
                        text = "+ Tambah Alamat Baru",
                        onClick = { showAddDialog = true }
                    )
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(addresses, key = { it.id }) { addr ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, if (addr.isPrimary) MaroonPrimary else BorderGray)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("${addr.recipientName} (${addr.label})", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkText)
                            if (addr.isPrimary) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(SoftPinkBg)
                                        .padding(horizontal = 8.dp, vertical = 3.dp)
                                ) {
                                    Text("Utama", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = MaroonPrimary)
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(addr.phoneNumber, fontSize = 12.sp, color = SecondaryText)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(addr.fullAddress, fontSize = 12.sp, color = DarkText, lineHeight = 17.sp)
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        var name by remember { mutableStateOf("") }
        var label by remember { mutableStateOf("Rumah") }
        var phone by remember { mutableStateOf("") }
        var detail by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            containerColor = PureWhite,
            title = { Text("Tambah Alamat Baru", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nama Penerima") }, singleLine = true)
                    OutlinedTextField(value = label, onValueChange = { label = it }, label = { Text("Label (Rumah/Kantor)") }, singleLine = true)
                    OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("No. HP") }, singleLine = true)
                    OutlinedTextField(value = detail, onValueChange = { detail = it }, label = { Text("Alamat Lengkap") })
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (name.isNotBlank() && detail.isNotBlank()) {
                            onAddAddress(
                                Address(
                                    id = "addr_${System.currentTimeMillis()}",
                                    recipientName = name,
                                    label = label,
                                    phoneNumber = phone,
                                    fullAddress = detail,
                                    isPrimary = false
                                )
                            )
                            showAddDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaroonPrimary)
                ) {
                    Text("Simpan", color = PureWhite)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Batal", color = MaroonPrimary)
                }
            }
        )
    }
}