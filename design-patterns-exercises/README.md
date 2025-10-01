
# Design Patterns Demonstration Project (Java 11)

## 📌 Overview
This project demonstrates **six classic software design patterns** using Java 11.  
It is structured to follow best practices with **separate packages for each pattern category** (Creational, Structural, Behavioural).  
The project adheres to the assignment requirements:
- Runs interactively (gathers inputs from users).
- No hardcoded loops (`while(true)` replaced with controlled user-driven loops).
- Follows gold standards: logging, exception handling, defensive programming, validation.
- Classes organized neatly, each in its own file.

---

## 🏗 Project Structure
```
src/
 ├── behavioural/
 │    ├── mediator/ (Smart Healthcare Monitoring)
 │    └── state/ (Autonomous Car Driving Mode)
 ├── creational/
 │    ├── factory/ (AI Model Loader)
 │    └── prototype/ (Video Game Character Templates)
 └── structural/
      ├── bridge/ (Document Generation Tool)
      └── decorator/ (EdTech Course Module Features)
```

---

## 🎯 Use Cases and Patterns

### 1. Behavioural Patterns

#### 🏥 Smart Healthcare Monitoring (Mediator Pattern)
- **Problem**: Multiple wearable devices (heart rate, blood pressure, glucose) send data independently.
- **Solution**: Use a **Mediator** to centralize communication.  
  The mediator decides when to alert doctors, notify family, or trigger emergency services.
- **Interactive Demo**: User can input sensor readings and see how the mediator responds.

#### 🚗 Autonomous Car Driving Mode (State Pattern)
- **Problem**: A car’s response depends on its current driving state.
- **Solution**: Use the **State Pattern** with states: `Manual`, `Autopilot`, `EmergencyStop`, `Parking`.
- **Interactive Demo**: User chooses actions (accelerate, brake, steer), and behavior changes depending on state.

---

### 2. Creational Patterns

#### 🤖 AI Model Loader (Factory Pattern)
- **Problem**: Need to load different AI models depending on task (text, vision, etc.).
- **Solution**: Use a **Factory** that creates the right model (`GPTModel`, `BERTModel`, `VisionModel`).
- **Interactive Demo**: User selects a model type and provides input text for prediction.

#### 🕹 Video Game Character Templates (Prototype Pattern)
- **Problem**: Creating new characters repeatedly is costly.
- **Solution**: Use the **Prototype Pattern** to clone base template and customize stats.
- **Interactive Demo**: User clones characters, sets name, HP, attack, and other attributes.

---

### 3. Structural Patterns

#### 📄 Document Generation Tool (Bridge Pattern)
- **Problem**: Need to generate documents in multiple formats (PDF, HTML, Word) for multiple document types (Report, Invoice).
- **Solution**: Use the **Bridge Pattern** to decouple **Document abstraction** from **Format implementation**.
- **Interactive Demo**: User chooses a document type + output format, then enters title & body text.

#### 🎓 EdTech Course Module Features (Decorator Pattern)
- **Problem**: Online courses need flexible feature extensions (videos, quizzes, assignments, forums).
- **Solution**: Use the **Decorator Pattern** to dynamically add features to a base `CourseModule`.
- **Interactive Demo**: User builds a course module interactively, choosing which features to add.

---

## 🛠 Key Highlights
- **Input-driven demos**: All examples gather input from users instead of hardcoding values.
- **Validation & error handling**: Graceful handling of invalid inputs, exceptions logged properly.
- **Logging**: Java `Logger` used instead of `System.out.println` for maintainability.
- **Clean structure**: Each pattern in its own package, classes separated neatly.

---

## 🚀 How to Run
1. Compile the project:
   ```sh
   javac -d bin $(find src -name "*.java")
   ```
2. Run a specific pattern demo. For example:
   ```sh
   java -cp bin behavioural.mediator.Main
   ```
   or
   ```sh
   java -cp bin structural.decorator.Main
   ```

---

## ✅ Conclusion
This project demonstrates practical applications of **six design patterns** in Java 11, covering:  
- **Behavioural** (Mediator, State)  
- **Creational** (Factory, Prototype)  
- **Structural** (Bridge, Decorator)  

It ensures compliance with enterprise-grade coding standards, while also being **interactive, extensible, and user-friendly**.

---
