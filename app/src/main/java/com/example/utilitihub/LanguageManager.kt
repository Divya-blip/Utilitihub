package com.example.utilitihub

import android.content.Context
import android.content.SharedPreferences

object LanguageManager {
    private const val PREFS_NAME = "language_prefs"
    private const val KEY_SELECTED_LANGUAGE = "selected_language"

    const val ENGLISH = "en"
    const val MALAY = "ms"

    private var currentLanguage: String = ENGLISH

    fun setLanguage(context: Context, language: String) {
        currentLanguage = language
        val editor = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
        editor.putString(KEY_SELECTED_LANGUAGE, language)
        editor.apply()
    }

    fun getLanguage(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_SELECTED_LANGUAGE, ENGLISH) ?: ENGLISH
    }

    fun getCurrentLanguage(): String {
        return currentLanguage
    }

    fun initialize(context: Context) {
        currentLanguage = getLanguage(context)
    }
}