package com.github.datapplepy.contact_app.service;

import com.github.datapplepy.contact_app.api.request.DeleteContactsRequest;
import com.github.datapplepy.contact_app.api.request.PostContactRequest;
import com.github.datapplepy.contact_app.api.request.PutContactRequest;
import com.github.datapplepy.contact_app.api.response.GetContactResponse;
import com.github.datapplepy.contact_app.api.response.GetContactsResponse;
import com.github.datapplepy.contact_app.api.response.PostContactResponse;
import com.github.datapplepy.contact_app.api.response.PutContactResponse;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ContactService {

  GetContactsResponse getContacts();
  GetContactResponse getContact(Long id);
  PostContactResponse addContact(PostContactRequest request);
  PutContactResponse updateContact(Long contactId, PutContactRequest request);
  void deleteContact(Long id);
  void deleteContacts(DeleteContactsRequest request);
}
