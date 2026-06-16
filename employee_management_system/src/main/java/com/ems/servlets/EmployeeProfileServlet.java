package com.ems.servlets;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.sql.SQLException;

@WebServlet("/employee/profile")
public class EmployeeProfileServlet extends HttpServlet {
    
    private EmployeeDAO employeeDAO;
    
    @Override
    public void init() throws ServletException {
        employeeDAO = new EmployeeDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        if (session.getAttribute("userId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        int userId = (Integer) session.getAttribute("userId");
        
        try {
            Employee employee = employeeDAO.getEmployeeById(userId);
            
            if (employee != null) {
                request.setAttribute("employee", employee);
                request.getRequestDispatcher("employee/profile.jsp").forward(request, response);
            } else {
                response.sendRedirect("login.jsp");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.getRequestDispatcher("employee/profile.jsp").forward(request, response);
        }
    }
}