package com.teddy.teddyresume

data class Experience(
    val role: String,
    val company: String,
    val period: String,
    val location: String,
    val highlights: List<String>
)

data class Education(
    val school: String,
    val degree: String,
    val period: String
)

data class ResumeProfileData(
    val name: String,
    val title: String,
    val location: String,
    val linkedInUrl: String,
    val summary: String,
    val strengths: List<String>,
    val skills: List<String>,
    val experience: List<Experience>,
    val education: Education
)

val ResumeProfile = ResumeProfileData(
    name = "Teddy Lin",
    title = "Android Developer",
    location = "Taoyuan City, Taiwan",
    linkedInUrl = "linkedin.com/in/teddy-lin-2945855a",
    summary = "Experienced Android developer with 10+ years of industry experience. Skilled in software architecture, team management, and performance optimization.",
    strengths = listOf(
        "Android team leadership",
        "Mobile architecture",
        "Performance tuning",
        "Cross-functional delivery"
    ),
    skills = listOf(
        "Kotlin",
        "Android",
        "Android Jetpack",
        "Jetpack Compose",
        "Software Architecture",
        "Performance Optimization",
        "Team Management",
        "Jenkins"
    ),
    experience = listOf(
        Experience(
            role = "Android Team Lead",
            company = "LINE Bank",
            period = "Jun 2024 - Present",
            location = "Taipei, Taiwan · Hybrid",
            highlights = listOf(
                "Lead the Android team and manage team resources.",
                "Keep delivery schedules on track across ongoing app work.",
                "Develop features for the current main app."
            )
        ),
        Experience(
            role = "Senior Android Developer",
            company = "LINE Bank",
            period = "Apr 2023 - Jun 2024",
            location = "Taipei, Taiwan · Hybrid",
            highlights = listOf(
                "Developed production features for the current main app.",
                "Worked closely with UX, UI, and product managers."
            )
        ),
        Experience(
            role = "Senior Android Engineer",
            company = "EMQ Inc.",
            period = "Jun 2021 - Jan 2023",
            location = "Banqiao, New Taipei City, Taiwan",
            highlights = listOf(
                "Built a completely new app from scratch with third-party collaboration.",
                "Designed software architecture for complicated functions.",
                "Partnered with UI, UX, and product managers to deliver app features."
            )
        ),
        Experience(
            role = "Senior Android Developer",
            company = "17 Media",
            period = "Nov 2019 - May 2021",
            location = "Taipei, Taiwan",
            highlights = listOf(
                "Led junior developers to improve skill growth and delivery speed.",
                "Designed architecture for complicated Android functions.",
                "Created Jenkins jobs for beta APK distribution and scheduled daily tester builds.",
                "Built native libraries and analyzed performance issues such as ANR and OOM."
            )
        ),
        Experience(
            role = "Android Developer",
            company = "LangLive",
            period = "Nov 2017 - Sep 2019",
            location = "Taipei-Keelung Metropolitan Area",
            highlights = listOf(
                "Built a new Android app from scratch and rolled it out to Google Play.",
                "Developed features while communicating closely with UI and UX partners.",
                "Designed architecture for complicated functions."
            )
        ),
        Experience(
            role = "Android Developer",
            company = "migme",
            period = "Mar 2015 - Mar 2017",
            location = "Taiwan",
            highlights = listOf(
                "Rewrote a WAP-based app into a native Android app.",
                "Tuned web socket performance for a social platform with up to 40M MAU.",
                "Developed chat, feed, gifting, and story-sharing features."
            )
        )
    ),
    education = Education(
        school = "Tamkang University",
        degree = "Master's degree, Department of Information Technology and Communications",
        period = "2008 - 2010"
    )
)
