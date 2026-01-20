# UX Studio – Coding Challenge

This repository contains a full-stack contact management application.

- **Frontend**: React + Vite
- **Backend**: Spring Boot
- The frontend is built directly into the backend and served as static resources.

---

## Prerequisites

Make sure the following tools are installed on your machine:

- **Java 17+**
- **Node.js** (v18+ recommended)
- **npm**
- Unix-like shell (Linux / macOS / WSL / Git Bash on Windows)

---

## Project structure

```
uxstudio-coding-challenge/
├── contact-app-frontend/ # Frontend (React + Vite)
├── contact_app/ # Backend (Spring Boot)
└── run.sh # Build & run script
```

---

## Running the application on localhost

The easiest way to run the application is using the provided **bash script**, which builds and starts everything automatically.

### 1. Make the script executable (first time only)

From the project root:

```bash
chmod +x run.sh
```

### 2. Run the application

```
./run.sh
```

## What the script does

1. Installs frontend dependencies
2. Builds the frontend (output is placed directly into the backend)
3. Builds the backend using Gradle
4. Starts the Spring Boot executable JAR (the -plain.jar is intentionally ignored)

## Accessing the application

After the application has started, open your browser at: `http://localhost:8080`
The backend serves the frontend directly.

## Stopping the application

Press `Ctrl + C` in the terminal where the application is running.

## Notes

- Uploaded images are served via a custom static resource handler.
- If port 8080 is already in use, please stop the running process or adjust the backend configuration.
- Make sure Java 17+ is active:
  ```
  java -version
  ```
