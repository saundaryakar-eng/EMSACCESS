package com.ems.servlets;

import com.ems.dao.EmployeeDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.sql.SQLException;

@WebServlet("/deleteEmployee")
public class DeleteEmployeeServlet extends HttpServlet {
    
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
            boolean success = employeeDAO.deleteEmployee(id);
            
            if (success) {
                request.setAttribute("message", "Employee deleted successfully!");
            } else {
                request.setAttribute("error", "Failed to delete employee");
            }
            
            response.sendRedirect("admin/dashboard.jsp");
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            response.sendRedirect("admin/dashboard.jsp");
        }
    }
}