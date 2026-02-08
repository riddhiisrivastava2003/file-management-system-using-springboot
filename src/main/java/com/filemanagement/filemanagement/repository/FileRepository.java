package com.filemanagement.filemanagement.repository;



import com.filemanagement.filemanagement.model.FileEntity;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FileRepository {

    private final JdbcTemplate jdbcTemplate;

    public FileRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(FileEntity file) {
        jdbcTemplate.update(
                "INSERT INTO files(filename, filepath, description, user_id) VALUES (?,?,?,?)",
                file.getFileName(),
                file.getFilePath(),
                file.getDescription(),
                file.getUser().getId()
        );
    }

    public List<FileEntity> findByUserId(int userId) {
        return jdbcTemplate.query(
                "SELECT * FROM files WHERE user_id=?",
                new BeanPropertyRowMapper<>(FileEntity.class),
                userId
        );
    }

    public FileEntity findById(Long id) {
        return jdbcTemplate.queryForObject(
                "SELECT * FROM files WHERE id=?",
                new BeanPropertyRowMapper<>(FileEntity.class),
                id
        );
    }

    public List<FileEntity> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM files",
                new BeanPropertyRowMapper<>(FileEntity.class)
        );
    }

    public void deleteById(int id) {
        jdbcTemplate.update("DELETE FROM files WHERE id=?", id);
    }

//    public FileEntity findById(Long id) {
//        return jdbcTemplate.queryForObject(
//                "SELECT * FROM files WHERE id=?",
//                new BeanPropertyRowMapper<>(FileEntity.class),
//                id
//        );
//    }


}