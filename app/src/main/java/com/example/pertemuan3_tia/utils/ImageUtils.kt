package com.example.pertemuan3_tia.utils

import android.content.Context
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

object ImageUtils {

    /**
     * Copies the content of [sourceUri] into app internal storage as a .jpg file
     * and returns its absolute file path, or null if copying fails.
     */
    fun copyUriToInternalJpg(context: Context, sourceUri: Uri, prefix: String = "report"): String? {
        return try {
            val file = File(context.filesDir, "${prefix}_${System.currentTimeMillis()}.jpg")
            context.contentResolver.openInputStream(sourceUri)?.use { input ->
                FileOutputStream(file).use { output ->
                    input.copyTo(output)
                }
            } ?: return null
            file.absolutePath
        } catch (_: Exception) {
            null
        }
    }
}
