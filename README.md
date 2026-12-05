# SmartTask 🚀

SmartTask is a professional, feature-rich Android productivity and task management application built following modern Android development best practices.

## 🛠 Tech Stack & Architecture

- **Language:** Kotlin
- **UI Architecture:** XML Layouts, Material Design 3 Views, ViewBinding (No Jetpack Compose)
- **Architecture Pattern:** MVVM (Model-View-ViewModel) with Repository Pattern
- **Local Database:** Room Database with KSP
- **Reactive Programming:** Kotlin Coroutines & `Flow` / `StateFlow`
- **Notifications & Background:** AlarmManager, NotificationCompat, BroadcastReceiver

---

## ✨ Key Features (18 Implemented Features)

1. **User Dashboard:** Real-time task listing using RecyclerView with reactive Room `Flow` updates.
2. **Add New Task:** Creation flow supporting title, description, category, priority, due date, and due time.
3. **Edit Task:** Prefilled editing interface allowing task modification and updates.
4. **Delete Task:** Secure task deletion with confirmation dialogs and database sync.
5. **Task Categories:** Persistent categorization supporting **Personal**, **Study**, **Work**, **Shopping**, **Health**, and **Other**.
6. **Task Priority:** Low, Medium, and High priorities with distinct Material 3 color indicators and badges.
7. **Due Date and Time:** Material DatePicker and TimePicker integration storing deadlines as epoch timestamps (`Long`).
8. **Task Completion:** Complete and reopen tasks with automatic completion timestamp tracking (`completed_at`).
9. **Drag & Drop Reordering:** Smooth RecyclerView drag-and-drop reordering via `ItemTouchHelper` persisting new manual positions.
10. **Archive and Restore:** Archive active tasks safely without deletion, with full restore/unarchive support.
11. **Task History:** Dedicated history view tracking completed records and timestamps.
12. **Search and Advanced Filter:** Real-time query search across titles, notes, and categories combined with priority filter chips.
13. **Task Reminders:** Scheduled deadline reminders using `AlarmManager` and `NotificationCompat`.
14. **Sticky Notification:** Persistent ongoing notification displaying the next pending task with Quick Actions.
15. **Quick Task Completion:** Interactive notification "Done" button handling background completion via `BroadcastReceiver`.
16. **Next Task Navigation:** Automatic advancement to the next pending task upon completion, or showing completion celebration ("All Tasks Completed!").
17. **Daily Progress Tracker:** Dashboard progress section showing total tasks, completed tasks, remaining tasks, completion percentage, and visual progress bar.
18. **Overdue Task Management:** Automatic detection of expired deadlines with red text highlighting, dashboard overdue counters, and dedicated filtering.

---

## 📱 Screenshots & UI

- **Light Mode & Dark Mode Support:** Fully adaptive color palettes (`#4F46E5` Primary Indigo) adhering to Material Design 3 guidelines.
- **Navigation:** Bottom Navigation Bar switching seamlessly between Dashboard, History, Archive, Search, and Settings fragments.

---

## 🚀 Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/sinthiasiddiqueborsha/TaskMate.git
   ```
2. Open the project in **Android Studio**.
3. Sync project with Gradle files.
4. Run the app on an Android Emulator or physical device (API 24+).
