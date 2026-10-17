package org.connecttag.services.media

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

public class ImageCompressor(
    private val context: Context
) {

    /**
     * Compresses an image file and returns a new compressed file.
     */
    public suspend fun compressImage(
        sourceFile: File,
        targetWidth: Int = 1080,
        targetHeight: Int = 1080,
        quality: Int = 80,
        format: Bitmap.CompressFormat = Bitmap.CompressFormat.JPEG
    ): File? = withContext(Dispatchers.IO) {
        try {
            val options = BitmapFactory.Options().apply {
                inJustDecodeBounds = true
            }
            BitmapFactory.decodeFile(sourceFile.absolutePath, options)

            // Calculate sample size to reduce memory usage during decoding
            options.inSampleSize = calculateInSampleSize(options, targetWidth, targetHeight)
            options.inJustDecodeBounds = false

            val decodedBitmap = BitmapFactory.decodeFile(sourceFile.absolutePath, options) ?: return@withContext null

            // Fix orientation and resize accurately
            val orientedBitmap = BitmapUtils.fixOrientation(decodedBitmap, sourceFile.absolutePath)
            val finalBitmap = BitmapUtils.resize(orientedBitmap, targetWidth, targetHeight)

            val ext = if (format == Bitmap.CompressFormat.PNG) "png" else "jpg"
            val resultFile = File(context.cacheDir, "compressed_${System.currentTimeMillis()}.$ext")

            if (BitmapUtils.saveToFile(finalBitmap, resultFile, format, quality)) {
                resultFile
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }

    private fun calculateInSampleSize(options: BitmapFactory.Options, reqWidth: Int, reqHeight: Int): Int {
        val (height: Int, width: Int) = options.outHeight to options.outWidth
        var inSampleSize = 1

        if (height > reqHeight || width > reqWidth) {
            val halfHeight: Int = height / 2
            val halfWidth: Int = width / 2

            while (halfHeight / inSampleSize >= reqHeight && halfWidth / inSampleSize >= reqWidth) {
                inSampleSize *= 2
            }
        }

        return inSampleSize
    }
}
