package com.itb.itemsapi.data.repository

import com.itb.itemsapi.data.model.Product
import com.itb.itemsapi.data.network.FakeStoreApiService

// Interfaz para el repositorio (buena práctica para inversión de dependencias y testing)
interface ProductRepository {
    suspend fun getProducts(): List<Product>
}

// Implementación del repositorio
class ProductRepositoryImpl(
    private val apiService: FakeStoreApiService
) : ProductRepository {

    override suspend fun getProducts(): List<Product> {
        // Por ahora, simplemente llamamos al servicio de red.
        // En el futuro, podríamos añadir lógica aquí para cachear datos,
        // obtenerlos de una base de datos local, etc.
        return apiService.getProducts()
    }
}
