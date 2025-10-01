# Prototype Pattern – Video Game Character Templates

## Problem
Video games often need character templates (warrior) that can be cloned and customized for each player. Creating from scratch each time is inefficient.

## Pattern
We use the **Prototype Pattern**, where a base object is cloned to create new variations.

## Implementation
- `GameCharacter` interface defines `cloneCharacter()` and `info()`.
- `Warrior` is the prototype.
- Each prototype can be cloned and customized (e.g., name, health, attack).
- `Main` allows interactive cloning.

## Benefits
- Avoids expensive re-creation of objects.
- Promotes reuse of character templates.
- Flexible customization after cloning.
