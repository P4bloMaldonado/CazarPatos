package com.maldonado.pablo.cazarpatos

import android.content.Context

class InternalFileManager(private val context: Context) {

    private val filename = "usuario.txt"

    fun write(email: String, clave: String) {
        val contenido = "$email|$clave"
        context.openFileOutput(filename, Context.MODE_PRIVATE).use {
            it.write(contenido.toByteArray())
        }
    }

    fun read(): Pair<String, String> {
        val contenido = try {
            context.openFileInput(filename).bufferedReader().use { it.readText() }
        } catch (e: Exception) {
            ""
        }

        if (!contenido.contains("|")) return "" to ""
        val partes = contenido.split("|", limit = 2)
        return partes[0] to partes[1]
    }
}
