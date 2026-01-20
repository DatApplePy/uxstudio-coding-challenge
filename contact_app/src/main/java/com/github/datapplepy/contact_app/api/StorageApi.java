package com.github.datapplepy.contact_app.api;

import com.github.datapplepy.contact_app.api.response.PostFileResponse;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

public interface StorageApi {

  //POST storage
  @PostMapping(
      path = "/storage",
      consumes = {"multipart/form-data"},
      produces = {"application/json"}
  )
  ResponseEntity<PostFileResponse> uploadFile(@RequestParam("file") MultipartFile file);
}
