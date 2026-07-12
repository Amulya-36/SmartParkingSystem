package com.parking.dao;

import com.parking.model.DBConnection;
import com.parking.model.ParkingSlot;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ParkingDAO {

    public List<ParkingSlot> getAllSlots() {
        List<ParkingSlot> slots = new ArrayList<>();
        String query = "SELECT * FROM parking_slots";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ParkingSlot slot = new ParkingSlot(
                        rs.getString("slot_id"),
                        rs.getInt("status"),
                        rs.getString("slot_type")
                );
                slots.add(slot);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return slots;
    }
    public boolean hasActiveBooking(int userId) {
        String query = "SELECT COUNT(*) FROM bookings b " +
                "JOIN parking_slots ps ON b.slot_id = ps.slot_id " +
                "WHERE b.user_id = ? AND ps.status = 1 AND b.end_time IS NULL";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}