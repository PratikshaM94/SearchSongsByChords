# SearchSongsByChords

A robust, multi-module Android application built with **Jetpack Compose** and **Clean Architecture**. 
This project allows users to search for songs based on specific musical chord combinations.

## 🚀 Overview

This project has been refactored from a legacy View-based system to a modern, state-driven architecture.
It demonstrates proficiency in **Declarative UI**, **Domain-Driven Design**, and **Automated Testing**.

## 🏗 Architecture

The project follows **Clean Architecture** principles, 
split into three distinct modules to ensure a strict separation of concerns:

- **`:app` (UI Layer):** Built entirely with Jetpack Compose. It uses the **MVVM** pattern with State Hoisting to ensure the UI is stateless and easily testable.
- **`:domain_layer` (Business Logic):** Contains the "Single Source of Truth." It defines the musical entities (`Note`, `Chord`, `Natural`), Use Cases (Interactors), and Repository Interfaces. It is a pure Kotlin module.
- **`:data_layer` (Data/Infrastructure):** Responsible for API communication via Retrofit and data mapping. It handles the translation of raw API strings into rich domain entities.

## ✨ Key Features & Technical Solves

### 1. Single Source of Truth for Musical Notation
The application solves the challenge of varied chord representations (e.g., `min7` vs `m7`) by centralizing display and API logic within the `DegreeShorthand` Enum.
- **API Mapping:** Handled in the Data Layer via `apiLabel`.
- **UI Rendering:** Handled via `uiLabel` and a custom `ChordText` Composable that supports subscript/superscript formatting.

### 2. Robust UI Components
- **Chord Selector:** A responsive, scrollable selector that adapts based on the user's current selection state.
- **Edge-to-Edge UI:** Implements modern Android 15+ standards using `enableEdgeToEdge` and `statusBarsPadding` for an immersive experience.

### 3. Resource Management
- **Version Catalog:** Centralized dependency management using `libs.versions.toml`.
- **Dimens & Strings:** Hardcoded strings and dimensions have been moved to `strings.xml` and `dimens.xml` to support localization and screen densities.

### 4. Technical Debt Cleanup
- Removed legacy XML layouts and ViewBinding.
- Eliminated orphaned mappers and "magic string" manipulation.

## 🧪 Testing Suite

The project includes a comprehensive suite of tests across all layers:

- **Unit Tests (`src/test`):**
    - **ViewModel:** Verifies UI state transitions and error handling using **Turbine**.
    - **Interactor:** Tests business logic and result mapping.
    - **Repository:** Mocks the API layer using **MockK** to verify network error handling (IOException, HttpException).
- **UI Tests (`src/androidTest`):**
    - **Compose Tests:** Verifies user interactions, loading states, and "Empty State" prompts using `ComposeTestRule`.

## 🛠 Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose
- **Asynchronous:** Kotlin Coroutines & Flow
- **Dependency Injection:** Hilt
- **Networking:** Retrofit & OkHttp
- **Testing:** JUnit4, MockK, Turbine, Compose UI Test

## 📝 Technical Notes & Known IDE Warnings

While the project is architecturally sound and compiles perfectly with zero actual errors, you may notice a few "Ghost Warnings" in Android Studio due to current IDE limitations:

### 1. Version Catalog (libs.versions.toml)
- **Warning:** `compileSdk`, `targetSdk`, and `minSdk` are marked as "not used."
- **Reason:** This is a known issue with Android Studio's static analysis of `.toml` files. 
- These values are explicitly consumed in the `build.gradle.kts` files across all three modules using the type-safe `libs.versions.[key].get().toInt()` pattern. The build process correctly identifies and applies these versions.

### 2. Dependency Injection (RepositoryBindingsModule)
- **Warning:** `RepositoryBindingsModule` is marked as "unused."
- **Reason:** As a Hilt/Dagger `@Binds` module, this class is an abstract bridge used exclusively for code generation during the compilation phase. It is never invoked directly in source code. It is essential for providing the `SongsRepository` implementation to the `GetSongsInteractor` while maintaining the **Dependency Inversion Principle**.

### 3. Musical Logic & Layout
- **Enharmonic Collapsing:** Chord roots are parsed correctly (preserving accidentals like `C#`) in the Data Layer to ensure musical accuracy, fixing the "accidental stripping" smell found in the legacy code.
- **Chord Rendering:** A custom `AnnotatedString` builder was implemented to ensure professional musical notation:
  - Minor indicators (`m`) are rendered as **subscripts**.
  - Chord extensions (`maj`, `7`, `maj7`) are rendered as **superscripts**.

## 📥 Getting Started

1. Clone the repository.
2. Open in Android Studio (Ladybug or newer).
3. Ensure you are using **JDK 17**.
4. Sync Gradle and run the `:app` module.