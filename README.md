# Northstar Bank

A simplified retail banking Android assignment application built with Kotlin and Jetpack Compose. It is a demonstration only: authentication, accounts, balances, and account numbers are mock data, and no passwords are persisted.

## Features

- Android 12+ system splash screen followed by a short branded transition.
- Login validation with the demo credentials `testuser` / `Password123`.
- Customer details fetched from `GET https://jsonplaceholder.typicode.com/users`.
- Account summary with three locally mocked accounts and selectable account details.
- Home, Payments, Cards, and Profile bottom-navigation tabs.
- Shared customer state that avoids a new API request every time a tab changes.
- Pull-to-refresh, loading, failure, retry, explicit refresh, logout, dark-theme, and accessibility states.
- Mock login session persisted across process restarts without storing a password.
- Bounded 8-second network/coroutine timeouts so unavailable emulators or networks cannot leave the UI loading indefinitely.
- Unit tests for authentication and customer repository behavior.
- A Compose instrumentation test for the placeholder Payments screen.

## Architecture

The app uses a compact MVVM structure:

```text
UI (Compose screens)
        ↓
ViewModels + StateFlow
        ↓
Repository interfaces
        ↓
Retrofit API / mock data
```

- `ui/screens`: separate composables for login, the tab shell, home, profile, payments, cards, and shared states.
- `ui/viewmodel`: screen state and user actions. ViewModels expose immutable `StateFlow`.
- `ui/navigation`: top-level navigation between login and authenticated content.
- `domain`: banking models and repository contracts.
- `data`: Retrofit DTO/API, repository implementation, and mock authentication/accounts.
- `di`: Hilt modules providing the network stack and binding the repository interface to its data implementation.

`MainScreen` owns one `HomeViewModel` for the authenticated session. Its bottom tabs use a nested Navigation Compose graph with single-top navigation and saved/restored tab state. Switching tabs therefore does not repeat the API request, while Android back behavior follows the tab navigation stack. Refreshing customer details is available through pull-to-refresh and the refresh and retry actions.

Errors remain visible at the boundary that can handle them. The repository converts transport and empty-response failures into user-friendly messages; the ViewModel publishes them as UI state instead of swallowing exceptions.

## Technology decisions

| Area | Choice | Reason |
| --- | --- | --- |
| Language | Kotlin | First-party Android support, null safety, and coroutines |
| UI | Jetpack Compose + Material 3 | Declarative, responsive UI with system dark-mode support |
| Navigation | Navigation Compose | Handles back-stack and route state clearly |
| Architecture | MVVM + repository interfaces | Separates presentation, state, and data sources |
| Async/state | Coroutines + `StateFlow` | Lifecycle-aware asynchronous work and one-way UI state |
| Network | Retrofit + Gson | Small, type-safe REST integration for a public JSON API |
| Testing | JUnit + coroutine test | Fast local tests without an Android device |
| Dependency injection | Hilt + KSP | Constructor injection, interface bindings, ViewModel support, and testable boundaries |

## Build and run

Requirements: Android Studio with JDK 11+, an Android SDK supporting API 37, and internet access for the API request.

1. Open this directory in Android Studio.
2. Let Gradle sync and install any requested SDK components.
3. Run the `app` configuration on an API 26+ emulator or device.
4. Sign in with `testuser` / `Password123`.

Command-line build:

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

## Tests

The unit suite verifies:

- Valid mock credentials succeed.
- Blank and invalid credentials produce useful errors.
- The first API user is correctly mapped into the domain `Customer`.
- Network failures become actionable repository errors.

The API is represented by an interface and replaced with a fake in repository tests, so the test suite has no network dependency.

An instrumentation test also verifies that the Payments placeholder renders its message in Compose.

## Security and limitations

- This is not a production banking application.
- Authentication accepts hard-coded demo credentials and stores only a mock logged-in flag.
- The password is cleared from login state after successful authentication and is never persisted.
- JSONPlaceholder supplies only customer identity fields; all banking values are local mocks.
- Payments and Cards are placeholders.
- The session stores only a mock logged-in boolean and survives process restarts; logout clears it.
- Cleartext traffic is not enabled; the app uses the HTTPS endpoint.

## Requirement mapping

The splash, login, account summary, bottom navigation, public REST integration, meaningful loading/error states, and independently testable components fulfill the required tasks. Persistent mock session handling, account details, retry/pull-to-refresh, logout, dark mode, accessibility semantics, and a Compose UI test provide the optional enhancements.
