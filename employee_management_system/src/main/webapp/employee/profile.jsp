<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.ems.model.Employee" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Profile - Employee Management System</title>
    <link rel="stylesheet" href="../css/style.css">
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: Arial, sans-serif; background: #f5f5f5; }
        .navbar {
            background: #667eea;
            color: white;
            padding: 15px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .navbar h1 { font-size: 24px; }
        .navbar a {
            color: white;
            text-decoration: none;
            margin-left: 20px;
        }
        .container { max-width: 800px; margin: 30px auto; padding: 0 20px; }
        .profile-card {
            background: white;
            padding: 40px;
            rounded: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        .profile-header {
            display: flex;
            align-items: center;
            margin-bottom: 30px;
            border-bottom: 2px solid #eee;
            padding-bottom: 20px;
        }
        .profile-photo {
            width: 120px;
            height: 120px;
            rounded: 50%;
            overflow: hidden;
            margin-right: 30px;
        }
        .profile-photo img {
            width: 100%;
            height: 100%;
            object-fit: cover;
        }
        .profile-info h2 { color: #333; margin-bottom: 10px; }
        .profile-info p { color: #666; margin-bottom: 5px; }
        .detail-row {
            display: grid;
            grid-template-columns: 150px 1fr;
            gap: 15px;
            margin-bottom: 15px;
        }
        .detail-label {
            color: #555;
            font-weight: bold;
        }
        .detail-value { color: #333; }
    </style>
</head>
<body>
    <div class="navbar">
        <h1>👤 My Profile</h1>
        <div>
            <span>Welcome, ${userName}</span>
            <a href="../logout">Logout</a>
        </div>
    </div>
    
    <div class="container">
        <div class="profile-card">
            <div class="profile-header">
                <div class="profile-photo">
                    <% Employee emp = (Employee) request.getAttribute("employee");
                       String photoPath = emp.getPhotoPath();
                       if (photoPath != null) { %>
                        <img src="../${photoPath}" alt="Profile Photo">
                    <% } else { %>
                        <img src="../images/default-profile.jpg" alt="Default Profile">
                    <% } %>
                </div>
                <div class="profile-info">
                    <h2>${emp.getFullName()}</h2>
                    <p>${emp.getPosition()}</p>
                    <p>${emp.getDepartment()}</p>
                </div>
            </div>
            
            <div class="detail-row">
                <span class="detail-label">Username:</span>
                <span class="detail-value">${emp.getUsername()}</span>
            </div>
            <div class="detail-row">
                <span class="detail-label">Email:</span>
                <span class="detail-value">${emp.getEmail()}</span>
            </div>
            <div class="detail-row">
                <span class="detail-label">Phone:</span>
                <span class="detail-value">${emp.getPhone()}</span>
            </div>
            <div class="detail-row">
                <span class="detail-label">Department:</span>
                <span class="detail-value">${emp.getDepartment()}</span>
            </div>
            <div class="detail-row">
                <span class="detail-label">Position:</span>
                <span class="detail-value">${emp.getPosition()}</span>
            </div>
            <div class="detail-row">
                <span class="detail-label">Salary:</span>
                <span class="detail-value">$${emp.getSalary()}</span>
            </div>
            <div class="detail-row">
                <span class="detail-label">Address:</span>
                <span class="detail-value">${emp.getAddress()}</span>
            </div>
            <div class="detail-row">
                <span class="detail-label">Role:</span>
                <span class="detail-value">${emp.getRole()}</span>
            </div>
        </div>
    </div>
</body>
</html>