package com.basic;

import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private String name;
    private List<Room> rooms;

    public Hotel(String name) {
        this.name = name;
        this.rooms = new ArrayList<>();
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public Room findAvailableRoom(String type) {
        for (Room room : rooms) {
            if (!room.isBooked() && room.toString().contains(type)) {
                return room;
            }
        }
        return null;
    }

    public void listRooms() {
        for (Room room : rooms) {
            System.out.println(room);
        }
    }
}

