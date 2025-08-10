package com.example.feature_login.di

import com.google.gson.Gson
import com.example.feature_login.data.network.ApiService
import com.example.feature_login.data.repository.AuthRepositoryImpl
import com.example.feature_login.domain.repository.AuthRepository
import com.example.feature_login.domain.usecase.LoginUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LoginModule {

    @Provides @Singleton
    fun provideRetrofit(): Retrofit = Retrofit.Builder()
        .baseUrl("https://api.example.com/")
        .addConverterFactory(GsonConverterFactory.create(Gson()))
        .build()

    @Provides @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService =
        retrofit.create(ApiService::class.java)

    @Provides @Singleton
    fun provideAuthRepository(api: ApiService): AuthRepository =
        AuthRepositoryImpl(api)

    @Provides
    fun provideLoginUseCase(repo: AuthRepository) = LoginUseCase(repo)
}
