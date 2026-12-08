package com.example.campus_booking;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoomController {

    @GetMapping("/api/rooms")
    public List<Room> listRooms() {
        return List.of(
            new Room(1, "Library Study Room A", 4),
            new Room(2, "Engineering Lab B", 12)
        );
    }

    public record Room(int id, String name, int capacity) {}
}
