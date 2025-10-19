# Study Nest: Student Task Organizer

This is a simple yet elegant Android application designed to help students organize their tasks and classes. The app features a modern, green-themed UI with card-based layouts, ensuring a clean and intuitive user experience.

## Features

*   **Modern, Green-Themed UI:** A visually appealing interface with a green color palette, rounded cards, and clean typography.
*   **Task Management:** Easily add, edit, and delete tasks. Each task can have a title, deadline, subject, and priority.
*   **Dashboard:** The main screen provides a clear overview of your day, with separate sections for today's tasks and upcoming tasks.
*   **Calendar View:** A full calendar view allows you to see your tasks for any selected day.
*   **Offline Data Storage:** Your tasks are saved locally on your device using `SharedPreferences`, so your data is always available, even without an internet connection.
*   **Real-time Updates:** The UI updates in real-time when you add, modify, or delete a task.

## How to Use

1.  **Adding a Task:** Tap the floating action button (+) on the dashboard to open the "Add New Task" screen.
2.  **Editing or Deleting a Task:** Long-press any task on the dashboard to open a dialog with "Modify" and "Mark as Done" options.
3.  **Calendar View:** Tap the calendar icon in the top-right corner of the dashboard to open the calendar view.

## Technologies Used

*   **Android Studio** with **Java**
*   **Material Components:** For modern UI elements like `CardView` and `FloatingActionButton`.
*   **RecyclerView:** For displaying lists of tasks and classes.
*   **SharedPreferences:** For offline data storage.
