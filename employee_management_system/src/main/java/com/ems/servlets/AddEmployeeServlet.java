package com.ems.servlets;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;
import com.ems.util.PasswordUtil;
import com.ems.util.EmailUtil;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.sql.SQLException;
import java.math.BigDecimal;

@WebServlet("/addEmployee")
public class AddEmployeeServlet extends HttpServlet {
    
    private EmployeeDAO employeeDAO;
    
    @Override
    public void init() throws ServletException {
        employeeDAO = new EmployeeDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Check if user is admin
        HttpSession session = request.getSession();
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("admin")) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        request.getRequestDispatcher("admin/addEmployee.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("admin")) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        try {
            // Get form data
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String email = request.getParameter("email");
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String department = request.getParameter("department");
            String position = request.getParameter("position");
            String salaryStr = request.getParameter("salary");
            String phone = request.getParameter("phone");
            String address = request.getParameter("address");
            String role = request.getParameter("role");
            
            // Validation
            if (username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                firstName == null || firstName.trim().isEmpty() ||
                lastName == null || lastName.trim().isEmpty()) {
                
                request.setAttribute("error", "All required fields must be filled");
                request.getRequestDispatcher("admin/addEmployee.jsp").forward(request, response);
                return;
            }
            
            // Encrypt password
            String encryptedPassword = PasswordUtil.encryptPassword(password);
            
            // Create employee object
            Employee employee = new Employee();
            employee.setUsername(username);
            employee.setPassword(encryptedPassword);
            employee.setEmail(email);
            employee.setFirstName(firstName);
            employee.setLastName(lastName);
            employee.setDepartment(department);
            employee.setPosition(position);
            employee.setSalary(new BigDecimal(salaryStr));
            employee.setPhone(phone);
            employee.setAddress(address);
            employee.setRole(role);
            employee.setActive(true);
            
            // Handle photo upload
            String photoPath = uploadPhoto(request);
            employee.setPhotoPath(photoPath);
            
            // Add to database
            boolean success = employeeDAO.addEmployee(employee);
            
            if (success) {
                // Send email notification
                EmailUtil.sendRecordCreationNotification(email, employee.getFullName());
                
                request.setAttribute("message", "Employee added successfully!");
                response.sendRedirect("admin/dashboard.jsp");
            } else {
                request.setAttribute("error", "Failed to add employee");
                request.getRequestDispatcher("admin/addEmployee.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.getRequestDispatcher("admin/addEmployee.jsp").forward(request, response);
        }
    }
    
    // Handle photo upload
    private String uploadPhoto(HttpServletRequest request) throws IOException {
        String photoPath = null;
        
        try {
            Part filePart = request.getPart("photo");
            if (filePart != null && filePart.getSize() > 0) {
                String fileName = filePart.getName();
                String[] parts = fileName.split("\\.");
                String extension = parts.length > 1 ? parts[parts.length - 1] : "jpg";
                
                // Generate unique filename
                String uniqueName = "employee_" + System.currentTimeMillis() + "_" + extension;
                photoPath = "images/" + uniqueName;
                
                // Save file
                String uploadDir = getServletContext().getRealPath("") + "/images/";
                java.io.File uploadFile = new java.io.File(uploadDir + uniqueName);
                filePart.write(uploadFile.getPath());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return photoPath;
    }
}