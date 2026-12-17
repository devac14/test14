package com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.models.Product
import com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {
    private val productRepository = ProductRepository()

    // All products loaded so far
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    // Is the API currently loading?
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    // Error message, if the API request fails
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    // Number of products to request each time
    private val limit = 10

    // Starting position for the next API request
    private var currentSkip = 0

    // Prevent requests after all products have been loaded
    private var hasMorePages = true


    init {
        loadProducts()
    }

    fun loadProducts() {
        // Do not start another request while one is running
        if (_isLoading.value || !hasMorePages) return

        // Start the request
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
//                val response = productRepository.getProducts(10, 0)
                val response = productRepository.getProducts(limit, currentSkip)
                val newProducts = response.products
                // Add new products to the existing list
                _products.value += newProducts
                // Move the starting position forward
                currentSkip += newProducts.size
                // Stop when the API returns no more products
                hasMorePages = currentSkip < response.total && newProducts.isNotEmpty()
            } catch (e: Exception) {
                _error.value = e.message ?: "Something went wrong"
            } finally {
                _isLoading.value = false
            }
        }
    }
}