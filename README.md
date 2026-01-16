# Smart Student Management System

A robust, console-based Student Management System built in Java. This application allows users to manage student records efficiently with data persistence using a CSV file.

## Features

- **Add Student**: Create new student records with validation.
- **View All Students**: Display a list of all enrolled students.
- **Search Student**: Find specific students by their unique ID.
- **Update Student**: Modify existing student details (Name, Age, Course, Grade).
- **Delete Student**: Remove student records from the system.
- **Data Persistence**: All data is automatically saved to `students.csv`, ensuring data is not lost when the application closes.
- **Robust Input Handling**: gracefully handles invalid user inputs (e.g., entering text for age or grade).

## Prerequisites

- **Java Development Kit (JDK)**: Version 8 or higher.
- A terminal or command prompt.

## Project Structure

```
javaStudentManagement/
├── bin/                # Compiled .class files
├── src/                # Source code
│   └── com/student/
│       ├── main/       # Entry point (Main.java)
│       ├── model/      # Data model (Student.java)
│       ├── dao/        # Data Access Object (StudentRepository.java)
│       ├── service/    # Business Logic (StudentService.java)
│       └── ui/         # User Interface (ConsoleUI.java)
└── students.csv        # Data storage file
```

## How to Run

### 1. Compile the Code

Navigate to the `src` directory and run the following command to compile the application:

```bash
cd src
javac -d ../bin com/student/main/Main.java com/student/model/Student.java com/student/dao/StudentRepository.java com/student/service/StudentService.java com/student/ui/ConsoleUI.java
```

### 2. Run the Application

Execute the application using the following command from the `src` directory:

```bash
java -cp ../bin com.student.main.Main
```

## Usage

Follow the on-screen menu instructions. Enter the number corresponding to the action you want to perform.

```
=== Smart Student Management System ===
1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
```

## License

This project is open source and available under the [MIT License](LICENSE).
