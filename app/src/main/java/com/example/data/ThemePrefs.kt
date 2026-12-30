package com.example.data

import android.content.Context
import com.example.ui.theme.AppThemeMode

class ThemePrefs(context: Context) {
    private val prefs = context.getSharedPreferences("gchat_prefs", Context.MODE_PRIVATE)

    fun loadThemeMode(): AppThemeMode {
        val raw = prefs.getString(KEY_THEME, AppThemeMode.DARK.name) ?: AppThemeMode.DARK.name
        return runCatching { AppThemeMode.valueOf(raw) }.getOrDefault(AppThemeMode.DARK)
    }

    fun saveThemeMode(mode: AppThemeMode) {
        prefs.edit().putString(KEY_THEME, mode.name).apply()
    }

    fun loadSeedVersion(): Int = prefs.getInt(KEY_SEED_VERSION, 0)

    fun saveSeedVersion(version: Int) {
        prefs.edit().putInt(KEY_SEED_VERSION, version).apply()
    }

    fun loadAutoVoiceReply(): Boolean = prefs.getBoolean(KEY_AUTO_VOICE, true)

    fun saveAutoVoiceReply(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_AUTO_VOICE, enabled).apply()
    }

    companion object {
        private const val KEY_THEME = "theme_mode"
        private const val KEY_SEED_VERSION = "seed_version"
        private const val KEY_AUTO_VOICE = "auto_voice_reply"
    }
}
