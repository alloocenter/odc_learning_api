package com.odc.aws_learning.app.service;

import com.odc.aws_learning.app.constante.UploadLink;
import com.odc.aws_learning.app.repository.ConfigurationRepository;
import com.odc.aws_learning.app.entity.Configuration;
import com.odc.aws_learning.app.wrapper.ConfigurationDto;
import com.odc.aws_learning.auth.base.response.CResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class ConfigurationService {

    private final ConfigurationRepository configurationRepository;

    public ConfigurationService(ConfigurationRepository configurationRepository) {
        this.configurationRepository = configurationRepository;
    }




    public CResponse<?> getConfiguration() {
        // Récupérer la dernière configuration
        Configuration config = configurationRepository.findTopByOrderByIdDesc();
        return CResponse.success(convertToDto(config), "Configuration");
    }

    public CResponse<?> updateConfiguration(String homepageText, MultipartFile homepageImage, MultipartFile loginImage) {
        Configuration config = configurationRepository.findTopByOrderByIdDesc();
        if (config == null) {
            config = new Configuration();
        }

        if (homepageText != null && !homepageText.isEmpty()) {
            config.setHomepageText(homepageText);
        }

        if (homepageImage != null && !homepageImage.isEmpty()) {
            String homepageImageUrl = saveFile(homepageImage);
            config.setHomepageImageUrl(homepageImageUrl);
        }

        if (loginImage != null && !loginImage.isEmpty()) {
            String loginImageUrl = saveFile(loginImage);
            config.setLoginImageUrl(loginImageUrl);
        }

        Configuration configurationSaved = configurationRepository.save(config);
        return CResponse.success(configurationSaved, "Configuration mise a jour");
    }

    private String saveFile(MultipartFile file) {
        // Créer le répertoire de stockage s'il n'existe pas
        File directory = new File(UploadLink.DOWNLOAD_LINK + "/config");
        if (!directory.exists()) {
            directory.mkdirs();
        }

        // Générer un nom unique pour le fichier
        String originalFilename = file.getOriginalFilename();
        String fileName = UUID.randomUUID() + "_" + originalFilename;
        Path filePath = Paths.get(UploadLink.DOWNLOAD_LINK + "/config", fileName);

        try {
            // Sauvegarder le fichier sur le serveur
            Files.write(filePath, file.getBytes());
        } catch (IOException e) {
            throw new RuntimeException("Échec de la sauvegarde du fichier: " + e.getMessage());
        }

        // Retourner l'URL du fichier sauvegardé
        return fileName;
    }

    private ConfigurationDto convertToDto(Configuration config) {
        ConfigurationDto dto = new ConfigurationDto();
        dto.setHomepageText(config.getHomepageText());
        dto.setHomepageImageUrl(config.getHomepageImageUrl());
        dto.setLoginImageUrl(config.getLoginImageUrl());
        return dto;
    }





}
