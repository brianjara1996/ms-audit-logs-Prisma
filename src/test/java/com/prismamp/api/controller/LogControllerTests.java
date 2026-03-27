package com.prismamp.api.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.prismamp.api.model.AuditLogRequest;
import com.prismamp.api.model.ELog;
import com.prismamp.api.repository.model.Log;
import com.prismamp.api.service.LogService;
import java.sql.Date;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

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
    String description = "Obtener grupos";
    AuditLogRequest auditLogRequest =
        new AuditLogRequest(action, username, applicationCode, description);
    doNothing()
        .when(logService)
        .createLog(any(ELog.class), any(String.class), any(String.class), any(String.class));

    this.logController.createLog(auditLogRequest);
    verify(logService, times(1)).createLog(action, username, applicationCode, description);
  }

  @Test
  void testGetLogs() {
    ELog action = ELog.INFO;
    String username = "aUsername";
    String applicationCode = "USERS_ADMIN_APP";
    String description = "Obtener grupos";
    Log logReturned = new Log();
    logReturned.setAction(action);
    logReturned.setUsername(username);
    logReturned.setApplicationCode(applicationCode);
    logReturned.setDescription(description);
    when(logService.getLogs(
            any(Date.class),
            any(Date.class),
            any(String.class),
            any(ELog.class),
            any(String.class),
            any(String.class)))
        .thenReturn(List.of(logReturned));

    Date fromDate = new Date(1763000000);
    Date toDate = new Date(1763001000);
    String applicationId = "appId";
    List<Log> results =
        this.logController.getLogs(
            fromDate, toDate, applicationId, action, username, applicationCode);
    Assertions.assertEquals(1, results.size());
    Assertions.assertEquals(action, results.getFirst().getAction());
    Assertions.assertEquals(username, results.getFirst().getUsername());
    verify(logService, times(1))
        .getLogs(fromDate, toDate, applicationId, action, username, applicationCode);
  }
}
