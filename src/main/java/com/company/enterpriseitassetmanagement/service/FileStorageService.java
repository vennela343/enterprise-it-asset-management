package com.company.enterpriseitassetmanagement.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileStorageService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    public String storeFile(MultipartFile file) throws IOException {

        Path uploadPath = Paths.get(uploadDir).toAbsolutePath();

        System.out.println("Absolute Path = " + uploadPath);

        Files.createDirectories(uploadPath);

        String fileName = file.getOriginalFilename();

        Path destination = uploadPath.resolve(fileName);

        System.out.println("Destination = " + destination);

        Files.copy(
                file.getInputStream(),
                destination,
                StandardCopyOption.REPLACE_EXISTING
        );

        return fileName;
    }
    public Resource loadFile(String fileName) throws IOException {

        Path filePath = Paths.get(uploadDir)
                .toAbsolutePath()
                .resolve(fileName);

        Resource resource = new UrlResource(filePath.toUri());

        if(resource.exists()) {
            return resource;
        }

        throw new RuntimeException("File not found");
    }
}