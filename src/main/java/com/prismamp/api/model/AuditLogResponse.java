package com.prismamp.api.model;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuditLogResponse {

  private Long auditEventId;
  private LocalDateTime eventDate;
  private String applicationCode;
  private String actionId;
  private String entity;
  private String performedBy;
  private String affectedUser;
  private String description;
}
