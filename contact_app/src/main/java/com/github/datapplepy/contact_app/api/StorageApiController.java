package com.github.datapplepy.contact_app.api;

import com.github.datapplepy.contact_app.api.response.PostFileResponse;
import com.github.datapplepy.contact_app.service.StorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequiredArgsConstructor
public class StorageApiController implements StorageApi {

  private final StorageService storageService;

  @Override
  public ResponseEntity<PostFileResponse> uploadFile(MultipartFile file) {
    String imageKey = storageService.store(file);
    PostFileResponse response = PostFileResponse.builder().imageKey(imageKey).build();
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }
}
