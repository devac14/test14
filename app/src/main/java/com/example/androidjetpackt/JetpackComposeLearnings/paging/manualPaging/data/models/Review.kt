package com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.data.models

data class Review(
    val comment: String,
    val date: String,
    val rating: Int,
    val reviewerEmail: String,
    val reviewerName: String
)