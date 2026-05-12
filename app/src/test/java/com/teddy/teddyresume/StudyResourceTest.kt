package com.teddy.teddyresume

import org.junit.Assert.assertEquals
import org.junit.Test

class StudyResourceTest {
    @Test
    fun visitStudyResourceOpensItsLink() {
        val openedLinks = mutableListOf<String>()
        val resource = StudyResource(
            title = "Android Developers",
            category = "Official Docs",
            description = "Android documentation",
            link = "https://developer.android.com/",
            imageUrl = "https://developer.android.com/image.png"
        )

        visitStudyResource(resource) { link ->
            openedLinks += link
        }

        assertEquals(listOf("https://developer.android.com/"), openedLinks)
    }

    @Test
    fun linkTargetForWebsiteUrlKeepsHttpsUrl() {
        assertEquals(
            "https://developer.android.com/",
            linkTargetFor("https://developer.android.com/")
        )
    }

    @Test
    fun linkTargetForWebsiteDomainAddsHttpsScheme() {
        assertEquals(
            "https://linkedin.com/in/teddy-lin-2945855a",
            linkTargetFor("linkedin.com/in/teddy-lin-2945855a")
        )
    }

    @Test
    fun linkTargetForEmailUsesMailtoScheme() {
        assertEquals(
            "mailto:teddy.lin@example.com",
            linkTargetFor("teddy.lin@example.com")
        )
    }
}
