# ToDoList App — EE P 523A Homework 1# Homework Assignment 1: ToDoList Report

## App Overview

The **ToDoList** app is a functional Android application developed in Kotlin that allows users to manage daily tasks through a streamlined interface. The following core requirements are implemented:
* **Add Task Items**: Users can enter a task name and select a precise deadline using a `TimePickerDialog`.
* **Deadline Display**: The selected time is formatted and displayed directly within each task item in the list.
* **Task Counter**: A real-time counter dynamically displays the total number of tasks currently in the list.
* **Completion Status**: Each task features a checkbox; when checked, a strikethrough effect (`STRIKE_THRU_TEXT_FLAG`) is applied to the task title to indicate completion.
* **Multi-level Deletion**: 
    * Users can delete the last task in the list via a primary "Delete Last Task" button.
    * Individual tasks can be removed by clicking the trash icon associated with that specific item.
* **Task Editing**: Users have the ability to edit existing task fields to update their information.

## Architecture
The application is structured to maintain a clean separation between data and the user interface:
* **MainActivity**: Serves as the primary controller, managing the task list data source, initializing UI components, and handling the logic for the `TimePickerDialog`.
* **TaskAdapter**: A `RecyclerView.Adapter` responsible for binding `Task` objects to the `item_task` layout. It handles user interactions, such as toggling completion status and triggering deletion callbacks.
* **Task (Data Class)**: A lightweight model representing a single task with properties for `name`, `deadline`, and `isCompleted`.
* **XML Layouts**:
    * `activity_main.xml`: Defines the main dashboard including input fields, action buttons, the task counter, and the `RecyclerView` container.
    * `item_task.xml`: Defines the UI for individual rows, including the checkbox, text views, and the delete icon.

## Time Spent
Completion of this project took approximately **6 to 8 hours**, including environment setup, coding, UI debugging, and video demonstration recording.

## Challenges
* **RecyclerView View Recycling**: Ensuring that the checkbox state and strikethrough effect remained accurate during scrolling was a challenge due to view recycling. This was resolved by resetting the checkbox listener to null before updating the state in `onBindViewHolder`.
* **Callback Implementation**: Implementing a clean way to update the task counter in `MainActivity` from within the `TaskAdapter` required utilizing lambda functions for callbacks.
* **Time Picker Integration**: Implementing the `TimePickerDialog` independently required research into handling calendar instances and callback results to ensure the deadline was properly assigned to new tasks.

## Resources & Citations
* **Android Developer Documentation**: Consulted for `RecyclerView` and `TimePickerDialog` implementation standards.
* **EEP 523 Course Materials**: Referenced class demonstration videos for UI formatting and requirement verification.
* **AI Assistance**: Gemini was used for for helping me design program structure, debugging and setting the markdown format.

## Resources
- [Android Developer Documentation](https://developer.android.com)
- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
- [TimePickerDialog Reference](https://developer.android.com/reference/android/app/TimePickerDialog)
- [RecyclerView Guide](https://developer.android.com/develop/ui/views/layout/recyclerview)
- [Gemini](https://gemini.google.com/app)
