package com.github.datapplepy.contact_app.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface StorageService {

  void init();

  String store(MultipartFile file);

  boolean exists(String filename);

  void delete(String filename);
}
