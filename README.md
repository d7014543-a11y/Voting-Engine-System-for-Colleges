# 🗳️ College Voting Engine

### Data Structures & Algorithms Project Using Java

## 📌 Project Overview

College Voting Engine is a console-based Java application designed to automate and manage college student elections efficiently.

The application provides separate Admin and Student portals, manages student registrations and candidate details, processes voting requests, prevents duplicate voting, and generates election results using various Data Structures and Algorithms.

This project is developed using 11 modular Java classes and implements custom data structures without relying on Java's built-in collection frameworks.

## 🎯 Project Objectives

- Develop a reliable college election management system.
- Implement the One Student – One Vote principle.
- Prevent duplicate student and candidate registrations.
- Apply Data Structures and Algorithms in a real-world application.
- Maintain election activity and administrative audit logs.
- Rank candidates based on their total votes.
- Detect ties between candidates.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **Core Concepts:** Object-Oriented Programming
- **Data Structures:** Linked List, Binary Search Tree, Hash Table, Queue, Stack
- **Algorithms:** Linear Search, Merge Sort
- **Application Type:** Console-Based Application

## ✨ Key Features

### 1. Admin Portal
- Authenticated administrator login.
- Register new students.
- Add election candidates.
- View registered student details.
- Inspect administrative and voting activity logs.

### 2. Student Voting Portal
- Verify students using their unique ID.
- Display available candidates.
- Submit voting requests.
- Prevent multiple voting attempts.

### 3. Duplicate Vote Prevention
- Uses a Hash Table with Linear Probing.
- Checks whether a student has already voted.
- Maintains the One Student – One Vote rule.

### 4. Election Result Management
- Counts votes received by candidates.
- Sorts candidates based on vote count.
- Displays rankings in descending order.
- Automatically detects tied results.

### 5. Activity Tracking
- Records administrative and voting activities.
- Maintains recent activities using a Stack.
- Supports election activity auditing.

## 🧠 Data Structures & Algorithms Implemented

| Data Structure / Algorithm | Application |
|---|---|
| Singly Linked List | Student registration and storage |
| Binary Search Tree | Candidate management |
| Hash Table | Duplicate vote prevention |
| Circular Queue | Vote request processing |
| Stack | Activity and audit logging |
| Linear Search | Candidate ID searching |
| Merge Sort | Election result ranking |

## 🏗️ System Architecture

The project consists of 11 Java classes:

1. **Main** – Application entry point and sample data loading.
2. **VotingManager** – Central coordinator of voting operations.
3. **Student** – Student information management.
4. **Candidate** – Candidate information and vote management.
5. **StudentLinkedList** – Stores registered students.
6. **CandidateBST** – Organizes candidates using a Binary Search Tree.
7. **VotingHashTable** – Tracks students who have already voted.
8. **VotingQueue** – Processes voting requests using FIFO order.
9. **ActivityStack** – Maintains administrative and voting activity logs.
10. **Searching** – Implements Linear Search for candidate identification.
11. **Sorting** – Implements Merge Sort for election rankings.

## ⏱️ Time and Space Complexity

| Operation | Algorithm | Time Complexity |
|---|---|---|
| Student Registration | Linked List | O(n) |
| Candidate Insertion | BST | O(log n) average |
| Duplicate Vote Check | Hash Table | O(1) average |
| Vote Processing | Circular Queue | O(1) |
| Activity Logging | Stack | O(1) |
| Candidate Searching | Linear Search | O(n) worst |
| Result Ranking | Merge Sort | O(n log n) |

## 🚀 How to Run the Project

1. Install Java JDK on your system.
2. Install an IDE such as Eclipse, IntelliJ IDEA, or VS Code.
3. Clone this repository:

   ```bash
   git clone https://github.com/YOUR-USERNAME/College-Voting-Engine.git
   ```

4. Open the project in your preferred Java IDE.
5. Compile the Java source files.
6. Run the `Main.java` file.
7. Follow the console instructions to access the Admin or Student portal.

## 📚 Concepts Learned

- Implementation of custom data structures.
- Object-Oriented Programming in Java.
- Searching and sorting algorithms.
- Hashing and collision resolution.
- Queue-based request processing.
- Stack-based activity tracking.
- Time and space complexity analysis.
- Modular Java application development.

## 🎓 Learning Outcomes

This project helped me strengthen my understanding of Data Structures and Algorithms by applying them to a practical college election management scenario.

It also improved my problem-solving, Java programming, algorithm design, and software development skills.

## 👨‍💻 Author

**Dinesh K**

Aspiring Software Developer | Java | SQL | Full Stack Development

GitHub: https://github.com/d7014543-a11y

---

⭐ If you find this project interesting, don't forget to star the repository!
