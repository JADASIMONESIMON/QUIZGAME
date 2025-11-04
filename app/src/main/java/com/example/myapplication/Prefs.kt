package com.example.myapplication

import android.content.Context
import android.content.Context.MODE_PRIVATE

object Prefs {
    private lateinit var context: Context

    fun init(ctx: Context) {
        context = ctx
    }

    private val sp get() = context.getSharedPreferences("quiz", MODE_PRIVATE)

    fun saveUser(email: String) {
        sp.edit().putString("email", email).apply()
    }

    fun saveScore(score: Int) {
        val list = getHistory().toMutableList()
        list.add(score)
        sp.edit().putString("history", list.joinToString(",")).apply()
    }

    fun getLastScore() = getHistory().lastOrNull() ?: 0

    fun getHistory(): List<Int> {
        val raw = sp.getString("history", "") ?: ""
        if (raw.isBlank()) return emptyList()
        return raw.split(",").map { it.toInt() }
    }
}
