package com.etl.api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EtlResult {
    private String jobId;
    private String status;
    private int recordsProcessed;
    private int recordsFailed;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private List<String> errors;
}