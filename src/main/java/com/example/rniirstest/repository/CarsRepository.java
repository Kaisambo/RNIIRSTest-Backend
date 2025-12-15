package com.example.rniirstest.repository;

import com.example.rniirstest.model.Car;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class CarsRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public CarsRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<Car> CAR_ROW_MAPPER = (rs, rowNum) -> {
        Car car = new Car();
        car.setId((UUID) rs.getObject("id"));
        car.setNumberPlate(rs.getString("number_plate"));
        car.setModel(rs.getString("model"));
        car.setColor(rs.getString("color"));
        car.setOwnerId((UUID) rs.getObject("owner_id"));
        return car;
    };

    public List<Car> findAll() {
        String sql = "SELECT * FROM cars";
        return jdbcTemplate.query(sql, CAR_ROW_MAPPER);
    }

    public Car findById(UUID id) {
        return jdbcTemplate.queryForObject("SELECT * FROM cars WHERE id = ?", CAR_ROW_MAPPER, id);
    }

    public Car save(Car car) {
        car.setId(UUID.randomUUID());

        jdbcTemplate.update(
                "INSERT INTO cars (id, number_plate, model, color, owner_id) " +
                        "VALUES (?, ?, ?, ?, ?::uuid) " +
                        "ON CONFLICT (id) DO UPDATE SET " +
                        "number_plate = EXCLUDED.number_plate, " +
                        "model = EXCLUDED.model, " +
                        "color = EXCLUDED.color, " +
                        "owner_id = EXCLUDED.owner_id",
                car.getId(),
                car.getNumberPlate(),
                car.getModel(),
                car.getColor(),
                car.getOwnerId()
        );
        return car;
    }

    public void deleteById(UUID id) {
        jdbcTemplate.update("DELETE FROM cars WHERE id = ?", id);
    }

    public List<Car> findByNumberPlate(String numberPlate) {
        return jdbcTemplate.query(
                "SELECT * FROM cars WHERE number_plate ILIKE ?",
                CAR_ROW_MAPPER,
                "%" + numberPlate + "%"
        );
    }

    public List<Car> findByOwnerId(UUID ownerId) {
        return jdbcTemplate.query(
                "SELECT * FROM cars WHERE owner_id = ?",
                CAR_ROW_MAPPER,
                ownerId
        );
    }
}