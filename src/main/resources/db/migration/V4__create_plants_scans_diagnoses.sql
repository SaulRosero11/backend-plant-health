CREATE TABLE plants (
    id                  UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id             UUID             NOT NULL REFERENCES users(id),
    crop_key            VARCHAR(40)      NOT NULL REFERENCES crop_catalog(crop_key),
    nickname            VARCHAR(100),
    health_status       VARCHAR(20)      NOT NULL,
    current_confidence  DECIMAL(5,2)     NOT NULL DEFAULT 0,
    current_disease     VARCHAR(120),
    treatment_progress  DECIMAL(5,2)     NOT NULL DEFAULT 0,
    next_treatment_at   TIMESTAMP WITH TIME ZONE,
    harvest_estimate_at TIMESTAMP WITH TIME ZONE,
    created_at          TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at          TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    deleted_at          TIMESTAMP WITH TIME ZONE
);

CREATE TABLE scans (
    id             UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    plant_id       UUID             REFERENCES plants(id),
    user_id        UUID             NOT NULL REFERENCES users(id),
    scan_image_url TEXT             NOT NULL,
    scanned_at     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    created_at     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

CREATE TABLE diagnoses (
    id                   UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    scan_id              UUID             NOT NULL UNIQUE REFERENCES scans(id),
    crop_key             VARCHAR(40)      NOT NULL REFERENCES crop_catalog(crop_key),
    crop_confidence      DECIMAL(5,2)     NOT NULL DEFAULT 0,
    health_status        VARCHAR(20)      NOT NULL,
    disease_name         VARCHAR(120),
    disease_confidence   DECIMAL(5,2),
    recommended_treatment TEXT,
    raw_model_output     JSONB,
    created_at           TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

CREATE INDEX        idx_plants_user_id       ON plants(user_id) WHERE deleted_at IS NULL;
CREATE INDEX        idx_plants_crop_key      ON plants(crop_key);
CREATE INDEX        idx_plants_health_status ON plants(health_status);
CREATE INDEX        idx_scans_plant_id       ON scans(plant_id);
CREATE INDEX        idx_scans_user_id        ON scans(user_id);
CREATE UNIQUE INDEX idx_diagnoses_scan_id    ON diagnoses(scan_id);
