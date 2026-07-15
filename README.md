# FDProducer

A clean, modular Android app for FieldDirect producers, built with modern Android development best practices.

---

## Features

- **Clean Architecture** - Modular structure with clear separation of concerns
- **MVVM Pattern** - ViewModel-based UI state management
- **Jetpack Compose** - Modern declarative UI toolkit
- **Hilt** - Dependency injection
- **Navigation Component** - Type-safe navigation with Compose
- **Retrofit + OkHttp** - Network layer ready for REST APIs
- **DataStore** - Modern preferences storage
- **Coroutines + Flow** - Asynchronous programming
- **Material 3** - Latest Material Design components
- **Splash Screen** - Android 12+ splash screen API integration

---

## Project Structure

```
FDProducer/
├── app/                    # Application module
├── common/
│   ├── ui/                 # Shared UI components, theme, ViewModel helpers
│   ├── data/               # Network infrastructure, API utilities
│   ├── domain/             # Domain layer interfaces
│   └── utils/              # Common utilities, dispatchers, date helpers
├── home/
│   └── ui/                 # Example feature module (placeholder screen)
├── build-logic/            # Gradle convention plugins
├── config/                 # Detekt configuration
└── git-hooks/              # Pre-commit quality checks
```

Feature modules are expected to follow `data → domain → ui` layering. The included `home:ui` module is a minimal placeholder you can replace or extend with matching `home:data` and `home:domain` modules as your app grows.

---

## Getting Started

### Prerequisites

- **Android Studio** (latest stable with AGP 9 support)
- **JDK 17**
- **Android SDK 37** (compile + target)
- **Android SDK 30** (minimum supported)

### Setup

1. Clone this repository
2. Open in Android Studio
3. Sync Gradle
4. Build and run the app

### Build Commands

Use Gradle task names exactly as shown (camelCase, no spaces):

```bash
# Build debug APK
./gradlew assembleDebug

# Run unit tests
./gradlew testDebugUnitTest

# Run lint
./gradlew lint

# Run detekt (all modules)
./gradlew detekt
```
---

## Toolchain

| Component | Version |
|-----------|---------|
| Android Gradle Plugin | 9.2.0 |
| Gradle | 9.6.1 |
| Kotlin | 2.4.10 |
| KSP | 2.3.10 |
| Hilt | 2.59.2 |
| Compose BOM | 2026.06.01 |
| compileSdk | 37 |
| targetSdk | 37 |
| minSdk | 30 |

Versions are centralized in `gradle/libs.versions.toml`.

---

## Tech Stack

### Languages
- **Kotlin** (primary)

### Architecture
- Multi-module **MVVM** structure
- **Gradle Convention Plugins** for shared build configuration
- Inspired by **Now in Android** architecture patterns

### UI
- **Jetpack Compose** - Declarative UI
- **Material 3** - Design system
- **Coil** - Image loading
- **Core SplashScreen** - Launch splash support

### Networking
- **Retrofit** - REST client
- **OkHttp** - HTTP client
- **Moshi** - JSON serialization

### Dependency Injection
- **Hilt** - DI framework
- **KSP** - Annotation processing

### Async
- **Kotlin Coroutines**
- **Flow** - Reactive streams

### Testing
- **JUnit** - Unit testing
- **MockK** - Mocking
- **Compose Testing** - UI testing

### Code Quality
- **Detekt** - Static code analysis
- **Detekt Formatting** - Code style enforcement
- **Android Lint** - Android-specific checks
- **JaCoCo** - Code coverage reporting

### CI/CD
- **GitHub Actions** - Automated builds, tests, lint, and coverage

---

## Build Variants

| Variant | Application ID | Description |
|---------|----------------|-------------|
| Debug | `com.fd.producer.app.debug` | Development build (`-Debug` version suffix) |
| Release | `com.fd.producer.app` | Production build (minify + shrink enabled) |

Optional signing configs are loaded from `.signing/debug.properties` and `.signing/release.properties` when those files exist.

---

## Convention Plugins

The project uses Gradle convention plugins for consistent build configuration:

| Plugin | Description |
|--------|-------------|
| `com.fd.producer.android.application` | Application module setup |
| `com.fd.producer.android.library` | Library module setup |
| `com.fd.producer.android.feature` | Feature module with Compose |
| `com.fd.producer.android.ui.dependencies` | Shared Android/UI dependencies |
| `com.fd.producer.unit.test.dependencies` | Shared test dependencies |
| `com.fd.producer.android.hilt` | Hilt dependency injection |
| `com.fd.producer.android.detekt` | Static code analysis |
| `com.fd.producer.android.jacoco` | Code coverage |
| `com.fd.producer.android.remote.client` | Network/Retrofit setup |
| `com.fd.producer.git.hooks` | Git pre-commit hook installation |

---

## Creating a New Feature

1. Create modules under your feature name, for example:
   - `yourfeature/data`
   - `yourfeature/domain`
   - `yourfeature/ui`
2. Apply the appropriate convention plugin in each `build.gradle.kts`:

```kotlin
plugins {
    id("com.fd.producer.android.feature")
}

android {
    namespace = "com.fd.producer.yourfeature.ui"
}

dependencies {
    implementation(project(":common:ui"))
    implementation(project(":common:domain"))
    // Add :yourfeature:domain, :yourfeature:data as needed
}
```

3. Add modules to `settings.gradle.kts`
4. Create screens, ViewModels, navigation, repositories, and use cases

---

## Customization

### Package Name

To change the package name:

1. Update `applicationId` in `app/build.gradle.kts`
2. Update `namespace` in all module `build.gradle.kts` files
3. Refactor package declarations in Kotlin files
4. Update manifest and theme references as needed

### App Name

Update `app_name` in:

- `app/src/main/res/values/strings.xml` (debug)
- `app/src/release/res/values/strings.xml` (release)

### Theme

Customize colors in:

- `common/ui/src/main/kotlin/com/fd/producer/common/ui/theme/Color.kt`

### API Base URL

Replace placeholder hosts in:

- `common/data/src/main/kotlin/com/fd/producer/common/data/di/RetrofitModule.kt`

Or wire URLs through `BuildConfig` for environment-specific configuration.

### Launcher / Splash Assets

Launcher and splash assets live under `app/src/main/res/`.

---

## Quality Gates

Pre-commit hook (installed via convention plugin on supported OS):

```bash
./gradlew lint detekt
```

Recommended local verification before pushing:

```bash
./gradlew assembleDebug testDebugUnitTest lint detekt
```

---

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Run tests and linting
5. Submit a pull request

---

## License

[Add your license here]

---

## Versioning

This project follows **Semantic Versioning (SemVer)** — `MAJOR.MINOR.PATCH`

- **MAJOR** - Breaking changes
- **MINOR** - New features (backward compatible)
- **PATCH** - Bug fixes
