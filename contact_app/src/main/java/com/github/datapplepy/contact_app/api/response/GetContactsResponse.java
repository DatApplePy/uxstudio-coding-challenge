package com.github.datapplepy.contact_app.api.response;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Data
@Builder
@Jacksonized
@AllArgsConstructor
public class GetContactsResponse {
  private List<@Valid GetContactResponse> contacts;
}
