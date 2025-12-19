package com.example.cleancodemvi.domain.useCases

import com.example.cleancodemvi.common.Resource
import com.example.cleancodemvi.common.Resource.Error
import com.example.cleancodemvi.domain.domainModel.DomainImageModel
import com.example.cleancodemvi.domain.repository.ImageRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class GetImagesUseCase @Inject constructor(private val repository: ImageRepository) {

    operator fun invoke(query : String) = flow {
        try {
            emit(Resource.Loading())
            val response = repository.getImages(query)
            val domainImageModel = response.hits.map { DomainImageModel(imageUrl = it.largeImageURL) }
            emit(Resource.Success(data = domainImageModel))
        } catch (e: Exception) {
            emit(Error(message = e.localizedMessage ?: "Unknown Error"))
        }
    }.flowOn(Dispatchers.IO)

}