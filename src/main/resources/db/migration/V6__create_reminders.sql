CREATE TABLE reminders (
    id            UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id       UUID             NOT NULL REFERENCES users(id),
    plant_id      UUID             REFERENCES plants(id),
    reminder_type VARCHAR(20)      NOT NULL,
    due_at        TIMESTAMP WITH TIME ZONE NOT NULL,
    is_done       BOOLEAN          NOT NULL DEFAULT FALSE,
    notes         TEXT,
    created_at    TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at    TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_reminders_user_due  ON reminders(user_id, due_at) WHERE is_done = FALSE;
CREATE INDEX idx_reminders_plant_id  ON reminders(plant_id) WHERE plant_id IS NOT NULL;
