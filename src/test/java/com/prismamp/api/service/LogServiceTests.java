package com.prismamp.api.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.prismamp.api.exception.BusinessException;
import com.prismamp.api.model.AuditLogResponse;
import com.prismamp.api.model.ELog;
import com.prismamp.api.model.PageResponse;
import com.prismamp.api.repository.LogRepository;
import com.prismamp.api.repository.model.Log;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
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
    String entity = "B000007";
    String affectedUser = "B007.User";
    Log logReturned = new Log();
    logReturned.setId(1L);
    logReturned.setTimestamp(LocalDateTime.now());
    logReturned.setAction(action);
    logReturned.setUsername(username);
    logReturned.setApplicationCode(applicationCode);
    logReturned.setEntity(entity);
    logReturned.setAffectedUser(affectedUser);
    logReturned.setDescription(description);
    when(logRepository.getLogs(
            any(String.class),
            any(List.class),
            any(LocalDateTime.class),
            any(LocalDateTime.class),
            any(PageRequest.class)))
        .thenReturn(new PageImpl<>(List.of(logReturned), PageRequest.of(0, 10), 1));

    PageResponse<AuditLogResponse> result =
        logService.getLogs(
            "aUsername",
            List.of("APP2", "APP3"),
            LocalDate.now().minusDays(1),
            LocalDate.now(),
            0,
            10);
    verify(logRepository, times(1))
        .getLogs(
            any(String.class),
            any(List.class),
            any(LocalDateTime.class),
            any(LocalDateTime.class),
            any(PageRequest.class));
    Assertions.assertEquals(1, result.getContent().size());
    Assertions.assertEquals("INFO", result.getContent().getFirst().getActionId());
    Assertions.assertEquals(username, result.getContent().getFirst().getPerformedBy());
    Assertions.assertEquals(applicationCode, result.getContent().getFirst().getApplicationCode());
  }

  @Test
  void testGetLogs_WithEmptyBankCodes() {
    PageResponse<AuditLogResponse> result =
        logService.getLogs(
            "aUsername", List.of(), LocalDate.now().minusDays(1), LocalDate.now(), 0, 10);

    Assertions.assertEquals(0, result.getContent().size());
    Assertions.assertEquals(0L, result.getTotalElements());
    verify(logRepository, times(0))
        .getLogs(
            any(String.class),
            any(List.class),
            any(LocalDateTime.class),
            any(LocalDateTime.class),
            any(PageRequest.class));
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
