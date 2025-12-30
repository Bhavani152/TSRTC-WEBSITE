package com.tsrtc.servlet;

import com.tsrtc.dao.BookingDAO;
import com.tsrtc.model.Booking;
import com.tsrtc.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Date;

@WebServlet("/bookBus")
public class BookBusServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private BookingDAO bookingDAO = new BookingDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("currentUser");

        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        int busId = Integer.parseInt(req.getParameter("busId"));
        int seats = Integer.parseInt(req.getParameter("seats"));

        Booking booking = new Booking();
        booking.setUserId(user.getId());
        booking.setBusId(busId);
        booking.setSeatsBooked(seats);
        booking.setBookingDate(new Date());

        boolean success = bookingDAO.bookTicket(booking);

        if (success) {
            resp.getWriter().println("Booking Successful!");
        } else {
            resp.getWriter().println("Booking Failed!");
        }
    }
}
