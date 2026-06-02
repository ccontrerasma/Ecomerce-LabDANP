package com.example.recompositionapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.recompositionapp.data.ProductRepository
import com.example.recompositionapp.model.Product

class HomeViewModel : ViewModel() {

    private val repository =
        ProductRepository

    var products by mutableStateOf(
        emptyList<Product>()
    )
        private set

    var searchText by mutableStateOf("")
        private set

    init {
        loadProducts()
    }

    private fun loadProducts() {
        products =
            repository.getProducts()
    }

    fun onSearchChange(
        text: String
    ) {

        searchText = text

        products =
            repository.getProducts().filter {

                it.nombre.contains(
                    text,
                    ignoreCase = true
                )
            }
    }
}