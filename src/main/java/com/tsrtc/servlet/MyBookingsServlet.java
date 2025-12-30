package com.tsrtc.servlet;

import com.tsrtc.dao.BookingDAO;
import com.tsrtc.model.Booking;
import com.tsrtc.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/myBookings")
public class MyBookingsServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private BookingDAO bookingDAO = new BookingDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("currentUser");

        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        List<Booking> bookings = bookingDAO.getBookingsByUser(user.getId());
        req.setAttribute("bookings", bookings);
        req.getRequestDispatcher("myBookings.jsp").forward(req, resp);
    }
}
