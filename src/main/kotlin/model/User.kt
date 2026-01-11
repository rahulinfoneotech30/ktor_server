package com.rahul.model

@kotlinx.serialization.Serializable
data class User(
    val id: String,
    val email: String,
    val passwordHash: String,
    val registeredAt: Long,
    var lastLoginAt: Long? = null
)
