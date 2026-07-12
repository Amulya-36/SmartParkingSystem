package com.parking.controller;
import com.parking.dao.BookingDAO;
import com.parking.model.Booking;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        int userId = (int) session.getAttribute("userId");

        BookingDAO dao = new BookingDAO();
        Booking booking = dao.getActiveBooking(userId);

        if (booking == null) {
            response.sendRedirect("DashboardServlet");
            return;
        }

        LocalDateTime startTime = booking.getStartTime();
        LocalDateTime endTime = LocalDateTime.now();

        // Calculate duration
        Duration duration = Duration.between(startTime, endTime);
        long totalMinutes = duration.toMinutes();
        long hours = duration.toHours();
        long minutes = totalMinutes % 60;

        // Base fee already paid at booking
        double baseFee = booking.getTotalFee();
        double overtimeFee = 0.0;

        // Add penalty if stayed more than 2 hours
        if (totalMinutes > 120) {
            long overtimeMinutes = totalMinutes - 120;
            overtimeFee = (overtimeMinutes / 60.0) * 20.0;
        }

        double finalTotal = baseFee + overtimeFee;

        // Save checkout to DB
        boolean success = dao.checkoutBooking(
                booking.getBookingId(),
                booking.getSlotId(),
                endTime,
                finalTotal
        );

        if (success) {
            String formattedStart = startTime.toString().replace("T", " ").substring(0, 19);
            String formattedEnd = endTime.toString().replace("T", " ").substring(0, 19);

            request.setAttribute("checkoutMode", true);
            request.setAttribute("bookingCode", booking.getBookingCode());
            request.setAttribute("slotId", booking.getSlotId());
            request.setAttribute("startTime", formattedStart);
            request.setAttribute("endTime", formattedEnd);
            request.setAttribute("totalHours", hours + "h " + minutes + "m");
            request.setAttribute("baseFee", String.format("%.2f", baseFee));
            request.setAttribute("overtimeFee", String.format("%.2f", overtimeFee));
            request.setAttribute("finalTotal", String.format("%.2f", finalTotal));

            request.getRequestDispatcher("ticket.jsp").forward(request, response);
        } else {
            response.sendRedirect("DashboardServlet");
        }
    }
}