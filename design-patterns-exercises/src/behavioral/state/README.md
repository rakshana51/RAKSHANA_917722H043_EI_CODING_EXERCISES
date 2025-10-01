# State Pattern – Autonomous Car Driving Modes

## Problem
An autonomous car can operate in different modes: Manual, Autopilot, Emergency Stop. The same input (e.g., steering, braking) must be interpreted differently depending on the current mode.

## Pattern
We use the **State Pattern**, where the car’s behavior is encapsulated in different `State` classes. The car’s mode changes dynamically at runtime.

## Implementation
- `CarState` interface defines behaviors (`handleSteering()`, `handleBraking()`).
- `ManualState`, `AutopilotState`, `EmergencyStopState` implement unique behaviors.
- `CarState` holds the current state and delegates actions.
- User can switch modes interactively.

## Benefits
- Eliminates giant `if-else` statements for mode handling.
- Easy to add new states without modifying existing code.
- Maintains clean separation of behaviors per state.
