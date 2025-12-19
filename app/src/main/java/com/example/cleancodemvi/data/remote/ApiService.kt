package com.example.cleancodemvi.data.remote

import com.example.cleancode.data.model.PixabayResponse
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface ApiService {

    @GET("api/")
    suspend fun getImages(
         @Query("key")key : String = "53027085-7d3aa5ef0eaea1cad18a50d05",
         @Query("q") query : String
    ) : PixabayResponse
}