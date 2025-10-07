package com.itb.itemsapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.itb.itemsapi.data.network.FakeStoreApiService
import com.itb.itemsapi.data.repository.ProductRepositoryImpl
import com.itb.itemsapi.ui.navigation.ProductApp
import com.itb.itemsapi.ui.theme.ItemsAPITheme
import com.itb.itemsapi.ui.viewmodel.ProductViewModel

// TODO: Reemplazar con inyección de dependencias.
// El ProductViewModelFactory es una solución temporal para instanciar el ViewModel.
// Se debe utilizar un framework de inyección de dependencias como Hilt o Koin
// para proporcionar las dependencias de forma más robusta y escalable.
// Factory for creating ProductViewModel
//class ProductViewModelFactory : ViewModelProvider.Factory {
//    override fun <T : ViewModel> create(modelClass: Class<T>): T {
//        if (modelClass.isAssignableFrom(ProductViewModel::class.java)) {
//            val apiService = FakeStoreApiService.create()
//            val repository = ProductRepositoryImpl(apiService)
//            @Suppress("UNCHECKED_CAST")
//            return ProductViewModel(repository) as T
//        }
//        throw IllegalArgumentException("Unknown ViewModel class")
//    }
//}


class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ItemsAPITheme {
                ProductApp()
            }
        }
    }
}
