# Student Grade Manager

A beginner-friendly Java console application for managing students and their grades.

## Features
- Add students with a unique ID.
- Prevent duplicate student IDs.
- Add grades between 0 and 100.
- List all registered students.
- Display a student's average grade and a simple pass status.
- Handle invalid menu choices, missing students, and invalid grade input.

## Requirements
- JDK 17 or later.
- No external libraries are required.

## Project structure
```text
src/
  main/
    java/
      Student.java
      GradeBook.java
      Main.java
```

## Compile
Run these commands from the project root:

```bash
mkdir -p out
javac -d out src/main/java/*.java
```

On Windows PowerShell, the same compile command works:

```powershell
New-Item -ItemType Directory -Force out
javac -d out src/main/java/*.java
```

## Run

```bash
java -cp out Main
```

## How to use
1. Choose `1` to add a student.
2. Choose `2` to add a grade to an existing student.
3. Choose `3` to list registered students.
4. Choose `4` to view a student's average and status.
5. Choose `0` to exit.

Grades must be between 0 and 100. An average of 50 or more is displayed as `Pass`.

## Pull request summary
This change introduces a complete, dependency-free student grade management console application. It separates student data from grade-book operations and provides a menu-driven interface with basic input validation.
