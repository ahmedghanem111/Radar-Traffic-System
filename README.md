# QuRadar Traffic System

A Java OOP project that simulates a traffic radar system.

## Features

- Detects speed violations.
- Detects seatbelt violations.
- Generates traffic fines.
- Extensible rule-based design using interfaces.

## Technologies

- Java
- OOP
- Interfaces
- Polymorphism

## Project Structure

```
src
├── CarType.java
├── Observation.java
├── Rule.java
├── SpeedRule.java
├── SeatbeltRule.java
├── Violation.java
├── Fine.java
├── QuRadar.java
└── Main.java
```

## Example Output

```
Traffic Fine for Car: ABC123

Speed of 94 exceeded max allowed 80 : 300 EGP
Seatbelt not fastened : 100 EGP

Total = 400 EGP
```
