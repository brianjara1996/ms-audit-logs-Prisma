package com.prismamp.api.controller;

import com.prismamp.api.model.AuditLogRequest;
import com.prismamp.api.model.ELog;
import com.prismamp.api.repository.model.Log;
import com.prismamp.api.service.LogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.sql.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
  @Operation(summary = "Get logs", description = "Get audit logs with filters")
  public List<Log> getLogs(
      @RequestParam(required = false) Long auditEventId,
      @RequestParam(required = false) Date from,
      @RequestParam(required = false) Date to,
      @RequestParam(required = false) String entity,
      @RequestParam(required = false) ELog action,
      @RequestParam(required = false, name = "performedBy") String performedBy,
      @RequestParam(required = false) String applicationCode,
      @RequestParam(required = false) String affectedUser,
      @RequestParam(required = false) String description) {
    return logService.getLogs(
        auditEventId,
        from,
        to,
        entity,
        action,
        performedBy,
        applicationCode,
        affectedUser,
        description);
  }
}
