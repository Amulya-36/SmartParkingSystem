package com.parking.model;

import java.time.LocalDateTime;

public class Booking {

    private int bookingId;
    private int userId;
    private String slotId;
    private String bookingCode;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private double totalFee;

    public Booking() {}

    public Booking(int userId, String slotId, String bookingCode,
                   LocalDateTime startTime, double totalFee) {
        this.userId = userId;
        this.slotId = slotId;
        this.bookingCode = bookingCode;
        this.startTime = startTime;
        this.totalFee = totalFee;
    }

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getSlotId() { return slotId; }
    public void setSlotId(String slotId) { this.slotId = slotId; }

    public String getBookingCode() { return bookingCode; }
    public void setBookingCode(String bookingCode) { this.bookingCode = bookingCode; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public double getTotalFee() { return totalFee; }
    public void setTotalFee(double totalFee) { this.totalFee = totalFee; }
}