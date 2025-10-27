package com.karishma.file_uploads.service;
import com.karishma.file_uploads.controller.FileProcessingController;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


public class FileProcessingService{
    @Value("${file_path}")
    private String basePath;
    public List<String> fileList()
    {
        File dir=new File(basePath);
        File[] files=dir.listFiles();
        return files!=null?Arrays.stream(files).map(i->i.getName()).collect(Collectors.toList()):null;

    }
    public String uploadFile(String fileName,MultipartFile multipartFile) {
        File dir = new File(basePath + fileName);
        if (dir.exists()) {
            return "EXIST";
        }
        Path path = Path.of(basePath + fileName);
        try {
            Files.copy(multipartFile.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
            return "CREATED";
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return "FAILED";
    }
    
}
