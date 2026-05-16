package com.teddy.teddyresume

enum class AppLanguage {
    English,
    TraditionalChinese
}

fun languageFromName(name: String): AppLanguage {
    return AppLanguage.entries.firstOrNull { it.name == name } ?: AppLanguage.English
}

data class AppCopy(
    val experienceNav: String,
    val skillsNav: String,
    val studyNav: String,
    val contactNav: String,
    val settingsNav: String,
    val shareContentDescription: String,
    val settingsKicker: String,
    val settingsTitle: String,
    val generalSection: String,
    val languageLabel: String,
    val englishLanguage: String,
    val traditionalChineseLanguage: String,
    val interfaceThemeLabel: String,
    val lightTheme: String,
    val darkTheme: String,
    val advancedSection: String,
    val exportResumePdf: String,
    val exportResumeSuccess: String,
    val exportResumeFailure: String,
    val clearApplicationCache: String,
    val clearCacheSuccess: String,
    val clearCacheFailure: String,
    val resumeEngineLabel: String,
    val resumeEngineStatus: String,
    val footerRole: String,
    val professionalExperienceTitle: String,
    val experienceSection: String,
    val educationSection: String,
    val skillsTitle: String,
    val skillsDescription: String,
    val technicalStackSection: String,
    val studyTitle: String,
    val studyDescription: String,
    val visitWebsite: String,
    val contactInfoSection: String,
    val downloadResume: String
)

val EnglishCopy = AppCopy(
    experienceNav = "Experience",
    skillsNav = "Skills",
    studyNav = "Study",
    contactNav = "Contact",
    settingsNav = "Settings",
    shareContentDescription = "Share",
    settingsKicker = "System Configuration",
    settingsTitle = "Settings",
    generalSection = "GENERAL",
    languageLabel = "Language",
    englishLanguage = "ENGLISH",
    traditionalChineseLanguage = "繁體中文",
    interfaceThemeLabel = "Interface Theme",
    lightTheme = "LIGHT",
    darkTheme = "DARK",
    advancedSection = "ADVANCED",
    exportResumePdf = "Export Resume (PDF)",
    exportResumeSuccess = "Resume PDF exported.",
    exportResumeFailure = "Could not export resume PDF.",
    clearApplicationCache = "Clear Application Cache",
    clearCacheSuccess = "Application cache cleared.",
    clearCacheFailure = "Failed to clear application cache.",
    resumeEngineLabel = "RESUME ENGINE",
    resumeEngineStatus = "Status: Profile Data Verified",
    footerRole = "ANDROID DEVELOPER",
    professionalExperienceTitle = "Professional Experience",
    experienceSection = "Experience",
    educationSection = "Education",
    skillsTitle = "Skills & Expertise",
    skillsDescription = "A breakdown of my technical capabilities and creative arsenal.",
    technicalStackSection = "Technical Stack",
    studyTitle = "Android Study",
    studyDescription = "A curated list of my primary resources for staying updated with the Android ecosystem.",
    visitWebsite = "VISIT WEBSITE",
    contactInfoSection = "Contact Info",
    downloadResume = "DOWNLOAD RESUME"
)

val TraditionalChineseCopy = AppCopy(
    experienceNav = "經歷",
    skillsNav = "技能",
    studyNav = "學習",
    contactNav = "聯絡",
    settingsNav = "設定",
    shareContentDescription = "分享",
    settingsKicker = "系統設定",
    settingsTitle = "設定",
    generalSection = "一般",
    languageLabel = "語言",
    englishLanguage = "英文",
    traditionalChineseLanguage = "繁體中文",
    interfaceThemeLabel = "介面主題",
    lightTheme = "淺色",
    darkTheme = "深色",
    advancedSection = "進階",
    exportResumePdf = "匯出履歷（PDF）",
    exportResumeSuccess = "履歷 PDF 已匯出。",
    exportResumeFailure = "無法匯出履歷 PDF。",
    clearApplicationCache = "清除應用程式快取",
    clearCacheSuccess = "應用程式快取已清除。",
    clearCacheFailure = "無法清除應用程式快取。",
    resumeEngineLabel = "履歷資料",
    resumeEngineStatus = "狀態：資料已驗證",
    footerRole = "ANDROID 開發者",
    professionalExperienceTitle = "專業經歷",
    experienceSection = "工作經歷",
    educationSection = "學歷",
    skillsTitle = "技能與專長",
    skillsDescription = "整理我的技術能力、架構經驗與產品交付能力。",
    technicalStackSection = "技術棧",
    studyTitle = "Android 學習",
    studyDescription = "我用來追蹤 Android 生態系最新動態的主要學習資源。",
    visitWebsite = "前往網站",
    contactInfoSection = "聯絡資訊",
    downloadResume = "下載履歷"
)

