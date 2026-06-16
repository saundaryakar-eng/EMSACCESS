# Employee Management System

A web-based Employee Management System built with Java Servlets, JSP, JDBC, and MySQL.

## 🚀 Features

### Core Features
- ✅ **Login Authentication** - Role-based authentication with redirect (Admin/Employee)
- ✅ **CRUD Operations** - Add, Update, View, Delete employee records using JDBC
- ✅ **Pagination & Sorting** - Admin dashboard with pagination (10 records/page) and column sorting
- ✅ **Email Notifications** - JavaMail API sends emails on record creation/update
- ✅ **Apache Tomcat Deployment** - Packaged as WAR file

### Additional Features
- ✅ **Photo Upload** - Employee profile photos
- ✅ **Password Encryption** - BCrypt hashing for secure passwords
- ✅ **Attendance System** - Complete attendance tracking

## 📋 Technologies Used

- **Backend**: Java Servlets, JSP, JDBC
- **Database**: MySQL 8.x
- **Build Tool**: Maven
- **Server**: Apache Tomcat 9.x
- **Libraries**: 
  - JavaMail API (Email notifications)
  - BCrypt (Password encryption)
  - Apache Commons FileUpload (Photo upload)

## 🛠️ Prerequisites

- Java JDK 11 or higher
- Apache Tomcat 9.x
- MySQL 8.x
- Maven 3.x

## 📦 Installation & Setup

### 1. Database Setup

```sql
# Create database
CREATE DATABASE employee_db;
USE employee_db;

# Run the database schema
mysql -u root -p employee_db < database.sql
```

### 2. Configure Application

Edit `src/main/java/com/ems/util/DatabaseConnection.java`:
```java
private static final String PASSWORD = "your_mysql_password";
```

Edit `src/main/java/com/ems/util/EmailUtil.java`:
```java
private static final String EMAIL_FROM = "your_email@gmail.com";
private static final String EMAIL_PASSWORD = "your_app_password";
```

### 3. Build WAR File

```bash
cd employee_management_system
mvn clean package
```

This creates: `target/employee-management-system.war`

### 4. Deploy on Apache Tomcat

```bash
# Copy WAR to Tomcat webapps
cp target/employee-management-system.war /path/to/tomcat/webapps/

# Start Tomcat
/path/to/tomcat/bin/startup.sh
```

### 5. Access Application
"http://localhost:8080/employee-management-system"


## 👥 Default Login Credentials

### Admin Account
- **Username**: `admin`
- **Password**: `admin123`
- **Access**: Admin Dashboard - Manage all employees

### Employee Account
- **Username**: `john.doe`
- **Password**: `employee123`
- **Access**: View personal profile only

## 🌐 Application URLs

- **Login**: `/employee-management-system/login`
- **Admin Dashboard**: `/employee-management-system/admin/dashboard`
- **Employee Profile**: `/employee-management-system/employee/profile`
- **Add Employee**: `/employee-management-system/addEmployee`

## 📁 Project Structure
employee_management_system/
├── pom.xml # Maven configuration
├── database.sql # Database schema
├── README.md # This file
├── src/
│ └── main/
│ ├── java/com/ems/
│ │ ├── servlets/ # Servlet controllers
│ │ ├── model/ # Data models
│ │ ├── dao/ # Database operations
│ │ └── util/ # Utility classes
│ ├── webapp/
│ │ ├── admin/ # Admin pages
│ │ ├── employee/ # Employee pages
│ │ ├── css/ # Styling
│ │ ├── js/ # JavaScript
│ │ └── images/ # Upload images
│ └── resources/
└── WEB-INF/
└── web.xml # Deployment descriptor


## 🔧 Key Features Explained

### 1. Role-Based Authentication
- Users authenticate via `LoginServlet`
- Admins redirected to `/admin/dashboard`
- Employees redirected to `/employee/profile`

### 2. Pagination Implementation
- 10 records per page
- First/Previous/Next/Last navigation
- Total page count displayed

### 3. Sorting Functionality
- Click column headers to sort
- Sort by: ID, Name, Department, Position, Salary
- Ascending/Descending toggle

### 4. Email Notifications
- Sent on employee record creation
- Sent on employee record updates
- Uses Gmail SMTP (requires app password)

### 5. Photo Upload
- Supports JPG, PNG, GIF formats
- Stored in `/src/main/webapp/images/`
- Unique filename with timestamp

## 🐛 Troubleshooting

### Database Connection Failed
- Verify MySQL is running
- Check credentials in `DatabaseConnection.java`
- Ensure database `employee_db` exists

### Email Not Sending
- Enable "Less secure app access" in Gmail
- Use Gmail App Password (not regular password)
- Check SMTP settings in `EmailUtil.java`

### WAR File Not Deploying
- Ensure Tomcat is stopped before copying WAR
- Check Tomcat logs: `/path/to/tomcat/logs/`
- Verify Java version compatibility

## 📝 License

This project is open source and available for educational purposes.

## 👨‍💻 Author

Your Name
- GitHub: [saundaryakar-eng]
- Email: saundaryakar@gmail.com

## 🤝 Contributing

1. Fork the repository
2. Create feature branch
3. Commit changes
4. Push to branch
5. Create Pull Request

---

**Built with ❤️ using Java Servlets & JSP**