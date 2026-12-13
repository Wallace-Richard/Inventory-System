# 📦 Inventory Management System

An **inventory management system** developed in **Java**, focused on managing products and categories through a console-based menu interface.

## 📋 Description

This project implements a stock management system that allows you to:
- **Register and manage products** with attributes such as name, category, price, and quantity
- **Organize products by categories**
- **Control stock levels** with stock-in and stock-out operations
- **Persist data** in a relational database using SQLite and JDBC
- **Interact via a console interface** with navigable menus and generic input validation

## 🏗️ Architecture

The project follows a **Layered Architecture (Model-View-Service-Repository)** organized into clear responsibilities:

```text
src/
├── main/java/inventory/system/
│   ├── model/                  # Domain entities
│   │   ├── Product.java
│   │   └── Category.java
│   ├── view/                   # User interface (Console Menus)
│   │   ├── MainMenu.java
│   │   ├── ProductMenu.java
│   │   ├── CategoryMenu.java
│   │   ├── StockMenu.java
│   │   └── Menu.java
│   ├── service/                # Business logic and validation rules
│   │   ├── ProductService.java
│   │   └── CategoryService.java
│   ├── repository/             # Data access layer (JDBC / SQLite)
│   │   ├── ProductRepository.java
│   │   └── CategoryRepository.java
│   ├── util/                   # Utilities
│   │   ├── connection/
│   │   │   └── ConnectionFactory.java
│   │   └── Console.java
│   └── Main.java               # Application entry point
└── test/java/inventory/system/ # Unit and integration tests (JUnit 5)
    ├── repository/
    │   ├── ProductRepositoryTest.java
    │   └── CategoryRepositoryTest.java
    └── service/
        └── ProductServiceTest.java
```

## 🔧 Main Components

### **Model**
- `Product.java` — Represents a product with id, name, category, price (`BigDecimal`), and quantity
- `Category.java` — Represents a product category with id and name

### **View (Presentation)**
- `MainMenu.java` — Main application menu
- `ProductMenu.java` — Submenu for managing products
- `CategoryMenu.java` — Submenu for managing categories
- `StockMenu.java` — Submenu for stock operations
- `Menu.java` — Base interface ensuring consistent menu behavior
- `Console.java` — Generic utility (`Function` & `Predicate`) for validated console input

### **Service (Business Logic)**
- `ProductService.java` — Business rules, stock validation, and orchestration for products
- `CategoryService.java` — Business rules and validation for categories

### **Repository (Persistence)**
- `ProductRepository.java` — CRUD operations and `INNER JOIN` queries for products using JDBC
- `CategoryRepository.java` — CRUD operations for categories using JDBC

### **Utilities**
- `ConnectionFactory.java` — Manages SQLite database connections
- `Console.java` — Reusable helper methods for terminal I/O and type-safe parsing

## 🖥️ Menu Structure

```text
Inventory Management System
═══════════════════════════════════

[1] Product Management 
    [1] Register product
    [2] Search product
    [3] Update product
    [4] Delete product
    [5] All products
    [0] Back

[2] Stock Operations 
    [1] Add stock
    [2] Remove stock
    [0] Back

[3] Category Management  
    [1] Register category
    [2] List categories
    [0] Back

[0] Exit
```

---

## 📋 Features Overview

### [1] Product Management
Manages **what** exists in the inventory.

| Option | Description |
| :--- | :--- |
| Register product | Registers a new product with name, category, price, and quantity |
| Search product | Searches for a product by name or lists all products in a category |
| Update product | Updates an existing product's name or price |
| Delete product | Removes a product from the system |
| All products | Lists all registered products with their category, quantity, and price |

---

### [2] Stock Operations
Manages **how much** exists in the inventory.

| Option | Description |
| :--- | :--- |
| Add stock | Records stock-in entries (e.g., new merchandise arrived) |
| Remove stock | Records stock-out entries (e.g., item sold or used), preventing negative stock |

---

### [3] Category Management
Manages product categories.

| Option | Description |
| :--- | :--- |
| Register category | Registers a new category (e.g., Electronics, Stationery) |
| List categories | Lists all registered categories |

## 💻 Technologies Used

- **Language:** Java
- **Paradigm:** Object-Oriented Programming (OOP)
- **Architecture:** Layered Architecture (View, Service, Repository, Model)
- **Interface:** Command-Line Interface (CLI)
- **Database & Persistence:** SQLite with JDBC (`PreparedStatement`, `INNER JOIN`, referential integrity)
- **Testing:** JUnit 5 (Unit & Integration Tests)
- **Build Tool:** Maven

## 🎓 Key Concepts Applied

This project demonstrates:
- ✅ Separation of Concerns across decoupled layers (`View` -> `Service` -> `Repository`)
- ✅ Object-Oriented Programming (Encapsulation, Interfaces, Composition)
- ✅ Relational database persistence with SQLite and JDBC (eliminating N+1 queries via `INNER JOIN`)
- ✅ Business rule validation and custom exception handling
- ✅ Automated unit and integration testing with JUnit 5
- ✅ Functional programming in Java (`Function`, `Predicate`, `Optional`, `Stream API`)

## 👤 Author

**Wallace Richard** — [@Wallace-Richard](https://github.com/Wallace-Richard) ****