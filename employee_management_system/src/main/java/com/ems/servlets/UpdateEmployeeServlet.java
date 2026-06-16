package com.ems.servlets;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;
import com.ems.util.EmailUtil;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.sql.SQLException;
import java.math.BigDecimal;

@WebServlet("/updateEmployee")
public class UpdateEmployeeServlet extends HttpServlet {
    
    private EmployeeDAO employeeDAO;
    
    @Override
    public void init() throws ServletException {
        employeeDAO = new EmployeeDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        if (session.getAttribute("userRole") == null || !session.getAttribute("userRole").equals("admin")) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        int id = Integer.parseInt(request.getParameter("id"));
        
        try {
            Employee employee = employeeDAO.getEmployeeById(id);
            if (employee != null) {
                request.setAttribute("employee", employee);
                request.getRequestDispatcher("admin/updateEmployee.jsp").forward(request, response);
            } else {
                response.sendRedirect("admin/dashboard.jsp");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("admin/dashboard.jsp");
        }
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
            int id = Integer.parseInt(request.getParameter("id"));
            Employee existingEmployee = employeeDAO.getEmployeeById(id);
            
            if (existingEmployee == null) {
                request.setAttribute("error", "Employee not found");
                request.getRequestDispatcher("admin/updateEmployee.jsp").forward(request, response);
                return;
            }
            
            // Update fields
            existingEmployee.setUsername(request.getParameter("username"));
            existingEmployee.setEmail(request.getParameter("email"));
            existingEmployee.setFirstName(request.getParameter("firstName"));
            existingEmployee.setLastName(request.getParameter("lastName"));
            existingEmployee.setDepartment(request.getParameter("department"));
            existingEmployee.setPosition(request.getParameter("position"));
            existingEmployee.setSalary(new BigDecimal(request.getParameter("salary")));
            existingEmployee.setPhone(request.getParameter("phone"));
            existingEmployee.setAddress(request.getParameter("address"));
            existingEmployee.setRole(request.getParameter("role"));
            
            // Handle photo upload
            String photoPath = uploadPhoto(request);
            if (photoPath != null) {
                existingEmployee.setPhotoPath(photoPath);
            }
            
            // Update database
            boolean success = employeeDAO.updateEmployee(existingEmployee);
            
            if (success) {
                // Send email notification
                String updatedFields = "Department, Position, Salary";
                EmailUtil.sendRecordUpdateNotification(
                    existingEmployee.getEmail(), 
                    existingEmployee.getFullName(),
                    updatedFields
                );
                
                request.setAttribute("message", "Employee updated successfully!");
                response.sendRedirect("admin/dashboard.jsp");
            } else {
                request.setAttribute("error", "Failed to update employee");
                request.getRequestDispatcher("admin/updateEmployee.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.getRequestDispatcher("admin/updateEmployee.jsp").forward(request, response);
        }
    }
    
    private String uploadPhoto(HttpServletRequest request) throws IOException {
        String photoPath = null;
        
        try {
            Part filePart = request.getPart("photo");
            if (filePart != null && filePart.getSize() > 0) {
                String fileName = filePart.getName();
                String[] parts = fileName.split("\\.");
                String extension = parts.length > 1 ? parts[parts.length - 1] : "jpg";
                
                String uniqueName = "employee_" + System.currentTimeMillis() + "_" + extension;
                photoPath = "images/" + uniqueName;
                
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