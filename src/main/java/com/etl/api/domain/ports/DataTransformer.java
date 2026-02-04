package com.etl.api.domain.ports;

import com.etl.api.domain.model.DataRecord;

import java.util.List;

public interface DataTransformer {
    List<DataRecord> transform(List<DataRecord> records) throws Exception;
    String getTransformationType();
}