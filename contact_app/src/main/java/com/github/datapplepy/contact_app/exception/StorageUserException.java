package com.github.datapplepy.contact_app.exception;

public class StorageUserException extends StorageException {
  public StorageUserException(String message) {
    super(message);
  }

  public StorageUserException(String message, Throwable cause) {
    super(message, cause);
  }
}
