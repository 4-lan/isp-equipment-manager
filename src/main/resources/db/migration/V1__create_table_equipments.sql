CREATE TABLE equipments
(
    id         BIGSERIAL PRIMARY KEY,
    brand      VARCHAR(255) NOT NULL,
    model      VARCHAR(255) NOT NULL,
    serial     VARCHAR(255) NOT NULL UNIQUE,
    status     VARCHAR(255) NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE
);