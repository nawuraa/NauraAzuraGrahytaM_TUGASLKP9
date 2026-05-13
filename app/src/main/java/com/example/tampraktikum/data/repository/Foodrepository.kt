package com.example.tampraktikum.data.repository

import com.example.tampraktikum.data.api.RetrofitClient
import com.example.tampraktikum.data.model.Food

class FoodRepository {
    suspend fun getFoods(): List<Food> {
        return try {
            RetrofitClient.instance.getFoods()
        } catch (e: Exception) {
            emptyList()
        }
    }
}