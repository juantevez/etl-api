package com.etl.api.infrastructure.adapter;

import com.etl.api.domain.model.EtlResult;
import com.etl.api.domain.ports.EtlRepository;
import com.etl.api.infrastructure.persistence.entity.EtlJobEntity;
import com.etl.api.infrastructure.persistence.repository.EtlJobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class JpaEtlRepository implements EtlRepository {

    private final EtlJobRepository repository;

    @Override
    public EtlResult save(EtlResult result) {
        EtlJobEntity entity = mapToEntity(result);
        EtlJobEntity saved = repository.save(entity);
        return mapToModel(saved);
    }

    @Override
    public Optional<EtlResult> findById(String jobId) {
        return repository.findById(jobId)
                .map(this::mapToModel);
    }

    @Override
    public List<EtlResult> findAll() {
        return repository.findAll().stream()
                .map(this::mapToModel)
                .collect(Collectors.toList());
    }

    @Override
    public List<EtlResult> findRecent(int limit) {
        return repository.findTopByOrderByStartTimeDesc(limit).stream()
                .map(this::mapToModel)
                .collect(Collectors.toList());
    }

    private EtlJobEntity mapToEntity(EtlResult model) {
        EtlJobEntity entity = new EtlJobEntity();
        entity.setJobId(model.getJobId());
        entity.setStatus(model.getStatus());
        entity.setRecordsProcessed(model.getRecordsProcessed());
        entity.setRecordsFailed(model.getRecordsFailed());
        entity.setStartTime(model.getStartTime());
        entity.setEndTime(model.getEndTime());
        entity.setErrors(model.getErrors() != null ?
                String.join(";", model.getErrors()) : null);
        return entity;
    }

    private EtlResult mapToModel(EtlJobEntity entity) {
        EtlResult model = new EtlResult();
        model.setJobId(entity.getJobId());
        model.setStatus(entity.getStatus());
        model.setRecordsProcessed(entity.getRecordsProcessed());
        model.setRecordsFailed(entity.getRecordsFailed());
        model.setStartTime(entity.getStartTime());
        model.setEndTime(entity.getEndTime());
        model.setErrors(entity.getErrors() != null ?
                List.of(entity.getErrors().split(";")) : List.of());
        return model;
    }
}
