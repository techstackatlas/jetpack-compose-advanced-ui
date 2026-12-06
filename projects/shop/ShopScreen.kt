package com.techstackatlas.composeui.projects.shop

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.Mouse
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Watch
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/** One product. In a real app it comes from a repository, with an image URL instead of an icon. */
data class Product(val name: String, val price: String, val category: String, val icon: ImageVector)

private val products = listOf(
    Product("Studio headphones", "$129", "Audio", Icons.Filled.Headphones),
    Product("Smart watch", "$199", "Wearables", Icons.Filled.Watch),
    Product("Pixel phone", "$499", "Phones", Icons.Filled.PhoneAndroid),
    Product("Wireless mouse", "$39", "Accessories", Icons.Filled.Mouse),
    Product("Mech keyboard", "$89", "Accessories", Icons.Filled.Keyboard),
    Product("Earbuds", "$79", "Audio", Icons.Filled.Headphones),
)

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, widthDp = 360, heightDp = 720)
@Composable
fun ShopScreen() {
    var cart by remember { mutableIntStateOf(2) }
    var filter by remember { mutableStateOf("All") }
    val categories = listOf("All") + products.map { it.category }.distinct()
    val shown = products.filter { filter == "All" || it.category == filter }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Gadget shop", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = {}) {
                        BadgedBox(badge = { if (cart > 0) Badge { Text("$cart") } }) {
                            Icon(Icons.Filled.ShoppingCart, contentDescription = "Cart, $cart items")
                        }
                    }
                },
            )
        },
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Adaptive(150.dp),
            contentPadding = PaddingValues(16.dp, padding.calculateTopPadding(), 16.dp, 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories) { c -> FilterChip(selected = c == filter, onClick = { filter = c }, label = { Text(c) }) }
                }
            }
            items(shown, key = { it.name }) { product -> ProductCard(product, onAdd = { cart++ }) }
        }
    }
}

@Composable
private fun ProductCard(product: Product, onAdd: () -> Unit) {
    Card {
        Box(
            Modifier.fillMaxWidth().aspectRatio(1.3f).background(MaterialTheme.colorScheme.secondaryContainer),
            contentAlignment = Alignment.Center,
        ) {
            Icon(product.icon, contentDescription = null, Modifier.size(44.dp), tint = MaterialTheme.colorScheme.onSecondaryContainer)
        }
        Column(Modifier.padding(12.dp)) {
            Text(product.name, style = MaterialTheme.typography.titleSmall, maxLines = 1)
            Box(Modifier.fillMaxWidth()) {
                Text(
                    product.price,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.CenterStart),
                )
                FilledTonalIconButton(onClick = onAdd, modifier = Modifier.align(Alignment.CenterEnd).size(36.dp)) {
                    Icon(Icons.Filled.Add, contentDescription = "Add ${product.name} to cart")
                }
            }
        }
    }
}
