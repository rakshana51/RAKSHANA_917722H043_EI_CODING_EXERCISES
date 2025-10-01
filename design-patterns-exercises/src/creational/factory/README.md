# Factory Pattern – AI Model Loader

## Problem
We want to dynamically create AI models (GPT, BERT, Vision) depending on the task type. Hardcoding model creation would limit flexibility.

## Pattern
We use the **Factory Pattern**, where a `ModelFactory` produces model objects based on user input.

## Implementation
- `AIModel` interface defines `modelName()` and `predict()`.
- Concrete models: `GPTModel`, `BERTModel`, `VisionModel`.
- `ModelFactory` decides which model to instantiate.
- `Main` lets user choose which model to load.

## Benefits
- Centralizes object creation.
- Supports extensibility: new models can be added with minimal changes.
- Hides creation logic from client code.
