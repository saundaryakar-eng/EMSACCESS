<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.ems.model.Employee" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard - Employee Management System</title>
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
            padding: 8px 16px;
            border-radius: 5px;
        }
        .navbar a:hover { background: #5568d3; }
        .container { max-width: 1200px; margin: 30px auto; padding: 0 20px; }
        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 30px;
        }
        .header h2 { color: #333; }
        .add-btn {
            background: #667eea;
            color: white;
            padding: 12px 24px;
            text-decoration: none;
            border-radius: 5px;
            font-weight: bold;
        }
        .add-btn:hover { background: #5568d3; }
        .table-container {
            background: white;
            rounded: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            overflow: hidden;
        }
        table {
            width: 100%;
            border-collapse: collapse;
        }
        th {
            background: #667eea;
            color: white;
            padding: 15px;
            text-align: left;
            cursor: pointer;
        }
        th:hover { background: #5568d3; }
        td {
            padding: 15px;
            border-bottom: 1px solid #eee;
        }
        tr:hover { background: #f9f9f9; }
        .actions { display: flex; gap: 10px; }
        .edit-btn {
            background: #3498db;
            color: white;
            padding: 6px 12px;
            text-decoration: none;
            border-radius: 3px;
        }
        .delete-btn {
            background: #e74c3c;
            color: white;
            padding: 6px 12px;
            text-decoration: none;
            border-radius: 3px;
        }
        .pagination {
            display: flex;
            justify-content: center;
            align-items: center;
            gap: 15px;
            padding: 20px;
            background: #f9f9f9;
        }
        .pagination a {
            padding: 8px 16px;
            background: #667eea;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
        .pagination a:hover { background: #5568d3; }
        .pagination .active {
            background: #5568d3;
            padding: 8px 16px;
            border-radius: 5px;
        }
        .sort-icon { font-size: 12px; margin-left: 5px; }
    </style>
</head>
<body>
    <div class="navbar">
        <h1>👔 Admin Dashboard</h1>
        <div>
            <span>Welcome, ${userName}</span>
            <a href="addEmployee">Add Employee</a>
            <a href="../logout">Logout</a>
        </div>
    </div>
    
    <div class="container">
        <div class="header">
            <h2>Employee Records (Total: ${totalCount})</h2>
            <a href="addEmployee" class="add-btn">➕ Add New Employee</a>
        </div>
        
        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th><a href="?sortBy=id&sortOrder=${sortOrder == 'asc' ? 'desc' : 'asc'}">ID <span class="sort-icon">▶</span></a></th>
                        <th><a href="?sortBy=name&sortOrder=${sortOrder == 'asc' ? 'desc' : 'asc'}">Name <span class="sort-icon">▶</span></a></th>
                        <th><a href="?sortBy=department&sortOrder=${sortOrder == 'asc' ? 'desc' : 'asc'}">Department <span class="sort-icon">▶</span></a></th>
                        <th><a href="?sortBy=position&sortOrder=${sortOrder == 'asc' ? 'desc' : 'asc'}">Position <span class="sort-icon">▶</span></a></th>
                        <th><a href="?sortBy=salary&sortOrder=${sortOrder == 'asc' ? 'desc' : 'asc'}">Salary <span class="sort-icon">▶</span></a></th>
                        <th>Email</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% List<Employee> employees = (List<Employee>) request.getAttribute("employees");
                       for (Employee emp : employees) { %>
                        <tr>
                            <td>${emp.getId()}</td>
                            <td>${emp.getFullName()}</td>
                            <td>${emp.getDepartment()}</td>
                            <td>${emp.getPosition()}</td>
                            <td>$${emp.getSalary()}</td>
                            <td>${emp.getEmail()}</td>
                            <td class="actions">
                                <a href="../updateEmployee?id=${emp.getId()}" class="edit-btn">Edit</a>
                                <a href="../deleteEmployee?id=${emp.getId()}" class="delete-btn" onclick="return confirm('Delete this employee?')">Delete</a>
                            </td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
            
            <% int currentPage = (Integer) request.getAttribute("currentPage");
               int totalPages = (Integer) request.getAttribute("totalPages"); %>
            
            <div class="pagination">
                <% if (currentPage > 1) { %>
                    <a href="?page=1&sortBy=${sortBy}&sortOrder=${sortOrder}">First</a>
                    <a href="?page=${currentPage - 1}&sortBy=${sortBy}&sortOrder=${sortOrder}">Previous</a>
                <% } %>
                
                <% for (int i = 1; i <= totalPages; i++) { %>
                    <% if (i == currentPage) { %>
                        <span class="active">${i}</span>
                    <% } else { %>
                        <a href="?page=${i}&sortBy=${sortBy}&sortOrder=${sortOrder}">${i}</a>
                    <% } %>
                <% } %>
                
                <% if (currentPage < totalPages) { %>
                    <a href="?page=${currentPage + 1}&sortBy=${sortBy}&sortOrder=${sortOrder}">Next</a>
                    <a href="?page=${totalPages}&sortBy=${sortBy}&sortOrder=${sortOrder}">Last</a>
                <% } %>
            </div>
        </div>
    </div>
</body>
</html>