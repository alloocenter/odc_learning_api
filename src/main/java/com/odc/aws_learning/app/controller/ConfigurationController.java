package com.odc.aws_learning.app.controller;

import com.odc.aws_learning.app.entity.Configuration;
import com.odc.aws_learning.app.service.ConfigurationService;
import com.odc.aws_learning.app.wrapper.ConfigurationDto;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@CrossOrigin
@RequestMapping("/api/config")
public class ConfigurationController {

    private final ConfigurationService configurationService;

    public ConfigurationController(ConfigurationService configurationService) {
        this.configurationService = configurationService;
    }


    @GetMapping
    public ResponseEntity<ConfigurationDto> getConfiguration() {
        ConfigurationDto configDto = configurationService.getConfiguration();
        return ResponseEntity.ok(configDto);
    }

    @PostMapping("/update")
    public ResponseEntity<String> updateConfiguration(
            @RequestParam("homepageText") String homepageText,
            @RequestParam(value = "homepageImage", required = false) MultipartFile homepageImage,
            @RequestParam(value = "loginImage", required = false) MultipartFile loginImage) {

        // Log les données reçues
        System.out.println("Homepage Text: " + homepageText);
        if (homepageImage != null && !homepageImage.isEmpty()) {
            System.out.println("Homepage Image: " + homepageImage.getOriginalFilename());
        }
        if (loginImage != null && !loginImage.isEmpty()) {
            System.out.println("Login Image: " + loginImage.getOriginalFilename());
        }

        configurationService.updateConfiguration(homepageText, homepageImage, loginImage);
        return ResponseEntity.ok("Configuration mise à jour avec succès");
    }



}
