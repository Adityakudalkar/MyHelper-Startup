package com.example.myhelper.data

import android.content.Context

/** Keeps the logged-in role so the app can show the customer UI or the provider UI. */
object Session {
    const val CUSTOMER = "customer"
    const val PROVIDER = "provider"
    private const val PREFS = "myhelper_session"

    fun role(ctx: Context): String =
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString("role", CUSTOMER) ?: CUSTOMER

    fun setRole(ctx: Context, role: String) =
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString("role", role).apply()

    fun clear(ctx: Context) =
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().clear().apply()
}