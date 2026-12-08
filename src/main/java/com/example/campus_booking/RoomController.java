package com.example.campus_booking;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoomController {

    @GetMapping("/")
    public String home() {
        return "Campus Booking API is running. Visit /api/rooms";
    }

    @GetMapping("/api/rooms")
    public List<Room> listRooms() {
        return List.of(
            new Room(1, "Library Study Room A", 4),
            new Room(2, "Engineering Lab B", 12),
            new Room(3, "Science Lecture Hall C", 50)
        );
    }

    public record Room(int id, String name, int capacity) {}
}
