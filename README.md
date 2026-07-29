# Order Management System

A desktop application developed in **Java Swing** to demonstrate the implementation of the **Builder**, **Factory**, and **Visitor** design patterns through an order management system.

The application allows users to create, edit, and calculate different types of customer orders while applying object-oriented design principles to produce a modular, maintainable, and extensible architecture.

---

## Features

- Create different types of customer orders.
- Edit existing orders.
- Calculate the total value of each order.
- Dynamically generate the user interface according to the selected order type.
- Validate user input.
- Modular package organization following object-oriented design principles.

---

## Design Patterns

### Builder

The **Builder** pattern is used to dynamically construct the graphical user interface for each order type. Each concrete builder creates a specific input panel while the `UIDirector` coordinates the construction process.

### Factory

The **Factory** pattern centralizes the creation of the appropriate builder based on the selected order type, reducing coupling between the user interface and builder implementations.

### Visitor

The **Visitor** pattern encapsulates the business logic responsible for calculating the total amount of each order type without modifying the order classes, promoting extensibility and separation of concerns.

---

## Project Structure

```text
src
├── builder
├── controller
├── factory
├── model
├── view
└── visitor
```

### Package Responsibilities

| Package | Responsibility |
|----------|----------------|
| **builder** | Builds the graphical interface for each order type. |
| **controller** | Handles user interactions and application workflow. |
| **factory** | Creates the appropriate builder implementation. |
| **model** | Contains the domain entities representing different order types. |
| **view** | Contains the graphical user interface. |
| **visitor** | Implements the business logic used to calculate order totals. |

---

## Technologies

- Java
- Java Swing
- Object-Oriented Programming (OOP)

---

## Project Background

This project was developed as part of the **Software Architecture and Design Patterns** course.

The project was based on an educational example presented in the book **Software Architecture Design Patterns in Java** by **Partha Kuchana**. However, the original example was significantly redesigned and extended during the course.

The following improvements were introduced:

- Implementation of the **Builder** design pattern for dynamic user interface construction.
- Implementation of the **Factory** design pattern to centralize builder creation.
- Implementation of the **Visitor** design pattern to encapsulate order calculation logic.
- Introduction of a collection to manage multiple orders.
- Addition of order creation, editing, and management functionality.

The resulting application represents an enhanced academic implementation that extends the concepts presented in the original example.

---

## Improvements

Compared to the original academic exercise, the following improvements were incorporated:

- Added order editing functionality.
- Reorganized the project into a modular package structure.
- Improved code readability through documentation and comments.
- Refactored the project to improve maintainability.
- Enhanced the overall project organization.

---

## Getting Started

### Clone the repository

```bash
git clone https://github.com/yf01-web/visitor-builder-order-management.git
```

### Run the project

1. Open the project in your preferred Java IDE.
2. Compile the source code.
3. Run the application.

---

## Future Improvements

Possible future enhancements include:

- Delete existing orders.
- Persist data using a relational database.
- Improve the graphical user interface.
- Add unit testing.
- Export order information.

---

## Authors

- **Yeison Alexander Farfan Peralta**
- **Sebastian Felipe Rojas French**

---

**Course:** Software Architecture and Design Patterns

This project was developed for educational purposes to demonstrate the practical application of software design patterns in Java.