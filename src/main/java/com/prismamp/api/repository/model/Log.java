package com.prismamp.api.repository.model;

import com.prismamp.api.model.ELog;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;

@Entity
@Getter
@Setter
@DynamicInsert
@AllArgsConstructor
@NoArgsConstructor
@Table(
    name = "audit_log_2",
    indexes = {
      @Index(name = "idx_application_code", columnList = "application_code"),
      @Index(name = "idx_username", columnList = "performed_by"),
      @Index(name = "idx_action", columnList = "action_id"),
      @Index(name = "idx_timestamp", columnList = "event_date"),
      @Index(name = "idx_entity", columnList = "entity"),
      @Index(name = "idx_affected_user", columnList = "affected_user"),
      @Index(name = "idx", columnList = "audit_event_id")
    })
public class Log {

  @Id
  @Column(name = "audit_event_id", nullable = false)
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "entity", nullable = true)
  private String entity;

  @Column(
      name = "event_date",
      columnDefinition = "DATETIME2 DEFAULT CURRENT_TIMESTAMP",
      nullable = false)
  private LocalDateTime timestamp;

  @Column(name = "action_id", nullable = false)
  private ELog action;

  @Column(name = "performed_by", length = 200, nullable = false)
  private String username;

  @Column(name = "application_code", length = 80, nullable = false)
  private String applicationCode;

  @Column(name = "affected_user", length = 200, nullable = true)
  private String affectedUser;

  @Column(name = "description", length = 300, nullable = true)
  private String description;
}
