package com.itb.itemsapi.data.network

import com.itb.itemsapi.data.model.Product
import io.ktor.client.* 
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.* 
import io.ktor.client.plugins.contentnegotiation.* 
import io.ktor.client.request.* 
import io.ktor.http.* 
import io.ktor.serialization.kotlinx.json.* 
import kotlinx.serialization.json.Json

interface FakeStoreApiService {
    suspend fun getProducts(): List<Product>

    companion object {
        internal const val BASE_URL = "https://fakestoreapi.com/"

        fun create(): FakeStoreApiService {
            return FakeStoreApiServiceImpl(
                client = HttpClient(OkHttp) { 
                    install(ContentNegotiation) {
                        json(Json {
                            prettyPrint = true
                            isLenient = true
                            ignoreUnknownKeys = true 
                        })
                    }
                }
            )
        }
    }
}

class FakeStoreApiServiceImpl(private val client: HttpClient) : FakeStoreApiService {
    override suspend fun getProducts(): List<Product> {
        // Original code restored
        return try {
            client.get("${FakeStoreApiService.BASE_URL}products").body()
        } catch (e: Exception) {
            println("Error fetching products: ${e.message}")
            emptyList()
        }
    }
}
