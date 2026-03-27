package com.prismamp.api.repository.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(
    name = "audit_application",
    indexes = {@Index(name = "idx_id_application", columnList = "id_application")})
public class Application {

  @Id
  @Column(name = "id_application", length = 100, nullable = true, unique = true)
  private String idApplication;

  @Column(name = "active", columnDefinition = "BIT DEFAULT 0", nullable = false)
  Boolean active;
}
