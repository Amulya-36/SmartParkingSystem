package com.parking.controller;

import com.parking.dao.BookingDAO;
import com.parking.dao.ParkingDAO;
import com.parking.model.Booking;
import com.parking.model.ParkingSlot;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("index.jsp");
            return;
        }
        int userId = (int) session.getAttribute("userId");
        ParkingDAO dao = new ParkingDAO();
        List<ParkingSlot> slots = dao.getAllSlots();

        request.setAttribute("slotList", slots);
        String errorMsg = request.getParameter("errorMsg");
        if (errorMsg != null) {
            request.setAttribute("errorMsg", errorMsg);
        }
        BookingDAO bookingDAO = new BookingDAO();
        Booking activeBooking = bookingDAO.getActiveBooking(userId);
        if (activeBooking != null) {
            request.setAttribute("activeBooking", activeBooking.getSlotId());
        }
        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
    }
}