package com.gameocr.app.data

import org.junit.Assert.assertEquals
import org.junit.Test

class OcrPreprocessInputPolicyTest {

    @Test
    fun tonalDetailPolicy_tableDriven_onlyAppliesToModelsThatNeedOriginalImageDetail() {
        data class Case(
            val engine: OcrEngineKind,
            val expected: Boolean,
        )

        val cases = listOf(
            Case(OcrEngineKind.MANGA_OCR_JA, true),
            Case(OcrEngineKind.PADDLE_ONNX, false),
            Case(OcrEngineKind.BAIDU, false),
        )

        cases.forEach { case ->
            assertEquals(case.engine.name, case.expected, case.engine.needsRawBitmap)
        }
    }
}
