# Mediator Pattern – Smart Healthcare Monitoring

## Problem
In a smart healthcare ecosystem, multiple wearable devices (heart rate monitor, glucose monitor) report data. If each device communicated directly with doctors or emergency services, the system would become complex and tightly coupled.

## Pattern
We use the **Mediator Pattern**, where a central `HealthMediator` decides when and how to notify doctors or emergency services, based on inputs from devices.

## Implementation
- `Mediator` interface defines communication methods.
- `HealthMediator` implements centralized decision-making logic.
- `HeartSensor`, `GlucoseSensor` are devices sending updates.
- Devices do **not talk directly** to each other or to external services. They only report to the mediator.
- Mediator interprets the data and triggers alerts.

## Benefits
- Devices are loosely coupled.
- Adding new sensors is easy (only register with mediator).
- Centralized control allows sophisticated decision-making.
