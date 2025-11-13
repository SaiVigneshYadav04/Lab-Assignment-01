# 🎓 Student Record Management System (Java)

A simple **Java console application** to manage student records — including adding, viewing, and grading students based on their marks.  
This project demonstrates basic **Object-Oriented Programming (OOP)** concepts like inheritance, encapsulation, and class methods.

---

## 🚀 Features

- Add new student details (Roll No, Name, Course, Marks)
- Automatic grade calculation based on marks:
  - A → 85 and above  
  - B → 70–84  
  - C → 50–69  
  - D → 35–49  
  - F → Below 35
- Display all student records in a clean format
- Simple, menu-driven interface
- Demonstrates use of:
  - Class and Object  
  - Inheritance (`Student` extends `Person`)  
  - Arrays of objects  
  - Scanner for user input  

---

## 🧩 Project Structure

```
StudentRecordManagement.java
```

- `Person` → Base class with `name` attribute  
- `Student` → Derived class containing roll number, course, marks, and grade  
- `StudentRecordManagement` → Main driver class with menu-based operations  

---

## ⚙️ How to Run

1. **Clone this repository:**
   ```bash
   git clone https://github.com/SaiVigneshYadav04/Lab-Assignment-01.git
   cd StudentRecordManagement
   ```

2. **Compile the program:**
   ```bash
   javac StudentRecordManagement.java
   ```

3. **Run the program:**
   ```bash
   java StudentRecordManagement
   ```

---

## 💻 Example Output

```
****** Welcome to Student Manager ******
1. Add a New Student
2. Show All Student Records
3. Exit Application
Select an option (1-3): 1

Enter the student's roll number: 101
Enter the student's full name: Vignesh Yadav
Enter the course enrolled: BSc Computer Science
Enter marks obtained: 87

Student details recorded successfully!

****** Welcome to Student Manager ******
1. Add a New Student
2. Show All Student Records
3. Exit Application
Select an option (1-3): 2

=== Displaying All Student Records ===

--- Student Information ---
Roll Number : 101
Name        : Vignesh Yadav
Course      : BSc Computer Science
Marks       : 87.0
Grade       : A
---------------------------
```

---

## 🧠 Concepts Covered

- Inheritance  
- Object arrays  
- Encapsulation  
- Input handling with `Scanner`  
- Menu-based control flow  
- Grade logic with conditional statements
