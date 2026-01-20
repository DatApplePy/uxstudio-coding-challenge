package com.github.datapplepy.contact_app.transformer;

import com.github.datapplepy.contact_app.api.request.PostContactRequest;
import com.github.datapplepy.contact_app.api.response.GetContactResponse;
import com.github.datapplepy.contact_app.api.response.GetContactsResponse;
import com.github.datapplepy.contact_app.api.response.PostContactResponse;
import com.github.datapplepy.contact_app.api.response.PutContactResponse;
import com.github.datapplepy.contact_app.persistence.entity.Contact;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ContactTransformer {

  public Contact toEntity(PostContactRequest request) {
    return Contact.builder()
        .name(request.getName())
        .phone(request.getPhone())
        .email(request.getEmail())
        .imageKey(request.getImageKey())
        .build();
  }

  public PostContactResponse toPostResponse(Contact entity) {
    return PostContactResponse.builder()
        .id(entity.getId())
        .name(entity.getName())
        .phone(entity.getPhone())
        .email(entity.getEmail())
        .imageKey(entity.getImageKey())
        .build();
  }

  public GetContactResponse toGetResponse(Contact entity) {
    return GetContactResponse.builder()
        .id(entity.getId())
        .name(entity.getName())
        .phone(entity.getPhone())
        .email(entity.getEmail())
        .imageKey(entity.getImageKey())
        .build();
  }

  public GetContactsResponse toGetListResponse(List<Contact> entities) {
    return GetContactsResponse.builder()
        .contacts(entities.stream().map(this::toGetResponse).toList())
        .build();
  }

  public PutContactResponse toPutResponse(Contact entity) {
    return PutContactResponse.builder()
        .id(entity.getId())
        .name(entity.getName())
        .phone(entity.getPhone())
        .email(entity.getEmail())
        .imageKey(entity.getImageKey())
        .build();
  }
}
