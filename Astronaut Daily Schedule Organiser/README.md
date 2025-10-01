# Astronaut Daily Schedule Organizer

## Overview
The **Astronaut Daily Schedule Organizer** is a **console-based Java application** designed to help astronauts plan, manage, and organize their daily schedules. The project demonstrates **object-oriented programming**, **design patterns**, and adherence to **SOLID principles** while providing a simple CRUD (Create, Read, Update, Delete) interface.

The system supports adding, editing, viewing, removing, and marking tasks as completed while ensuring tasks do not overlap in time. Notifications and logging provide user feedback and error handling.

---

## Features

### **Mandatory Requirements**
1. **Add Task** – Add a task with description, start time, end time, and priority.
2. **Remove Task** – Delete a task by its description.
3. **View Tasks** – List all tasks sorted by start time.
4. **Conflict Validation** – Prevent overlapping tasks.
5. **Error Handling** – Graceful error messages for invalid input.

### **Optional Requirements**
1. **Edit Task** – Update existing tasks.
2. **Mark Completed** – Mark tasks as done.
3. **View by Priority** – Display tasks filtered by priority.

### **Non-Functional Requirements**
- Exception handling.
- Performance-optimized task storage and retrieval.
- Logging for application usage and errors (`astronaut_schedule.log`).

---

## Key Design Patterns Used

### 1. **Singleton Pattern**
- `ScheduleManager` is implemented as a Singleton.
- Ensures only **one instance** of the schedule manager exists across the application.
- Centralizes management of all tasks.

### 2. **Factory Pattern**
- `TaskFactory` is responsible for creating `Task` objects.
- Encapsulates creation logic (e.g., parsing times, assigning IDs).
- Facilitates easy future extensions (e.g., recurring tasks).

### 3. **Observer Pattern**
- Implemented through `ScheduleObserver` interface and `ConsoleNotifier`.
- Notifies users when tasks are added, removed, updated, or in conflict.
- Demonstrates **loose coupling** between business logic and UI/notifications.

---

## Adherence to SOLID Principles

### **1. Single Responsibility Principle (SRP)**
- Each class has one responsibility:
  - `Task` → Represents task entity.
  - `TaskFactory` → Handles task creation.
  - `ScheduleManager` → Manages task lifecycle.
  - `ConsoleNotifier` → Provides user notifications.

### **2. Open/Closed Principle (OCP)**
- Code is **open for extension, closed for modification**.
- Adding new notification types (e.g., email notifier) only requires implementing `ScheduleObserver`, without modifying existing code.

### **3. Liskov Substitution Principle (LSP)**
- Interfaces (`ScheduleObserver`) can be substituted with any implementation (e.g., console, file, or GUI observer) without breaking behavior.

### **4. Interface Segregation Principle (ISP)**
- `ScheduleObserver` defines only the methods relevant to observers.
- Classes that don’t need notifications aren’t forced to implement unnecessary methods.

### **5. Dependency Inversion Principle (DIP)**
- High-level modules (`ScheduleManager`) depend on abstractions (`ScheduleObserver`) rather than concrete classes.
- Promotes flexibility and decoupling.

---

## Example Usage

### Adding Tasks
```bash
> add Morning Exercise ; 07:00 ; 08:00 ; HIGH
Task added successfully. No conflicts.

> add Team Meeting ; 09:00 ; 10:00 ; MEDIUM
Task added successfully. No conflicts.
```

### Viewing Tasks
```bash
> view
1. 07:00 - 08:00: Morning Exercise [HIGH]
2. 09:00 - 10:00: Team Meeting [MEDIUM]
```

### Removing Tasks
```bash
> remove Morning Exercise
Task removed successfully.
```

### Handling Conflicts
```bash
> add Training Session ; 09:30 ; 10:30 ; HIGH
Error: Task conflicts with existing task "Team Meeting".
```

### Editing Tasks
```bash
> edit Team Meeting ; Team Sync ; 09:15 ; 10:15 ; MEDIUM
Task edited successfully.
```

### Marking Completed
```bash
> complete Team Sync
Task marked as completed.
```

---

## Commands Reference
- **add** `<description> ; <start HH:mm> ; <end HH:mm> ; <priority>`
- **remove** `<description>`
- **view** – Show all tasks
- **viewp** `<PRIORITY>` – Show tasks filtered by priority
- **edit** `<existingDesc> ; <newDesc or -> ; <newStart or -> ; <newEnd or -> ; <newPriority or ->`
- **complete** `<description>`
- **help** – Show command list
- **exit** – Exit application

---

## Logging
- Application logs events and errors to `astronaut_schedule.log`.
- Example log entries:
  ```
  INFO: Task added: Team Meeting
  WARNING: Task conflict detected: Training Session conflicts with Team Meeting
  ```

---


