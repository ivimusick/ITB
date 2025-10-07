package com.itb.itemsapi.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.itb.itemsapi.data.model.Product
import com.itb.itemsapi.ui.viewmodel.ProductListUiState
import com.itb.itemsapi.ui.viewmodel.ProductViewModel

@Composable
fun ProductDetailScreen(
    productId: Int,
    viewModel: ProductViewModel,
    modifier: Modifier = Modifier
) {
    // Llama a selectProduct cuando la pantalla se compone o productId cambia.
    // selectProduct intentará encontrar el producto si la lista ya está cargada.
    LaunchedEffect(productId) {
        viewModel.selectProduct(productId)
    }

    val selectedProduct by viewModel.selectedProduct.collectAsState()
    val listUiState by viewModel.uiState.collectAsState() // Observamos el estado de la lista principal

    Box(modifier = modifier.fillMaxSize()) {
        if (selectedProduct != null) {
            ProductDetailsContent(product = selectedProduct!!)
        } else {
            // selectedProduct es null, determinamos la razón basada en listUiState
            when (listUiState) {
                is ProductListUiState.Loading -> {
                    // La lista principal aún se está cargando.
                    CenteredMessageWithSpinner(message = "Loading product details...")
                }
                is ProductListUiState.Success, is ProductListUiState.Empty -> {
                    // La lista principal se cargó (o está vacía), pero el producto específico no se encontró.
                    CenteredMessage(message = "Product not found.")
                }
                is ProductListUiState.Error -> {
                    // Hubo un error al cargar la lista principal de productos.
                    CenteredMessage(message = "Could not retrieve product information. Please check your connection or try again later.")
                }
            }
        }
    }
}

@Composable
fun ProductDetailsContent(product: Product, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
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
                .fillMaxWidth()
                .height(300.dp)
                .padding(bottom = 16.dp),
            contentScale = ContentScale.Fit
        )
        Text(
            text = product.title,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Category: ${product.category}",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "Price: $${String.format("%.2f", product.price)}",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Text(
            text = "Description:",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = product.description,
            style = MaterialTheme.typography.bodyLarge,
            fontSize = 16.sp
        )
    }
}

@Composable
private fun CenteredMessage(message: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = message, textAlign = TextAlign.Center)
    }
}

@Composable
private fun CenteredMessageWithSpinner(message: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = message, textAlign = TextAlign.Center, modifier = Modifier.padding(bottom = 16.dp))
        CircularProgressIndicator()
    }
}
