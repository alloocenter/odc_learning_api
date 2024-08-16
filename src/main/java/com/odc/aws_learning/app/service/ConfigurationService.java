package com.odc.aws_learning.app.service;

import com.odc.aws_learning.app.repository.ConfigurationRepository;
import com.odc.aws_learning.app.entity.Configuration;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class ConfigurationService {

    private final ConfigurationRepository configurationRepository;

    public ConfigurationService(ConfigurationRepository configurationRepository) {
        this.configurationRepository = configurationRepository;
    }

    public Configuration getConfiguration() {
        return configurationRepository.findById(1L).orElse(
                new Configuration());
    }

    public void updateHomepageImage(MultipartFile file) throws IOException {
        Path filePath = Paths.get("C:/Users/maham/OneDrive/Images/ODCLearning", file.getOriginalFilename());
        Files.write(filePath, file.getBytes());

        Configuration config = getConfiguration();
        config.setHomepageImageUrl(filePath.toString());
        configurationRepository.save(config);
    }

    public void updateLoginImage(MultipartFile file) throws IOException {
        Path filePath = Paths.get("C:/Users/maham/OneDrive/Images/ODCLearning", file.getOriginalFilename());
        Files.write(filePath, file.getBytes());

        Configuration config = getConfiguration();
        config.setLoginImageUrl(filePath.toString());
        configurationRepository.save(config);
    }

    public void updateHomepageText(String text) {
        Configuration config = getConfiguration();
        config.setHomepageText(text);
        configurationRepository.save(config);
    }
}
