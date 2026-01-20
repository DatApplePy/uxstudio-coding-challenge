package com.github.datapplepy.contact_app.aop;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.github.datapplepy.contact_app.api.response.ErrorResponse;
import com.github.datapplepy.contact_app.exception.RequiredResourceNotFoundException;
import com.github.datapplepy.contact_app.exception.ResourceNotFoundException;
import com.github.datapplepy.contact_app.exception.StorageUserException;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

@Slf4j
@ControllerAdvice
public class ApplicationControllerAdvice {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {
    log.warn("Validation failed", ex);
    return new ResponseEntity<>(ErrorResponse.fromThrowable(ex), HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(StorageUserException.class)
  public ResponseEntity<ErrorResponse> handleStorageUserException(StorageUserException ex) {
    log.warn("Storage error", ex);
    return new ResponseEntity<>(ErrorResponse.fromThrowable(ex), HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(MaxUploadSizeExceededException.class)
  public ResponseEntity<ErrorResponse> handleMaxUploadSizeExceededException(MaxUploadSizeExceededException ex) {
    log.warn("Upload size exceeded", ex);
    return new ResponseEntity<>(ErrorResponse.fromThrowable(ex), HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler({
      ConstraintViolationException.class,
      HttpMessageNotReadableException.class,
      InvalidFormatException.class,
      MethodArgumentTypeMismatchException.class,
  })
  public ResponseEntity<ErrorResponse> handleBadRequestException(RuntimeException ex) {
    log.warn("Invalid request body", ex);
    String message = "Invalid request body";
    return new ResponseEntity<>(ErrorResponse.fromMessage(message), HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler({
      ResourceNotFoundException.class
  })
  public ResponseEntity<ErrorResponse> handleNotFoundException(RuntimeException ex) {
    return new ResponseEntity<>(ErrorResponse.fromThrowable(ex), HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler({
      DataAccessException.class
  })
  public ResponseEntity<ErrorResponse> handleImplicitConflictException(RuntimeException ex) {
    log.warn("Data integrity violation", ex);
    String message = "Request conflicts with existing data";
    return new ResponseEntity<>(ErrorResponse.fromMessage(message), HttpStatus.CONFLICT);
  }

  @ExceptionHandler({
      RequiredResourceNotFoundException.class
  })
  public ResponseEntity<ErrorResponse> handleExplicitConflictException(RuntimeException ex) {
    log.warn("Data integrity violation", ex);
    return new ResponseEntity<>(ErrorResponse.fromThrowable(ex), HttpStatus.CONFLICT);
  }

  @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
  public ResponseEntity<ErrorResponse> handleUnsupportedMediaTypeException(HttpMediaTypeNotSupportedException ex) {
    log.warn("Unsupported media type", ex);
    String message = "Unsupported media type. Supported: %s".formatted(ex.getSupportedMediaTypes());
    return new ResponseEntity<>(ErrorResponse.fromMessage(message), HttpStatus.UNSUPPORTED_MEDIA_TYPE);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleAll(Exception ex) {
    log.error("Unexpected error", ex);
    return new ResponseEntity<>(
        ErrorResponse.fromMessage("Unexpected error occurred while processing the request"),
        HttpStatus.INTERNAL_SERVER_ERROR);
  }
}
