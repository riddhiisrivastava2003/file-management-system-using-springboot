package com.filemanagement.filemanagement.service;

import com.filemanagement.filemanagement.model.FileEntity;
import com.filemanagement.filemanagement.model.User;
import com.filemanagement.filemanagement.repository.FileRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class FileServiceImpl implements FileService {

    private final FileRepository fileRepository;

    public FileServiceImpl(FileRepository fileRepository) {
        this.fileRepository = fileRepository;
    }

    @Override
    public void uploadFile(MultipartFile file, User user) throws Exception {

        String uploadDir = "uploads/";
        Files.createDirectories(Paths.get(uploadDir));

        Path path = Paths.get(uploadDir + file.getOriginalFilename());
        Files.write(path, file.getBytes());

        FileEntity entity = new FileEntity();
        entity.setFileName(file.getOriginalFilename());
        entity.setFilePath(path.toString());
        // entity.setDescription("Uploaded file");
        entity.setUser(user);

        fileRepository.save(entity);
    }

    @Override
    public List<FileEntity> getFilesByUserId(Long userId) {
        return fileRepository.findByUserId(userId.intValue());
    }

    @Override
    public FileEntity getFile(Long id) {
        return fileRepository.findById(id);
    }

    @Override
    public void deleteFile(Long id) {
        fileRepository.deleteById(Math.toIntExact(id));
    }

}