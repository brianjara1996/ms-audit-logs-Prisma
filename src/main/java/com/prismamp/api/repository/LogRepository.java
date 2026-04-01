package com.prismamp.api.repository;

import com.prismamp.api.model.ELog;
import com.prismamp.api.repository.model.Log;
import java.sql.Date;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface LogRepository extends JpaRepository<Log, Long> {

  @Query(
      value =
          "SELECT new com.prismamp.api.repository.model.Log(L.id, L.entity, "
              + "L.timestamp, L.action, L.username, L.applicationCode, L.affectedUser, L.description) "
              + "FROM Log L WHERE "
              + "( :auditEventId IS NULL OR L.id = :auditEventId) AND "
              + "( :entity IS NULL OR L.entity = :entity) AND"
              + "( :from IS NULL OR L.timestamp >= :from ) AND "
              + "( :to IS NULL OR L.timestamp <= :to ) AND "
              + "( :action IS NULL OR L.action = :action ) AND "
              + "( :performedBy IS NULL OR L.username = :performedBy ) AND "
              + "( :applicationCode IS NULL OR L.applicationCode = :applicationCode ) AND "
              + "( :affectedUser IS NULL OR L.affectedUser = :affectedUser ) AND "
              + "( :description IS NULL OR L.description = :description )",
      nativeQuery = false)
  List<Log> getLogs(
      @Param("auditEventId") Long auditEventId,
      @Param("from") Date from,
      @Param("to") Date to,
      @Param("entity") String entity,
      @Param("action") ELog action,
      @Param("performedBy") String performedBy,
      @Param("applicationCode") String applicationCode,
      @Param("affectedUser") String affectedUser,
      @Param("description") String description);
}
