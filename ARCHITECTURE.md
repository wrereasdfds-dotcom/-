# Architecture — MissionFlow Android

## Pattern

MissionFlow follows an Android MVVM structure inspired by Clean Architecture.

## Layers

```text
UI XML + Activity/Fragment
        ↓
ViewModel / State
        ↓
Use cases / Domain logic
        ↓
Repository
        ↓
REST API + Room local cache
```

## Why this matters

This separation makes the code easier to test, maintain and scale during a long-term freelance mission.

## Production dependencies

A full Android Studio version would use:

- AndroidX Lifecycle
- Kotlin Coroutines
- Flow / StateFlow
- Retrofit
- OkHttp
- Room
- Material Components
- JUnit
- Espresso
