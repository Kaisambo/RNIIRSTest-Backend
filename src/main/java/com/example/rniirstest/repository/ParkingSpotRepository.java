package com.example.rniirstest.repository;

import com.example.rniirstest.model.ParkingSpot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class ParkingSpotRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public ParkingSpotRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<ParkingSpot> SPOT_ROW_MAPPER = (rs, rowNum) -> {
        ParkingSpot spot = new ParkingSpot();
        spot.setId((UUID) rs.getObject("id"));
        spot.setNumber(rs.getString("number"));
        spot.setIsOccupied(rs.getBoolean("is_occupied"));
        spot.setCurrentBookingId(rs.getObject("current_booking_id") != null ?
                (UUID) rs.getObject("current_booking_id") : null);
        return spot;
    };

    public List<ParkingSpot> findAll() {
        return jdbcTemplate.query(
                "SELECT id, number as number, is_occupied, current_booking_id FROM parking_spots",
                SPOT_ROW_MAPPER
        );
    }

    public ParkingSpot findById(UUID id) {
        return jdbcTemplate.queryForObject("SELECT * FROM parking_spots WHERE id = ?", SPOT_ROW_MAPPER, id);
    }

    public ParkingSpot save(ParkingSpot spot) {
        if (spot.getId() == null) {
            spot.setId(UUID.randomUUID());
        }
        jdbcTemplate.update(
                "INSERT INTO parking_spots (id, number, is_occupied, current_booking_id) " +
                        "VALUES (?, ?, ?, ?) " +
                        "ON CONFLICT (id) DO UPDATE SET " +
                        "spot_number = EXCLUDED.spot_number, " +
                        "is_occupied = EXCLUDED.is_occupied, " +
                        "current_booking_id = EXCLUDED.current_booking_id",
                spot.getId(),
                spot.getNumber(),
                spot.getIsOccupied(),
                spot.getCurrentBookingId()
        );
        return spot;
    }

    public void deleteById(UUID id) {
        jdbcTemplate.update("DELETE FROM parking_spots WHERE id = ?", id);
    }

    public List<ParkingSpot> findAvailableSpots() {
        return jdbcTemplate.query(
                "SELECT * FROM parking_spots WHERE is_occupied = false",
                SPOT_ROW_MAPPER
        );
    }
}