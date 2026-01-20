package com.github.datapplepy.contact_app.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;

@Configuration
public class StaticResourceConfig implements WebMvcConfigurer {

  private final StorageProperties storageProperties;

  public StaticResourceConfig(StorageProperties storageProperties) {
    this.storageProperties = storageProperties;
  }

  @Override
  public void addResourceHandlers(ResourceHandlerRegistry registry) {
    Path imagesDir = storageProperties.getPaths().get("images");

    registry.addResourceHandler("/images/**")
        .addResourceLocations(imagesDir.toUri().toString());
  }
}
