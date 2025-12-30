package com.tsrtc.servlet;

import com.tsrtc.dao.UserDAO;
import com.tsrtc.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username").trim();
        String password = req.getParameter("password").trim();
        String fullName = req.getParameter("fullname").trim();
        String email = req.getParameter("email").trim();

        // Basic validation
        if (username.isEmpty() || password.isEmpty() || fullName.isEmpty() || email.isEmpty()) {
            req.setAttribute("error", "All fields are required!");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        try {
            if (userDAO.existsByUsername(username)) {
                req.setAttribute("error", "Username already taken!");
                req.getRequestDispatcher("register.jsp").forward(req, resp);
                return;
            }

            User user = new User(username, password, email, fullName);
            boolean success = userDAO.registerUser(user);

            if (success) {
                resp.sendRedirect("login.jsp"); // success
            } else {
                req.setAttribute("error", "Registration failed due to DB error!");
                req.getRequestDispatcher("register.jsp").forward(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace(); // prints exact DB error in console
            req.setAttribute("error", "Registration failed: " + e.getMessage());
            req.getRequestDispatcher("register.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("register.jsp").forward(req, resp);
    }
}
