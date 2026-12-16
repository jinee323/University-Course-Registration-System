# University Course Registration System
NAME: NG JI NEE  
MATRIC NUMBER: 304458

**Java Individual Assignment – Concurrent Collections and Parallel Streams**

## 1. Project Overview

The University Course Registration System is a Java-based application developed to demonstrate the use of Concurrent Collections and Parallel Streams.

The system simulates a university course registration process where multiple students may submit registration requests at the same time.

It uses Java concurrent data structures to manage registration records safely and efficiently.

## 2. Project Objectives

- To understand and implement Java Concurrent Collections.
- To manage course registration records using thread-safe data structures.
- To prevent duplicate course codes using a Concurrent Set.
- To manage student registration information using a Concurrent Map.
- To process registration requests using a Concurrent Queue.
- To analyse registration data using Parallel Streams.

## 3. Technologies Used

- **Programming Language:** Java
- **IDE:** IntelliJ IDEA
- **Version Control:** Git
- **Repository Hosting:** GitHub

## 4. System Features

The system consists of five main tasks:

### Task 1: Concurrent List

- Uses `CopyOnWriteArrayList`.
- Stores at least 50 course registration records.
- Displays all registration records.
- Counts the total registration requests.
- Checks whether a specific course exists.
- Retrieves a registration record using its index.

### Task 2: Concurrent Set

- Uses `CopyOnWriteArraySet`.
- Stores unique course codes.
- Prevents duplicate course codes.
- Checks whether a course code exists.
- Removes a selected course code.
- Displays the total number of unique courses.

### Task 3: Concurrent Map

- Uses `ConcurrentHashMap`.
- Stores student matric numbers and their registered course codes.
- Adds new student registrations.
- Searches for student registration records.
- Updates registered course information.
- Checks whether a student ID exists.
- Removes student registration records.

### Task 4: Concurrent Queue

- Uses `ConcurrentLinkedQueue`.
- Stores course registration requests.
- Displays the first waiting request.
- Processes requests using the FIFO (First In, First Out) principle.
- Removes processed requests from the queue.

### Task 5: Parallel Stream Analysis

- Uses `parallelStream()` to analyse registration data from Task 3.
- Counts the number of students registered for each course.
- Identifies the most popular course.
- Displays thread names during parallel processing.

## 5. Course Information

The system uses the following university courses:

| Course Code | Course Name |
|---|---|
| STIWK2124 | Web Engineering |
| STIWK3014 | Real-Time Programming |
| STIDK3013 | Research Method in IT |
| STIQK2113 | Discrete Structure |
| STIDK2114 | IT Project Management |

## 6. Project Structure

```text
University-Course-Registration-System/
│
├── README.md
├── .gitignore
│
└── src/
    ├── Main.java
    │
    └── individualAssignment/
        ├── Task1.java
        ├── Task2.java
        ├── Task3.java
        ├── Task4.java
        └── Task5.java
```

## 7. How to Run the Program

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java is installed and configured.
4. Open `Main.java`.
5. Run the `Main` class.
6. Select a task from the main menu.
7. Follow the instructions displayed in the console.

**Note:** Run Task 3 before Task 5 because Task 5 uses the registration data created in Task 3.

*This project is developed for the Real-Time Programming individual assignment.*