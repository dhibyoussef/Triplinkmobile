package com.triplink.app.data.api

import com.triplink.app.utils.Constants
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {
    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(logging)
        .connectTimeout(Constants.REQUEST_TIMEOUT, TimeUnit.SECONDS)
        .readTimeout(Constants.REQUEST_TIMEOUT, TimeUnit.SECONDS)
        .writeTimeout(Constants.REQUEST_TIMEOUT, TimeUnit.SECONDS)
        .build()

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(Constants.BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val authApi: AuthApi = retrofit.create(AuthApi::class.java)
    val destinationApi: DestinationApi = retrofit.create(DestinationApi::class.java)
    val userApi: UserApi = retrofit.create(UserApi::class.java)
    val adminApi: AdminApi = retrofit.create(AdminApi::class.java)
}