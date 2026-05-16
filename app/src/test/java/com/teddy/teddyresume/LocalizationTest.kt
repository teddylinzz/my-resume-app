package com.teddy.teddyresume

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LocalizationTest {
    @Test
    fun languageFromNameFallsBackToEnglishForUnknownValues() {
        assertEquals(AppLanguage.TraditionalChinese, languageFromName("TraditionalChinese"))
        assertEquals(AppLanguage.English, languageFromName("UNKNOWN"))
    }

    @Test
    fun traditionalChineseCopyLocalizesNavigationAndSettings() {
        val copy = appCopyFor(AppLanguage.TraditionalChinese)

        assertEquals("經歷", copy.experienceNav)
        assertEquals("設定", copy.settingsNav)
        assertEquals("語言", copy.languageLabel)
        assertEquals("介面主題", copy.interfaceThemeLabel)
        assertEquals("下載履歷", copy.downloadResume)
        assertEquals("清除應用程式快取", copy.clearApplicationCache)
        assertEquals("應用程式快取已清除。", copy.clearCacheSuccess)
    }

    @Test
    fun traditionalChineseProfileLocalizesResumeContent() {
        val profile = resumeProfileFor(AppLanguage.TraditionalChinese)

        assertEquals("Android 開發者", profile.title)
        assertEquals("台灣桃園市", profile.location)
        assertEquals("Android 團隊負責人", profile.experience.first().role)
        assertTrue(profile.summary.contains("10 年以上"))
        assertTrue(profile.skills.contains("軟體架構"))
    }

    @Test
    fun traditionalChineseStudyResourcesKeepLinksAndTranslateDescriptions() {
        val resource = studyResourcesFor(AppLanguage.TraditionalChinese).first()

        assertEquals("Android 開發者部落格", resource.title)
        assertEquals("官方消息", resource.category)
        assertEquals("https://android-developers.googleblog.com/", resource.link)
        assertTrue(resource.description.contains("最新消息"))
    }
}
