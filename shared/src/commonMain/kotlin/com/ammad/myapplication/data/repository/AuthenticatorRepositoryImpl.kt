package com.ammad.myapplication.data.repository

import com.ammad.myapplication.domain.model.AuthUser
import com.ammad.myapplication.domain.repository.AuthenticatorRepository
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.FirebaseUser
import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AuthenticatorRepositoryImpl : AuthenticatorRepository {

    private val auth = Firebase.auth

    override val currentUser: AuthUser?
        get() = auth.currentUser?.toAuthUser()

    override val authState: Flow<AuthUser?> =
        auth.authStateChanged.map { it?.toAuthUser() }

    override suspend fun signUp(email: String, password: String) {
        auth.createUserWithEmailAndPassword(email, password)
    }

    override suspend fun signIn(email: String, password: String) {
        auth.signInWithEmailAndPassword(email, password)
    }

    override suspend fun signOut() {
        auth.signOut()
    }

    private fun FirebaseUser.toAuthUser(): AuthUser =
        AuthUser(uid = uid, email = email)
}
