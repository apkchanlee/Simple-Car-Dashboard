# Simple Car Dashboard

** HMI Cluster Launcher Dashboard **

## 🛠️ Build & Run Instructions

### Prerequisites

Before building the project, ensure you have the following installed:
* **[Android Studio](https://android.com "Android Studio download")** (Latest stable release recommended)
* **JDK 17** (or the version configured in your project's Gradle settings)
* **Android SDK** (API Level 26+ / Target SDK 37)
* **Git command line tool** (for cloning the repository)

---

### Clone the project

- Step 1. Clone the project through git in local directory
- Step 2. Open the project in Android Studio and sync with gradle
- Step 3. Once the project completed sync, Run the app in emulator or physical device connected to the pc

---

### Architecture

Clean MVVM Architecture with Model, View and ViewModel are separated, so the data update will not affect the UI. Whenever data comes very fast, the piece of value only change instead of refreshing whole page.

### Limitations

There is no currently limitations in this project, but the application directly goes to landscape mode while opening to show the dashboard on landscape.

### Test Execution Steps

- Step 1. On opened project, goto the file HomePageUnitTest or BottomNavigationBarUnitTest 
- Step 2. On HomePageUnitTest, press the play icon near the Test annoted method displaysPositiveSpeed() to execute the unit testing. This will test the value not less than 0 and greater than 199.
- Step 3. On BottomNavigationBarUnitTest, press the play icon near the Test annoted method textColorChangeTest() to execute the unit testing. This will test the both text and its color changes
