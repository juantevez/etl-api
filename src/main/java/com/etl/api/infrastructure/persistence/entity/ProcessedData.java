package com.etl.api.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "processed_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProcessedData {

    @Id
    private String id;

    @Column(name = "source_type")
    private String sourceType;

    @Column(name = "processed_data", columnDefinition = "TEXT")
    private String processedData;

    @Column(name = "processed_timestamp")
    private long processedTimestamp;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
