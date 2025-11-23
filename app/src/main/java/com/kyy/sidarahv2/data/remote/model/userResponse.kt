package com.kyy.sidarahv2.data.remote.model

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val email_verified_at: String?, // nullable karena bisa null
    val created_at: String,
    val updated_at: String
)