package com.example.androidvk_3.data.dto

data class AppDto(
    val id: Int,
    val name: String,
    val description: String,
    val category: String,
    val iconRes: Int,
    val version: String? = null,
    val size: String? = null,
    val downloads: String? = null
)
