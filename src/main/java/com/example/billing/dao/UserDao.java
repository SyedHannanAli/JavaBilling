package com.example.billing.dao;

import com.example.billing.model.SessionUser;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserDao {

    private final JdbcTemplate jdbc;

    public UserDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Optional<SessionUser> findByCredentials(String username, String passwordMd5) {
        List<SessionUser> rows = jdbc.query(
            "SELECT id, username, role FROM app_users WHERE username = ? AND password_md5 = ?",
            (rs, i) -> new SessionUser(rs.getLong("id"), rs.getString("username"), rs.getString("role")),
            username, passwordMd5);
        return rows.stream().findFirst();
    }

    public List<Map<String, Object>> listUsers() {
        return jdbc.queryForList("SELECT id, username, role FROM app_users ORDER BY id");
    }
}
