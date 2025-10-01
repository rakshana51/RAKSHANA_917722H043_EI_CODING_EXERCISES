# Decorator Pattern – EdTech Course Module Features

## Problem
In an EdTech platform, a course module can have extra features like videos, quizzes, assignments. We want to dynamically add these features without modifying the base class.

## Pattern
We use the **Decorator Pattern**, where features are wrapped around the base object at runtime.

## Implementation
- `CourseModule` interface defines `render()`.
- `BaseModule` provides the base course.
- Decorators: `VideoContent`, `Quiz`, `Assignment`.
- Each decorator wraps another module and adds functionality.
- `Main` allows interactive selection of features.

## Benefits
- Supports dynamic feature composition at runtime.
- Avoids bloating the base class with all features.
- Flexible: any combination of features is possible.
