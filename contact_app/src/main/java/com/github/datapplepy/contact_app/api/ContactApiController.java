package com.github.datapplepy.contact_app.api;

import com.github.datapplepy.contact_app.api.request.DeleteContactsRequest;
import com.github.datapplepy.contact_app.api.request.PostContactRequest;
import com.github.datapplepy.contact_app.api.request.PutContactRequest;
import com.github.datapplepy.contact_app.api.response.GetContactResponse;
import com.github.datapplepy.contact_app.api.response.GetContactsResponse;
import com.github.datapplepy.contact_app.api.response.PostContactResponse;
import com.github.datapplepy.contact_app.api.response.PutContactResponse;
import com.github.datapplepy.contact_app.service.ContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ContactApiController implements ContactApi {

  private final ContactService contactService;

  @Override
  public ResponseEntity<GetContactsResponse> getContacts() {
    return ResponseEntity.ok(contactService.getContacts());
  }

  @Override
  public ResponseEntity<GetContactResponse> getContact(Long contactId) {
    return ResponseEntity.ok(contactService.getContact(contactId));
  }

  @Override
  public ResponseEntity<PostContactResponse> postContact(PostContactRequest request) {
    return new ResponseEntity<>(contactService.addContact(request), HttpStatus.CREATED);
  }

  @Override
  public ResponseEntity<PutContactResponse> putContact(Long contactId, PutContactRequest request) {
    return new ResponseEntity<>(contactService.updateContact(contactId, request), HttpStatus.OK);
  }

  @Override
  public ResponseEntity<Void> deleteContacts(DeleteContactsRequest request) {
    contactService.deleteContacts(request);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

  @Override
  public ResponseEntity<Void> deleteContact(Long contactId) {
    contactService.deleteContact(contactId);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }


}
