# Deadline Detective

**Deadline Detective** is an Android application designed to help students organize their assignments, manage deadlines, and plan their study activities.

## Project Overview

This project is developed as part of the Mobile Application Development course Assignment 2. It converts the approved UI design into a working Android application using Java and XML layouts.

The application uses static/dummy data. No database or external API is required for this assignment.

## Features

- Student welcome and sign-in screen
- Dashboard with assignment statistics
- View and manage assignments
- Add new assignments
- View assignment details
- Study planner
- Analytics and progress overview
- User profile
- Rescue Mode
- Basic form validation
- Empty-state messages
- Navigation between application screens

## Application Screens

The application includes the following eight screens:

1. Welcome / Sign In
2. Dashboard
3. Assignments
4. New Assignment
5. Assignment Details
6. Study Planner
7. Analytics
8. Profile

## Technologies Used

- **Language:** Java
- **UI Design:** XML
- **IDE:** Android Studio
- **UI Components:** Material Design 3
- **Navigation:** Android Navigation Component
- **Lists:** RecyclerView
- **Data:** Static / Dummy Data
- **Version Control:** Git and GitHub

## Reusable Components

The project uses reusable components to maintain consistency and reduce code duplication:

- `StatCardView` – Displays assignment statistics.
- `EmptyStateView` – Displays messages when no data is available.
- `AssignmentAdapter` – Displays assignment items using RecyclerView.

## Design and Theme

The application follows a dark theme with the following main colors:

- Primary: Purple
- Accent: Cyan
- Background: Navy
- Cards and surfaces: Dark surface colors

Shared colors, typography, button styles, card styles, and dimensions are maintained in Android resource files.

## How to Run the Project

1. Install Android Studio.
2. Clone or download this GitHub repository.
3. Open Android Studio.
4. Select **Open** and choose the project folder.
5. Wait for Gradle Sync to complete.
6. Connect an Android device or start an emulator.
7. Click the **Run** button.

## Demo Login

The sign-in screen uses demo validation.

- Enter a valid email address.
- Enter a password containing at least 6 characters.

No real account or backend authentication is required.

## Project Scope

This assignment focuses on the application frontend, screen implementation, reusable UI components, navigation, and user interface design.

All displayed assignment information is based on static/dummy data.

## Contributors

- Zayam Ali Shah SE018
- Amina Zahoor SE065
- Haseeb Ahmed SE056

## Assignment Information

**Course:** Mobile Application Development  
**Project:** Deadline Detective  
**Assignment:** Assignment 2 – User Interface and Navigation

