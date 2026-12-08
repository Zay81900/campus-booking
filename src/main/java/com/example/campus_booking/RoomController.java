package com.example.campus_booking;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoomController {

    private final JdbcTemplate jdbc;

    public RoomController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/api/rooms")
    public List<Room> listRooms() {
        return jdbc.query(
            "SELECT id, name, capacity FROM rooms ORDER BY id",
            (row, rowNumber) -> new Room(
                row.getInt("id"),
                row.getString("name"),
                row.getInt("capacity")
            )
        );
    }

    public record Room(int id, String name, int capacity) {}
}
