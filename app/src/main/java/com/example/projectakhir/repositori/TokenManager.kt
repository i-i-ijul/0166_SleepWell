
package com.example.projectakhir.repositori

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.projectakhir.modeldata.DataUser
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "sleepwell_auth_preferences"
)

class TokenManager(private val context: Context) {

    companion object {
        private val TOKEN_KEY = stringPreferencesKey("jwt_token")
        private val USER_ID_KEY = intPreferencesKey("user_id")
        private val USER_NAME_KEY = stringPreferencesKey("user_name")
        private val USER_EMAIL_KEY = stringPreferencesKey("user_email")
        private val USER_ROLE_KEY = stringPreferencesKey("user_role")
        private val USER_POINTS_KEY = intPreferencesKey("user_points")
        private val REFRESH_TOKEN_KEY = stringPreferencesKey("refresh_token")
    }

    suspend fun saveToken(token: String) {
        context.dataStore.edit { preferences ->
            preferences[TOKEN_KEY] = token
        }
    }

    suspend fun getToken(): String? {
        return context.dataStore.data
            .map { preferences -> preferences[TOKEN_KEY] }
            .first()
    }

    suspend fun saveRefreshToken(refreshToken: String) {
        context.dataStore.edit { preferences ->
            preferences[REFRESH_TOKEN_KEY] = refreshToken
        }
    }

    suspend fun getRefreshToken(): String? {
        return context.dataStore.data
            .map { preferences ->
                preferences[REFRESH_TOKEN_KEY]
            }
            .first()
    }

    suspend fun saveTokens(
        token: String,
        refreshToken: String
    ) {
        context.dataStore.edit { preferences ->
            preferences[TOKEN_KEY] = token
            preferences[REFRESH_TOKEN_KEY] = refreshToken
        }
    }
    suspend fun clearToken() {
        context.dataStore.edit { preferences ->
            preferences.remove(TOKEN_KEY)
            preferences.remove(REFRESH_TOKEN_KEY)

            preferences.remove(USER_ID_KEY)
            preferences.remove(USER_NAME_KEY)
            preferences.remove(USER_EMAIL_KEY)
            preferences.remove(USER_ROLE_KEY)
            preferences.remove(USER_POINTS_KEY)
        }
    }

    suspend fun saveUser(user: DataUser) {
        context.dataStore.edit { preferences ->
            preferences[USER_ID_KEY] = user.id_user
            preferences[USER_NAME_KEY] = user.nama
            preferences[USER_EMAIL_KEY] = user.email
            preferences[USER_ROLE_KEY] = user.role
            preferences[USER_POINTS_KEY] = user.total_poin
        }
    }

    suspend fun getUser(): DataUser? {
        return context.dataStore.data.map { preferences ->

            val id = preferences[USER_ID_KEY]
            val nama = preferences[USER_NAME_KEY]
            val email = preferences[USER_EMAIL_KEY]
            val role = preferences[USER_ROLE_KEY]
            val points = preferences[USER_POINTS_KEY]

            if (
                id != null &&
                nama != null &&
                email != null &&
                role != null &&
                points != null
            ) {
                DataUser(
                    id_user = id,
                    nama = nama,
                    email = email,
                    role = role,
                    total_poin = points
                )
            } else {
                null
            }
        }.first()
    }
}
