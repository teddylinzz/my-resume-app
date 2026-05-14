package com.teddy.teddyresume

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Contrast
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.teddy.teddyresume.ui.theme.MyResumeTheme
import com.teddy.teddyresume.ui.theme.DarkTealPrimary

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isDarkMode by remember { mutableStateOf(false) }
            
            MyResumeTheme(darkTheme = isDarkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ResumeApp(
                        isDarkMode = isDarkMode,
                        onDarkModeChange = { isDarkMode = it }
                    )
                }
            }
        }
    }
}

enum class ResumeScreen(val title: String, val icon: ImageVector) {
    Experience("Experience", Icons.Default.Work),
    Skills("Skills", Icons.Default.FlashOn),
    Study("Study", Icons.Default.School),
    Contact("Contact", Icons.Default.Email),
    Settings("Settings", Icons.Default.Settings)
}

data class StudyResource(
    val title: String,
    val category: String,
    val description: String,
    val link: String,
    val imageUrl: String
)

val StudyResources = listOf(
    StudyResource(
        title = "Android Developers Blog",
        category = "Official News",
        description = "The latest news and announcements from the Android team at Google.",
        link = "https://android-developers.googleblog.com/",
        imageUrl = "https://developer.android.com/static/images/social/android-developers.png"
    ),
    StudyResource(
        title = "Android Developers Documentation",
        category = "Official Docs",
        description = "Modern Android development guides, samples, and API references.",
        link = "https://developer.android.com/",
        imageUrl = "https://developer.android.com/static/images/social/android-developers.png"
    ),
    StudyResource(
        title = "Kotlin Blog",
        category = "Language",
        description = "Official blog for the Kotlin programming language, covering multiplatform and Android updates.",
        link = "https://blog.jetbrains.com/kotlin/",
        imageUrl = "https://kotlinlang.org/assets/images/twitter-card.png"
    ),
    StudyResource(
        title = "Android Weekly",
        category = "Newsletter",
        description = "A free weekly newsletter that helps you stay cutting-edge with Android development.",
        link = "https://androidweekly.net/",
        imageUrl = "https://androidweekly.net/assets/logo-b2585243884814d95b058729517173e9d891632832811776c5b9671d1877660a.png"
    ),
    StudyResource(
        title = "Medium - Android Developers",
        category = "Community",
        description = "In-depth articles from the Google engineers working on the Android framework.",
        link = "https://medium.com/androiddevelopers",
        imageUrl = "https://miro.medium.com/v2/resize:fit:1200/1*6ov000K6qZ95u4q2uN2LpA.png"
    )
)

internal fun visitStudyResource(
    resource: StudyResource,
    openLink: (String) -> Unit
) {
    linkTargetFor(resource.link)?.let(openLink)
}

internal fun linkTargetFor(text: String): String? {
    val value = text.trim()
    if (value.isEmpty()) return null

    val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    if (emailRegex.matches(value)) {
        return "mailto:$value"
    }

    if (value.startsWith("https://") || value.startsWith("http://")) {
        return value
    }

    val websiteRegex = Regex("^(www\\.)?[A-Za-z0-9.-]+\\.[A-Za-z]{2,}(/.*)?$")
    if (websiteRegex.matches(value)) {
        return "https://$value"
    }

    return null
}

@Composable
fun ResumeApp(
    profile: ResumeProfileData = ResumeProfile,
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit
) {
    var currentScreen by remember { mutableStateOf(ResumeScreen.Experience) }
    val layoutDirection = LocalLayoutDirection.current
    
    Scaffold(
        topBar = {
            if (currentScreen == ResumeScreen.Settings) {
                SettingsTopAppBar()
            }
        },
        bottomBar = {
            BottomNavBar(
                currentScreen = currentScreen,
                onScreenSelected = { currentScreen = it }
            )
        },
        contentWindowInsets = WindowInsets.safeDrawing
    ) { innerPadding ->
        val contentPadding = resumeContentPadding(
            safeDrawingPadding = innerPadding,
            layoutDirection = layoutDirection
        )

        Box(modifier = Modifier.padding(contentPadding)) {
            when (currentScreen) {
                ResumeScreen.Experience -> ExperienceScreen(profile)
                ResumeScreen.Skills -> SkillsScreen(profile.skills)
                ResumeScreen.Study -> StudyScreen(StudyResources)
                ResumeScreen.Contact -> ContactScreen(profile)
                ResumeScreen.Settings -> SettingsScreen(
                    isDarkMode = isDarkMode,
                    onDarkModeChange = onDarkModeChange
                )
            }
        }
    }
}

