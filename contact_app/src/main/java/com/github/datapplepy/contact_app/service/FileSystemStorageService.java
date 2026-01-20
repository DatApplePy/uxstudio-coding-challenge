package com.github.datapplepy.contact_app.service;

import com.github.datapplepy.contact_app.config.StorageProperties;
import com.github.datapplepy.contact_app.exception.ResourceNotFoundException;
import com.github.datapplepy.contact_app.exception.StorageException;
import com.github.datapplepy.contact_app.exception.StorageUserException;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileSystemStorageService implements StorageService {

  private static final Set<String> ALLOWED_EXT = Set.of(".jpg", ".jpeg", ".png", ".gif");

  private final StorageProperties storageProperties;

  @Override
  public void init() {
    storageProperties.getPaths().values().forEach(dir -> {
      try {
        Files.createDirectories(dir);
      } catch (IOException e) {
        throw new StorageException("Could not initialize storage.", e);
      }
    });
  }

  @Override
  public String store(MultipartFile file) {
    try {
      if (file.isEmpty()) {
        throw new StorageUserException("Cannot store empty file.");
      }
      String ext = extractExt(file.getOriginalFilename());
      if (!ALLOWED_EXT.contains(ext)) {
        throw new StorageUserException("Only jpg/jpeg/png/gif files are allowed.");
      }
      String filename = UUID.randomUUID() + ext;
      Path destinationFile = resolvePath(filename);
      try (InputStream inputStream = file.getInputStream()) {
        Files.copy(inputStream, destinationFile, StandardCopyOption.REPLACE_EXISTING);
      }
      return filename;
    }
    catch (IOException e) {
      throw new StorageException("Failed to store file.", e);
    }
  }

  @Override
  public boolean exists(String filename) {
    Path file = resolvePath(filename);
    return Files.exists(file);
  }

  @Override
  public void delete(String filename) {
    Path file = resolvePath(filename);
    try {
      Files.deleteIfExists(file);
    } catch (IOException e) {
      throw new StorageException("Failed to delete file: " + filename, e);
    }
  }

  private Path resolvePath(String filename) {
    Path imagePath = storageProperties.getPaths().get("images");
    Path resolved = imagePath.resolve(filename).normalize();
    if (!resolved.startsWith(imagePath)) {
      throw new StorageUserException("Cannot access file outside of storage path.");
    }
    return resolved;
  }

  private String extractExt(String filename) {
    if (filename == null || filename.isBlank()) {
      return "";
    }
    return "." + filename.substring(filename.lastIndexOf(".") + 1);
  }
}
