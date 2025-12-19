package com.example.cleancodemvi.di

import com.example.cleancodemvi.common.constants.Constants.BASE_URL
import com.example.cleancodemvi.data.remote.ApiService
import com.example.cleancodemvi.data.repository.ImageRepoImpl
import com.example.cleancodemvi.domain.repository.ImageRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import java.util.concurrent.TimeUnit

@Module
@InstallIn(SingletonComponent::class)
object AppModule {


    @Provides
    fun provideApiService(okHttpClient: OkHttpClient): ApiService {
        return Retrofit
            .Builder()
            .client(okHttpClient)
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    @Provides
    fun provideOkHttp(): OkHttpClient {
        return OkHttpClient.Builder()
            .readTimeout(3, TimeUnit.MINUTES)
            .writeTimeout(3, TimeUnit.MINUTES)
            .build()
    }

    @Provides
    fun provideImageRepository(apiService: ApiService) : ImageRepository {
        return ImageRepoImpl(apiService)
    }

}