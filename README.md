# 📚 Library Management System

A desktop application built with **Java 21** and **JavaFX 21** that simulates a role-based library management workflow. The system supports two user roles — **Librarian** and **Student** — with separate dashboards, a borrow/return request pipeline, and a dark-themed UI.

---

## 🗂️ Project Structure

```
Library Management System/
├── src/
│   └── main/
│       ├── java/com/example/lmsdemo/
│       │   ├── LibraryManagementApp.java   # JavaFX Application entry point
│       │   ├── Launcher.java               # Main launcher class
│       │   ├── Library.java                # Singleton data store (books, users, requests)
│       │   ├── User.java                   # Abstract base class for users
│       │   ├── Student.java                # Student model (extends User)
│       │   ├── Librarian.java              # Librarian model (extends User)
│       │   ├── Book.java                   # Book model with JavaFX properties
│       │   ├── BorrowRequest.java          # Borrow request model
│       │   ├── LoginController.java        # Login screen controller
│       │   ├── LibrarianController.java    # Librarian dashboard controller
│       │   └── StudentController.java      # Student dashboard controller
│       └── resources/com/example/lmsdemo/
│           ├── Login.fxml                  # Login screen layout
│           ├── LibrarianDashboard.fxml     # Librarian dashboard layout
│           ├── StudentDashboard.fxml       # Student dashboard layout
│           └── dark.css                    # Dark theme stylesheet
├── pom.xml                                 # Maven build config
└── README.md
```

---

## ✨ Features

### 🔐 Login System
- Role-based authentication — routes to the correct dashboard based on credentials
- Hardcoded demo accounts (see below)

### 👨‍💼 Librarian Dashboard
- View all books in the catalog (ID, title, author, available copies)
- Add new books or increase existing book stock
- View pending borrow requests via a notification bell with a live badge counter
- Approve or reject student borrow requests
- Logout and return to the login screen

### 🎓 Student Dashboard
- Browse the full book catalog
- Request to borrow an available book (sends to librarian queue)
- View currently borrowed books in a toggle panel
- Return a borrowed book directly
- Logout and return to the login screen

---

## 🏗️ Architecture & Design Patterns

| Pattern | Where it's used |
|---|---|
| **Singleton** | `Library` — single shared instance holding all state |
| **Inheritance / Polymorphism** | `User` → `Student`, `Librarian` |
| **Observer (JavaFX Properties)** | `Book`, `BorrowRequest` use `StringProperty` / `IntegerProperty` so UI tables auto-update |
| **MVC** | FXML = View, `*Controller.java` = Controller, model classes = Model |

### Key Data Structures
- `HashMap<String, Book>` — O(1) book lookup by ID
- `HashMap<String, User>` — O(1) user lookup by ID
- `ObservableList<Book>` / `ObservableList<BorrowRequest>` — live-bound to `TableView` nodes so any data change immediately reflects in the UI without manual refresh

---

## 🔑 Demo Credentials

| Role | Username | Password |
|---|---|---|
| Student | `wasiq` | `123` |
| Student | `faiqa` | `123` |
| Librarian | `admin` | `admin123` |

---

## 🛠️ Prerequisites

| Tool | Version |
|---|---|
| Java (JDK) | 21 |
| Maven | 3.8+ |
| JavaFX | 21.0.6 (bundled via Maven) |

---

## 🚀 Running the Application

### Using Maven (recommended)

```bash
# Clone or extract the project
cd "Library Management System"

# Run directly
./mvnw javafx:run

# Or on Windows
mvnw.cmd javafx:run
```

### Using IntelliJ IDEA

1. Open the project folder in IntelliJ IDEA.
2. Let Maven sync the dependencies automatically.
3. Run `Launcher.java` (or `LibraryManagementApp.java`) as the main class.

> **Note:** Make sure your IntelliJ SDK is set to Java 21 (`File → Project Structure → SDK`).

---

## 📦 Dependencies

Declared in `pom.xml`:

```xml
<!-- JavaFX Controls & FXML -->
<dependency>
    <groupId>org.openjfx</groupId>
    <artifactId>javafx-controls</artifactId>
    <version>21.0.6</version>
</dependency>
<dependency>
    <groupId>org.openjfx</groupId>
    <artifactId>javafx-fxml</artifactId>
    <version>21.0.6</version>
</dependency>

<!-- JUnit 5 for testing -->
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter-api</artifactId>
    <version>5.12.1</version>
    <scope>test</scope>
</dependency>
```

---

## 🔄 Borrow Request Workflow

```
Student selects book → clicks "Request"
        ↓
BorrowRequest added to Library (status: Pending)
        ↓
Librarian sees badge on bell icon
        ↓
Librarian opens request panel → clicks Approve or Reject
        ↓
  [Approve]                    [Reject]
Book.issueCopy()          req.setStatus("Rejected")
Student.borrowBook()
req.setStatus("Issued")
        ↓
Student can now see book in "My Books"
        ↓
Student clicks Return → Book.returnCopy() + Student.returnBook()
```

---

## 🎨 UI Theme

The app uses a custom **dark CSS theme** (`dark.css`) applied globally at the scene level. The window is fixed at **1000 × 700 px** and is non-resizable.

---
