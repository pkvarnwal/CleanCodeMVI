package com.example.cleancodemvi.domain.repository

import com.example.cleancode.data.model.PixabayResponse

interface ImageRepository {

    suspend fun getImages(query: String) : PixabayResponse
}