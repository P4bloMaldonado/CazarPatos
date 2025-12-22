package com.maldonado.pablo.cazarpatos

import android.app.Activity
import android.content.Context

class SharedPreferencesManager(private val actividad: Activity) : FileHandler {

    override fun saveInformation(datosAGrabar: Pair<String, String>) {
        val sharedPref = actividad.getPreferences(Context.MODE_PRIVATE)
        sharedPref.edit()
            .putString(LOGIN_KEY, datosAGrabar.first)
            .putString(PASSWORD_KEY, datosAGrabar.second)
            .apply()
    }

    override fun readInformation(): Pair<String, String> {
        val sharedPref = actividad.getPreferences(Context.MODE_PRIVATE)
        val email = sharedPref.getString(LOGIN_KEY, "") ?: ""
        val clave = sharedPref.getString(PASSWORD_KEY, "") ?: ""
        return email to clave
    }
}
