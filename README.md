# serviceApp

> A native Android application for managing service tasks and client workflows, built with Kotlin and Gradle.

---

## Overview

serviceApp is a Kotlin-based Android application designed to manage service requests and task workflows for clients. It demonstrates a clean Android architecture using modern Kotlin idioms and Gradle Kotlin DSL for build configuration.

## Features

- **Service Request Management** — Create, view, and manage client service tasks
- **Task Tracking** — Monitor the status of ongoing service items
- **Client Workflow Support** — Structured workflow tailored to client service operations
- **Modern Android Architecture** — Built with Kotlin following Android best practices
- **Gradle Kotlin DSL** — Type-safe build configuration with `build.gradle.kts`

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| Platform | Android |
| Build System | Gradle (Kotlin DSL — `.kts`) |
| Min SDK | Android 5.0 (API 21)+ |
| IDE | Android Studio |

## Project Structure

```
serviceApp/
├── app/                    # Main application module
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/       # Kotlin source files
│   │   │   ├── res/        # Layouts, drawables, strings
│   │   │   └── AndroidManifest.xml
│   │   └── test/           # Unit tests
├── gradle/                 # Gradle wrapper files
├── build.gradle.kts        # Root build configuration (Kotlin DSL)
├── settings.gradle.kts     # Module settings
├── gradle.properties       # Gradle properties
└── README.md
```

## Getting Started

### Prerequisites

- Android Studio (Hedgehog / Iguana or later)
- Android SDK (API 21 or higher)
- Kotlin plugin (bundled with Android Studio)
- JDK 11+

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/SalooMughal/serviceApp.git
   cd serviceApp
   ```

2. **Open in Android Studio**
   - File → Open → select the `serviceApp` folder
   - Wait for Gradle sync to complete

3. **Build & Run**
   ```bash
   ./gradlew assembleDebug
   ```
   Or press **Run ▶** in Android Studio with a connected device or emulator.

### Running Tests

```bash
./gradlew test               # Unit tests
./gradlew connectedAndroidTest  # Instrumented tests (requires device/emulator)
```

## Building a Release APK

```bash
./gradlew assembleRelease
```

The signed APK will be located at `app/build/outputs/apk/release/`.

## Contributing

Pull requests are welcome. For significant changes, please open an issue first to discuss what you'd like to change.

## License

This project is licensed under the MIT License.
