package com.itb.itemsapi.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itb.itemsapi.data.model.Product
import com.itb.itemsapi.data.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// Estado para la lista de productos
sealed interface ProductListUiState {
    object Loading : ProductListUiState
    data class Success(val products: List<Product>) : ProductListUiState
    data class Error(val message: String) : ProductListUiState
    object Empty : ProductListUiState
}

// ViewModel
class ProductViewModel(private val productRepository: ProductRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<ProductListUiState>(ProductListUiState.Loading)
    val uiState: StateFlow<ProductListUiState> = _uiState.asStateFlow()

    private val _selectedProduct = MutableStateFlow<Product?>(null)
    val selectedProduct: StateFlow<Product?> = _selectedProduct.asStateFlow()

    init {
        fetchProducts()
    }

    fun fetchProducts() {
        viewModelScope.launch {
            _uiState.value = ProductListUiState.Loading // Mostrar estado de carga al inicio
            try {
                val products = productRepository.getProducts()
                if (products.isEmpty()) {
                    _uiState.value = ProductListUiState.Empty
                } else {
                    _uiState.value = ProductListUiState.Success(products)
                }
            } catch (e: Exception) {
                _uiState.value = ProductListUiState.Error(e.message ?: "Error desconocido al obtener productos")
            }
        }
    }

    fun selectProduct(productId: Int) {
        val currentState = _uiState.value
        if (currentState is ProductListUiState.Success) {
            _selectedProduct.value = currentState.products.find { it.id == productId }
        } else {
            println("Product list not available or product not found for ID: $productId")
        }
    }

    fun clearSelectedProduct() {
        _selectedProduct.value = null
    }
}
