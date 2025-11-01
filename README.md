Overview

The Employee Database Management System is a console-based Java application that connects to a MySQL database using JDBC.
It allows users to Add, View, Update, and Delete employee details through an interactive menu.
This project demonstrates the use of database connectivity (JDBC), SQL operations, and object-oriented programming in Java.     

.

🛠️ Technologies Used

Java (JDK 17+) – Programming language used to implement logic

MySQL 8.0+ – Database used to store employee details

JDBC (Java Database Connectivity) – Used for connecting Java with MySQL

VS Code / IntelliJ IDEA – Recommended IDEs for development

MySQL Connector/J (v9.5.0) – JDBC driver required for database connection

⚙️ Features

Connects to MySQL database using JDBC

Automatically creates the employee table if it doesn’t exist

Add new employee details

View all employee records in a formatted table

Update employee role and salary by ID

Delete employee by ID

Menu-driven console interface

🧩 Database Setup

Open MySQL terminal:

& "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" -u root -p


Create a new database:

CREATE DATABASE task7;
USE task7;


(Optional) Reset the root password:

ALTER USER 'root'@'localhost' IDENTIFIED BY 'ramya123';
FLUSH PRIVILEGES;


💡 The program automatically creates the employees table if it doesn’t exist.

📂 Project Structure
EmployeeDatabaseApp/
│
├── mysql-connector-j-9.5.0.jar      → JDBC Driver
├── EmployeeDatabaseApp.java         → Main Java file
├── README.md                        → Documentation file
└── (task7 Database in MySQL)

💻 How to Run

Save your file as EmployeeDatabaseApp.java in this folder:
C:\Users\ramya\OneDrive\Desktop\TASK7

Place the MySQL Connector JAR (mysql-connector-j-9.5.0.jar) in the same folder.

Open VS Code Terminal / PowerShell and compile + run:

javac -cp ".;mysql-connector-j-9.5.0.jar" EmployeeDatabaseApp.java
java  -cp ".;mysql-connector-j-9.5.0.jar" EmployeeDatabaseApp

🧠 Example Output
✅ Database connected successfully!

===== Employee Database Menu =====
1. Add Employee
2. View All Employees
3. Update Employee
4. Delete Employee
5. Exit
Enter your choice: 1
Enter Name: Ramya
Enter Role: Developer
Enter Salary: 55000
✅ Employee added successfully!

--- Employee List ---
ID    Name            Role            Salary
1     Ramya           Developer       55000.00

🗃️ MySQL Table Structure
Column	Type	Description
id	INT (Primary Key, Auto Increment)	Unique ID for each employee
name	VARCHAR(50)	Employee name
role	VARCHAR(50)	Designation / position
salary	DOUBLE	Employee salary
🚀 Future Enhancements

Add search by name or role

Add salary range filters

Create GUI using Java Swing

Generate PDF report of employee data

Add secure login for Admin/HR roles

👩‍💻 Author

Subramanyam Vaari Ramya
