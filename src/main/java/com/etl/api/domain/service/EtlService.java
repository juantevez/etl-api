package com.etl.api.domain.service;

import com.etl.api.domain.model.DataRecord;
import com.etl.api.domain.model.EtlResult;
import com.etl.api.domain.ports.DataExtractor;
import com.etl.api.domain.ports.DataLoader;
import com.etl.api.domain.ports.DataTransformer;
import com.etl.api.domain.ports.EtlRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class EtlService {

    private final DataExtractor extractor;
    private final DataTransformer transformer;
    private final DataLoader loader;
    private final EtlRepository repository;

    public EtlResult executeEtl(String sourcePath) {
        String jobId = UUID.randomUUID().toString();
        EtlResult result = new EtlResult();
        result.setJobId(jobId);
        result.setStartTime(LocalDateTime.now());
        result.setStatus("RUNNING");

        try {
            log.info("Starting ETL job: {}", jobId);

            // Extract
            log.info("Extracting data from: {}", sourcePath);
            List<DataRecord> extractedData = extractor.extract(sourcePath);
            log.info("Extracted {} records", extractedData.size());

            // Transform
            log.info("Transforming data");
            List<DataRecord> transformedData = transformer.transform(extractedData);
            log.info("Transformed {} records", transformedData.size());

            // Load
            log.info("Loading data");
            EtlResult loadResult = loader.load(transformedData);

            result.setRecordsProcessed(loadResult.getRecordsProcessed());
            result.setRecordsFailed(loadResult.getRecordsFailed());
            result.setErrors(loadResult.getErrors());
            result.setStatus("COMPLETED");

        } catch (Exception e) {
            log.error("ETL job failed: {}", jobId, e);
            result.setStatus("FAILED");
            result.setErrors(List.of(e.getMessage()));
        } finally {
            result.setEndTime(LocalDateTime.now());
            repository.save(result);
        }

        return result;
    }

    public EtlResult getJobStatus(String jobId) {
        return repository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found: " + jobId));
    }

    public List<EtlResult> getRecentJobs(int limit) {
        return repository.findRecent(limit);
    }
}
