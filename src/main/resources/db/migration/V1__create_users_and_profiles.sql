CREATE TABLE users (
    id                   UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    email                VARCHAR(255)      NOT NULL UNIQUE,
    password_hash        VARCHAR(255)      NOT NULL,
    account_status       VARCHAR(30)       NOT NULL DEFAULT 'PENDING_VERIFICATION',
    email_verified       BOOLEAN           NOT NULL DEFAULT FALSE,
    usage_type           VARCHAR(20),
    onboarding_completed BOOLEAN           NOT NULL DEFAULT FALSE,
    created_at           TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at           TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    deleted_at           TIMESTAMP WITH TIME ZONE
);

CREATE TABLE user_profiles (
    user_id            UUID             PRIMARY KEY REFERENCES users(id),
    full_name          VARCHAR(150)     NOT NULL,
    avatar_url         TEXT,
    notification_prefs JSONB            NOT NULL DEFAULT '{"treatment":true,"harvest":true,"watering":false}',
    updated_at         TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_users_email ON users(email);
