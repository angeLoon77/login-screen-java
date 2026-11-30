# Java Login & Registration System

My first Java project, built from scratch in 2 days with zero prior knowledge of the language. A desktop authentication application written in pure Java to practice core syntax, layered architecture, file I/O, and password hashing.

## Features

- **Sign-Up:** Minimum password length validation and duplicate email prevention.
- **Sign-In:** Credential verification with real-time visual feedback on the UI.
- **Security:** Passwords hashed using **SHA-256** (`java.security.MessageDigest`).
- **Persistence:** Local storage in `users.csv` using **Java NIO.2** (`Files` and `Path`), backed by an in-memory `HashMap` cache.
- **GUI:** Desktop interface built with **Java Swing**.

## Project Structure

- `Main.java` — Initializes dependencies and launches the application.
- `User.java` — Immutable `record` representing user data.
- `UserRepository.java` — Manages the in-memory `HashMap` cache and syncs data with `users.csv`.
- `AuthService.java` — Handles validation rules, authentication logic, and SHA-256 hashing.
- `LoginScreen.java` — Swing UI and button event listeners.