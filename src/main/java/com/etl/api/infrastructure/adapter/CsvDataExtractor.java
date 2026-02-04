package com.etl.api.infrastructure.adapter;

import com.etl.api.domain.model.DataRecord;
import com.etl.api.domain.ports.DataExtractor;
import com.opencsv.CSVReader;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
public class CsvDataExtractor implements DataExtractor {

    @Override
    public List<DataRecord> extract(String sourcePath) throws Exception {
        List<DataRecord> records = new ArrayList<>();
        try (CSVReader reader = new CSVReader(new FileReader(sourcePath))) {
            String[] headers = reader.readNext();
            String[] line;
            int recordCount = 0;

            while ((line = reader.readNext()) != null) {
                Map<String, Object> data = new HashMap<>();
                for (int i = 0; i < headers.length && i < line.length; i++) {
                    data.put(headers[i], line[i]);
                }

                DataRecord record = new DataRecord();
                record.setId("CSV_" + recordCount++);
                record.setRawData(data);
                record.setSourceType("CSV");
                record.setTimestamp(System.currentTimeMillis());

                records.add(record);
            }
        }

        log.info("Extracted {} records from CSV", records.size());
        return records;
    }

    @Override
    public String getSourceType() {
        return "CSV";
    }
}

