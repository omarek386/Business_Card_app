<div align="center">

<!-- Header Banner -->
<img src="https://capsule-render.vercel.app/api?type=waving&color=0:21384A,55:396685,100:79ADAD&height=210&section=header&text=Business%20Card%20App&fontSize=46&fontColor=F0F6FA&fontAlignY=38&desc=Digital%20Business%20Card%20%E2%80%A2%20Kotlin%20%26%20Jetpack%20Compose&descSize=17&descAlignY=59&descColor=DCEEEF&animation=fadeIn" width="100%" alt="Business Card App Banner" />

<br />

<!-- Tech Stack Badges -->
<p>
  <img src="https://img.shields.io/badge/Kotlin-2.0.21-396685?style=for-the-badge&logo=kotlin&logoColor=79ADAD&labelColor=21384A" alt="Kotlin 2.0.21" />
  <img src="https://img.shields.io/badge/Jetpack_Compose-BOM_2024.09.00-396685?style=for-the-badge&logo=jetpackcompose&logoColor=79ADAD&labelColor=21384A" alt="Jetpack Compose BOM 2024.09.00" />
  <img src="https://img.shields.io/badge/Material_3-Compose-79ADAD?style=for-the-badge&labelColor=21384A" alt="Material 3" />
  <img src="https://img.shields.io/badge/Android-API_24%2B-396685?style=for-the-badge&logo=android&logoColor=79ADAD&labelColor=21384A" alt="Android API 24+" />
  <img src="https://img.shields.io/badge/Gradle-8.13-396685?style=for-the-badge&logo=gradle&logoColor=79ADAD&labelColor=21384A" alt="Gradle 8.13" />
  <img src="https://img.shields.io/badge/JDK-11-79ADAD?style=for-the-badge&logo=openjdk&logoColor=79ADAD&labelColor=21384A" alt="JDK 11" />
</p>

<p>
  <a href="#overview">Overview</a> •
  <a href="#features">Features</a> •
  <a href="#tech-stack">Tech Stack</a> •
  <a href="#project-structure">Project Structure</a> •
  <a href="#getting-started">Getting Started</a> •
  <a href="#author">Author</a>
</p>

</div>

---

## Overview

**Business Card App** is a single-screen Android application built with **Kotlin** and **Jetpack Compose (Material 3)**. It presents a clean digital business card layout consisting of a centered identity section (logo, full name, and job title) paired with a bottom-aligned contact details block rendered using Material icons.

The project is self-contained and focused purely on declarative Compose UI layout and Material 3 theming—with no external network calls, local databases, or third-party SDK dependencies.

---

## Features

All capabilities below reflect the actual implementation in [`MainActivity.kt`](app/src/main/java/com/example/business_card_app/MainActivity.kt) and [`ui/theme`](app/src/main/java/com/example/business_card_app/ui/theme):

- **Identity Header (`NameCard`)** — Displays the bundled Android logo (`R.drawable.android_logo`) inside a `100.dp × 100.dp` dark container (`#182C35`), followed by the cardholder's name (`24.sp`) and role title (`16.sp`, `#3B6C54`).
- **Contact Details Block (`InfoCard` & `ContentRow`)** — Renders structured contact rows for phone, social handle, and email using a reusable `ContentRow` composable pairing Material vector icons (`Icons.Default.Phone`, `Icons.Filled.Share`, `Icons.Default.Email`) with styled text.
- **Balanced Declarative Layout (`BusinessCardApp`)** — Uses a full-screen `Column` with weighted `Spacer` composables to keep the identity block vertically balanced while anchoring contact information toward the bottom of the screen (`40.dp` bottom spacing).
- **Edge-to-Edge & Material 3 Theming (`Business_Card_appTheme`)** — Enables edge-to-edge rendering via `enableEdgeToEdge()`, wraps content in a Material 3 `Scaffold`, follows the system Light/Dark theme (`isSystemInDarkTheme()`), and supports Android 12+ (`API 31+`) dynamic colors.
- **Android Studio Preview (`GreetingPreview`)** — Includes a `@Preview(showBackground = true)` composable for inspecting the card UI directly inside Android Studio.

---

## Tech Stack

| Category | Technology / Version | Source |
| :--- | :--- | :--- |
| **Language** | Kotlin `2.0.21` (JVM target `11`) | `gradle/libs.versions.toml`, `app/build.gradle.kts` |
| **UI Framework** | Jetpack Compose (BOM `2024.09.00`), Activity Compose `1.11.0` | `gradle/libs.versions.toml` |
| **Design System** | Material 3 (`androidx.compose.material3`) & Material Icons | `app/build.gradle.kts`, `MainActivity.kt` |
| **AndroidX Core** | `core-ktx` `1.17.0`, `lifecycle-runtime-ktx` `2.9.4` | `gradle/libs.versions.toml` |
| **Android SDK** | `minSdk 24` (Android 7.0) • `compileSdk 36` • `targetSdk 36` | `app/build.gradle.kts` |
| **Build System** | Gradle `8.13` (Kotlin DSL + Version Catalog), AGP `8.13.0` | `gradle-wrapper.properties`, `libs.versions.toml` |
| **Testing Setup** | JUnit `4.13.2`, AndroidX JUnit `1.3.0`, Espresso `3.7.0`, Compose UI Test JUnit4 | `app/build.gradle.kts` |

