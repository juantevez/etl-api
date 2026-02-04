package com.etl.api.infrastructure.persistence.repository;

import com.etl.api.infrastructure.persistence.entity.EtlJobEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EtlJobRepository extends JpaRepository<EtlJobEntity, String> {

    @Query("SELECT e FROM EtlJobEntity e ORDER BY e.startTime DESC")
    List<EtlJobEntity> findTopByOrderByStartTimeDesc(int limit);
}
