package com.basic;

public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel("Sunrise Hotel");

        // Add Rooms
        hotel.addRoom(new Room(101, "Single", 100.0));
        hotel.addRoom(new Room(102, "Double", 150.0));
        hotel.addRoom(new Room(103, "Suite", 250.0));

        // Show all rooms
        System.out.println("All rooms:");
        hotel.listRooms();

        // Guest
        Guest guest = new Guest("Alice", "9876543210");

        // Booking
        Room availableRoom = hotel.findAvailableRoom("Double");
        if (availableRoom != null) {
            Booking booking = new Booking(guest, availableRoom);
            booking.confirmBooking();
        }

        // Show updated room status
        System.out.println("\nUpdated room status:");
        hotel.listRooms();
    }
}

