package com.filemanagement.filemanagement.model;


//public class FileEntity {
//
//    private int id;
//    private String filename;
//    private String filepath;
//    private String description;
//    private int userId;
//
//    public int getId() { return id; }
//    public void setId(int id) { this.id = id; }
//
//    public String getFilename() { return filename; }
//    public void setFilename(String filename) { this.filename = filename; }
//
//    public String getFilepath() { return filepath; }
//    public void setFilepath(String filepath) { this.filepath = filepath; }
//
//    public String getDescription() { return description; }
//    public void setDescription(String description) { this.description = description; }
//
//    public int getUserId() { return userId; }
//    public void setUserId(int userId) { this.userId = userId; }
//}



import jakarta.persistence.*;
import org.jspecify.annotations.Nullable;

@Entity
@Table(name = "files")
public class FileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;
    private String filePath;
    private String description;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // getters setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getDescription() {          // ✅ FIXED
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }


}