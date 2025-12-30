package com.basic;

public class Booking {
    private Guest guest;
    private Room room;

    public Booking(Guest guest, Room room) {
        this.guest = guest;
        this.room = room;
    }

    public void confirmBooking() {
        if (!room.isBooked()) {
            room.book();
            System.out.println("Booking confirmed for " + guest.getName() + " in Room " + room.getRoomNumber());
        } else {
            System.out.println("Room already booked!");
        }
    }

    public void cancelBooking() {
        room.vacate();
        System.out.println("Booking cancelled for Room " + room.getRoomNumber());
    }
}

