package com.teddy.teddyresume

import org.junit.Assert.assertEquals
import org.junit.Test

class PdfExporterTest {
    @Test
    fun resumePdfFileNameUsesSafeProfileName() {
        val profile = ResumeProfile.copy(name = "Teddy Lin")

        assertEquals("Teddy_Lin_Resume.pdf", resumePdfFileName(profile))
    }

    @Test
    fun resumePdfFileNameFallsBackForBlankName() {
        val profile = ResumeProfile.copy(name = "   ")

        assertEquals("Resume_Resume.pdf", resumePdfFileName(profile))
    }
}
