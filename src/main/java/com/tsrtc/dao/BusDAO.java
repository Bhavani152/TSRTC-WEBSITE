package com.tsrtc.dao;

import com.tsrtc.model.Bus;
import com.tsrtc.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BusDAO {

    public List<Bus> searchBuses(String source, String destination) {
        List<Bus> buses = new ArrayList<>();
        String sql = "SELECT * FROM buses WHERE source=? AND destination=? AND available_seats>0";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, source.trim());
            ps.setString(2, destination.trim());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Bus bus = new Bus();
                bus.setId(rs.getInt("id"));
                bus.setName(rs.getString("name"));
                bus.setSource(rs.getString("source"));
                bus.setDestination(rs.getString("destination"));
                bus.setDepartureTime(rs.getString("departure_time"));
                bus.setArrivalTime(rs.getString("arrival_time"));
                bus.setTotalSeats(rs.getInt("total_seats"));
                bus.setAvailableSeats(rs.getInt("available_seats"));
                bus.setFare(rs.getDouble("fare"));
                buses.add(bus);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return buses;
    }
}
