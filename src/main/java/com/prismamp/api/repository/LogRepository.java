package com.prismamp.api.repository;

import com.prismamp.api.repository.model.Log;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface LogRepository extends JpaRepository<Log, Long> {

  @Query(
      value =
          "SELECT L FROM Log L WHERE "
              + "( :performedBy IS NULL OR L.username = :performedBy ) AND "
              + "( :bankCodes IS NULL OR L.entity IN :bankCodes ) AND "
              + "( :startDate IS NULL OR L.timestamp >= :startDate ) AND "
              + "( :endDate IS NULL OR L.timestamp <= :endDate )",
      nativeQuery = false)
  Page<Log> getLogs(
      @Param("performedBy") String performedBy,
      @Param("bankCodes") List<String> bankCodes,
      @Param("startDate") LocalDateTime startDate,
      @Param("endDate") LocalDateTime endDate,
      Pageable pageable);
}
