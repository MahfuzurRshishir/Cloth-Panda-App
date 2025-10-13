package com.mobileappdevelopment.clothpanda.ui.auth

import android.content.Context
import android.content.SharedPreferences
import com.google.firebase.auth.FirebaseAuth

object AutoLogoutManager {

    private const val PREFS_NAME = "app_prefs"
    private const val KEY_LAST_ACTIVE = "last_active_time"
    private const val INACTIVITY_THRESHOLD = 1 * 60 * 1000L // 1 minutes

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    // Save the current timestamp
    fun updateLastActiveTime(context: Context) {
        getPrefs(context).edit().putLong(KEY_LAST_ACTIVE, System.currentTimeMillis()).apply()
    }

    // Check if user should be logged out
    fun shouldLogout(context: Context): Boolean {
        val lastActive = getPrefs(context).getLong(KEY_LAST_ACTIVE, 0L)
        val currentTime = System.currentTimeMillis()
        return (currentTime - lastActive) > INACTIVITY_THRESHOLD
    }

    // Perform logout
    fun logout(context: Context) {
        FirebaseAuth.getInstance().signOut()
        updateLastActiveTime(context) // Reset timestamp
    }
}
