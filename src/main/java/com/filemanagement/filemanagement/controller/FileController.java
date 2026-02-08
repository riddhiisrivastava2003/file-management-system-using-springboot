package com.filemanagement.filemanagement.controller;



//import com.filemanagement.filemanagement.model.FileEntity;
//import com.filemanagement.filemanagement.repository.FileRepository;
//import com.filemanagement.filemanagement.repository.UserRepository;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.security.Principal;
//
//@Controller
//@RequestMapping("/files")
//public class FileController {
//
//    private final FileRepository fileRepo;
//    private final UserRepository userRepo;
//
//    public FileController(FileRepository fileRepo, UserRepository userRepo) {
//        this.fileRepo = fileRepo;
//        this.userRepo = userRepo;
//    }
//
//    @GetMapping("/upload")
//    public String uploadPage() {
//        return "upload";
//    }
//
//    @PostMapping("/upload")
//    public String upload(@RequestParam MultipartFile file,
//                         @RequestParam String description,
//                         Principal principal) throws Exception {
//
//        String uploadDir = "uploads/";
//        Files.createDirectories(Paths.get(uploadDir));
//
//        Path path = Paths.get(uploadDir + file.getOriginalFilename());
//        Files.write(path, file.getBytes());
//
//        int userId = userRepo.findByUsername(principal.getName()).getId();
//
//        FileEntity fe = new FileEntity();
//        fe.setFilename(file.getOriginalFilename());
//        fe.setFilepath(path.toString());
//        fe.setDescription(description);
//        fe.setUserId(userId);
//
//        fileRepo.save(fe);
//        return "redirect:/files/my";
//    }
//
//    @GetMapping("/my")
//    public String myFiles(Model model, Principal principal) {
//        int userId = userRepo.findByUsername(principal.getName()).getId();
//        model.addAttribute("files", fileRepo.findByUserId(userId));
//        return "my-files";
//    }
//
//    @GetMapping("/download/{filename}")
//    public ResponseEntity<byte[]> download(@PathVariable String filename) throws Exception {
//
//        Path path = Paths.get("uploads/" + filename);
//        byte[] data = Files.readAllBytes(path);
//
//        return ResponseEntity.ok()
//                .header("Content-Disposition", "attachment; filename=" + filename)
//                .body(data);
//    }
//
//    @GetMapping("/delete/{id}")
//    public String delete(@PathVariable int id) {
//        fileRepo.deleteById(id);
//        return "redirect:/files/my";
//    }
//
//
//}



import com.filemanagement.filemanagement.model.FileEntity;
import com.filemanagement.filemanagement.model.User;
import com.filemanagement.filemanagement.repository.UserRepository;
import com.filemanagement.filemanagement.service.FileService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/files")
public class FileController {

    private final FileService fileService;
    private final UserRepository userRepository;

    public FileController(FileService fileService,
                          UserRepository userRepository) {
        this.fileService = fileService;
        this.userRepository = userRepository;
    }

    @GetMapping("/upload")
    public String uploadPage() {
        return "upload";
    }

    @PostMapping("/upload")
    public String uploadFile(@RequestParam MultipartFile file,
                             Principal principal,
                             Model model) throws Exception {

        User user = userRepository.findByUsername(principal.getName());
        fileService.uploadFile(file, user);

        model.addAttribute("message", "File uploaded successfully!");
        return "upload";
    }

//    @GetMapping
//    public String listFiles(Model model, Principal principal) {
//
//        User user = userRepository.findByUsername(principal.getName());
//        List<FileEntity> files = fileService.getFilesByUser(user);
//
//        model.addAttribute("files", files);
//        return "files";
//    }

    @GetMapping
    public String listFiles(Model model, Principal principal) {

        User user = userRepository.findByUsername(principal.getName());

        List<FileEntity> files =
                fileService.getFilesByUserId(user.getId());

        model.addAttribute("files", files);
        return "files";
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> download(@PathVariable Long id) throws Exception {

        FileEntity file = fileService.getFile(id);
        Path path = Paths.get(file.getFilePath());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + file.getFileName() + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(Files.readAllBytes(path));
    }
}