package com.gameocr.app.ocr

import com.gameocr.app.data.OcrEngineKind

/**
 * Text orientation to OCR engine routing.
 *
 * This was an automatic-OCR-only feature (the removed ML Kit AUTO bootstrap). With
 * explicit OCR engines there is no machine-selected engine to override, so this
 * returns null and keeps the user-selected engine. Document/text-line orientation
 * classification itself remains untouched.
 */
object OrientationRouting {
    @Suppress("UNUSED_PARAMETER")
    fun resolveEngine(
        orientation: TextOrientation,
        sourceLangBcp47: String,
        userEngine: OcrEngineKind,
        hasMangaOcr: Boolean,
        baiduConfigured: Boolean
    ): OcrEngineKind? = null
}
