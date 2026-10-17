# Media Transformer

[![](https://jitpack.io/v/connecttag/media-transformer.svg)](https://jitpack.io/#connecttag/media-transformer)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)

A lightweight and efficient Android library for image compression, smart downsampling, bitmap transformations, EXIF orientation correction, and MediaStore URI resolution.

## Features

- ⚡ **Asynchronous Image Compression**: Non-blocking image compression using Kotlin Coroutines (`Dispatchers.IO`).
- 📐 **Smart Aspect-Ratio Resizing**: Downscales images safely while preserving aspect ratio and preventing `OutOfMemoryError` via dynamic `inSampleSize`.
- 🔄 **Automatic EXIF Orientation**: Corrects upside-down or rotated photos automatically using standard Android `ExifInterface`.
- ⭕ **Bitmap Transformation Helpers**: Convert drawables to byte arrays, create circular/rounded bitmaps, and save compressed JPEG/PNG to disk.
- 📁 **URI to Path Resolution**: Extract absolute file paths from MediaStore and content URIs with fallbacks.

## Installation

Add JitPack repository to your root `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url = java.net.URI("https://jitpack.io") }
    }
}
```

Add the dependency to your module's `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.github.connecttag:media-transformer:1.0.0")
}
```

## Quick Start

### 1. Compress Image File

```kotlin
import org.connecttag.services.media.ImageCompressor

val compressor = ImageCompressor(context)

lifecycleScope.launch {
    val compressedFile = compressor.compressImage(
        sourceFile = originalFile,
        targetWidth = 1080,
        targetHeight = 1080,
        quality = 80,
        format = Bitmap.CompressFormat.JPEG
    )
    println("Compressed file: ${compressedFile?.absolutePath}")
}
```

### 2. Bitmap Utilities & EXIF Orientation

```kotlin
import org.connecttag.services.media.BitmapUtils

// Fix rotation from camera EXIF metadata
val orientedBitmap = BitmapUtils.fixOrientation(bitmap, filePath)

// Resize bitmap maintaining aspect ratio
val resizedBitmap = BitmapUtils.resize(orientedBitmap, maxWidth = 800, maxHeight = 800)

// Generate rounded / circular avatar bitmap
val roundedBitmap = BitmapUtils.getRoundedBitmap(resizedBitmap)

// Save to disk
BitmapUtils.saveToFile(roundedBitmap, targetFile, quality = 85)
```

### 3. Resolve MediaStore URI to Real Path

```kotlin
import org.connecttag.services.media.UriToPathResolver

val realPath = UriToPathResolver.getPath(context, contentUri)
```

## License

```
Copyright 2026 Connect Tag

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0
```
