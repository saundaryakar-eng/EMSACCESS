package com.ems.servlets;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {
    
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
        
        // Pagination parameters
        int page = Integer.parseInt(request.getParameter("page") != null ? 
                                   request.getParameter("page") : "1");
        int pageSize = 10;
        
        // Sorting parameters
        String sortBy = request.getParameter("sortBy") != null ? 
                       request.getParameter("sortBy") : "id";
        String sortOrder = request.getParameter("sortOrder") != null ? 
                          request.getParameter("sortOrder") : "asc";
        
        try {
            // Get employees with pagination and sorting
            List<Employee> employees = employeeDAO.getAllEmployees(page, pageSize, sortBy, sortOrder);
            int totalCount = employeeDAO.getTotalCount();
            int totalPages = (totalCount + pageSize - 1) / pageSize;
            
            // Set attributes
            request.setAttribute("employees", employees);
            request.setAttribute("currentPage", page);
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("totalCount", totalCount);
            request.setAttribute("sortBy", sortBy);
            request.setAttribute("sortOrder", sortOrder);
            
            request.getRequestDispatcher("admin/dashboard.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.dispatchEvent(new RequestDispatcher("admin/dashboard.jsp").forward(request, response));
        }
    }
}