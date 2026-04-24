package com.prismamp.api.controller;

import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.prismamp.api.model.AuditLogRequest;
import com.prismamp.api.model.AuditLogResponse;
import com.prismamp.api.model.PageResponse;
import com.prismamp.api.service.LogService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;

@RestController("logController")
@RequestMapping("/log")
@Tag(name = "Log", description = "Audit API")
public class LogController {

  @Autowired private LogService logService;

  @PostMapping
  @Operation(summary = "Create log", description = "Create log to audit")
  public void createLog(@RequestBody AuditLogRequest auditLogRequest) {
    logService.createLog(
        auditLogRequest.getAction(),
        auditLogRequest.getUsername(),
        auditLogRequest.getApplicationCode(),
        auditLogRequest.getEntity(),
        auditLogRequest.getAffectedUser(),
        auditLogRequest.getDescription());
  }

  @GetMapping
  public ResponseEntity<PageResponse<AuditLogResponse>> getLogs(
      @RequestHeader(value = "Authorization", required = false) String tokenHeader,
      @RequestParam(required = false) String performedBy,
      @Parameter(
              description =
                      "Start date for filtering audit logs. Format: yyyy-MM-dd. "
                              + "Filters audit logs with file_date >= startDate",
              example = "2025-01-01")
          @RequestParam(required = false)
          @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
          LocalDate startDate,
      @Parameter(
              description =
                      "End date for filtering audit logs. Format: yyyy-MM-dd. "
                              + "Filters audit logs with file_date <= endDate",
              example = "2025-01-31")
          @RequestParam(required = false)
          @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
          LocalDate endDate,
      @Parameter(description = "Page number for pagination (zero-based)", example = "0")
          @RequestParam(defaultValue = "0")
          Integer page,
      @Parameter(description = "Number of items per page", example = "10")
          @RequestParam(defaultValue = "10")
          Integer size) {
    String token = tokenHeader != null ? tokenHeader.replace("Bearer ", "") : null;

    List<String> bankCodes = null;

    if (token != null && !token.isBlank()) {
      DecodedJWT jwt = JWT.decode(token);
      bankCodes = jwt.getClaim("memberOfBanks").asList(String.class);
    }

    return ResponseEntity.ok(
        logService.getLogs(performedBy, bankCodes, startDate, endDate, page, size));
  }
}
