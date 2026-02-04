package com.etl.api.config;

import com.etl.api.domain.ports.DataExtractor;
import com.etl.api.domain.ports.DataLoader;
import com.etl.api.domain.ports.DataTransformer;
import com.etl.api.domain.ports.EtlRepository;
import com.etl.api.domain.service.EtlService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EtlConfig {

    @Bean
    public EtlService etlService(
            DataExtractor extractor,
            DataTransformer transformer,
            DataLoader loader,
            EtlRepository repository) {
        return new EtlService(extractor, transformer, loader, repository);
    }
}