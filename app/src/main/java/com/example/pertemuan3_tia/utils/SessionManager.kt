package com.example.pertemuan3_tia.utils

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveSession(userName: String, role: String) {
        prefs.edit()
            .putBoolean(KEY_IS_LOGIN, true)
            .putString(KEY_USER_NAME, userName)
            .putString(KEY_USER_ROLE, role)
            .apply()
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_IS_LOGIN, false)

    fun getUserName(): String = prefs.getString(KEY_USER_NAME, "Pengguna") ?: "Pengguna"

    fun getUserRole(): String = prefs.getString(KEY_USER_ROLE, ROLE_USER) ?: ROLE_USER

    fun isAdmin(): Boolean = getUserRole() == ROLE_ADMIN

    fun clearSession() {
        prefs.edit().clear().apply()
    }

    companion object {
        private const val PREF_NAME = "user_pref"
        private const val KEY_IS_LOGIN = "isLogin"
        private const val KEY_USER_NAME = "username"
        private const val KEY_USER_ROLE = "user_role"

        const val ROLE_USER = "USER"
        const val ROLE_ADMIN = "ADMIN"
    }
}
