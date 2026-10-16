CREATE TABLE app_users (
    id BIGINT PRIMARY KEY,
    username VARCHAR(64) NOT NULL UNIQUE,
    password_md5 VARCHAR(32) NOT NULL,
    role VARCHAR(16) NOT NULL
);

CREATE TABLE invoices (
    id BIGINT PRIMARY KEY,
    supplier VARCHAR(128) NOT NULL,
    amount DECIMAL(12, 2) NOT NULL,
    status VARCHAR(16) NOT NULL,
    created_by BIGINT NOT NULL,
    issued_on DATE NOT NULL
);
