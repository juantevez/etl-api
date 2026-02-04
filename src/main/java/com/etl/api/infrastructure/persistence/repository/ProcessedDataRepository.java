package com.etl.api.infrastructure.persistence.repository;

import com.etl.api.infrastructure.persistence.entity.ProcessedData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProcessedDataRepository extends JpaRepository<ProcessedData, String> {
}