package com.example.tampraktikum.data.api

import com.example.tampraktikum.data.model.Food
import retrofit2.http.GET

interface ApiService {
    @GET("menu_makanan.json")
    suspend fun getFoods(): List<Food>
}