# Student Registration System

A simple Java Swing GUI application for registering students, with data stored in a MySQL database using JDBC.

## Features

- Swing form with fields for Student Name, Address, and Program
- Radio buttons for Gender (Male, Female, Other) with Male as default
- Data saved to a MySQL database on clicking Register
- Uses `DriverManager`, `Connection`, and `PreparedStatement` for safe database insertion

## Tech Stack

- Java (Swing for GUI)
- MySQL (database)
- JDBC (MySQL Connector/J)

## Database Setup

Run the following SQL before starting the application:

```sql
create database if not exists studentdb;
use studentdb;

create table if not exists students (
    id int auto_increment primary key,
    name varchar(100),
    address varchar(200),
    program varchar(100),
    gender varchar(20)
);
```

## How to Run

1. Add the MySQL Connector/J jar to your project's classpath/libraries.
2. Update the `dbUser` and `dbPassword` fields in `StudentRegistration.java` to match your MySQL credentials.
3. Compile and run `StudentRegistration.java`.
4. Fill in the form and click **Register** to insert a new student record into the database.

## Project Structure

```
StudentRegistration.java   -- main Swing GUI + JDBC logic
create_table.sql           -- database and table setup script
```
