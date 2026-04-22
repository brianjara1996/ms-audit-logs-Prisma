package com.prismamp.api.controller;

import com.prismamp.api.model.AuditLogRequest;
import com.prismamp.api.model.AuditLogResponse;
import com.prismamp.api.model.PageResponse;
import com.prismamp.api.service.LogService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
      @RequestHeader("Authorization") String token,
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
    AuditLogResponse audit1 = new AuditLogResponse();
    audit1.setAuditEventId(11L);
    audit1.setEventDate(LocalDateTime.now());
    audit1.setActionId("ACTION_AUDIT");
    audit1.setApplicationCode("APPLICATION_CODE");
    audit1.setDescription("Audit log description");
    audit1.setEntity("B000007");
    audit1.setPerformedBy("B007.Admin");
    audit1.setAffectedUser("B007.User");

    AuditLogResponse audit2 = new AuditLogResponse();
    audit2.setAuditEventId(22L);
    audit2.setEventDate(LocalDateTime.now());
    audit2.setActionId("ACTION_AUDIT");
    audit2.setApplicationCode("APPLICATION_CODE");
    audit2.setDescription("Audit log description");
    audit2.setPerformedBy("B007.Admin");

    PageResponse<AuditLogResponse> pageResponse = new PageResponse<>();
    pageResponse.setContent(List.of(audit1, audit2));
    pageResponse.setTotalPages(1);
    pageResponse.setTotalElements(2L);
    PageResponse.PageableInfo pageInfo = new PageResponse.PageableInfo(page, size);
    pageResponse.setPageable(pageInfo);
    return ResponseEntity.ok(pageResponse);
  }
}
