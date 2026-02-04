package com.etl.api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DataRecord {
    private String id;
    private Map<String, Object> rawData;
    private String sourceType;
    private long timestamp;
}