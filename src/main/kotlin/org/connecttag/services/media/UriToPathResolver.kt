package org.connecttag.services.media

import android.content.Context
import android.net.Uri
import android.provider.MediaStore

public object UriToPathResolver {

    /**
     * Resolves a Uri to a real file path.
     * Works for MediaStore Uris with fallback to Uri path.
     */
    public fun getPath(context: Context, uri: Uri): String? {
        var path: String? = null
        val projection = arrayOf(MediaStore.Images.Media.DATA)
        try {
            val cursor = context.contentResolver.query(uri, projection, null, null, null)
            if (cursor != null) {
                if (cursor.moveToFirst()) {
                    val columnIndex = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA)
                    path = cursor.getString(columnIndex)
                }
                cursor.close()
            }
        } catch (_: Exception) {
            // Ignore projection errors and fall back to uri path
        }

        if (path == null) {
            path = uri.path
        }

        return path
    }
}
