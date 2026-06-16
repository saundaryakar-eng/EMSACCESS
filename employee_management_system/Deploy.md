# Employee Management System - Deployment Guide

## Prerequisites
- Java JDK 11 or higher
- Apache Tomcat 9.x
- MySQL 8.x
- Maven 3.x

## Step 1: Database Setup
1. Install MySQL and create database:
   ```sql
   mysql -u root -p
   CREATE DATABASE employee_db;
   ```

2. Run the database.sql script:
   ```bash
   mysql -u root -p employee_db < database.sql
   ```

## Step 2: Configure Application
1. Update `DatabaseConnection.java`:
   - Set MySQL password: `private static final String PASSWORD = "your_password";`

2. Update `EmailUtil.java`:
   - Set Gmail credentials:
     ```java
     private static final String EMAIL_FROM = "your_email@gmail.com";
     private static final String EMAIL_PASSWORD = "your_app_password";
     ```

## Step 3: Build WAR File
```bash
cd employee_management_system
mvn clean package
```

This creates: `target/employee-management-system.war`

## Step 4: Deploy on Apache Tomcat
1. Copy WAR file to Tomcat's webapps folder:
   ```bash
   cp target/employee-management-system.war /path/to/tomcat/webapps/
   ```

2. Start Tomcat:
   ```bash
   /path/to/tomcat/bin/startup.sh
   ```

3. Access application: `http://localhost:8080/employee-management-system`

## Step 5: Test Application
- Login as Admin:
  - Username: `admin`
  - Password: `admin123`

- Login as Employee:
  - Username: `john.doe`
  - Password: `employee123`

## Default URLs
- Login: `http://localhost:8080/employee-management-system/login`
- Admin Dashboard: `http://localhost:8080/employee-management-system/admin/dashboard`
- Employee Profile: `http://localhost:8080/employee-management-system/employee/profile`

## Features Implemented
✅ Login Authentication with role-based redirect
✅ CRUD Operations with JDBC
✅ Pagination and Sorting
✅ Email Notification (JavaMail API)
✅ Photo Upload
✅ Password Encryption (BCrypt)
✅ Attendance System
✅ Deployment on Apache Tomcat