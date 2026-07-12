package com.parking.dao;

import com.parking.model.Booking;
import com.parking.model.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class BookingDAO {

    public boolean insertBooking(Booking booking) {
        String insertBooking = "INSERT INTO bookings (user_id, slot_id, booking_code, start_time, total_fee) VALUES (?, ?, ?, ?, ?)";
        String updateSlot = "UPDATE parking_slots SET status = 1 WHERE slot_id = ?";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement ps1 = conn.prepareStatement(insertBooking);
                 PreparedStatement ps2 = conn.prepareStatement(updateSlot)) {

                ps1.setInt(1, booking.getUserId());
                ps1.setString(2, booking.getSlotId());
                ps1.setString(3, booking.getBookingCode());
                ps1.setObject(4, booking.getStartTime());
                ps1.setDouble(5, booking.getTotalFee());
                ps1.executeUpdate();

                ps2.setString(1, booking.getSlotId());
                ps2.executeUpdate();

                conn.commit();
                return true;

            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
                return false;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Booking getActiveBooking(int userId) {
        String query = "SELECT * FROM bookings b " +
                "JOIN parking_slots ps ON b.slot_id = ps.slot_id " +
                "WHERE b.user_id = ? AND ps.status = 1 AND b.end_time IS NULL";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Booking booking = new Booking();
                booking.setBookingId(rs.getInt("booking_id"));
                booking.setSlotId(rs.getString("slot_id"));
                booking.setBookingCode(rs.getString("booking_code"));
                booking.setStartTime(rs.getObject("start_time", LocalDateTime.class));
                booking.setTotalFee(rs.getDouble("total_fee"));
                return booking;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean checkoutBooking(int bookingId, String slotId,
                                   LocalDateTime endTime, double totalFee) {
        String updateBooking = "UPDATE bookings SET end_time = ?, total_fee = ? WHERE booking_id = ?";
        String updateSlot = "UPDATE parking_slots SET status = 0 WHERE slot_id = ?";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement ps1 = conn.prepareStatement(updateBooking);
                 PreparedStatement ps2 = conn.prepareStatement(updateSlot)) {

                ps1.setObject(1, endTime);
                ps1.setDouble(2, totalFee);
                ps1.setInt(3, bookingId);
                ps1.executeUpdate();

                ps2.setString(1, slotId);
                ps2.executeUpdate();

                conn.commit();
                return true;

            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
                return false;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}