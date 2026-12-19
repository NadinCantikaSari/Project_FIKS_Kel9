package com.example.pertemuan3_tia.data.api

import com.example.pertemuan3_tia.data.model.FasilitasPublik
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Query

interface FasilitasApiService {

    @Headers("Accept-Profile: mobile")
    @GET("fasilitas_publik")
    suspend fun getFasilitas(
        @Header("apikey") apiKey: String,
        @Query("select") columns: String = "*",
        @Query("order") order: String = "id.desc"
    ): List<FasilitasPublik>

    @Headers("Content-Profile: mobile")
    @POST("fasilitas_publik")
    suspend fun addFasilitas(
        @Header("apikey") apiKey: String,
        @Body body: Map<String, String>
    ): Response<Unit>

    @Headers("Content-Profile: mobile")
    @PATCH("fasilitas_publik")
    suspend fun editFasilitas(
        @Header("apikey") apiKey: String,
        @Query("id") idFilter: String,
        @Body body: Map<String, String>
    ): Response<Unit>

    @Headers("Content-Profile: mobile")
    @DELETE("fasilitas_publik")
    suspend fun deleteFasilitas(
        @Header("apikey") apiKey: String,
        @Query("id") idFilter: String
    ): Response<Unit>
}