@Composable
private fun SettingsTopAppBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(MaterialTheme.colorScheme.secondary)
            .padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(
                imageVector = Icons.Default.Terminal,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = "ALEX RIVERA",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primaryContainer,
                fontWeight = FontWeight.Bold
            )
        }
        IconButton(onClick = { }) {
            Icon(
                imageVector = Icons.Default.Share,
                contentDescription = "Share",
                tint = MaterialTheme.colorScheme.primaryContainer
            )
        }
    }
}

@Composable
private fun SettingsScreen(
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit
) {
    var selectedLanguage by remember { mutableStateOf("ENGLISH") }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Column(modifier = Modifier.padding(top = 8.dp)) {
                Text(
                    text = "System Configuration",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Box(modifier = Modifier
                    .width(48.dp)
                    .height(4.dp)
                    .background(MaterialTheme.colorScheme.primary))
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Settings",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }

        item {
            Text(
                text = "GENERAL",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RectangleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Icon(Icons.Default.Language, null, tint = MaterialTheme.colorScheme.primary)
                    Text("Language", style = MaterialTheme.typography.bodyLarge)
                }
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    LanguageButton(
                        text = "ENGLISH",
                        isSelected = selectedLanguage == "ENGLISH",
                        onClick = { selectedLanguage = "ENGLISH" },
                        modifier = Modifier.weight(1f)
                    )
                    LanguageButton(
                        text = "JAPANESE",
                        isSelected = selectedLanguage == "JAPANESE",
                        onClick = { selectedLanguage = "JAPANESE" },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RectangleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Icon(Icons.Default.Contrast, null, tint = MaterialTheme.colorScheme.primary)
                    Text("Interface Theme", style = MaterialTheme.typography.bodyLarge)
                }
                
                Row(
                    modifier = Modifier
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RectangleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    ThemeOptionButton(
                        text = "LIGHT",
                        isSelected = !isDarkMode,
                        onClick = { onDarkModeChange(false) }
                    )
                    ThemeOptionButton(
                        text = "DARK",
                        isSelected = isDarkMode,
                        onClick = { onDarkModeChange(true) }
                    )
                }
            }
        }

        item {
            Text(
                text = "ADVANCED",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RectangleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
            ) {
                AdvancedMenuItem(icon = Icons.Default.Terminal, title = "Debug Logs")
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                AdvancedMenuItem(icon = Icons.Default.Storage, title = "Data Management")
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, MaterialTheme.colorScheme.primaryContainer, RectangleShape)
                    .background(MaterialTheme.colorScheme.onPrimaryContainer)
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column {
                        Text(
                            text = "CORE ENGINE",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Status: Stable Interface Active",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.alpha(0.8f)
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.FlashOn,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(32.dp)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                LinearProgressIndicator(
                    progress = { 0.88f },
                    modifier = Modifier.fillMaxWidth().height(4.dp),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f),
                    strokeCap = StrokeCap.Butt
                )
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            ) {
                HorizontalDivider(thickness = 2.dp, color = MaterialTheme.colorScheme.secondary)
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "v1.2.0",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .background(MaterialTheme.colorScheme.secondary)
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("GitHub", style = MaterialTheme.typography.labelSmall)
                        Text("LinkedIn", style = MaterialTheme.typography.labelSmall)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "© 2024 ALEX RIVERA • CREATIVE TECHNOLOGIST",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}

@Composable
private fun LanguageButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent)
            .border(2.dp, if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant, RectangleShape)
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (isSelected) {
                Icon(Icons.Default.CheckCircle, null, tint = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(18.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ThemeOptionButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        color = if (isSelected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.secondary,
        modifier = Modifier
            .background(if (isSelected) MaterialTheme.colorScheme.surface else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 4.dp)
    )
}

@Composable
private fun AdvancedMenuItem(
    icon: ImageVector,
    title: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.secondary)
            Text(title, style = MaterialTheme.typography.bodyLarge)
        }
        Icon(Icons.AutoMirrored.Filled.ArrowForwardIos, null, tint = MaterialTheme.colorScheme.outline, modifier = Modifier.size(16.dp))
    }
}

@Composable
private fun BottomNavBar(
    currentScreen: ResumeScreen,
    onScreenSelected: (ResumeScreen) -> Unit
) {
    Column {
        HorizontalDivider(
            thickness = 2.dp,
            color = MaterialTheme.colorScheme.secondary
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .background(MaterialTheme.colorScheme.background),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ResumeScreen.entries.forEach { screen ->
                val isSelected = screen == currentScreen
                val backgroundColor = if (isSelected) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    Color.Transparent
                }
                val contentColor = if (isSelected) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.secondary
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(backgroundColor)
                        .selectable(
                            selected = isSelected,
                            onClick = { onScreenSelected(screen) }
                        )
                        .padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = screen.icon,
                        contentDescription = screen.title,
                        tint = contentColor,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = screen.title.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = contentColor,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun ExperienceScreen(profile: ResumeProfileData) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(
                text = "Professional Experience",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = profile.summary,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(24.dp))
            SectionDivider("Experience")
        }
        itemsIndexed(profile.experience) { index, experience ->
            ExperienceItem(
                experience = experience,
                isLast = index == profile.experience.lastIndex
            )
        }
        item {
            SectionDivider("Education")
            EducationSection(profile.education)
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun SkillsScreen(skills: List<String>) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(
                text = "Skills & Expertise",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "A breakdown of my technical capabilities and creative arsenal.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(24.dp))
            SectionDivider("Technical Stack")
        }
        item {
            SkillSection(skills)
        }
    }
}

@Composable
private fun StudyScreen(resources: List<StudyResource>) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(
                text = "Android Study",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "A curated list of my primary resources for staying updated with the Android ecosystem.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(24.dp))
            HorizontalDivider(thickness = 2.dp, color = MaterialTheme.colorScheme.secondary)
        }

        items(resources) { resource ->
            StudyResourceCard(resource)
        }
        
        item {
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun StudyResourceCard(resource: StudyResource) {
    val uriHandler = LocalUriHandler.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                visitStudyResource(resource, uriHandler::openUri)
            }
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outline, RectangleShape)
            .padding(16.dp)
    ) {
        AsyncImage(
            model = resource.imageUrl,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentScale = ContentScale.Fit
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = resource.category.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = resource.title,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = resource.description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(8.dp))
        HyperlinkText(
            text = resource.link,
            normalColor = MaterialTheme.colorScheme.onSurfaceVariant,
            linkColor = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.bodySmall,
            onOpenLink = uriHandler::openUri
        )
        Spacer(modifier = Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
                .padding(vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "VISIT WEBSITE",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ContactScreen(profile: ResumeProfileData) {
    val uriHandler = LocalUriHandler.current

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        HeaderSection(profile)
        Spacer(modifier = Modifier.height(24.dp))
        SectionDivider("Contact Info")
        ContactItem(
            icon = Icons.Default.Email,
            text = profile.email,
            onOpenLink = uriHandler::openUri
        )
        ContactItem(
            icon = Icons.Default.Work,
            text = profile.linkedInUrl,
            onOpenLink = uriHandler::openUri
        )
        Spacer(modifier = Modifier.height(32.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
                .padding(vertical = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "DOWNLOAD RESUME",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ContactItem(
    icon: ImageVector,
    text: String,
    onOpenLink: (String) -> Unit
) {
    val linkTarget = linkTargetFor(text)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (linkTarget != null) {
                    Modifier.clickable { onOpenLink(linkTarget) }
                } else {
                    Modifier
                }
            )
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = if (linkTarget != null) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurface
            },
            textDecoration = if (linkTarget != null) TextDecoration.Underline else null
        )
    }
}

internal fun resumeContentPadding(
    safeDrawingPadding: PaddingValues,
    layoutDirection: LayoutDirection,
    designPadding: Dp = 20.dp
): PaddingValues {
    return PaddingValues(
        start = safeDrawingPadding.calculateStartPadding(layoutDirection) + designPadding,
        top = safeDrawingPadding.calculateTopPadding() + designPadding,
        end = safeDrawingPadding.calculateEndPadding(layoutDirection) + designPadding,
        bottom = safeDrawingPadding.calculateBottomPadding() + designPadding
    )
}

@Composable
private fun HeaderSection(profile: ResumeProfileData) {
    val uriHandler = LocalUriHandler.current
    val isDark = MaterialTheme.colorScheme.primary == DarkTealPrimary
    val headerBackground = if (isDark) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.secondary
    val headerTextColor = if (isDark) MaterialTheme.colorScheme.onSurface else Color.White
    val subTextColor = if (isDark) MaterialTheme.colorScheme.onSurfaceVariant else Color.White.copy(alpha = 0.7f)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(headerBackground)
            .padding(24.dp)
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .background(MaterialTheme.colorScheme.primary)
                .padding(2.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = profile.name.split(" ").map { it.first() }.joinToString(""),
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = profile.name,
            color = headerTextColor,
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = profile.title.uppercase(),
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.labelLarge
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = profile.location,
            color = subTextColor,
            style = MaterialTheme.typography.bodySmall
        )
        HyperlinkText(
            text = profile.linkedInUrl,
            normalColor = subTextColor,
            linkColor = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.bodySmall,
            onOpenLink = uriHandler::openUri
        )
    }
}

@Composable
private fun HyperlinkText(
    text: String,
    normalColor: Color,
    linkColor: Color,
    style: androidx.compose.ui.text.TextStyle,
    onOpenLink: (String) -> Unit
) {
    val linkTarget = linkTargetFor(text)

    Text(
        text = text,
        modifier = if (linkTarget != null) {
            Modifier.clickable { onOpenLink(linkTarget) }
        } else {
            Modifier
        },
        color = if (linkTarget != null) linkColor else normalColor,
        style = style,
        textDecoration = if (linkTarget != null) TextDecoration.Underline else null
    )
}

@Composable
private fun SummarySection(profile: ResumeProfileData) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = profile.summary,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun SectionDivider(title: String) {
    Column(modifier = Modifier.padding(top = 28.dp, bottom = 12.dp)) {
        Text(
            text = title.uppercase(),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        HorizontalDivider(
            thickness = 2.dp,
            color = MaterialTheme.colorScheme.secondary
        )
    }
}

@Composable
private fun SkillSection(skills: List<String>) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            skills.chunked(2).forEach { rowSkills ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    rowSkills.forEach { skill ->
                        Box(
                            modifier = Modifier
                                .border(1.dp, MaterialTheme.colorScheme.primary, RectangleShape)
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = skill,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ExperienceItem(experience: Experience, isLast: Boolean) {
    val lineColor = MaterialTheme.colorScheme.primary
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(24.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(MaterialTheme.colorScheme.primary)
            )
            if (!isLast) {
                Canvas(modifier = Modifier.fillMaxHeight().weight(1f)) {
                    drawLine(
                        color = lineColor,
                        start = Offset(size.width / 2, 0f),
                        end = Offset(size.width / 2, size.height),
                        strokeWidth = 2.dp.toPx()
                    )
                }
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.padding(bottom = 24.dp)) {
            Text(
                text = experience.period.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = experience.role,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = experience.company,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(8.dp))
            experience.highlights.forEach { highlight ->
                Row(modifier = Modifier.padding(bottom = 4.dp)) {
                    Text(
                        text = "•",
                        modifier = Modifier.width(16.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = highlight,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
private fun EducationSection(education: Education) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outline, RectangleShape)
            .padding(16.dp)
    ) {
        Text(
            text = education.period,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = education.school,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = education.degree,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF9F9F7)
@Composable
fun DefaultPreview() {
    MyResumeTheme(darkTheme = false) {
        ResumeApp(isDarkMode = false, onDarkModeChange = {})
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF121414)
@Composable
fun DarkPreview() {
    MyResumeTheme(darkTheme = true) {
        ResumeApp(isDarkMode = true, onDarkModeChange = {})
    }
}
