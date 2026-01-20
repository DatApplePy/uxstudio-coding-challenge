package com.github.datapplepy.contact_app.api.response;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;

@Data
@Builder
@Jacksonized
public class ErrorResponse {
  private final @NotNull String message;
  @Builder.Default
  private final List<FieldError> errors = List.of();

  public static ErrorResponse fromMessage(String message) {
    return ErrorResponse.builder().message(message).build();
  }

  public static ErrorResponse fromThrowable(Throwable e) {
    return fromMessage(e.getMessage());
  }

  public static ErrorResponse fromThrowable(MethodArgumentNotValidException e) {
    return ErrorResponse.builder()
        .message("Validation failed")
        .errors(e.getBindingResult().getFieldErrors().stream()
            .map(error -> FieldError.builder()
                .field(error.getField())
                .message(error.getDefaultMessage())
                .build())
            .toList())
        .build();
  }

  @Data
  @Builder
  @Jacksonized
  public static class FieldError {
    private final String field;
    private final String message;
  }
}
