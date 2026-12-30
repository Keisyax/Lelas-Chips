package com.universitaskuningan.lelaschips.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.outlined.ShoppingBag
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
import com.universitaskuningan.lelaschips.data.model.CartItem
import com.universitaskuningan.lelaschips.ui.components.*
import com.universitaskuningan.lelaschips.ui.theme.*

@Composable
fun CartScreen(
    cartItems: List<CartItem>,
    onBackClick: () -> Unit,
    onToggleSelectAll: (Boolean) -> Unit,
    onToggleItemSelect: (String) -> Unit,
    onIncreaseQty: (String) -> Unit,
    onDecreaseQty: (String) -> Unit,
    onRemoveItem: (String) -> Unit,
    onCheckoutClick: () -> Unit
) {
    val allSelected = cartItems.isNotEmpty() && cartItems.all { it.isSelected }
    val selectedItems = cartItems.filter { it.isSelected }
    val totalPrice = selectedItems.sumOf { it.product.price * it.quantity }
    val totalCount = selectedItems.sumOf { it.quantity }

    Scaffold(
        topBar = {
            LelasTopBar(
                title = "Keranjang Saya",
                onBackClick = onBackClick
            )
        },
        bottomBar = {
            if (cartItems.isNotEmpty()) {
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
                            Text("Total Pembayaran", fontSize = 12.sp, color = SecondaryText)
                            Text(
                                text = formatRupiah(totalPrice),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaroonPrimary
                            )
                        }

                        Button(
                            onClick = onCheckoutClick,
                            enabled = selectedItems.isNotEmpty(),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaroonPrimary,
                                contentColor = PureWhite
                            ),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Text(
                                text = "Checkout ($totalCount)",
                                color = PureWhite,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        },
        containerColor = LightGrayBg
    ) { paddingValues ->
        if (cartItems.isEmpty()) {
            // Tampilan Jika Keranjang Kosong
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.ShoppingBag,
                    contentDescription = null,
                    tint = SecondaryText,
                    modifier = Modifier.size(72.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text("Keranjang Masih Kosong", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkText)
                Text("Yuk pilih keripik favoritmu terlebih dahulu!", fontSize = 13.sp, color = SecondaryText)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header Pilih Semua
                item {
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        border = BorderStroke(1.dp, BorderGray)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = allSelected,
                                onCheckedChange = onToggleSelectAll,
                                colors = CheckboxDefaults.colors(checkedColor = MaroonPrimary)
                            )
                            Text(
                                text = "Pilih Semua (${cartItems.size} Produk)",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = DarkText
                            )
                        }
                    }
                }

                // Daftar Item Keranjang
                items(cartItems, key = { it.product.id }) { item ->
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        border = BorderStroke(1.dp, BorderGray)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = item.isSelected,
                                onCheckedChange = { onToggleItemSelect(item.product.id) },
                                colors = CheckboxDefaults.colors(checkedColor = MaroonPrimary)
                            )

                            Image(
                                painter = painterResource(id = getDrawableIdByName(item.product.imageResName)),
                                contentDescription = item.product.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(LightGrayBg)
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.product.name,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DarkText
                                )
                                Text(
                                    text = item.product.weight,
                                    fontSize = 11.sp,
                                    color = SecondaryText
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = formatRupiah(item.product.price),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaroonPrimary
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Tombol - dan +
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier
                                            .border(1.dp, BorderGray, RoundedCornerShape(8.dp))
                                            .padding(horizontal = 4.dp, vertical = 2.dp)
                                    ) {
                                        IconButton(
                                            onClick = { onDecreaseQty(item.product.id) },
                                            modifier = Modifier.size(26.dp)
                                        ) {
                                            Icon(Icons.Default.Remove, contentDescription = null, tint = MaroonPrimary, modifier = Modifier.size(14.dp))
                                        }
                                        Text(
                                            text = item.quantity.toString(),
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 10.dp)
                                        )
                                        IconButton(
                                            onClick = { onIncreaseQty(item.product.id) },
                                            modifier = Modifier.size(26.dp)
                                        ) {
                                            Icon(Icons.Default.Add, contentDescription = null, tint = MaroonPrimary, modifier = Modifier.size(14.dp))
                                        }
                                    }

                                    // Tombol Hapus
                                    IconButton(
                                        onClick = { onRemoveItem(item.product.id) },
                                        modifier = Modifier.size(30.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.DeleteOutline,
                                            contentDescription = "Hapus",
                                            tint = SecondaryText,
                                            modifier = Modifier.size(20.dp)
                                        )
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