package com.karishma.file_uploads.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HealthCheckController {
   @GetMapping
    public String greet()
   {
       return "hey hi";
   }

}