val TraditionalChineseResumeProfile = ResumeProfileData(
    name = "Teddy Lin",
    title = "Android 開發者",
    location = "台灣桃園市",
    email = "teddy.lin@example.com",
    githubUrl = "https://github.com/teddylinzz",
    linkedInUrl = "linkedin.com/in/teddy-lin-2945855a",
    summary = "擁有 10 年以上產業經驗的 Android 開發者，熟悉軟體架構、團隊管理與效能最佳化。",
    strengths = listOf(
        "Android 團隊領導",
        "行動端架構",
        "效能調校",
        "跨職能交付"
    ),
    skills = listOf(
        "Kotlin",
        "Android",
        "Android Jetpack",
        "Jetpack Compose",
        "軟體架構",
        "效能最佳化",
        "團隊管理",
        "Jenkins"
    ),
    experience = listOf(
        Experience(
            role = "Android 團隊負責人",
            company = "LINE Bank",
            period = "2024 年 6 月 - 目前",
            location = "台灣台北 · 混合辦公",
            highlights = listOf(
                "帶領 Android 團隊並管理團隊資源。",
                "協調持續進行的 App 工作，確保交付時程穩定推進。",
                "開發目前主要 App 的產品功能。"
            )
        ),
        Experience(
            role = "資深 Android 開發者",
            company = "LINE Bank",
            period = "2023 年 4 月 - 2024 年 6 月",
            location = "台灣台北 · 混合辦公",
            highlights = listOf(
                "開發正式環境使用的主要 App 功能。",
                "與 UX、UI 與產品經理密切合作。"
            )
        ),
        Experience(
            role = "資深 Android 工程師",
            company = "EMQ Inc.",
            period = "2021 年 6 月 - 2023 年 1 月",
            location = "台灣新北市板橋區",
            highlights = listOf(
                "與第三方夥伴合作，從零建立全新的 App。",
                "為複雜功能設計軟體架構。",
                "與 UI、UX 與產品經理合作交付 App 功能。"
            )
        ),
        Experience(
            role = "資深 Android 開發者",
            company = "17 Media",
            period = "2019 年 11 月 - 2021 年 5 月",
            location = "台灣台北",
            highlights = listOf(
                "帶領初階開發者提升技能成長與交付速度。",
                "為複雜 Android 功能設計架構。",
                "建立 Jenkins 工作，支援 beta APK 發佈與每日測試版排程建置。",
                "建置 native libraries，並分析 ANR、OOM 等效能問題。"
            )
        )
    ),
    education = Education(
        school = "淡江大學",
        degree = "資訊傳播學系碩士",
        period = "2008 年 - 2010 年"
    )
)

val TraditionalChineseStudyResources = listOf(
    StudyResource(
        title = "Android 開發者部落格",
        category = "官方消息",
        description = "Google Android 團隊發布的最新消息與公告。",
        link = "https://android-developers.googleblog.com/",
        imageUrl = "https://developer.android.com/static/images/social/android-developers.png"
    ),
    StudyResource(
        title = "Android 開發者文件",
        category = "官方文件",
        description = "現代 Android 開發指南、範例與 API 參考資料。",
        link = "https://developer.android.com/",
        imageUrl = "https://developer.android.com/static/images/social/android-developers.png"
    ),
    StudyResource(
        title = "Kotlin 部落格",
        category = "程式語言",
        description = "Kotlin 程式語言官方部落格，涵蓋 Multiplatform 與 Android 更新。",
        link = "https://blog.jetbrains.com/kotlin/",
        imageUrl = "https://kotlinlang.org/assets/images/twitter-card.png"
    ),
    StudyResource(
        title = "Android Weekly",
        category = "電子報",
        description = "免費的每週電子報，協助掌握 Android 開發前沿資訊。",
        link = "https://androidweekly.net/",
        imageUrl = "https://androidweekly.net/assets/logo-b2585243884814d95b058729517173e9d891632832811776c5b9671d1877660a.png"
    ),
    StudyResource(
        title = "Medium - Android 開發者",
        category = "社群",
        description = "Google Android 框架工程師撰寫的深入技術文章。",
        link = "https://medium.com/androiddevelopers",
        imageUrl = "https://miro.medium.com/v2/resize:fit:1200/1*6ov000K6qZ95u4q2uN2LpA.png"
    ),
    StudyResource(
        title = "Claude Cookbook",
        category = "AI 實戰手冊",
        description = "透過實務範例與教學，學習如何使用 Claude 進行開發。",
        link = "https://platform.claude.com/cookbook/",
        imageUrl = "https://www.anthropic.com/images/icons/apple-touch-icon.png"
    ),
    StudyResource(
        title = "GitHub Copilot Cookbook",
        category = "AI 實戰手冊",
        description = "充分發揮 GitHub Copilot 潛力的教學與指南。",
        link = "https://docs.github.com/en/copilot/tutorials/copilot-chat-cookbook",
        imageUrl = "https://github.githubassets.com/images/modules/logos_page/GitHub-Mark.png"
    ),
    StudyResource(
        title = "OpenAI Cookbook",
        category = "AI 實戰手冊",
        description = "使用 OpenAI API 進行開發的範例與指南。",
        link = "https://developers.openai.com/cookbook",
        imageUrl = "https://openai.com/apple-touch-icon.png"
    )
)

fun appCopyFor(language: AppLanguage): AppCopy = when (language) {
    AppLanguage.English -> EnglishCopy
    AppLanguage.TraditionalChinese -> TraditionalChineseCopy
}

fun resumeProfileFor(language: AppLanguage): ResumeProfileData = when (language) {
    AppLanguage.English -> ResumeProfile
    AppLanguage.TraditionalChinese -> TraditionalChineseResumeProfile
}

fun studyResourcesFor(language: AppLanguage): List<StudyResource> = when (language) {
    AppLanguage.English -> StudyResources
    AppLanguage.TraditionalChinese -> TraditionalChineseStudyResources
}
