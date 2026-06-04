CREATE TABLE treatment_logs (
    id             UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    plant_id       UUID             NOT NULL REFERENCES plants(id),
    diagnosis_id   UUID             REFERENCES diagnoses(id),
    treatment_type VARCHAR(100)     NOT NULL,
    notes          TEXT,
    applied_at     TIMESTAMP WITH TIME ZONE NOT NULL,
    created_at     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_treatment_logs_plant_id ON treatment_logs(plant_id);
