package com.kyy.sidarahv2.data.remote.model

data class LoginResponse(
    val status: Boolean,
    val message: String,
    val token: String,
    val user: User
)


