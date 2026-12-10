package com.qyrus.qbank.android.data.repository

import com.qyrus.qbank.android.data.mock.MockDataSource
import com.qyrus.qbank.android.data.model.User
import com.qyrus.qbank.android.data.prefs.SessionPreferences
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow

class AuthRepository(private val sessionPreferences: SessionPreferences) {

    val currentUser: Flow<User?> = sessionPreferences.currentUser
    val onboardingComplete: Flow<Boolean> = sessionPreferences.onboardingComplete

    suspend fun completeOnboarding() = sessionPreferences.markOnboardingComplete()

    suspend fun loginWithPassword(email: String, password: String): Result<User> {
        delay(600)
        val persona = MockDataSource.demoPersonas.find { it.email.equals(email, ignoreCase = true) && it.password == password }
        if (persona != null) {
            val user = User(persona.name, persona.email, persona.phone)
            sessionPreferences.signIn(user)
            return Result.success(user)
        }
        val registered = sessionPreferences.findRegisteredUser(email, password)
        if (registered != null) {
            sessionPreferences.signIn(registered)
            return Result.success(registered)
        }
        return Result.failure(IllegalArgumentException("Incorrect email or password."))
    }

    suspend fun requestOtp(phone: String): Result<Unit> {
        delay(500)
        if (phone.length < 10) return Result.failure(IllegalArgumentException("Enter a valid 10-digit mobile number."))
        return Result.success(Unit)
    }

    suspend fun verifyOtp(phone: String, otp: String): Result<User> {
        delay(500)
        if (otp.length != 6 || otp == "111111" || otp == "222222") {
            return Result.failure(IllegalArgumentException("That code is invalid. Try any other 6-digit code."))
        }
        val persona = MockDataSource.demoPersonas.find { it.phone == phone }
        val user = persona?.let { User(it.name, it.email, it.phone) } ?: User("Customer", "$phone@qbank.demo", phone)
        sessionPreferences.signIn(user)
        return Result.success(user)
    }

    suspend fun register(name: String, email: String, phone: String, password: String): Result<User> {
        delay(600)
        if (name.isBlank() || email.isBlank() || phone.isBlank() || password.length < 4) {
            return Result.failure(IllegalArgumentException("Fill every field with a password of at least 4 characters."))
        }
        sessionPreferences.registerLocalUser(name, email, phone, password)
        val user = User(name, email, phone)
        sessionPreferences.signIn(user)
        return Result.success(user)
    }

    suspend fun signOut() = sessionPreferences.signOut()
}
