package com.etl.api.domain.ports;

import com.etl.api.domain.model.DataRecord;

import java.util.List;

public interface DataExtractor {
    List<DataRecord> extract(String sourcePath) throws Exception;
    String getSourceType();
}
