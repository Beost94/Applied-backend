package com.example.applied.jobad.modules.auth;

import com.example.applied.jobad.modules.auth.DTOS.AppUser;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class AuthUserRepository {

    private final JdbcTemplate jdbcTemplate;

    public AuthUserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    //Returnerer Optional istedenfor null sjekk. "Vi fant noe, men kanskje ikke"
    public Optional<AppUser> findByEmail(String email) {
        String sql = """
                SELECT id, email, password_hash, role
                FROM app_user
                WHERE email = ?
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new AppUser(
                        UUID.fromString(rs.getString("id")),
                        rs.getString("email"),
                        rs.getString("password_hash"),
                        rs.getString("role")
                ), email).stream().findFirst();
    }
}