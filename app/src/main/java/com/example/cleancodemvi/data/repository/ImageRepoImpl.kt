package com.example.cleancodemvi.data.repository

import com.example.cleancode.data.model.PixabayResponse
import com.example.cleancodemvi.data.remote.ApiService
import com.example.cleancodemvi.domain.repository.ImageRepository
import javax.inject.Inject

class ImageRepoImpl @Inject constructor(private val apiService: ApiService) : ImageRepository {
    override suspend fun getImages(query: String): PixabayResponse {
        return apiService.getImages(query = query)
    }
}