# 💰 Loan Management System

\<p align="center">   \<strong>A Java-Based Object-Oriented Programming Project\</strong>   \<br/>   Demonstrating Inheritance, Abstraction & Runtime Polymorphism \</p>

\<p align="center">   \<img src="[https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge\&logo=openjdk)" />   \<img src="[https://img.shields.io/badge/Concept-OOP-blue?style=for-the-badge](https://img.shields.io/badge/Concept-OOP-blue?style=for-the-badge)" />   \<img src="[https://img.shields.io/badge/Interface-Console-purple?style=for-the-badge](https://img.shields.io/badge/Interface-Console-purple?style=for-the-badge)" />   \<img src="[https://img.shields.io/badge/Status-Completed-success?style=for-the-badge](https://img.shields.io/badge/Status-Completed-success?style=for-the-badge)" /> \</p>

---

## 📌 Overview

**Loan Management System** is an interactive Java console application designed to calculate and compare loan EMIs for different loan categories.

The project demonstrates how three fundamental Object-Oriented Programming principles — **Inheritance, Abstraction, and Runtime Polymorphism** — work together in a practical application.

Users can calculate loan EMIs, view loan details, and compare different loan options through a colourful, menu-driven interface.

## ✨ Key Features

- 🏠 **Home Loan EMI Calculation**
- 👤 **Personal Loan EMI Calculation**
- 🚗 **Car Loan EMI Calculation**
- 📊 **Loan EMI Comparison**
- 🧮 **Reducing-Balance EMI Formula**
- 🛡️ **Input Validation and Exception Handling**
- 🎨 **Colourful Console Interface**
- 🔄 **Interactive Menu Navigation**

## 🧠 Core OOP Concepts

| OOP Principle        | Implementation                                                         |
| -------------------- | ---------------------------------------------------------------------- |
| Inheritance          | Three specialised loan classes inherit from the abstract `Loan` class. |
| Abstraction          | The abstract `calculateEMI()` method defines a common contract.        |
| Runtime Polymorphism | Overridden EMI methods are invoked through parent-class references.    |

### Class Hierarchy

```text
                  Loan (Abstract)
                       |
          ┌────────────┼────────────┐
          |            |            |
       HomeLoan   PersonalLoan    CarLoan
          |            |            |
          └────────────┼────────────┘
                       |
                calculateEMI()
```

## 🛠️ Tech Stack

| Technology         | Purpose                      |
| ------------------ | ---------------------------- |
| Java               | Core application development |
| OOP                | Application design           |
| Scanner            | User input                   |
| Array              | Loan comparison              |
| Exception Handling | Invalid input management     |
| ANSI Escape Codes  | Console colours              |

## 📂 Project Structure

```text
LoanManagementSystem/
│
├── src/
│   ├── loan/
│   │   ├── Loan.java
│   │   ├── HomeLoan.java
│   │   ├── PersonalLoan.java
│   │   ├── CarLoan.java
│   │   ├── LoanOperations.java
│   │   ├── ConsoleColors.java
│   │   └── Main.java
│   │
│   └── module-info.java
│
├── .gitignore
└── README.md
```

## ⚙️ Application Workflow

1. Select a loan operation from the main menu.
2. Choose a loan category.
3. Enter customer and loan details.
4. Calculate the monthly EMI.
5. View detailed loan information.
6. Compare EMI values across loan categories.

## 📐 EMI Calculation

The application uses the standard reducing-balance EMI formula:

[
EMI = \frac{P \times r \times (1+r)^n}{(1+r)^n-1}
]

Where:

- `P` – Principal loan amount
- `r` – Monthly interest rate
- `n` – Total number of monthly instalments

## 🎯 Project Highlights

- Designed a reusable abstract parent class.
- Implemented specialised loan categories using inheritance.
- Used method overriding to demonstrate runtime polymorphism.
- Applied modular programming and input validation.
- Built an interactive console application with clear user navigation.

## 👩‍💻 Developer

**Durga Bhavani Surepalli**



---

\<p align="center">
&#x20; \<strong>Built with Java | Designed with OOP | Driven by Learning\</strong>
\</p>
