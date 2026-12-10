package com.qyrus.qbank.android.data.prefs

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.qyrus.qbank.android.data.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.sessionDataStore by preferencesDataStore(name = "qbank_session")

class SessionPreferences(private val context: Context) {

    private object Keys {
        val ONBOARDING_COMPLETE = booleanPreferencesKey("onboarding_complete")
        val LOGGED_IN_EMAIL = stringPreferencesKey("logged_in_email")
        val LOGGED_IN_NAME = stringPreferencesKey("logged_in_name")
        val LOGGED_IN_PHONE = stringPreferencesKey("logged_in_phone")
        val REGISTERED_NAME = stringPreferencesKey("registered_name")
        val REGISTERED_EMAIL = stringPreferencesKey("registered_email")
        val REGISTERED_PHONE = stringPreferencesKey("registered_phone")
        val REGISTERED_PASSWORD = stringPreferencesKey("registered_password")
    }

    val onboardingComplete: Flow<Boolean> =
        context.sessionDataStore.data.map { it[Keys.ONBOARDING_COMPLETE] ?: false }

    val currentUser: Flow<User?> = context.sessionDataStore.data.map { prefs ->
        val email = prefs[Keys.LOGGED_IN_EMAIL] ?: return@map null
        User(
            name = prefs[Keys.LOGGED_IN_NAME] ?: "Customer",
            email = email,
            phone = prefs[Keys.LOGGED_IN_PHONE] ?: "",
        )
    }

    suspend fun markOnboardingComplete() {
        context.sessionDataStore.edit { it[Keys.ONBOARDING_COMPLETE] = true }
    }

    suspend fun signIn(user: User) {
        context.sessionDataStore.edit {
            it[Keys.LOGGED_IN_EMAIL] = user.email
            it[Keys.LOGGED_IN_NAME] = user.name
            it[Keys.LOGGED_IN_PHONE] = user.phone
        }
    }

    suspend fun signOut() {
        context.sessionDataStore.edit {
            it.remove(Keys.LOGGED_IN_EMAIL)
            it.remove(Keys.LOGGED_IN_NAME)
            it.remove(Keys.LOGGED_IN_PHONE)
        }
    }

    suspend fun registerLocalUser(name: String, email: String, phone: String, password: String) {
        context.sessionDataStore.edit {
            it[Keys.REGISTERED_NAME] = name
            it[Keys.REGISTERED_EMAIL] = email
            it[Keys.REGISTERED_PHONE] = phone
            it[Keys.REGISTERED_PASSWORD] = password
        }
    }

    suspend fun findRegisteredUser(email: String, password: String): User? {
        val prefs = context.sessionDataStore.data.first()
        if (prefs[Keys.REGISTERED_EMAIL] != email || prefs[Keys.REGISTERED_PASSWORD] != password) return null
        return User(
            name = prefs[Keys.REGISTERED_NAME] ?: "Customer",
            email = email,
            phone = prefs[Keys.REGISTERED_PHONE] ?: "",
        )
    }
}
