package com.prismamp.api.repository.model;

import com.prismamp.api.model.EDomain;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(
    name = "audit_application_group",
    indexes = {@Index(name = "idx_application_id", columnList = "application_id")})
public class ApplicationGroup {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "application_id", nullable = false)
  private String applicationId;

  @Column(name = "domain", nullable = false)
  private EDomain domain;

  @Column(name = "securityGroup", nullable = false)
  private String securityGroup;
}
