package com.github.datapplepy.contact_app.api;

import com.github.datapplepy.contact_app.api.request.DeleteContactsRequest;
import com.github.datapplepy.contact_app.api.request.PostContactRequest;
import com.github.datapplepy.contact_app.api.request.PutContactRequest;
import com.github.datapplepy.contact_app.api.response.GetContactResponse;
import com.github.datapplepy.contact_app.api.response.GetContactsResponse;
import com.github.datapplepy.contact_app.api.response.PostContactResponse;
import com.github.datapplepy.contact_app.api.response.PutContactResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Validated
public interface ContactApi {

  //GET contacts
  @GetMapping(
      path = "/contacts",
      produces = {"application/json"}
  )
  ResponseEntity<GetContactsResponse> getContacts();

  //GET contacts/:id
  @GetMapping(
      path = "/contacts/{contactId}",
      produces = {"application/json"}
  )
  ResponseEntity<GetContactResponse> getContact(
      @PathVariable @NotNull Long contactId
  );

  //POST contacts
  @PostMapping(
      path = "/contacts",
      consumes = {"application/json"},
      produces = {"application/json"}
  )
  ResponseEntity<PostContactResponse> postContact(
      @RequestBody @Valid @NotNull PostContactRequest request
  );

  //PUT contacts/:id
  @PutMapping(
      path = "/contacts/{contactId}",
      consumes = {"application/json"},
      produces = {"application/json"}
  )
  ResponseEntity<PutContactResponse> putContact(
      @PathVariable @NotNull Long contactId,
      @RequestBody @Valid @NotNull PutContactRequest request
  );

  //DELETE contacts
  @DeleteMapping(
      path = "/contacts",
      consumes = {"application/json"}
  )
  ResponseEntity<Void> deleteContacts(
      @RequestBody @Valid @NotNull DeleteContactsRequest request
  );

  //DELETE contacts/:id
  @DeleteMapping(
      path = "/contacts/{contactId}"
  )
  ResponseEntity<Void> deleteContact(
      @PathVariable @NotNull Long contactId
  );
}
