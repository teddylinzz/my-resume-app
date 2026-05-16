# my-resume-app

A personal Android resume app that presents my background, skills, work experience, study resources, and contact details.

## Built With AI

This project was developed as a co-working flow with AI, using it to help shape the UI, refine the resume content, improve localization, and keep the implementation moving quickly.

## Screenshots

| Experience | Skills | Study | Settings |
| --- | --- | --- | --- |
| <img src="docs/screenshots/experience.png" alt="Experience screen" width="220"> | <img src="docs/screenshots/skills.png" alt="Skills screen" width="220"> | <img src="docs/screenshots/study.png" alt="Study screen" width="220"> | <img src="docs/screenshots/settings.png" alt="Settings screen" width="220"> |

## Features

- Resume profile with professional summary, strengths, skills, experience, and education
- English and Traditional Chinese language support
- Light and dark theme setting
- Resume PDF export
- Android study resource list with external links
- Contact actions for email, GitHub, and LinkedIn

## Tech Stack

- Kotlin
- Android Jetpack
- Jetpack Compose
- Material 3
- Gradle

## Getting Started

Clone the repository:

```bash
git clone git@github.com:teddylinzz/my-resume-app.git
cd my-resume-app
```

Open the project in Android Studio, let Gradle sync, then run the `app` configuration on an emulator or Android device.

You can also build from the command line:

```bash
./gradlew assembleDebug
```

## Tests

Run unit tests:

```bash
./gradlew test
```

Run connected Android tests:

```bash
./gradlew connectedAndroidTest
```

## Project Structure

```text
app/src/main/java/com/teddy/teddyresume/
├── MainActivity.kt
├── ResumeProfile.kt
├── Localization.kt
├── PdfExporter.kt
└── ui/theme/
```

## License

This project is licensed under the terms in [LICENSE](LICENSE).
