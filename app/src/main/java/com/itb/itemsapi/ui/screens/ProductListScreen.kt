package com.itb.itemsapi.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.itb.itemsapi.data.model.Product
import com.itb.itemsapi.ui.theme.ItemsAPITheme
import com.itb.itemsapi.ui.viewmodel.ProductListUiState

@OptIn(ExperimentalMaterial3Api::class) // Mantenido por si otros componentes M3 lo necesitan
@Composable
fun ProductListScreen(
    uiState: ProductListUiState,
    // Eliminados isRefreshing y onRefresh de la firma
    onProductClick: (Int) -> Unit,
    modifier: Modifier = Modifier // modifier se aplica al contenedor principal de when
) {
    // Eliminado pullToRefreshState y LaunchedEffect
    // El Box con nestedScroll y PullToRefreshContainer se elimina
    when (uiState) {
        is ProductListUiState.Loading -> {
             Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) { // modifier se aplica aquí
                CircularProgressIndicator()
            }
        }
        is ProductListUiState.Success -> {
            LazyColumn(
                modifier = modifier.fillMaxSize(), // modifier se aplica aquí
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(uiState.products) { product ->
                    ProductRow(
                        product = product,
                        onProductClick = { onProductClick(product.id) }
                    )
                }
            }
        }
        is ProductListUiState.Empty -> {
             Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) { // modifier se aplica aquí
                Text("No products found.")
            }
        }
        is ProductListUiState.Error -> {
            Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) { // modifier se aplica aquí
                Text("Error: ${uiState.message}", color = Color.Red)
            }
        }
    }
}

@Composable
fun ProductRow(
    product: Product,
    onProductClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onProductClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = rememberAsyncImagePainter(
                    ImageRequest.Builder(LocalContext.current)
                        .data(data = product.image)
                        .apply(block = fun ImageRequest.Builder.() {
                            crossfade(true)
                        }).build()
                ),
                contentDescription = product.title,
                modifier = Modifier
                    .size(100.dp)
                    .padding(end = 8.dp),
                contentScale = ContentScale.Fit
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = product.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Category: ${product.category}",
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$${String.format("%.2f", product.price)}",
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductRowPreview() {
    ItemsAPITheme {
        ProductRow(
            product = Product(1, "Fjallraven Backpack", 109.95, "men's clothing", "Desc", "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_.jpg"),
            onProductClick = {}
        )
    }
}

// Las Previews de ProductListScreen vuelven a su firma original
@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun ProductListScreenSuccessPreview() {
    ItemsAPITheme {
        val mockProducts = listOf(
            Product(1, "Product 1", 10.99, "Cat A", "D1", "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_.jpg"),
            Product(2, "Product 2", 20.49, "Cat B", "D2", "https://fakestoreapi.com/img/71-3HjGNDUL._AC_SY879._SX._UX._SY._UY_.jpg")
        )
        ProductListScreen(
            uiState = ProductListUiState.Success(mockProducts),
            // No isRefreshing ni onRefresh
            onProductClick = {}
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun ProductListScreenEmptyPreview() {
    ItemsAPITheme {
        ProductListScreen(
            uiState = ProductListUiState.Empty,
            // No isRefreshing ni onRefresh
            onProductClick = {}
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun ProductListScreenLoadingPreview() {
    ItemsAPITheme {
        ProductListScreen(
            uiState = ProductListUiState.Loading,
            // No isRefreshing ni onRefresh
            onProductClick = {}
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun ProductListScreenErrorPreview() {
    ItemsAPITheme {
        ProductListScreen(
            uiState = ProductListUiState.Error("Failed to load products."),
            // No isRefreshing ni onRefresh
            onProductClick = {}
        )
    }
}
