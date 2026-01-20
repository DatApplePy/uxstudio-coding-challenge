package com.github.datapplepy.contact_app.config;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;
import org.springframework.validation.annotation.Validated;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

@Getter
@Validated
@ConfigurationProperties("storage")
public class StorageProperties {

  private final Map<String, Path> paths;

  @ConstructorBinding
  public StorageProperties(Map<String, @NotBlank String> paths) {
    this.paths = new HashMap<>();
    paths.forEach((key, value) -> this.paths.put(key, toNormalizedAbsolutePath(value)));
  }

  private Path toNormalizedAbsolutePath(String path) {
    return Paths.get(path).toAbsolutePath().normalize();
  }

}
