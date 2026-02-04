package com.etl.api.web.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DataRequest {
    @NotBlank
    private String sourcePath;
}