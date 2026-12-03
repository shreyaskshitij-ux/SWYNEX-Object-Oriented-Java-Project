# Library Management System

## SWYNEX Technologies – Java Development Internship
### Task 2: Object-Oriented Java Project

## Project Overview
The Library Management System is a console-based Java application developed using Object-Oriented Programming (OOP) concepts. It helps manage books, library members, book issuing, returning, and issue history.

## Features
* Add new books
* View all available books
* Search books by ID
* Register student members
* Register faculty members
* View all registered members
* Issue books to members
* Return issued books
* View book issue history
* Input validation and custom exception handling
* Prevent duplicate Book IDs and Member IDs

## OOP Concepts Used

1. **Encapsulation:** Private fields with public getter and setter methods.
2. **Inheritance:** StudentMember and FacultyMember extend LibraryUser.
3. **Abstraction:** LibraryUser is an abstract class.
4. **Polymorphism:** Method overriding for user details and user types.

## Technologies Used
* Java
* Eclipse IDE
* Java Collections Framework
* ArrayList
* Exception Handling
* LocalDate API

## Project Structure

```text
com.swynex.library
├── main
│   └── Main.java
├── model
│   ├── Book.java
│   ├── LibraryUser.java
│   ├── StudentMember.java
│   ├── FacultyMember.java
│   └── IssueRecord.java
├── service
│   └── LibraryService.java
└── exception
    └── BookNotFoundException.java
```

## How to Run
1. Clone or download this repository.
2. Import the project into Eclipse IDE.
3. Open `Main.java`.
4. Right-click and select **Run As → Java Application**.
5. Use the console menu to manage the library.

## Learning Outcomes
Through this project, I practiced Java OOP concepts, inheritance, abstraction, polymorphism, collections, exception handling, and application development using a structured package architecture.

## Internship
Developed as part of the Java Development Internship at SWYNEX Technologies.

#SWYNEX #JavaDevelopment #CoreJava #OOP #Internship