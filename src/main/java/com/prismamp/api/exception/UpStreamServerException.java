package com.prismamp.api.exception;

import com.prismamp.archetype.commons.error.ErrorResponse;
import lombok.Getter;
import org.springframework.http.HttpStatusCode;

@Getter
public class UpStreamServerException extends RuntimeException {

  private final HttpStatusCode httpStatus;
  private final ErrorResponse errorResponse;

  public UpStreamServerException(HttpStatusCode httpStatus, ErrorResponse problem) {
    this.httpStatus = httpStatus;
    this.errorResponse = problem;
  }
}
