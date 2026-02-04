package com.etl.api.domain.ports;

import com.etl.api.domain.model.DataRecord;
import com.etl.api.domain.model.EtlResult;

import java.util.List;

public interface DataLoader {
    EtlResult load(List<DataRecord> records) throws Exception;
    String getDestinationType();
}