package com.karishma.file_uploads.controller;

import com.karishma.file_uploads.service.FileProcessingService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/file")
@RequiredArgsConstructor
public class FileProcessingController {
    private final FileProcessingService fileProcessingService;
     @Value("${file_path}")
     private String basePath;
     @GetMapping
    public ResponseEntity<?> getFileList()
     {
          return new ResponseEntity<>(fileProcessingService.fileList(), HttpStatus.OK);
     }

}
