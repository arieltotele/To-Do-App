# To-Do App - Android Automation (Espresso + POM)

This project is a task management application designed to demonstrate proficiency in Android development and test automation.

## 🛠 Application Architecture
- **Pattern:** MVVM (Model-View-ViewModel).
- **Database:** Room (SQLite) for local persistence.
- **Navigation:** Navigation Component with Safe Args for secure Parcelable object passing.
- **UI:** Material Design 3, View Binding, and ListAdapter with DiffUtil for optimized RecyclerView performance.

## 🧪 Automation Strategy
A robust testing architecture was implemented based on:
- **Page Object Model (POM):** Separation of screen-specific logic (Pages) from test scenarios (Tests) to ensure clean code and easy maintenance.
- **Espresso:** The core framework for UI interactions and assertions.
- **BaseTest:** A base class used to centralize JUnit rules and handle asynchrony (wait utilities) to prevent flaky tests.

### Automated Scenarios
1. **Task Creation:** End-to-end flow from the Home screen to successful database persistence.
2. **Task Edition:** Verifying data integrity when modifying an existing record.
3. **Error Validation:** Verifying user feedback (Snackbar) when attempting to save with empty required fields.

## 🚀 How to Run the Tests
1. Clone the repository.
2. Open the project in Android Studio.
3. Connect an Android device or emulator.
4. Run the tests using the command:
   ```bash
   ./gradlew connectedAndroidTest
