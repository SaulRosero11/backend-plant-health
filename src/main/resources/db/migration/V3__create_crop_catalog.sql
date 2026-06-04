CREATE TABLE crop_catalog (
    crop_key          VARCHAR(40)  PRIMARY KEY,
    display_name_es   VARCHAR(80)  NOT NULL,
    display_name_en   VARCHAR(80)  NOT NULL,
    aesthetic_image_url TEXT,
    harvest_cycle_days INT,
    created_at        TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);
