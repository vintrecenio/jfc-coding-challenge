# JFC Management App

The **JFC Management App** is a robust Android application designed to streamline the management of business contacts, personal relationships, and associated tasks. Built with modern Android development practices, it offers a clean, efficient, and vibrant user experience.

## Architecture

The project follows **Clean Architecture** principles and the **MVI (Model-View-Intent)** design pattern to ensure a scalable, maintainable, and testable codebase.

-   **Domain Layer**: Contains business logic, models, and use case definitions. It is independent of any other layer.
-   **Data Layer**: Handles data persistence using **Room** and implements the repository pattern to mediate between data sources and the domain.
-   **Presentation Layer**: Built entirely with **Jetpack Compose**, using **ViewModels** to manage state and handle user intents.

## Tech Stack

-   **Language**: Kotlin
-   **UI Framework**: Jetpack Compose (Material 3)
-   **Dependency Injection**: Hilt
-   **Database**: Room (with KSP)
-   **Concurrency**: Kotlin Coroutines & Flow
-   **Navigation**: Jetpack Navigation Compose
-   **Image Loading**: Coil (where applicable)
-   **Icons**: Material Symbols & Custom Adaptive Icon

## Key Features

-   **Business & Person Directory**: Create, Read, Update, and Delete (CRUD) operations for businesses and contacts.
-   **Integrated Task Tracking**: Create tasks associated with specific businesses or people, or manage them globally.
-   **Smart Categorization**: Organise entities using a flexible system of Categories and Tags.
-   **Vibrant UI**: An energetic color palette (Emerald Green, Slate, Sky Blue) with full Material 3 support.
-   **Data Integrity**: Built-in migration logic to clean up legacy data prefixes (e.g., "text " removal).
-   **Adaptive Branding**: Includes a custom-designed adaptive icon for a professional look on all devices.

## Building the Project

1.  Clone the repository.
2.  Open the project in **Android Studio (Ladybug or newer)**.
3.  Ensure you have the latest **Android SDK** and **Build Tools** installed.
4.  Sync the project with Gradle files.
5.  Run the application on an emulator or physical device.

```bash
./gradlew assembleDebug
```
---

*This project was developed as part of a technical challenge, focusing on architecture, code quality, and Material 3 implementation.*
