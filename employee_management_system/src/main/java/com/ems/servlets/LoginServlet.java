package com.ems.servlets;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;
import com.ems.util.PasswordUtil;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    private EmployeeDAO employeeDAO;
    
    @Override
    public void init() throws ServletException {
        employeeDAO = new EmployeeDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        try {
            // Authenticate user
            Employee employee = employeeDAO.getEmployeeByUsername(username);
            
            if (employee != null && PasswordUtil.verifyPassword(password, employee.getPassword())) {
                // Create session
                HttpSession session = request.getSession();
                session.setAttribute("userId", employee.getId());
                session.setAttribute("username", employee.getUsername());
                session.setAttribute("userRole", employee.getRole());
                session.setAttribute("userName", employee.getFullName());
                session.setMaxInactiveInterval(30 * 60); // 30 minutes
                
                // Redirect based on role
                if (employee.getRole().equals("admin")) {
                    response.sendRedirect("admin/dashboard.jsp");
                } else {
                    response.sendRedirect("employee/profile.jsp");
                }
            } else {
                request.setAttribute("error", "Invalid username or password");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error occurred");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}