package com.prismamp.api.service;

import com.prismamp.api.exception.BusinessException;
import com.prismamp.api.model.ELog;
import com.prismamp.api.repository.LogRepository;
import com.prismamp.api.repository.model.Log;
import java.sql.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LogService {

  @Autowired LogRepository logRepository;

  public List<Log> getLogs(
      Long auditEventId,
      Date from,
      Date to,
      String entity,
      ELog action,
      String performedBy,
      String applicationCode,
      String affectedUser,
      String description) {
    return logRepository.getLogs(
        auditEventId,
        from,
        to,
        entity,
        action,
        performedBy,
        applicationCode,
        affectedUser,
        description);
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
}
