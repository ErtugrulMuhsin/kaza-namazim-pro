package com.kazanamazim.pro.data

import android.content.Context
import android.content.SharedPreferences

enum class NotificationFrequency(val value: Int, val label: String) {
    NONE(0, "Hiçbiri"),
    ONCE_A_DAY(1, "Günde 1 kez"),
    TWICE_A_DAY(2, "Günde 2 kez"),
    ONCE_A_WEEK(3, "Haftada 1 kez"),
    TWICE_A_WEEK(4, "Haftada 2 kez"),
    ONCE_A_MONTH(5, "Ayda 1 kez")
}

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    var notificationFrequency: NotificationFrequency
        get() {
            val savedValue = prefs.getInt("notification_frequency", -1)
            return NotificationFrequency.values().find { it.value == savedValue } ?: NotificationFrequency.NONE
        }
        set(value) {
            prefs.edit().putInt("notification_frequency", value.value).apply()
        }
    
    var isFirstLaunch: Boolean
        get() = prefs.getBoolean("is_first_launch", true)
        set(value) = prefs.edit().putBoolean("is_first_launch", value).apply()

    var isDarkTheme: Boolean
        get() = prefs.getBoolean("is_dark_theme", false)
        set(value) = prefs.edit().putBoolean("is_dark_theme", value).apply()
}
