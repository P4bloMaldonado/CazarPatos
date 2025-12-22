package com.maldonado.pablo.cazarpatos

import android.app.Activity
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

class EncryptedPreferencesManager(private val actividad: Activity) : FileHandler {

    private val masterKey = MasterKey.Builder(actividad)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val prefs = EncryptedSharedPreferences.create(
        actividad,
        "secure_prefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    override fun saveInformation(datosAGrabar: Pair<String, String>) {
        prefs.edit()
            .putString(LOGIN_KEY, datosAGrabar.first)
            .putString(PASSWORD_KEY, datosAGrabar.second)
            .apply()
    }

    override fun readInformation(): Pair<String, String> {
        val email = prefs.getString(LOGIN_KEY, "") ?: ""
        val clave = prefs.getString(PASSWORD_KEY, "") ?: ""
        return email to clave
    }
}
