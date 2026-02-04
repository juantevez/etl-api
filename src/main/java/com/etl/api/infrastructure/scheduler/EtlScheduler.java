package com.etl.api.infrastructure.scheduler;

import com.etl.api.domain.model.EtlResult;
import com.etl.api.domain.service.EtlService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.File;

@Slf4j
@Component
@RequiredArgsConstructor
public class EtlScheduler {

    private final EtlService etlService;

    @Value("${etl.scheduled.enabled:false}")
    private boolean enabled;

    @Value("${etl.scheduled.source-path:/data/daily.csv}")
    private String sourcePath;

    @Scheduled(cron = "${etl.scheduled.cron:0 0 2 * * *}")
    public void runScheduledEtl() {
        if (!enabled) {
            log.info("Scheduled ETL is disabled");
            return;
        }

        File sourceFile = new File(sourcePath);
        if (!sourceFile.exists()) {
            log.warn("Scheduled ETL source file not found: {}", sourcePath);
            return;
        }

        log.info("Starting scheduled ETL job for file: {}", sourcePath);
        try {
            EtlResult result = etlService.executeEtl(sourcePath);
            log.info("Scheduled ETL completed: {} - Processed: {}, Failed: {}",
                    result.getStatus(),
                    result.getRecordsProcessed(),
                    result.getRecordsFailed());
        } catch (Exception e) {
            log.error("Scheduled ETL failed for file: {}", sourcePath, e);
        }
    }
}
