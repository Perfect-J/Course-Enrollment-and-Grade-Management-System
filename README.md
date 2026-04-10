# Course Enrollment and Grade Management System

A Java-based console application for managing student enrollments and grades in educational institutions.

## Overview

This system provides a comprehensive solution for managing courses, students, enrollments, and grades. It allows administrators to add courses, register students, handle enrollments with capacity management, assign grades, and view enrollment statistics.

## Features

- **Course Management**: Add courses with capacity constraints
- **Student Management**: Register students with unique IDs
- **Student Enrollment**: Enroll students in courses with capacity limits
- **Grade Assignment**: Assign grades to enrolled students
- **Grade Calculation**: Calculate overall grade averages for students
- **Enrollment Tracking**: View total enrollment statistics

## Project Structure

```
Course Enrollment and Grade Management System/
├── MainSystem.java           # Entry point with interactive menu
├── Student.java              # Student class with enrollment data
├── Course.java               # Course class with capacity management
├── CourseManagement.java     # Static utility methods for course operations
└── README.md                 # This file
```

## System Components

### MainSystem.java
The main entry point providing an interactive command-line menu for all system operations.

### Student.java
Represents a student with:
- Name and unique ID
- Map of enrolled courses and their grades
- Methods for enrollment and grade assignment

### Course.java
Represents a course with:
- Course code and name
- Maximum capacity tracking
- Enrollment count management
- Static tracking of total enrolled students

### CourseManagement.java
Utility class containing static methods for:
- Adding courses to the system
- Managing course-related operations

## How to Compile and Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command line/terminal access

### Compilation
```bash
javac *.java
```

### Execution
```bash
java MainSystem
```

## Usage

Upon running the application, you'll see the following menu:

```
===== Course Management System =====
1. Add Course
2. Add Student
3. Enroll Student
4. Assign Grade
5. Calculate Overall Grade
6. View Total Enrollments
7. Exit
```

### Menu Options

1. **Add Course**: Create a new course with code, name, and capacity
2. **Add Student**: Register a new student by name and ID
3. **Enroll Student**: Enroll a student in a course (if capacity allows)
4. **Assign Grade**: Assign a grade to a student in an enrolled course
5. **Calculate Overall Grade**: View a student's average grade across all courses
6. **View Total Enrollments**: Display total students enrolled across all courses
7. **Exit**: Close the application

## Key Features

### Capacity Management
Courses have maximum capacity limits. The system prevents over-enrollment and provides feedback when capacity is reached.

### Encapsulation
Student data is protected through private instance variables with controlled access through getters and setters.

### Static Tracking
The system maintains a static counter of total enrolled students across all courses.

### Grade Handling
Grades are stored as Double values, allowing for precise grade calculations and averaging.

## Example Workflow

1. Start the application
2. Add a course (e.g., "CS101 - Introduction to Java", capacity 30)
3. Add students (e.g., "John Doe", ID "S001")
4. Enroll the student in the course
5. Assign a grade to the student
6. Calculate the student's overall grade
7. View total enrollments

## Design Patterns Used

- **Encapsulation**: Private fields with public getters/setters
- **Collections**: HashMap for course-grade mappings
- **Static Methods**: Utility class pattern for course management
- **Stream API**: Functional programming for finding students/courses

## Error Handling

The system includes try-catch blocks to handle:
- Invalid input types
- Out-of-bounds enrollment attempts
- Grade assignment to non-enrolled courses
- Student/course not found errors

## Future Enhancements

- Persistent data storage (database or file)
- Prerequisite management
- Schedule conflict detection
- Grade distribution analysis
- Email notifications
- User authentication

## Notes

- Student IDs should be unique
- Course codes must be distinct
- Grades should be within valid range (0-100)
- Capacity management is enforced at enrollment time
