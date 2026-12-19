package com.example.pertemuan3_tia.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    const val BASE_URL = "https://jfhvackodermbkwxgyef.supabase.co/rest/v1/"
    const val API_KEY = "sb_publishable_3OoU_B4ixxS5CO4yAbOPyQ_VhPVTAhq"

    val service: FasilitasApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FasilitasApiService::class.java)
    }
}
