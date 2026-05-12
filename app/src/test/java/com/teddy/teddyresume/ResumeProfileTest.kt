package com.teddy.teddyresume

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ResumeProfileTest {
    @Test
    fun profileHighlightsCurrentAndroidLeadership() {
        val profile = ResumeProfile

        assertEquals("Teddy Lin", profile.name)
        assertEquals("Android Developer", profile.title)
        assertTrue(profile.summary.contains("10+ years"))
        assertTrue(profile.summary.contains("software architecture"))
        assertEquals("Android Team Lead", profile.experience.first().role)
        assertEquals("LINE Bank", profile.experience.first().company)
    }

    @Test
    fun profileKeepsExperienceInReverseChronologicalOrder() {
        val roles = ResumeProfile.experience.map { it.role }

        assertEquals(
            listOf(
                "Android Team Lead",
                "Senior Android Developer",
                "Senior Android Engineer",
                "Senior Android Developer",
                "Android Developer",
                "Android Developer"
            ),
            roles
        )
    }

    @Test
    fun profileIncludesEducationAndCoreSkills() {
        assertEquals("Tamkang University", ResumeProfile.education.school)
        assertTrue(ResumeProfile.skills.contains("Kotlin"))
        assertTrue(ResumeProfile.skills.contains("Android Jetpack"))
        assertTrue(ResumeProfile.skills.contains("Software Architecture"))
    }
}
