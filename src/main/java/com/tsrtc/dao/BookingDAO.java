package com.tsrtc.dao;

import com.tsrtc.model.Booking;
import com.tsrtc.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    // Existing bookTicket() method remains

    // Get all bookings for a user
    public List<Booking> getBookingsByUser(int userId) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT b.*, bus.name, bus.source, bus.destination, bus.departure_time, bus.arrival_time, bus.fare " +
                     "FROM bookings b JOIN buses bus ON b.bus_id = bus.id WHERE b.user_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Booking booking = new Booking();
                booking.setId(rs.getInt("id"));
                booking.setUserId(rs.getInt("user_id"));
                booking.setBusId(rs.getInt("bus_id"));
                booking.setSeatsBooked(rs.getInt("seats_booked"));
                booking.setBookingDate(rs.getDate("booking_date"));
                // Extra info from bus table
                booking.setBusName(rs.getString("name")); // add this field in Booking model
                booking.setSource(rs.getString("source"));
                booking.setDestination(rs.getString("destination"));
                booking.setDepartureTime(rs.getString("departure_time"));
                booking.setArrivalTime(rs.getString("arrival_time"));
                booking.setFare(rs.getDouble("fare"));

                bookings.add(booking);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookings;
    }

	public boolean bookTicket(Booking booking) {
		// TODO Auto-generated method stub
		return false;
	}
}
