package com.etl.api.web.controller;

import com.etl.api.infrastructure.persistence.entity.ProcessedData;
import com.etl.api.infrastructure.persistence.repository.ProcessedDataRepository;
import com.etl.api.web.dto.DataResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/data")
@RequiredArgsConstructor
public class DataController {

    private final ProcessedDataRepository repository;

    @GetMapping
    public ResponseEntity<List<DataResponse>> getAllData(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        Page<ProcessedData> dataPage = repository.findAll(PageRequest.of(page, size));
        List<DataResponse> responses = dataPage.getContent().stream()
                .map(DataResponse::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DataResponse> getDataById(@PathVariable String id) {
        return repository.findById(id)
                .map(DataResponse::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteData(@PathVariable String id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
