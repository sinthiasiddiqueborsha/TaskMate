<<<<<<< HEAD
# SmartTask 
=======
# SmartTask 🚀 — Professional Android Productivity Suite
>>>>>>> 5d29875 (Added SmartTask features, Location, Calendar, Notifications, and UI fixes)

**SmartTask** is an advanced, production-grade Android productivity and task management application built with modern Android development best practices, Kotlin Coroutines, MVVM architecture, Room Database, and Material Design 3.

---

## 🛠 Tech Stack & Architecture

- **Language:** Kotlin
- **UI Architecture:** Material Design 3, XML Layouts, ViewBinding, CoordinatorLayout
- **Architecture Pattern:** MVVM (Model-View-ViewModel) + Repository Pattern
- **Local Database:** Room Database (KSP) with Version 5 Schema & Migration (`MIGRATION_4_5`)
- **Reactive Streams:** Kotlin Coroutines, `StateFlow`, and `SharedFlow`
- **Background & Notifications:** Foreground Service, `AlarmManager`, `BroadcastReceiver`, `NotificationCompat`, `AppWidgetProvider`
- **Mapping & Geolocation:** OpenStreetMap (`osmdroid`) with Geocoding
- **Speech Recognition:** Android `RecognizerIntent` / `SpeechRecognizer`

---

<<<<<<< HEAD
##  Key Features
=======
## ✨ Key Features & Capabilities
>>>>>>> 5d29875 (Added SmartTask features, Location, Calendar, Notifications, and UI fixes)

### 🗓️ 1. Interactive Calendar View & Time Blocking
- **Multi-View Switcher:** Seamlessly toggle between Month Grid View and Week Strip View.
- **Real-Time Date Filtering:** Tapping any date dynamically filters and renders all scheduled tasks for that day in real time.
- **Contextual "+ " FAB:** Launches the task creation flow with the selected calendar date pre-filled.
- **Unscheduled Tasks Section:** Dedicated section for tasks without deadlines to easily assign due dates.

### 🤖 2. Smart Priority Suggestions & AI-Inspired Scheduling
- **Rule-Based Urgency Engine (`SmartPriorityHelper`):** Analyzes task title, notes, and deadline proximity in real time to suggest optimal priority levels (e.g. detecting keywords like *"urgent"*, *"exam"*, *"deadline"*, *"submit"*).
- **Material 3 Assist Chips:** Displays actionable priority recommendations that users can apply with a single tap.
- **"✨ Smart Plan My Day" Assistant (`SmartScheduler`):** Scans pending and overdue high-priority tasks to propose conflict-free time slots for Today or Tomorrow, offering 1-tap bulk rescheduling.
- **"Suggest Best Time" Action:** Recommends optimal 2-hour work windows based on current time and task constraints.

### ⏱️ 3. Focus Mode & Pomodoro Timer
- **Pomodoro Presets:** 25m Focus, 5m Short Break, and 15m Long Break intervals with a circular progress indicator ring.
- **Linked Task Integration:** Select a pending task from Room DB to track focus duration and mark it completed directly when the session finishes.
- **Sound & Vibration Alerts:** Haptic feedback upon session completion.

### 🔥 4. Productivity Streak Tracking
- **Consecutive Day Tracker:** Automatically tracks consecutive days where at least one task or focus session is completed.
- **Flame Badge:** Displays a live `🔥 X-Day Streak` badge on the Dashboard header to keep users motivated.

### 📌 5. Persistent Foreground Sticky Task Notification
- **Always-Visible Task Bar:** Persistent foreground service notification (`StickyNotificationService`) displaying the user's highest-priority pending task in the Notification Panel.
- **1-Minute Real-Time Countdown Ticker:** Dynamically calculates and updates remaining time (*"Due in 8m"* ➔ *"Due in 7m"* ➔ *"Due now"*) silently every minute without sound or vibration.
- **Interactive "DONE" Action Button:** Mark tasks complete directly from the Notification Shade without opening the application.
- **Auto-Advancement:** Instantly shifts to the next pending task or displays *"All tasks completed! 🎉"*.

### ⏰ 6. Custom Alarms, Repeating Intervals & Snooze
- **First Alarm Lead Time:** Configurable alarm trigger times (e.g., 10m, 15m, or 30m before deadline).
- **Repeating Alarms:** Repeat reminders at custom intervals until completed.
- **Snooze Support:** Quick 15-minute notification snooze action (`SnoozeActionReceiver`).

### 🗺️ 7. OpenStreetMap Location Attachment & Directions
- **100% Free OpenStreetMap Integration (`osmdroid`):** Interactive map location picker without API key dependencies.
- **Place Search & Pin Marker:** Search locations (e.g., *"Dhaka"*, *"Cox's Bazar"*, *"Jamuna Future Park"*) or drag pin markers to select coordinates.
- **One-Tap GPS Navigation:** Opens turn-by-turn navigation in Google Maps or default mapping apps.

### 🎙️ 8. Voice Task Input (Speech-to-Text)
- **Microphone Icon Integration:** Microphone button inside input text fields converting speech directly into task titles using Android's `RecognizerIntent`.

### 📄 9. Executive PDF & CSV Productivity Report Export
- **PDF Report Generation:** Creates a styled A4 PDF document containing executive productivity summaries, KPI statistics, and formatted task tables using native `PdfDocument`.
- **CSV Data Export:** Exports raw task data into Excel-compatible `.csv` format via Storage Access Framework (`ActivityResultContracts.CreateDocument`).

### 📲 10. Android Home Screen Launcher Widget
- **Material 3 App Widget (`TaskAppWidgetProvider`):** Responsive launcher widget displaying top upcoming pending tasks, progress metrics, and one-tap shortcuts to launch task creation.

### 📂 11. Subtasks & Custom Categories
- **Nested Subtasks & Progress:** Inline subtask checklist per task with live completion progress bars (`1/3 Completed`).
- **Custom Categories Manager:** Create, edit, and delete custom categories with Material 3 color tags.

### 💾 12. Local JSON Backup & Restore
- Full database export and import using Android Storage Access Framework (`ActivityResultContracts.OpenDocument` / `CreateDocument`).

---

<<<<<<< HEAD
## 📱 Screenshots & UI

- **Light Mode & Dark Mode Support:** Fully adaptive color palettes (`#4F46E5` Primary Indigo) adhering to Material Design 3 guidelines.
- **Navigation:** Bottom Navigation Bar switching seamlessly between Dashboard, History, Archive, Search, and Settings fragments.

---

##  Getting Started
=======
## 📱 Getting Started
>>>>>>> 5d29875 (Added SmartTask features, Location, Calendar, Notifications, and UI fixes)

1. Clone the repository:
   ```bash
   git clone https://github.com/sinthiasiddiqueborsha/TaskMate.git
   ```
2. Open the project in **Android Studio**.
3. Sync project with Gradle files.
4. Run the app on an Android Emulator or physical device (API 24+).
