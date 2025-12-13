# Employee Management System (Java + JDBC + DAO + JUnit)

## 📌 Project Overview
This project is a **simple Employee Management System** developed using **Java, JDBC, and SQL**, following the **DAO (Data Access Object) design pattern**.  
It performs complete **CRUD operations (Create, Read, Update, Delete)** on employee data and includes **JUnit testing using an H2 in-memory database**.

The project demonstrates clean separation between:
- Model layer
- Data Access layer
- Test layer

---

## 🛠️ Technologies Used
- **Java (JDK 17)**
- **JDBC**
- **PostgreSQL** (for real database usage)
- **H2 Database** (for unit testing)
- **JUnit 5**
- **IntelliJ IDEA**

---

## 🧱 Project Structure

```
Employee-Management-System
├── bean
│   └── Employee.java        # Model class
│
├── dao
│   └── EmployeeDAO.java     # DAO class (JDBC logic)
│
├── test
│   └── EmployeeTest.java    # JUnit test cases
│
└── README.md
```


---

## 📄 Employee Model
The `Employee` class represents the data model and contains:
- `id` (int)
- `name` (String)
- `salary` (int)

It includes:
- Constructors
- Getters & Setters
- `toString()`
- `equals()` and `hashCode()`

---

## 🗄️ DAO Layer (EmployeeDAO)
The `EmployeeDAO` class handles all database operations using **PreparedStatement**.

### CRUD Methods Implemented:
- `addEmployee(Connection, Employee)` → Insert employee
- `fetchEmployeeById(Connection, int)` → Retrieve employee by ID
- `fetchAllEmployees(Connection)` → Retrieve all employees
- `updateEmpDetailsById(Connection, Employee)` → Update salary
- `deleteEmployeeById(Connection, int)` → Delete employee

✔ Follows JDBC best practices  
✔ Uses try-with-resources  
✔ Prevents SQL Injection

---

## 🧪 Unit Testing (JUnit + H2)
JUnit tests are written using an **H2 in-memory database** to avoid using the real PostgreSQL database during testing.

### Why H2?
- Extremely fast
- No installation required
- Database exists only in memory
- Automatically cleaned after tests

### Test Cases Covered:
- Insert employee
- Retrieve employee by ID
- Retrieve all employees
- Update employee salary
- Delete employee

---

## ▶️ How to Run the Project

### 1️⃣ Prerequisites
- JDK 17+
- IntelliJ IDEA
- PostgreSQL (optional for production use)
- H2 JAR added to project

### 2️⃣ Run Unit Tests
- Open `EmployeeTest.java`
- Right-click → **Run Tests**
- All tests should pass ✅

---

## 📊 Database Table Structure
```sql
CREATE TABLE employee_details (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    salary INT NOT NULL
);
```

### 🎯 Learning Outcomes
- Hands-on experience with **JDBC**
- Understanding DAO design pattern
- Writing clean and testable Java code
- Using in-memory databases for unit testing
- Writing professional JUnit test cases

### 🧠 Interview / Viva Explanation
This project uses the DAO pattern to separate business logic from database logic.
JDBC is used for database communication, and JUnit with an H2 in-memory database is used to test all CRUD operations without affecting the real database.

## 👨‍💻 Author
- Srinath Udhayakumar
- Electronics & Communication Engineering Graduate
- Java Backend & Full-Stack Trainee @HCLTech 