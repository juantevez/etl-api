package com.etl.api.web.dto;

import com.etl.api.domain.model.EtlResult;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class EtlStatusResponse {
    private String jobId;
    private String status;
    private int recordsProcessed;
    private int recordsFailed;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private List<String> errors;
    private double durationSeconds;

    public EtlStatusResponse(EtlResult result) {
        this.jobId = result.getJobId();
        this.status = result.getStatus();
        this.recordsProcessed = result.getRecordsProcessed();
        this.recordsFailed = result.getRecordsFailed();
        this.startTime = result.getStartTime();
        this.endTime = result.getEndTime();
        this.errors = result.getErrors();

        if (result.getStartTime() != null && result.getEndTime() != null) {
            this.durationSeconds =
                    java.time.Duration.between(result.getStartTime(), result.getEndTime())
                            .getSeconds();
        }
    }
}
