-- docker/postgres/init.sql
CREATE TABLE IF NOT EXISTS processed_data (
    id VARCHAR(255) PRIMARY KEY,
    source_type VARCHAR(100) NOT NULL,
    processed_data TEXT NOT NULL,
    processed_timestamp BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS etl_jobs (
    job_id VARCHAR(255) PRIMARY KEY,
    status VARCHAR(50) NOT NULL,
    records_processed INTEGER DEFAULT 0,
    records_failed INTEGER DEFAULT 0,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP,
    errors TEXT
);

-- Índices para performance
CREATE INDEX IF NOT EXISTS idx_processed_data_created_at ON processed_data(created_at DESC);
CREATE INDEX IF NOT EXISTS idx_etl_jobs_start_time ON etl_jobs(start_time DESC);
CREATE INDEX IF NOT EXISTS idx_etl_jobs_status ON etl_jobs(status);