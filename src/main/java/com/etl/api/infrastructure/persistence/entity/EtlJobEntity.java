package com.etl.api.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "etl_jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EtlJobEntity {

    @Id
    private String jobId;

    @Column(nullable = false)
    private String status;

    @Column(name = "records_processed")
    private int recordsProcessed;

    @Column(name = "records_failed")
    private int recordsFailed;

    @Column(name = "start_time")
    private LocalDateTime startTime;

    @Column(name = "end_time")
    private LocalDateTime endTime;

    @Column(columnDefinition = "TEXT")
    private String errors;
}
