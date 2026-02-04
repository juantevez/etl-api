package com.etl.api.infrastructure.adapter;

import com.etl.api.domain.model.DataRecord;
import com.etl.api.domain.ports.DataTransformer;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Slf4j
@Component
public class JsonDataTransformer implements DataTransformer {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public List<DataRecord> transform(List<DataRecord> records) throws Exception {
        for (DataRecord record : records) {
            Map<String, Object> transformedData = new java.util.HashMap<>(record.getRawData());

            // Example transformations
            transformedData.forEach((key, value) -> {
                if (value instanceof String) {
                    // Trim whitespace
                    transformedData.put(key, ((String) value).trim());

                    // Convert to uppercase for certain fields
                    if (key.equalsIgnoreCase("name") || key.equalsIgnoreCase("category")) {
                        transformedData.put(key, ((String) value).toUpperCase());
                    }
                }
            });

            // Add metadata
            transformedData.put("processed_timestamp", System.currentTimeMillis());
            transformedData.put("source_type", record.getSourceType());

            record.setRawData(transformedData);
        }

        log.info("Transformed {} records", records.size());
        return records;
    }

    @Override
    public String getTransformationType() {
        return "JSON_NORMALIZATION";
    }
}
