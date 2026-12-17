package com.example.androidjetpackt.pagination3.paging3.domain

import androidx.paging.PagingData
import com.example.androidjetpackt.pagination3.paging3.data.models.Product
import com.example.androidjetpackt.pagination3.paging3.data.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductUseCase @Inject constructor(private val productRepository: ProductRepository) {
     operator fun invoke(): Flow<PagingData<Product>> {
        return productRepository.loadProducts()
    }
}