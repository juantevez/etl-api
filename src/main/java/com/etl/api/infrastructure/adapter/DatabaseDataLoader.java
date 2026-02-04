package com.etl.api.infrastructure.adapter;

import com.etl.api.domain.model.DataRecord;
import com.etl.api.domain.model.EtlResult;
import com.etl.api.domain.ports.DataLoader;
import com.etl.api.infrastructure.persistence.repository.ProcessedDataRepository;
import com.etl.api.infrastructure.persistence.entity.ProcessedData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DatabaseDataLoader implements DataLoader {

    private final ProcessedDataRepository repository;

    @Override
    @Transactional
    public EtlResult load(List<DataRecord> records) throws Exception {
        EtlResult result = new EtlResult();
        int successCount = 0;
        int failureCount = 0;
        List<String> errors = new ArrayList<>();

        for (DataRecord record : records) {
            try {
                ProcessedData entity = new ProcessedData();
                entity.setId(record.getId());
                entity.setSourceType(record.getSourceType());
                entity.setProcessedData(record.getRawData().toString());
                entity.setProcessedTimestamp(record.getTimestamp());

                repository.save(entity);
                successCount++;

            } catch (Exception e) {
                log.error("Failed to load record: {}", record.getId(), e);
                failureCount++;
                errors.add("Record " + record.getId() + ": " + e.getMessage());
            }
        }

        result.setRecordsProcessed(successCount);
        result.setRecordsFailed(failureCount);
        result.setErrors(errors);

        log.info("Loaded {} records successfully, {} failed", successCount, failureCount);
        return result;
    }

    @Override
    public String getDestinationType() {
        return "POSTGRESQL";
    }
}
