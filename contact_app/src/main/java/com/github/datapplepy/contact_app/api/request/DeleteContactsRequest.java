package com.github.datapplepy.contact_app.api.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Set;

@Data
@Builder
@Jacksonized
@AllArgsConstructor
public class DeleteContactsRequest {
  private @Size(min = 1) @NotNull Set<@NotNull Long> contactIds;
}
