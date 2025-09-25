CREATE TABLE short_url (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(16) UNIQUE NOT NULL,
    long_url TEXT NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    expires_at TIMESTAMPTZ,
    clicks BIGINT NOT NULL DEFAULT 0
);

CREATE INDEX idx_short_url_code ON short_url(code);

CREATE TABLE click_event (
    id BIGSERIAL PRIMARY KEY,
    short_url_id BIGINT NOT NULL REFERENCES short_url(id) ON DELETE CASCADE,
    clicked_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    ip VARCHAR(64),
    user_agent TEXT
);

CREATE INDEX idx_click_event_short_url_id ON click_event(short_url_id);
