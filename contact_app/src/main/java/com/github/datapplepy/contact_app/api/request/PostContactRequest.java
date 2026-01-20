package com.github.datapplepy.contact_app.api.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data
@Builder
@Jacksonized
@AllArgsConstructor
public class PostContactRequest {
  @NotBlank
  private String name;
  @NotBlank
  @Pattern(regexp = "(\\+36|0036|06)?-?\\d{1,2}-?\\d{3}-?\\d{3,4}")
  private String phone;
  @NotBlank
  @Email
  private String email;
  @Pattern(
      regexp = "[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}\\.(?:png|jpg|jpeg|gif)")
  private String imageKey;
}
