package com.example.rniirstest.repository;

import com.example.rniirstest.model.Owner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class OwnersRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public OwnersRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<Owner> OWNER_ROW_MAPPER = (rs, rowNum) -> {
        Owner owner = new Owner();
        owner.setId((UUID) rs.getObject("id"));
        owner.setFullName(rs.getString("full_name"));
        owner.setPhone(rs.getString("phone"));
        owner.setEmail(rs.getString("email"));
        return owner;
    };

    public List<Owner> findAll() {
        return jdbcTemplate.query("SELECT * FROM owners", OWNER_ROW_MAPPER);
    }

    public Owner findById(UUID id) {
        return jdbcTemplate.queryForObject("SELECT * FROM owners WHERE id = ?", OWNER_ROW_MAPPER, id);
    }

    public Owner save(Owner owner) {
        if (owner.getId() == null) {
            owner.setId(UUID.randomUUID());
        }
        jdbcTemplate.update(
                "INSERT INTO owners (id, full_name, phone, email) " +
                        "VALUES (?, ?, ?, ?) " +
                        "ON CONFLICT (id) DO UPDATE SET " +
                        "full_name = EXCLUDED.full_name, " +
                        "phone = EXCLUDED.phone, " +
                        "email = EXCLUDED.email",
                owner.getId(),
                owner.getFullName(),
                owner.getPhone(),
                owner.getEmail()
        );
        return owner;
    }

    public void deleteById(UUID id) {
        jdbcTemplate.update("DELETE FROM owners WHERE id = ?", id);
    }

    public List<Owner> findByFullName(String fullName) {
        return jdbcTemplate.query(
                "SELECT * FROM owners WHERE full_name LIKE ?",
                OWNER_ROW_MAPPER,
                "%" + fullName + "%"
        );
    }
}