---

## Project Structure

```text
Business_Card_app/
├── app/
│   ├── build.gradle.kts                                   # App module Gradle config & dependencies
│   ├── proguard-rules.pro                                 # ProGuard rules
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml                        # Application & MainActivity manifest
│       │   ├── java/com/example/business_card_app/
│       │   │   ├── MainActivity.kt                        # BusinessCardApp, NameCard, InfoCard, ContentRow & Preview
│       │   │   └── ui/theme/
│       │   │       ├── Color.kt                           # Material 3 color definitions
│       │   │       ├── Theme.kt                           # Business_Card_appTheme (Dark/Light + Dynamic Color)
│       │   │       └── Type.kt                            # Material 3 Typography definitions
│       │   └── res/
│       │       ├── drawable/                              # Launcher vector drawables
│       │       ├── drawable-nodpi/
│       │       │   └── android_logo.png                   # Card logo asset
│       │       ├── mipmap-*/                              # App launcher icons
│       │       ├── values/                                # colors.xml, strings.xml, themes.xml
│       │       └── xml/                                   # Backup & data extraction rules
│       ├── test/java/com/example/business_card_app/
│       │   └── ExampleUnitTest.kt                         # Template local unit test
│       └── androidTest/java/com/example/business_card_app/
│           └── ExampleInstrumentedTest.kt                 # Template instrumented test
├── gradle/
│   ├── libs.versions.toml                                 # Gradle Version Catalog
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties                      # Gradle 8.13 distribution config
├── build.gradle.kts                                       # Top-level Gradle plugin declarations
├── gradle.properties                                      # Gradle & AndroidX properties
├── settings.gradle.kts                                    # Project name & module inclusion (:app)
├── gradlew                                                # Gradle wrapper script (Unix)
└── gradlew.bat                                            # Gradle wrapper script (Windows)
```

---

## Getting Started

### Prerequisites

- **Android Studio** supporting Android Gradle Plugin `8.13.0`
- **JDK 11** or higher (`sourceCompatibility` / `targetCompatibility` set to Java 11)
- **Android SDK Platform 36** (`compileSdk = 36`)
- An **Android Emulator** or physical device running **Android 7.0 (API 24)** or higher

### 1. Clone the Repository

```bash
git clone https://github.com/omarek386/Business_Card_app.git
cd Business_Card_app
```

### 2. Run in Android Studio

1. Open the cloned `Business_Card_app` directory in **Android Studio**.
2. Wait for **Gradle Sync** to download dependencies using the bundled Gradle `8.13` wrapper.
3. Select an emulator or connected Android device (API 24+) and click **Run `app`**.
4. *(Optional)* Open [`MainActivity.kt`](app/src/main/java/com/example/business_card_app/MainActivity.kt) in **Split** or **Design** mode to inspect `GreetingPreview` directly.

### 3. Build & Test from the Command Line

**macOS / Linux:**

```bash
# Make the wrapper executable if needed
chmod +x gradlew

# Assemble the debug APK
./gradlew assembleDebug

# Run local unit tests
./gradlew testDebugUnitTest

# Install on a connected device or running emulator
./gradlew installDebug
```

**Windows (PowerShell / Command Prompt):**

```powershell
# Assemble the debug APK
.\gradlew.bat assembleDebug

# Run local unit tests
.\gradlew.bat testDebugUnitTest

# Install on a connected device or running emulator
.\gradlew.bat installDebug
```

### Customizing the Card Content

To update the displayed name, title, or contact details, edit the `NameCard` and `InfoCard` composables in [`app/src/main/java/com/example/business_card_app/MainActivity.kt`](app/src/main/java/com/example/business_card_app/MainActivity.kt).

---

## Author

<div align="center">

### **Omar Khalifa**
**Mobile & Full-Stack Developer** • Alexandria, Egypt

<p>
  <a href="https://omarkhalifa.me">
    <img src="https://img.shields.io/badge/Portfolio-omarkhalifa.me-396685?style=for-the-badge&labelColor=21384A" alt="Portfolio - omarkhalifa.me" />
  </a>
  <a href="https://linkedin.omarkhalifa.me">
    <img src="https://img.shields.io/badge/LinkedIn-Omar_Khalifa-396685?style=for-the-badge&labelColor=21384A" alt="LinkedIn - Omar Khalifa" />
  </a>
  <a href="mailto:omar@omarkhalifa.me">
    <img src="https://img.shields.io/badge/Email-omar%40omarkhalifa.me-79ADAD?style=for-the-badge&logo=gmail&logoColor=79ADAD&labelColor=21384A" alt="Email - omar@omarkhalifa.me" />
  </a>
</p>

</div>

<!-- Footer Banner -->
<img src="https://capsule-render.vercel.app/api?type=waving&color=0:79ADAD,45:396685,100:21384A&height=110&section=footer" width="100%" alt="Footer Banner" />
