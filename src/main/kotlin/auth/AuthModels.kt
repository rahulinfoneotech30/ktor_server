package com.rahul.auth

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

@Serializable
data class LoginResponse(
    val token: String
)

@kotlinx.serialization.Serializable
data class RegisterRequest(
    val email: String,
    val password: String
)

@kotlinx.serialization.Serializable
data class AuthResponse(
    val token: String,
    val userId: String
)
