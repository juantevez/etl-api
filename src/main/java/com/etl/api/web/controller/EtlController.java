package com.etl.api.web.controller;

import com.etl.api.domain.model.EtlResult;
import com.etl.api.domain.service.EtlService;
import com.etl.api.web.dto.EtlStatusResponse;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/etl")
@RequiredArgsConstructor
public class EtlController {

    private final EtlService etlService;

    // ✅ Obtener path desde variable de entorno (configurado en docker-compose)
    @Value("${UPLOAD_DIR:/app/uploads}")
    private String uploadDir;

    @PostConstruct
    public void init() {
        // Crear directorio si no existe
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    @PostMapping("/execute")
    public ResponseEntity<EtlResult> executeEtl(@RequestParam("file") MultipartFile file) throws IOException {
        // ✅ Usar uploadDir en lugar de hardcoded "uploads/"
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);
        file.transferTo(filePath.toFile());

        EtlResult result = etlService.executeEtl(filePath.toString());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/jobs/{jobId}")
    public ResponseEntity<EtlStatusResponse> getJobStatus(@PathVariable String jobId) {
        EtlResult result = etlService.getJobStatus(jobId);
        EtlStatusResponse response = new EtlStatusResponse(result);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/jobs")
    public ResponseEntity<List<EtlResult>> getRecentJobs(
            @RequestParam(defaultValue = "10") int limit) {
        List<EtlResult> jobs = etlService.getRecentJobs(limit);
        return ResponseEntity.ok(jobs);
    }
}
