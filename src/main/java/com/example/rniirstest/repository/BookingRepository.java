package com.example.rniirstest.repository;

import com.example.rniirstest.dto.BookingCreateRequest;
import com.example.rniirstest.dto.BookingDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Repository
public class BookingRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public BookingRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<BookingDto> BOOKING_DTO_ROW_MAPPER = (rs, rowNum) -> {
        BookingDto dto = new BookingDto();
        dto.setId((UUID) rs.getObject("id"));
        dto.setStartTime(rs.getTimestamp("start_time").toLocalDateTime());
        Timestamp endTs = rs.getTimestamp("end_time");
        dto.setEndTime(endTs != null ? endTs.toLocalDateTime() : null);
        dto.setIsPaid(rs.getBoolean("is_paid"));
        dto.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

        BookingDto.CarDto car = new BookingDto.CarDto();
        car.setNumberPlate(rs.getString("number_plate"));
        car.setModel(rs.getString("model"));
        car.setColor(rs.getString("color"));

        BookingDto.OwnerDto owner = new BookingDto.OwnerDto();
        owner.setFullName(rs.getString("full_name"));
        car.setOwner(owner);

        BookingDto.SpotDto spot = new BookingDto.SpotDto();
        spot.setNumber(rs.getString("number"));

        dto.setCar(car);
        dto.setSpot(spot);

