# Test Strategy

## Unit tests

- Validate dashboard KPI calculation.
- Validate mission filtering by status.
- Validate repository mapping from API DTO to domain model.
- Validate ViewModel state generation.

## UI tests

- Dashboard opens correctly.
- Mission list is visible.
- Mission detail opens when an item is clicked.
- Empty state appears when no missions are returned.

## CI/CD

A production repository would run:

```bash
./gradlew test
./gradlew connectedAndroidTest
./gradlew lint
```

The goal is to keep the Android code stable before every merge.
