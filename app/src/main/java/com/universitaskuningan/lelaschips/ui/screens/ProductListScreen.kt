package com.universitaskuningan.lelaschips.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.universitaskuningan.lelaschips.data.model.Product
import com.universitaskuningan.lelaschips.ui.components.*
import com.universitaskuningan.lelaschips.ui.theme.*

@Composable
fun ProductListScreen(
    products: List<Product>,
    initialCategory: String = "Semua",
    cartItemCount: Int,
    onProductClick: (Product) -> Unit,
    onAddToCartClick: (Product) -> Unit,
    onCartClick: () -> Unit
) {
    var selectedCategory by remember(initialCategory) { mutableStateOf(initialCategory) }
    var searchQuery by remember { mutableStateOf("") }
    val categories = listOf("Semua", "Singkong", "Pisang", "Talas")

    val filteredProducts = remember(selectedCategory, searchQuery, products) {
        products.filter { product ->
            val matchCat = selectedCategory == "Semua" || product.category.equals(selectedCategory, ignoreCase = true)
            val matchQuery = searchQuery.isBlank() ||
                    product.name.contains(searchQuery, ignoreCase = true) ||
                    product.subtitle.contains(searchQuery, ignoreCase = true)
            matchCat && matchQuery
        }
    }

    Scaffold(
        topBar = {
            LelasTopBar(
                title = "Semua Produk",
                actions = {
                    CartBadgeIcon(itemCount = cartItemCount, onClick = onCartClick)
                }
            )
        },
        containerColor = PureWhite
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            // Search Bar
            item {
                Spacer(modifier = Modifier.height(12.dp))
                Box(modifier = Modifier.padding(horizontal = 20.dp)) {
                    LelasSearchBar(
                        query = searchQuery,
                        onQueryChange = { searchQuery = it },
                        placeholder = "Cari varian rasa keripik..."
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
            }

            // Filter Kapsul Kategori
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.forEach { category ->
                        val isSelected = selectedCategory == category
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(if (isSelected) MaroonPrimary else LightGrayBg)
                                .clickable { selectedCategory = category }
                                .padding(horizontal = 18.dp, vertical = 9.dp)
                        ) {
                            Text(
                                text = category,
                                color = if (isSelected) PureWhite else DarkText,
                                fontSize = 13.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Info Jumlah Produk
            item {
                Text(
                    text = "Menampilkan ${filteredProducts.size} produk",
                    color = SecondaryText,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )
            }

            // Grid Produk 2 Kolom
            val chunked = filteredProducts.chunked(2)
            items(chunked.size) { index ->
                val rowItems = chunked[index]
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { product ->
                        ProductCard(
                            product = product,
                            onProductClick = onProductClick,
                            onAddToCartClick = onAddToCartClick,
                            showCategoryAndRating = false,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (rowItems.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}