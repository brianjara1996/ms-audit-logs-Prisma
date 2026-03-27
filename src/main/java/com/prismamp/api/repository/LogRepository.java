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
          "SELECT new com.prismamp.api.repository.model.Log(L.id, L.applicationId, "
              + "L.timestamp, L.action, L.username, L.applicationCode, L.description) "
              + "FROM Log L WHERE "
              + "( :applicationId IS NULL OR L.applicationId = :applicationId) AND"
              + "( :from IS NULL OR L.timestamp >= :from ) AND "
              + "( :to IS NULL OR L.timestamp <= :to ) AND "
              + "( :action IS NULL OR L.action = :action ) AND "
              + "( :username IS NULL OR L.username = :username ) AND "
              + "( :applicationCode IS NULL OR L.applicationCode = :applicationCode )",
      nativeQuery = false)
  List<Log> getLogs(
      @Param("from") Date from,
      @Param("to") Date to,
      @Param("applicationId") String applicationId,
      @Param("action") ELog action,
      @Param("username") String username,
      @Param("applicationCode") String applicationCode);
}
