package com.filemanagement.filemanagement.service;



//import com.filemanagement.filemanagement.model.FileEntity;
//import com.filemanagement.filemanagement.model.User;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.util.List;
//
//public interface FileService {
//
//    List<FileEntity> getFilesByUserId(Long userId);
//    FileEntity getFile(Long id);
//    void uploadFile(MultipartFile file, User user) throws Exception;
//}



import com.filemanagement.filemanagement.model.FileEntity;
import com.filemanagement.filemanagement.model.User;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileService {

    void uploadFile(MultipartFile file, User user) throws Exception;

    List<FileEntity> getFilesByUserId(Long userId);

    FileEntity getFile(Long id);

    void deleteFile(Long id);
}