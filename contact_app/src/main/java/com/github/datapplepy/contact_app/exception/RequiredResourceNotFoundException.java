package com.github.datapplepy.contact_app.exception;

public class RequiredResourceNotFoundException extends ResourceNotFoundException {
  public RequiredResourceNotFoundException(String message) {
    super(message);
  }

  public RequiredResourceNotFoundException(String message, Throwable cause) {
    super(message, cause);
  }
}
