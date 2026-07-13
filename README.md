# MissionFlow Android — Kotlin/XML Portfolio Project

**MissionFlow** is an Android native portfolio project designed for an IT consulting / system integration company such as **ForEverTechnology**.  
The app concept focuses on managing IT missions, consultants, client deliverables, monthly on-site presence and project progress.

This repository is intentionally lightweight and GitHub Web friendly: the key Android architecture, Kotlin code, XML UI and delivery documentation are provided in a small number of files so the project can be reviewed quickly by recruiters and technical leads.

---

## Why this project

The target job requires a native Android/Kotlin developer able to work on long-term freelance missions, contribute to architecture decisions, build XML interfaces, integrate REST APIs, write clean MVVM code, document deliverables and collaborate in Agile ceremonies.

MissionFlow demonstrates those skills through a realistic business case:

- IT mission dashboard
- Consultant assignment tracking
- Client/project status monitoring
- Deliverable and deadline visibility
- Monthly Casablanca on-site presence indicator
- Clean Architecture + MVVM mindset
- Kotlin data/model layer
- Repository pattern
- ViewModel state management
- XML UI screens
- Test strategy and CI/CD plan

---

## Functional scope

### Dashboard

The dashboard gives an operational overview of IT missions:

- active missions
- delayed missions
- consultants assigned
- monthly on-site requirement
- mission status: planned, in progress, blocked, delivered

### Mission list

Each mission contains:

- client name
- mission title
- consultant name
- priority
- progress percentage
- due date
- status

### Mission detail

A detailed screen can display:

- business context
- technical stack
- deliverables
- next actions
- risk level
- monthly presence requirement

---

## Architecture

The project follows a Clean Architecture / MVVM approach:

```text
presentation/
  Activity / Fragment / Adapter / ViewModel

domain/
  Models / Use cases / Business rules

data/
  Repository / API DTO / Local cache mapping
```

### Data flow

```text
XML UI -> ViewModel -> UseCase -> Repository -> REST API / Local Cache
```

### Main technical choices

| Area | Choice |
|---|---|
| Language | Kotlin |
| UI | XML layouts |
| Architecture | Clean Architecture + MVVM |
| Async | Coroutines / Flow |
| API | Retrofit concept |
| Local cache | Room concept |
| Tests | JUnit / ViewModel test strategy |
| CI/CD | GitHub Actions strategy |

---

## Android files included

This lightweight version contains the essential source files:

```text
Mission.kt
MissionRepository.kt
MissionViewModel.kt
MainActivity.kt
activity_main.xml
item_mission.xml
ARCHITECTURE.md
TEST_STRATEGY.md
CANDIDATURE_MESSAGE.md
```

For a production repository, these files would normally be placed under:

```text
app/src/main/java/ma/forevertechnology/missionflow/
app/src/main/res/layout/
```

This flat version is made specifically to avoid GitHub Web upload problems while still showing code quality and Android understanding.

---

## Skills demonstrated

- Android native development with Kotlin
- MVVM screen state management
- Repository pattern
- Clean separation between data, domain and presentation
- XML interface implementation
- REST API integration design
- Offline cache design
- Testable code structure
- Agile delivery documentation
- Professional README and technical communication

---

## How I would productionize it

If this project were moved into a real Android Studio repository, the next steps would be:

1. Create a Gradle Android app module.
2. Move Kotlin files into `app/src/main/java/...`.
3. Move XML files into `app/src/main/res/layout/`.
4. Add Retrofit, Room, Lifecycle, Coroutines and Material dependencies.
5. Add unit tests for ViewModel and repository.
6. Add Espresso tests for dashboard and mission list.
7. Add GitHub Actions CI for build and test.
8. Connect to a real REST API.

---

## Recruiter summary

MissionFlow is a compact Android Kotlin/XML portfolio project built around a realistic IT consulting business case. It demonstrates how I structure Android features using MVVM, repository pattern, clean separation of responsibilities, XML UI and professional technical documentation.

