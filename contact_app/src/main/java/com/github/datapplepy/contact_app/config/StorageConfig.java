package com.github.datapplepy.contact_app.config;

import com.github.datapplepy.contact_app.service.StorageService;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StorageConfig {

  @Bean
  ApplicationRunner initStorage(StorageService storageService) {
    return args -> storageService.init();
  }

}
