# MiniProject_2026

A Java Swing desktop application for managing campus events and the resources around them.

## Features

- Manage students, organizers, rooms, and equipment.
- Create and manage campus events, then register students for them.
- Track event capacity and check whether event schedules overlap.
- View event and registration reports.

## Requirements

- Java Development Kit (JDK) 17 or later
- Apache Maven

## Build and run

From the project root, build the executable JAR:

```bash
mvn clean package
```

Run the application:

```bash
java -jar target/MiniProject_2026-1.0-SNAPSHOT.jar
```

## Technologies

- Java 17 and Swing
- Maven
- FlatLaf for the application look and feel
- NetBeans AbsoluteLayout

## Project structure

- `src/main/java/Classes/` — domain classes for students, organizers, events, rooms, equipment, and registrations.
- `src/main/java/Application_Gui/` — main menu and application screens.
- `src/main/java/SubFrames/` — forms opened from the main screens.
- `pom.xml` — Maven dependencies and build configuration.
