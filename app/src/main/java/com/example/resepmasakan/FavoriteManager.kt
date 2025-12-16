package com.example.resepmasakan

import android.content.Context

object FavoriteManager {

    private const val PREF_NAME = "favorites"

    fun toggle(context: Context, title: String) {
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val current = pref.getBoolean(title, false)
        pref.edit().putBoolean(title, !current).apply()
    }

    fun getAll(context: Context): List<String> {
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return pref.all.filter { it.value == true }.map { it.key }
    }

    fun isFavorite(context: Context, title: String): Boolean {
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return pref.getBoolean(title, false)
    }
}