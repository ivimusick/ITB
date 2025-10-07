package com.itb.itemsapi.ui.navigation

sealed class AppScreens(val route: String) {
    object ProductList : AppScreens("product_list")
    object ProductDetail : AppScreens("product_detail/{productId}") {
        fun createRoute(productId: Int) = "product_detail/$productId"
    }
}
