package com.ems.dao;

import com.ems.model.Employee;
import com.ems.util.DatabaseConnection;
import java.sql.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
    
    // Create - Add new employee
    public boolean addEmployee(Employee employee) throws SQLException {
        String sql = "INSERT INTO employees (username, password, email, first_name, last_name, " +
                     "department, position, salary, phone, address, role, is_active) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, employee.getUsername());
            pstmt.setString(2, employee.getPassword());
            pstmt.setString(3, employee.getEmail());
            pstmt.setString(4, employee.getFirstName());
            pstmt.setString(5, employee.getLastName());
            pstmt.setString(6, employee.getDepartment());
            pstmt.setString(7, employee.getPosition());
            pstmt.setBigDecimal(8, employee.getSalary());
            pstmt.setString(9, employee.getPhone());
            pstmt.setString(10, employee.getAddress());
            pstmt.setString(11, employee.getRole());
            pstmt.setBoolean(12, employee.isActive());
            
            int rows = pstmt.executeUpdate();
            return rows > 0;
        }
    }
    
    // Read - Get employee by ID
    public Employee getEmployeeById(int id) throws SQLException {
        String sql = "SELECT * FROM employees WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractEmployeeFromResultSet(rs);
            }
        }
        return null;
    }
    
    // Read - Get employee by username
    public Employee getEmployeeByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM employees WHERE username = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractEmployeeFromResultSet(rs);
            }
        }
        return null;
    }
    
    // Read - Get all employees with pagination and sorting
    public List<Employee> getAllEmployees(int page, int pageSize, String sortBy, String sortOrder) throws SQLException {
        String sortColumn = getSortColumn(sortBy);
        String sortDirection = sortOrder.equalsIgnoreCase("asc") ? "ASC" : "DESC";
        
        String sql = "SELECT * FROM employees WHERE is_active = TRUE ORDER BY " + 
                     sortColumn + " " + sortDirection + 
                     " LIMIT ? OFFSET ?";
        
        List<Employee> employees = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, pageSize);
            pstmt.setInt(2, (page - 1) * pageSize);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                employees.add(extractEmployeeFromResultSet(rs));
            }
        }
        
        return employees;
    }
    
    // Get total count for pagination
    public int getTotalCount() throws SQLException {
        String sql = "SELECT COUNT(*) FROM employees WHERE is_active = TRUE";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
    
    // Update - Modify employee details
    public boolean updateEmployee(Employee employee) throws SQLException {
        String sql = "UPDATE employees SET username = ?, email = ?, first_name = ?, last_name = ?, " +
                     "department = ?, position = ?, salary = ?, phone = ?, address = ?, " +
                     "photo_path = ?, role = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, employee.getUsername());
            pstmt.setString(2, employee.getEmail());
            pstmt.setString(3, employee.getFirstName());
            pstmt.setString(4, employee.getLastName());
            pstmt.setString(5, employee.getDepartment());
            pstmt.setString(6, employee.getPosition());
            pstmt.setBigDecimal(7, employee.getSalary());
            pstmt.setString(8, employee.getPhone());
            pstmt.setString(9, employee.getAddress());
            pstmt.setString(10, employee.getPhotoPath());
            pstmt.setString(11, employee.getRole());
            pstmt.setInt(12, employee.getId());
            
            int rows = pstmt.executeUpdate();
            return rows > 0;
        }
    }
    
    // Delete - Remove employee (soft delete)
    public boolean deleteEmployee(int id) throws SQLException {
        String sql = "UPDATE employees SET is_active = FALSE WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        }
    }
    
    // Search employees by department
    public List<Employee> searchByDepartment(String department) throws SQLException {
        String sql = "SELECT * FROM employees WHERE department = ? AND is_active = TRUE";
        
        List<Employee> employees = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, department);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                employees.add(extractEmployeeFromResultSet(rs));
            }
        }
        
        return employees;
    }
    
    // Helper method to extract Employee from ResultSet
    private Employee extractEmployeeFromResultSet(ResultSet rs) throws SQLException {
        Employee employee = new Employee();
        employee.setId(rs.getInt("id"));
        employee.setUsername(rs.getString("username"));
        employee.setPassword(rs.getString("password"));
        employee.setEmail(rs.getString("email"));
        employee.setFirstName(rs.getString("first_name"));
        employee.setLastName(rs.getString("last_name"));
        employee.setDepartment(rs.getString("department"));
        employee.setPosition(rs.getString("position"));
        employee.setSalary(rs.getBigDecimal("salary"));
        employee.setPhone(rs.getString("phone"));
        employee.setAddress(rs.getString("address"));
        employee.setPhotoPath(rs.getString("photo_path"));
        employee.setRole(rs.getString("role"));
        employee.setCreatedAt(rs.getTimestamp("created_at"));
        employee.setUpdatedAt(rs.getTimestamp("updated_at"));
        employee.setActive(rs.getBoolean("is_active"));
        return employee;
    }
    
    // Helper method to get sort column
    private String getSortColumn(String sortBy) {
        switch (sortBy) {
            case "name": return "first_name, last_name";
            case "department": return "department";
            case "salary": return "salary";
            case "position": return "position";
            default: return "id";
        }
    }
}