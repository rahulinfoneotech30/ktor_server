package com.rahul.auth

import com.rahul.model.User
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

object UserRepository {

    private val usersByEmail = ConcurrentHashMap<String, User>()

    fun register(email: String, passwordHash: String): User {
        val user = User(
            id = UUID.randomUUID().toString(),
            email = email,
            passwordHash = passwordHash,
            registeredAt = System.currentTimeMillis()
        )
        usersByEmail[email] = user
        return user
    }

    fun findByEmail(email: String): User? =
        usersByEmail[email]

    fun markLogin(email: String) {
        usersByEmail[email]?.lastLoginAt = System.currentTimeMillis()
    }

    fun allUsers(): List<User> =
        usersByEmail.values.toList()
}
