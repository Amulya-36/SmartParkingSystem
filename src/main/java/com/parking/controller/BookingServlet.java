package com.parking.controller;
import com.parking.dao.BookingDAO;
import com.parking.dao.ParkingDAO;
import com.parking.model.Booking;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

@WebServlet("/BookingServlet")
public class BookingServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        String slotId = request.getParameter("slotId");
        int userId = (int) session.getAttribute("userId");
        String vehicleType = (String) session.getAttribute("vehicleType");

        // Smart Pricing Logic
        double baseRate = 40.0;
        double finalFee;

        if (vehicleType.equals("Electric")) {
            finalFee = baseRate * 0.5;  // 50% discount
        } else if (vehicleType.equals("Diesel")) {
            finalFee = baseRate * 1.25; // 25% premium
        } else {
            finalFee = baseRate;        // standard rate
        }
// Check if user already has active booking
        ParkingDAO parkingDAO = new ParkingDAO();
        if (parkingDAO.hasActiveBooking(userId)) {
            request.setAttribute("errorMsg", "You already have an active booking. Please checkout first.");
            request.getRequestDispatcher("DashboardServlet").forward(request, response);
            return;
        }
        // Generate 6-digit booking code
        String bookingCode = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        // Create booking object
        Booking booking = new Booking(
                userId,
                slotId,
                bookingCode,
                LocalDateTime.now(),
                finalFee
        );

        // Save to DB
        BookingDAO dao = new BookingDAO();
        boolean success = dao.insertBooking(booking);

        if (success) {
            request.setAttribute("bookingCode", bookingCode);
            request.setAttribute("slotId", slotId);
            request.setAttribute("finalFee", String.format("%.2f", finalFee));
            request.setAttribute("vehicleType", vehicleType);
            String formattedTime = LocalDateTime.now().toString().replace("T", " ").substring(0, 19);
            request.setAttribute("startTime", formattedTime);
            request.getRequestDispatcher("ticket.jsp").forward(request, response);
        } else {
            response.sendRedirect("DashboardServlet?error=booking_failed");
        }
    }
}