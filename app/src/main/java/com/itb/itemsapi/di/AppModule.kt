package com.itb.itemsapi.di

import androidx.lifecycle.viewmodel.compose.viewModel
import com.itb.itemsapi.data.network.FakeStoreApiService
import com.itb.itemsapi.data.repository.ProductRepository
import com.itb.itemsapi.data.repository.ProductRepositoryImpl
import com.itb.itemsapi.ui.viewmodel.ProductViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

//ESTE MODULO SERA EL DE LA INYECCION DE DEPENDENCIAS
val appModule = module {
    single { FakeStoreApiService.create() }
    single<ProductRepository> { ProductRepositoryImpl(get()) }
    viewModel { ProductViewModel(get()) }
}