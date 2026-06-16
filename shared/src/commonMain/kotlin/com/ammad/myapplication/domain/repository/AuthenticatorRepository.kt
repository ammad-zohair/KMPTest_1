package com.ammad.myapplication.domain.repository

import com.ammad.myapplication.domain.model.AuthUser
import kotlinx.coroutines.flow.Flow

interface AuthenticatorRepository {
    val currentUser: AuthUser?
    val authState: Flow<AuthUser?>

    suspend fun signUp(email: String, password: String)
    suspend fun signIn(email: String, password: String)
    suspend fun signOut()
}
