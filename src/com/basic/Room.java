package com.basic;

public class Room {
    private int roomNumber;
    private String type;
    private double price;
    private boolean isBooked;

    public Room(int roomNumber, String type, double price) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.isBooked = false;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void book() {
        isBooked = true;
    }

    public void vacate() {
        isBooked = false;
    }

    @Override
    public String toString() {
        return "Room " + roomNumber + " [" + type + "] - $" + price + " - " + (isBooked ? "Booked" : "Available");
    }
}

