package com.parking.model;

public class ParkingSlot {

    private String slotId;
    private int status;
    private String slotType;

    public ParkingSlot() {}

    public ParkingSlot(String slotId, int status, String slotType) {
        this.slotId = slotId;
        this.status = status;
        this.slotType = slotType;
    }

    public String getSlotId() { return slotId; }
    public void setSlotId(String slotId) { this.slotId = slotId; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getSlotType() { return slotType; }
    public void setSlotType(String slotType) { this.slotType = slotType; }
}