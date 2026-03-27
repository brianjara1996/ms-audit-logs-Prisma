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
    name = "audit_log",
    indexes = {
      @Index(name = "idx_application_code", columnList = "application_code"),
      @Index(name = "idx_username", columnList = "username"),
      @Index(name = "idx_action", columnList = "action"),
      @Index(name = "idx_timestamp", columnList = "timestamp"),
      @Index(name = "idx_application_id", columnList = "application_id"),
      @Index(name = "idx", columnList = "id")
    })
public class Log {

  @Id
  @Column(name = "id", nullable = false)
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "application_id", nullable = true)
  private String applicationId;

  @Column(
      name = "timestamp",
      columnDefinition = "DATETIME2 DEFAULT CURRENT_TIMESTAMP",
      nullable = false)
  private LocalDateTime timestamp;

  @Column(name = "action", nullable = false)
  private ELog action;

  @Column(name = "username", length = 200, nullable = false)
  private String username;

  @Column(name = "application_code", length = 80, nullable = false)
  private String applicationCode;

  @Column(name = "description", length = 300, nullable = true)
  private String description;
}
