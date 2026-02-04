package com.etl.api.web.dto;

import com.etl.api.infrastructure.persistence.entity.ProcessedData;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DataResponse {
    private String id;
    private String sourceType;
    private String processedData;
    private long processedTimestamp;
    private LocalDateTime createdAt;

    public static DataResponse fromEntity(ProcessedData entity) {
        DataResponse response = new DataResponse();
        response.setId(entity.getId());
        response.setSourceType(entity.getSourceType());
        response.setProcessedData(entity.getProcessedData());
        response.setProcessedTimestamp(entity.getProcessedTimestamp());
        response.setCreatedAt(entity.getCreatedAt());
        return response;
    }
}