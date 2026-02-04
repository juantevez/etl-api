package com.etl.api.domain.ports;

import com.etl.api.domain.model.EtlResult;

import java.util.List;
import java.util.Optional;

public interface EtlRepository {
    EtlResult save(EtlResult result);
    Optional<EtlResult> findById(String jobId);
    List<EtlResult> findAll();
    List<EtlResult> findRecent(int limit);
}
