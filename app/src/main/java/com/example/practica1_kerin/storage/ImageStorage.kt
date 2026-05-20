package com.example.practica1_kerin.storage

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import java.io.File

object ImageStorage{

    fun loadBitmap(file: File): Bitmap?{
        if(!file.exists()) return null
        return BitmapFactory.decodeFile(file.absolutePath)
    }

    fun saveBitmap(bitmap: Bitmap, file: File, format: Bitmap.CompressFormat = Bitmap.CompressFormat.JPEG): Boolean {
        return try {
            file.outputStream().use { out ->
                bitmap.compress(format, 100, out)
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }


}