package com.filemanagement.filemanagement.repository;



import com.filemanagement.filemanagement.model.User;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(User user) {
        jdbcTemplate.update(
                "INSERT INTO users(username,password,role) VALUES (?,?,?)",
                user.getUsername(),
                user.getPassword(),
                user.getRole()
        );
    }

    public User findByUsername(String username) {
        return jdbcTemplate.queryForObject(
                "SELECT * FROM users WHERE username=?",
                new BeanPropertyRowMapper<>(User.class),
                username
        );
    }
}