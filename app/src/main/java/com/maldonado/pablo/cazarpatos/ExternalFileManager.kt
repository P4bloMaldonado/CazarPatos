package com.maldonado.pablo.cazarpatos

import android.content.Context
import java.io.File

class ExternalFileManager(private val context: Context) {

    private val filename = "usuario_externo.txt"

    fun write(email: String, clave: String) {
        val dir = context.getExternalFilesDir(null) ?: return
        File(dir, filename).writeText("$email|$clave")
    }

    fun read(): Pair<String, String> {
        val dir = context.getExternalFilesDir(null) ?: return "" to ""
        val file = File(dir, filename)
        if (!file.exists()) return "" to ""
        val content = file.readText()
        val parts = content.split("|", limit = 2)
        return (parts.getOrElse(0) { "" }) to (parts.getOrElse(1) { "" })
    }
}
