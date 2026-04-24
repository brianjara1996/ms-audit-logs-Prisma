package com.prismamp.api.service;

import com.prismamp.api.exception.BusinessException;
import com.prismamp.api.model.AuditLogResponse;
import com.prismamp.api.model.ELog;
import com.prismamp.api.model.PageResponse;
import com.prismamp.api.repository.LogRepository;
import com.prismamp.api.repository.model.Log;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LogService {

  @Autowired LogRepository logRepository;

  public PageResponse<AuditLogResponse> getLogs(
      String performedBy,
      LocalDate startDate,
      LocalDate endDate,
      Integer page,
      Integer size) {
    LocalDateTime startDateTime = startDate != null ? startDate.atStartOfDay() : null;
    LocalDateTime endDateTime = endDate != null ? endDate.atTime(23, 59, 59) : null;

    Page<Log> logsPage =
        logRepository.getLogs(performedBy, startDateTime, endDateTime, PageRequest.of(page, size));

    List<AuditLogResponse> content =
        logsPage.getContent().stream().map(this::toAuditLogResponse).toList();

    PageResponse<AuditLogResponse> pageResponse = new PageResponse<>();
    pageResponse.setContent(content);
    pageResponse.setTotalPages(logsPage.getTotalPages());
    pageResponse.setTotalElements(logsPage.getTotalElements());
    pageResponse.setPageable(new PageResponse.PageableInfo(page, size));
    return pageResponse;
  }

  public void createLog(
      ELog action,
      String username,
      String applicationCode,
      String entity,
      String affectedUser,
      String description) {
    if (action == null || username == null || applicationCode == null || description == null) {
      throw new BusinessException("Alguno de los campos es null.");
    }
    Log log = new Log();
    log.setAction(action);
    log.setUsername(username);
    log.setApplicationCode(applicationCode);
    log.setEntity(entity);
    log.setAffectedUser(affectedUser);
    log.setDescription(description);
    logRepository.save(log);
  }

  private AuditLogResponse toAuditLogResponse(Log log) {
    AuditLogResponse response = new AuditLogResponse();
    response.setAuditEventId(log.getId());
    response.setEventDate(log.getTimestamp());
    response.setActionId(log.getAction() != null ? log.getAction().name() : null);
    response.setApplicationCode(log.getApplicationCode());
    response.setDescription(log.getDescription());
    response.setEntity(log.getEntity());
    response.setPerformedBy(log.getUsername());
    response.setAffectedUser(log.getAffectedUser());
    return response;
  }
}