        return dto;
    };

    public List<BookingDto> findAllWithDetails() {
        String sql = """
        SELECT
            b.id,
            b.start_time,
            b.end_time,
            b.is_paid,
            b.created_at,
            c.number_plate,
            c.model,
            c.color,
            o.full_name,
            s.Number
        FROM bookings b
        JOIN cars c ON b.car_id = c.id
        JOIN owners o ON c.owner_id = o.id
        JOIN parking_spots s ON b.spot_id = s.id
        """;
        return jdbcTemplate.query(sql, BOOKING_DTO_ROW_MAPPER);
    }

    public BookingDto findById(UUID id) {
        String sql = """
        SELECT 
            b.id, 
            b.start_time, 
            b.end_time, 
            b.is_paid, 
            b.created_at,
            c.id as car_id, 
            c.number_plate, 
            c.model, 
            c.color,
            o.id as owner_id, 
            o.full_name ,
            ps.id as spot_id, 
            ps.number, 
            ps.is_occupied
        FROM bookings b
        JOIN cars c ON b.car_id = c.id
        LEFT JOIN owners o ON c.owner_id = o.id
        JOIN parking_spots ps ON b.spot_id = ps.id
        WHERE b.id = ?
        """;

        try {
            return jdbcTemplate.queryForObject(sql, BOOKING_DTO_ROW_MAPPER, id);
        } catch (EmptyResultDataAccessException e) {
            throw new RuntimeException("Бронь с ID " + id + " не найдена", e);
        }
    }

    public BookingDto save(BookingDto bookingDto) {

        UUID bookingId = bookingDto.getId() != null ?
                bookingDto.getId() : UUID.randomUUID();

        LocalDateTime createdAt = bookingDto.getCreatedAt() != null ?
                bookingDto.getCreatedAt() : LocalDateTime.now();
        Boolean isPaid = bookingDto.getIsPaid() != null ? bookingDto.getIsPaid() : false;

        String insertSql = """
            INSERT INTO bookings (id, car_id, spot_id, start_time, end_time, is_paid, created_at)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        // 7. Выполняем вставку с явным указанием типов
        int rowsAffected = jdbcTemplate.update(new PreparedStatementCreator() {
            @Override
            public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
                PreparedStatement ps = con.prepareStatement(insertSql);

                // Явно указываем типы для PostgreSQL
                ps.setObject(1, bookingId, Types.OTHER); // UUID
                ps.setObject(2, bookingDto.getCar().getId(), Types.OTHER); // UUID
                ps.setObject(3, bookingDto.getSpot().getId(), Types.OTHER); // UUID

                // Даты
                ps.setTimestamp(4, Timestamp.valueOf(bookingDto.getStartTime()));

                if (bookingDto.getEndTime() != null) {
                    ps.setTimestamp(5, Timestamp.valueOf(bookingDto.getEndTime()));
                } else {
                    ps.setNull(5, Types.TIMESTAMP);
                }

                // Boolean и дата создания
                ps.setBoolean(6, isPaid);
                ps.setTimestamp(7, Timestamp.valueOf(createdAt));

                return ps;
            }
        });

        if (rowsAffected == 0) {
            throw new RuntimeException("Не удалось создать бронирование");
        }

        String updateSpotSql = "UPDATE parking_spots SET is_occupied = true WHERE id = ?";
        jdbcTemplate.update(updateSpotSql, bookingDto.getSpot().getId());

        return findById(bookingId);
    }

    public BookingCreateRequest saveRequest(BookingCreateRequest request) {
        UUID bookingId = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();

        Integer carExists = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM cars WHERE id = ?",
                Integer.class,
                request.getCarId()
        );

        if (carExists == null || carExists == 0) {
            throw new RuntimeException("Автомобиль не найден: " + request.getCarId());
        }

        Integer spotExists = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM parking_spots WHERE id = ? AND is_occupied = false",
                Integer.class,
                request.getSpotId()
        );

        if (spotExists == null || spotExists == 0) {
            throw new RuntimeException("Место не найдено или уже занято: " + request.getSpotId());
        }

        String insertSql = """
            INSERT INTO bookings (id, car_id, spot_id, start_time, end_time, is_paid, created_at)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        jdbcTemplate.update(
                insertSql,
                bookingId,
                request.getCarId(),
                request.getSpotId(),
                Timestamp.valueOf(request.getStartTime()),
                request.getEndTime() != null ? Timestamp.valueOf(request.getEndTime()) : null,
                request.getIsPaid() != null ? request.getIsPaid() : false,
                Timestamp.valueOf(now)
        );

        jdbcTemplate.update(
                "UPDATE parking_spots SET is_occupied = true WHERE id = ?",
                request.getSpotId()
        );

        return request;

    }

    public void deleteById(UUID bookingId) {
        String findSpotSql = "SELECT spot_id FROM bookings WHERE id = ?";
        UUID spotId = jdbcTemplate.queryForObject(findSpotSql, UUID.class, bookingId);

        String deleteSql = "DELETE FROM bookings WHERE id = ?";
        jdbcTemplate.update(deleteSql, bookingId);

        if (spotId != null) {
            String freeSpotSql = "UPDATE parking_spots SET is_occupied = false WHERE id = ?";
            jdbcTemplate.update(freeSpotSql, spotId);
        }
    }

    public BookingDto releaseSpot(UUID bookingId) {
        LocalDateTime now = LocalDateTime.now();

        try {
            String getBookingSql = """
            SELECT b.spot_id, ps.is_occupied 
            FROM bookings b
            JOIN parking_spots ps ON b.spot_id = ps.id
            WHERE b.id = ?
            """;

            Map<String, Object> bookingInfo = jdbcTemplate.queryForMap(getBookingSql, bookingId);
            UUID spotId = (UUID) bookingInfo.get("spot_id");
            boolean isOccupied = (Boolean) bookingInfo.get("is_occupied");

            String updateBookingSql = """
            UPDATE bookings 
            SET end_time = ? 
            WHERE id = ? AND end_time IS NULL
            """;

            int updatedRows = jdbcTemplate.update(
                    updateBookingSql,
                    Timestamp.valueOf(now),
                    bookingId
            );

            if (updatedRows == 0) {
                throw new RuntimeException("Бронь не найдена или уже завершена");
            }

            if (isOccupied && spotId != null) {
                String freeSpotSql = "UPDATE parking_spots SET is_occupied = false WHERE id = ?";
                jdbcTemplate.update(freeSpotSql, spotId);
                System.out.println("Место " + spotId + " освобождено");
            }

            return findById(bookingId);

        } catch (EmptyResultDataAccessException e) {
            throw new RuntimeException("Бронь с ID " + bookingId + " не найдена", e);
        }
    }

    public void markAsPaid(UUID id) {
        jdbcTemplate.update("UPDATE bookings SET is_paid = true WHERE id = ?", id);
    }

    public List<BookingDto> findBookingsByCarNumberPlate(String carNumberPlate) {
        String sql = """
        SELECT
            b.id,
            b.start_time,
            b.end_time,
            b.is_paid,
            b.created_at,
            c.number_plate,
            c.model,
            c.color,
            o.full_name AS owner_full_name,
            s.number
        FROM bookings b
        JOIN cars c ON b.car_id = c.id
        JOIN owners o ON c.owner_id = o.id
        JOIN parking_spots s ON b.spot_id = s.id
        WHERE c.number_plate = ?
        """;
        return jdbcTemplate.query(sql, BOOKING_DTO_ROW_MAPPER, carNumberPlate);
    }

    public List<BookingDto> findBookingsByOwnerFullName(String ownerFullName) {
        String sql = """
        SELECT
            b.id, b.start_time, b.end_time, b.is_paid, b.created_at,
            c.number_plate, c.model, c.color,
            o.full_name AS owner_full_name,
            s.number
        FROM bookings b
        JOIN cars c ON b.car_id = c.id
        JOIN owners o ON c.owner_id = o.id
        JOIN parking_spots s ON b.spot_id = s.id
        WHERE o.full_name = ?
        """;
        return jdbcTemplate.query(sql, BOOKING_DTO_ROW_MAPPER, ownerFullName);
    }
}