package com.kyy.sidarahv2.data.remote

//import com.kyy.sidarahv2.data.remote.model.UserResponse
import com.kyy.sidarahv2.data.remote.model.LoginResponse
import com.kyy.sidarahv2.data.remote.model.LoginRequest
import com.kyy.sidarahv2.data.remote.model.RegisterRequest
import com.kyy.sidarahv2.data.remote.model.RegisterResponse

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    // Endpoint login
    @POST("api/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    // Endpoint register (jika ada)
    @POST("api/register")
    suspend fun register(
        @Body request: RegisterRequest // atau gunakan RegisterRequest jika berbeda
    ): Response<RegisterResponse>

    // Endpoint profile user
//    @GET("user/profile")
//    suspend fun getProfile(): Response<UserResponse>
}
