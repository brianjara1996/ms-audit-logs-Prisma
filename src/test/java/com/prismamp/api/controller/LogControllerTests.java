package com.prismamp.api.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.prismamp.api.model.AuditLogRequest;
import com.prismamp.api.model.AuditLogResponse;
import com.prismamp.api.model.ELog;
import com.prismamp.api.model.PageResponse;
import com.prismamp.api.service.LogService;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

public class LogControllerTests {

  @Mock private LogService logService;

  @InjectMocks private LogController logController;

  private AutoCloseable closeable;

  @BeforeEach
  void setUp() {
    closeable = MockitoAnnotations.openMocks(this);
  }

  @AfterEach
  void tearDown() throws Exception {
    closeable.close();
  }

  @Test
  void testCreateLog() {
    ELog action = ELog.INFO;
    String username = "aUsername";
    String applicationCode = "USERS_ADMIN_APP";
    String entity = "user";
    String affectedUser = "otherUsername";
    String description = "Obtener grupos";
    AuditLogRequest auditLogRequest =
        new AuditLogRequest(action, username, applicationCode, entity, affectedUser, description);
    doNothing()
        .when(logService)
        .createLog(
            any(ELog.class),
            any(String.class),
            any(String.class),
            any(String.class),
            any(String.class),
            any(String.class));

    this.logController.createLog(auditLogRequest);
    verify(logService, times(1))
        .createLog(action, username, applicationCode, entity, affectedUser, description);
  }

  @Test
  void testGetLogs() {
    PageResponse<AuditLogResponse> pageResponse = new PageResponse<>();
    pageResponse.setContent(List.of(new AuditLogResponse(), new AuditLogResponse()));
    pageResponse.setTotalPages(1);
    pageResponse.setTotalElements(2L);
    pageResponse.setPageable(new PageResponse.PageableInfo(0, 10));
    when(logService.getLogs("B007.Admin", null, null, null, 0, 10)).thenReturn(pageResponse);

    ResponseEntity<PageResponse<AuditLogResponse>> response =
        this.logController.getLogs(null, "B007.Admin", null, null, 0, 10);

    Assertions.assertNotNull(response.getBody());
    Assertions.assertEquals(2, response.getBody().getContent().size());
    Assertions.assertEquals(1, response.getBody().getTotalPages());
    Assertions.assertEquals(2L, response.getBody().getTotalElements());
    Assertions.assertEquals(0, response.getBody().getPageable().getPage());
    Assertions.assertEquals(10, response.getBody().getPageable().getSize());
    verify(logService, times(1)).getLogs("B007.Admin", null, null, null, 0, 10);
  }

  @Test
  void testGetLogs_WithToken() {
    PageResponse<AuditLogResponse> pageResponse = new PageResponse<>();
    pageResponse.setContent(List.of());
    pageResponse.setTotalPages(0);
    pageResponse.setTotalElements(0L);
    pageResponse.setPageable(new PageResponse.PageableInfo(0, 10));
    List<String> bankCodes = List.of("APP2", "APP3");
    String jwtToken =
        JWT.create().withClaim("memberOfBanks", bankCodes).sign(Algorithm.HMAC256("test-secret"));
    String authorizationHeader = "Bearer " + jwtToken;
    when(logService.getLogs("B007.Admin", bankCodes, null, null, 0, 10)).thenReturn(pageResponse);

    ResponseEntity<PageResponse<AuditLogResponse>> response =
        this.logController.getLogs(authorizationHeader, "B007.Admin", null, null, 0, 10);

    Assertions.assertNotNull(response.getBody());
    verify(logService, times(1)).getLogs("B007.Admin", bankCodes, null, null, 0, 10);
  }
}
