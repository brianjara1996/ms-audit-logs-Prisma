package com.prismamp.api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("authController")
@RequestMapping("/auth")
@Tag(name = "Auth", description = "Audit API")
@AllArgsConstructor
public class AuthController {

  @PostMapping
  @Operation(summary = "Create auth", description = "Create token to log")
  public ResponseEntity<Object> auth() {

    return new ResponseEntity<>(null, HttpStatus.OK);
  }
}
