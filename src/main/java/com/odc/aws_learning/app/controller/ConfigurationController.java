package com.odc.aws_learning.app.controller;

import com.odc.aws_learning.app.entity.Configuration;
import com.odc.aws_learning.app.service.ConfigurationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@CrossOrigin
@RequestMapping("/api/configuration")
public class ConfigurationController {

    private final ConfigurationService configurationService;

    public ConfigurationController(ConfigurationService configurationService) {
        this.configurationService = configurationService;
    }

    @GetMapping
    public ResponseEntity<Configuration> getConfiguration() {
        return ResponseEntity.ok(configurationService.getConfiguration());
    }

    @PostMapping("/updateHomepageImage")
    public ResponseEntity<?> updateHomepageImage(@RequestParam("file") MultipartFile file) throws IOException {
        configurationService.updateHomepageImage(file);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/updateLoginImage")
    public ResponseEntity<?> updateLoginImage(@RequestParam("file") MultipartFile file) throws IOException {
        configurationService.updateLoginImage(file);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/updateHomepageText")
    public ResponseEntity<?> updateHomepageText(@RequestParam("text") String text) {
        configurationService.updateHomepageText(text);
        return ResponseEntity.ok().build();
    }
}
