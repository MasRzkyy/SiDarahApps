package com.kyy.sidarahv2.data.repository

import com.kyy.sidarahv2.data.remote.ApiService
import com.kyy.sidarahv2.data.remote.model.LoginResponse
import com.kyy.sidarahv2.data.remote.model.LoginRequest
import com.kyy.sidarahv2.data.remote.model.RegisterResponse
import com.kyy.sidarahv2.data.remote.model.RegisterRequest

import retrofit2.Response

class AuthRepository( // ⭐ WAJIB
    private val apiService: ApiService
) {
    suspend fun login(email: String, password: String): Response<LoginResponse> {
        return apiService.login(LoginRequest(email, password))
    }

    suspend fun register(request: RegisterRequest): Response<RegisterResponse> {
        return apiService.register(request)
    }
}