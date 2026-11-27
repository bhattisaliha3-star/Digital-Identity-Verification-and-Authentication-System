# Digital Identity Verification and Authentication System

**A Java-based Object-Oriented Programming (OOP) project for digital identity management, verification, and authentication.**

---

## 📌 Project Overview

The **Digital Identity Verification and Authentication System** is a Java-based application developed to demonstrate the practical implementation of Object-Oriented Programming concepts.

The system focuses on managing different types of digital identities, maintaining identity records, and verifying user-provided identification information against registered records.

It demonstrates how Java classes, objects, inheritance, abstraction, encapsulation, and polymorphism can be used to build a modular and organized application.

## 🎯 Project Objectives

- Implement the four fundamental pillars of OOP.
- Develop a modular application using Java.
- Represent different identity types through inheritance.
- Apply abstraction and encapsulation.
- Implement identity verification and validation.
- Practice collaborative software development using Git and GitHub.

## ⚙️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| OOP | Application architecture |
| VS Code | Development environment |
| Git | Version control |
| GitHub | Project hosting and collaboration |

## 🏗️ Project Structure

```text
Digital-Identity-Verification-and-Authentication-System/
│
└── src/
    └── com/
        └── identity/
            └── verification/
                ├── Main.java
                ├── Verification.java
                ├── IdentityManager.java
                │
                └── model/
                    ├── Identity.java
                    ├── NationalID.java
                    └── StudentID.java
```

## 📂 Class Responsibilities

### 1. Identity.java

**Developer: Noor U Nisa Abdul Jabbar**

- Provides the common identity structure.
- Defines shared identity-related properties and behavior.
- Acts as the parent class for specialized identity types.

### 2. NationalID.java

**Developer: Noor U Nisa Abdul Jabbar**

- Represents national identity information.
- Extends the common Identity class.
- Provides national identity-specific functionality.

### 3. IdentityManager.java

**Developer: Noor U Nisa Abdul Jabbar**

- Manages identity-related operations.
- Works with identity objects.
- Organizes identity management functionality.

### 4. StudentID.java

**Developer: Saliha Bhatti**

- Represents student identity information.
- Extends the common Identity class.
- Provides student-specific identity functionality.

### 5. Verification.java

**Developer: Saliha Bhatti**

- Handles identity verification.
- Compares registered and entered identification values.
- Performs null checks.
- Returns a Boolean verification result.

### 6. Main.java

**Developer: Saliha Bhatti**

- Serves as the application's entry point.
- Handles console input using Java Scanner.
- Creates and uses the Verification object.
- Displays verification results.

---

## 🧠 Four Pillars of OOP

### 1. Encapsulation

Protects internal data by restricting direct access and providing controlled access through methods.

**Related classes:** Identity.java, NationalID.java, StudentID.java.

### 2. Inheritance

Allows specialized identity classes to inherit common properties and behaviors from a parent class.

**Related classes:** Identity.java, NationalID.java, StudentID.java.

### 3. Polymorphism

Allows different identity objects to be handled through a common parent-class reference, with specialized implementations of shared methods.

**Related classes:** Identity.java, NationalID.java, StudentID.java, IdentityManager.java.

### 4. Abstraction

Hides implementation details and provides a common structure for different identity types.

**Related class:** Identity.java.

---

## 👥 Team Members & Contributions

### Noor U Nisa Abdul Jabbar

| File | Contribution |
|---|---|
| Identity.java | Common identity structure |
| NationalID.java | National identity representation |
| IdentityManager.java | Identity management |

### Saliha Bhatti

| File | Contribution |
|---|---|
| StudentID.java | Student identity representation |
| Verification.java | Identity verification and validation |
| Main.java | Application execution and user interaction |

Both contributors worked on the project collaboratively using Git and GitHub.

---

## 🔄 System Workflow

1. The application starts through `Main.java`.
2. The user enters identification information.
3. The verification component receives the entered and registered values.
4. `Verification.java` checks for null values and compares the information.
5. The method returns a Boolean result.
6. The application displays the verification status.

## 💻 Sample Console Output

**Successful Verification**

```text
Enter Registered Identity Number: 12345
Enter Identity Number to Verify: 12345

Identity Verified Successfully!
```

**Unsuccessful Verification**

```text
Enter Registered Identity Number: 12345
Enter Identity Number to Verify: 67890

CNIC does not match our records.
```

*Note: Examples represent the basic verification flow.*

## 📚 Learning Outcomes

- Java classes and objects.
- Constructors and methods.
- Access modifiers and encapsulation.
- Abstraction and inheritance.
- Method overriding and polymorphism.
- Modular programming.
- Git and GitHub collaboration.

## 🚀 Future Improvements

- User registration and identity record storage.
- Database integration.
- Improved input validation.
- Enhanced authentication mechanisms.
- Graphical User Interface (GUI).
- Advanced error handling and security features.

## 📌 Project Information

| Detail | Information |
|---|---|
| Project Name | Digital Identity Verification and Authentication System |
| Language | Java |
| Course | Object-Oriented Programming |
| Degree | BS Computer Science |
| University | University of Sindh |
| Campus | Main Jamshoro Campus |
| Project Type | Academic Assignment |

---

**Developed using Java and Object-Oriented Programming principles.**

**Team:** Saliha Bhatti & Noor U Nisa Abdul Jabbar
