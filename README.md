# PA3: Enterprise Student Management System (OOP Architecture)

This repository contains a highly structured, Java-based Student Management System. Developed as part of the **BBM 104: Introduction to Programming Laboratory II** course at **Hacettepe University**, this project serves as a comprehensive implementation of Object-Oriented Programming (OOP) paradigms, relational data processing, and fault-tolerant system design. 

## 🚀 Architectural Highlights & Features

The system is engineered to handle complex academic relationships, process grades algorithmically, and maintain strict data integrity across multiple entity types. 

- **Advanced OOP Paradigms:** Demonstrates deep application of **Inheritance**, **Encapsulation**, **Polymorphism**, and **Abstraction**. System entities (e.g., `Person`, `AcademicEntity`) are hierarchically structured for maximum modularity. 
- **Relational Data Mapping:** Establishes and validates complex relationships between entities, such as assigning Faculty Members as Department Heads, associating Courses with Academic Programs, and handling multi-course Student Enrollments. 
- **Fault-Tolerant Exception Handling:** Built with defensive programming principles. The system actively traps and handles critical execution errors such as `Invalid Person Type`, `Non-existent Entities` (Students, Courses, Departments), and `Invalid Letter Grades`, preventing runtime corruption. 
- **Algorithmic Grade Processing:** Dynamically maps alphanumeric letter grades (A1 through F3) to a strict 4.0 grading scale.The engine computes accurate Course Averages, Grade Distributions, and individual Student GPAs using weighted credit mathematics.

## 🏗️ Domain Entities & Logic

### 1. Personnel Entities
* **Students:** Can enroll in multiple gradable courses. [cite_start]System calculates cumulative GPAs based on earned credits.
* **Academic Members:** Faculty members who teach specific courses and can be appointed as the authoritative Head of a Department.

### 2. Academic Entities
* **Departments & Programs:** Hierarchical structures where Departments oversee multiple Programs, and Programs aggregate specific Courses with defined credit/semester requirements. 
* **Courses:** Gradable entities requiring specific programmatic association. 

## 🛠️ Tech Stack & Standards
- **Language:** Java 8 (Oracle) 
- **Paradigms:** Object-Oriented Architecture, Interface Implementation, Defensive Programming 
- **Documentation:** Strict adherence to **JavaDoc** commenting standards to ensure robust code maintainability. 

## ⚙️ Compilation & Execution

The application functions via a robust Command-Line Interface (CLI), parsing multiple normalized `.txt` data files to build the relational state. 

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/OsmanerdemDutar/Student-Management-System.git](https://github.com/OsmanerdemDutar/Student-Management-System.git)
   cd Student-Management-System
   ```
2. **Compile the source code:**
   ```bash
   javac Main.java   
   ```
3. **Execute the system:**
   Provide the structured data files as arguments:
   ```bash
   java Main persons.txt departments.txt programs.txt courses.txt assignments.txt grades.txt output.txt
   ```

## 📊 Automated Reporting & Logging
Upon successful execution, the system generates comprehensive, structured academic reports (output.txt), detailing entity relationships, detailed grade distributions (A1-F3 occurrences), and cumulative GPAs, alongside intercepted validation errors.
