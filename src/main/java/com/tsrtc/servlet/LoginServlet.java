package com.tsrtc.servlet;

import com.tsrtc.dao.UserDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username").trim();
        String password = req.getParameter("password").trim();

        if(username.isEmpty() || password.isEmpty()) {
            req.setAttribute("error", "All fields are required!");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }

        try {
            boolean success = userDAO.login(username, password);

            if(success) {
                HttpSession session = req.getSession();
                session.setAttribute("username", username);
                resp.sendRedirect("dashboard.jsp"); // Redirect to dashboard/home page
            } else {
                req.setAttribute("error", "Invalid username or password!");
                req.getRequestDispatcher("login.jsp").forward(req, resp);
            }
        } catch(Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Login failed: " + e.getMessage());
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }
}
