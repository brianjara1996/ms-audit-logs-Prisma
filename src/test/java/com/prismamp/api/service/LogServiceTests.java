package com.prismamp.api.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.prismamp.api.exception.BusinessException;
import com.prismamp.api.model.ELog;
import com.prismamp.api.repository.LogRepository;
import com.prismamp.api.repository.model.Log;
import java.sql.Date;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class LogServiceTests {

  @Mock private LogRepository logRepository;

  @InjectMocks private LogService logService;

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
    when(logRepository.getLogs(
            any(Long.class),
            any(Date.class),
            any(Date.class),
            any(String.class),
            any(ELog.class),
            any(String.class),
            any(String.class),
            any(String.class),
            any(String.class)))
        .thenReturn(List.of(logReturned));

    Long auditEventId = 1L;
    Date fromDate = new Date(1763000000);
    Date toDate = new Date(1763001000);
    String entity = "";
    String affectedUser = "";
    String descriptionFilter = "";
    List<Log> result =
        logService.getLogs(
            auditEventId,
            fromDate,
            toDate,
            entity,
            action,
            username,
            applicationCode,
            affectedUser,
            descriptionFilter);
    verify(logRepository, times(1))
        .getLogs(
            any(Long.class),
            any(Date.class),
            any(Date.class),
            any(String.class),
            any(ELog.class),
            any(String.class),
            any(String.class),
            any(String.class),
            any(String.class));
    Assertions.assertEquals(1, result.size());
    Assertions.assertEquals(action, result.getFirst().getAction());
    Assertions.assertEquals(username, result.getFirst().getUsername());
    Assertions.assertEquals(applicationCode, result.getFirst().getApplicationCode());
  }

  @Test
  void testCreateLog() {
    String entity = "user";
    String affectedUser = "otherUsername";
    ELog action = ELog.INFO;
    String username = "aUsername";
    String applicationCode = "USERS_ADMIN_APP";
    String description = "Obtener grupos";
    Log logReturned = new Log();
    logReturned.setAction(action);
    logReturned.setUsername(username);
    logReturned.setApplicationCode(applicationCode);
    logReturned.setDescription(description);
    when(logRepository.save(any(Log.class))).thenReturn(logReturned);

    logService.createLog(action, username, applicationCode, entity, affectedUser, description);
    verify(logRepository, times(1)).save(any(Log.class));
  }

  @Test
  void testCreateLog_Fail() {
    ELog action = ELog.INFO;
    String username = "aUsername";
    String applicationCode = "USERS_ADMIN_APP";
    String description = "Obtener grupos";
    Log logReturned = new Log();
    logReturned.setAction(action);
    logReturned.setUsername(username);
    logReturned.setApplicationCode(applicationCode);
    logReturned.setDescription(description);
    when(logRepository.save(any(Log.class))).thenReturn(logReturned);

    RuntimeException exception =
        Assertions.assertThrows(
            BusinessException.class,
            () -> logService.createLog(action, null, applicationCode, null, null, description));
    Assertions.assertEquals("Alguno de los campos es null.", exception.getMessage());
    verify(logRepository, times(0)).save(any(Log.class));
  }
}
