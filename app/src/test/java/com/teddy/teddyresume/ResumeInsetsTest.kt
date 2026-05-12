package com.teddy.teddyresume

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Test

class ResumeInsetsTest {
    @Test
    fun resumeContentPaddingAddsSafeDrawingInsetsToDesignPadding() {
        val padding = resumeContentPadding(
            safeDrawingPadding = PaddingValues(
                start = 4.dp,
                top = 24.dp,
                end = 6.dp,
                bottom = 32.dp
            ),
            layoutDirection = LayoutDirection.Ltr
        )

        assertEquals(24.dp, padding.calculateStartPadding(LayoutDirection.Ltr))
        assertEquals(44.dp, padding.calculateTopPadding())
        assertEquals(26.dp, padding.calculateEndPadding(LayoutDirection.Ltr))
        assertEquals(52.dp, padding.calculateBottomPadding())
    }
}
