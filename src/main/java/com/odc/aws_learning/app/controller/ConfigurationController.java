package com.odc.aws_learning.app.controller;

import com.odc.aws_learning.app.entity.Configuration;
import com.odc.aws_learning.app.service.ConfigurationService;
import com.odc.aws_learning.app.wrapper.ConfigurationDto;
import com.odc.aws_learning.auth.base.response.CResponse;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@CrossOrigin
@RequestMapping("/configurations")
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
    public CResponse<?> updateConfiguration(
            @RequestParam(value = "homepageText", required = false) String homepageText,
            @RequestParam(value = "homepageImage", required = false) MultipartFile homepageImage,
            @RequestParam(value = "loginImage", required = false) MultipartFile loginImage) {

        return configurationService.updateConfiguration(homepageText, homepageImage, loginImage);
//        return ResponseEntity.ok("Configuration mise à jour avec succès");
    }



}
