package com.prismamp.api.repository;

import com.prismamp.api.repository.model.ApplicationGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationGroupRepository extends JpaRepository<ApplicationGroup, Long> {}
