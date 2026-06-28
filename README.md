# 📚 Library Management System

A console-based Library Management System built with **Java OOP** principles and **file-based data persistence**.

---

## 🏗️ Project Structure

```
week3-library-system/
├── src/
│   └── main/
│       └── java/
│           └── library/
│               ├── Main.java         ← Entry point & console menu
│               ├── Book.java         ← Book entity (encapsulation)
│               ├── Member.java       ← Member entity
│               ├── Library.java      ← Core business logic
│               └── FileHandler.java  ← File I/O & data persistence
├── data/
│   ├── books.txt                     ← Persisted book records
│   └── members.txt                   ← Persisted member records
├── README.md
├── .gitignore
└── pom.xml
```

---

## ✨ Features

### 📖 Book Operations
| # | Feature | Description |
|---|---------|-------------|
| 1 | Add New Book | Add a book with ISBN, title, author, and publication year |
| 2 | View All Books | Display all books with availability status |
| 3 | Search Books | Search by title, author, or ISBN (case-insensitive) |

### 👥 Member Operations
| # | Feature | Description |
|---|---------|-------------|
| 4 | Register Member | Register a new member with a unique ID and name |

### 📤 Borrow / Return
| # | Feature | Description |
|---|---------|-------------|
| 5 | Borrow Book | 14-day loan period; links book to member |
| 6 | Return Book | Marks book available; calculates overdue fine (₹5/day) |

### 📊 Utilities
| # | Feature | Description |
|---|---------|-------------|
| 7 | Library Statistics | Shows total, available, borrowed, overdue counts & member count |
| 8 | Exit | Saves all data and exits the program |

---

## 🚀 How to Run

### Prerequisites
- Java 17+
- Maven 3.6+

### Option 1 — Maven (Recommended)

```bash
# From the project root
mvn compile
mvn exec:java -Dexec.mainClass="library.Main"
```

### Option 2 — Build executable JAR

```bash
mvn package
java -jar target/library-management-system.jar
```

### Option 3 — Compile manually with javac

```bash
javac -d out src/main/java/library/*.java
java -cp out library.Main
```

> **Important:** Run from the **project root** directory (`week3-library-system/`) so the program can find the `data/` folder.

---

## 💾 Data Persistence

Data is stored in plain-text CSV format inside the `data/` folder. Files are created automatically if they don't exist, and all changes are saved immediately after every operation.

**`data/books.txt`** — one record per line:
```
isbn,title,author,year,available,borrowedBy,dueDate
```

Example:
```
9780134685991,Effective Java,Joshua Bloch,2018,true,,null
9781617294945,Spring in Action,Craig Walls,2020,false,MEM001,2026-07-10
```

**`data/members.txt`** — one record per line:
```
id,name,borrowedIsbn1;borrowedIsbn2;...
```

Example:
```
MEM001,John Doe,9781617294945
STU101,Rahul Sharma,
```

---

## 📋 Sample Session

```
=== LIBRARY MANAGEMENT SYSTEM ===
1. Add New Book
2. View All Books
3. Search Books
4. Register Member
5. Borrow Book
6. Return Book
7. View Library Statistics
8. Exit

Enter your choice: 2

=== ALL BOOKS ===
Total books: 6
--------------------------------------------------------------------------------
1. ISBN: 9780134685991 | Title: Effective Java | Author: Joshua Bloch | Year: 2018 | Available
2. ISBN: 9781617294945 | Title: Spring in Action | Author: Craig Walls | Year: 2020 | Available
...

Enter your choice: 6
Enter ISBN: 9781617294945
Book returned successfully!
Overdue Fine: Rs.10.0
```

---

## 🛠️ OOP Concepts Demonstrated

| Concept | Where |
|---------|-------|
| **Encapsulation** | Private fields + getters/setters in `Book`, `Member` |
| **Abstraction** | `Library` hides file I/O details behind `FileHandler` |
| **Separation of Concerns** | UI (`Main`), Logic (`Library`), Persistence (`FileHandler`) |
| **Collections** | `ArrayList<Book>`, `ArrayList<Member>` |
| **Exception Handling** | `InputMismatchException`, `IOException` with graceful messages |
| **File I/O** | `BufferedReader`/`BufferedWriter` with try-with-resources |
| **Date & Time API** | `LocalDate`, `ChronoUnit` for due-date and fine calculation |

---

## 📌 Notes

- **Overdue fine**: ₹5 per day after the 14-day loan period
- **ISBN uniqueness**: Enforced on add; case-insensitive search throughout
- **Data directory**: Resolved automatically by walking up from the working directory; created if missing
- **Smart data path**: `FileHandler` walks up the directory tree to locate `data/`, so the program works regardless of which subdirectory you run from
