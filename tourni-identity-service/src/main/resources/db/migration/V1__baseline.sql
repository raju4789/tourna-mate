-- Baseline schema for the identity service (identity_db).
-- Captures the schema previously created by Hibernate's ddl-auto=update so that
-- the schema is now owned by Flyway and Hibernate only validates it.

CREATE TABLE app_user (
    username            VARCHAR(255) NOT NULL,
    email               VARCHAR(255) NOT NULL,
    first_name          VARCHAR(255) NOT NULL,
    is_active           BIT(1)       NOT NULL,
    last_name           VARCHAR(255) NULL,
    password            VARCHAR(255) NOT NULL,
    record_created_by   VARCHAR(255) NOT NULL,
    record_created_date DATETIME(6)  NOT NULL,
    record_updated_by   VARCHAR(255) NULL,
    record_updated_date DATETIME(6)  NULL,
    token_version       INT          NOT NULL,
    version             BIGINT       NULL,
    PRIMARY KEY (username),
    CONSTRAINT uk_app_user_email UNIQUE (email)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE user_roles (
    username VARCHAR(255) NOT NULL,
    role     ENUM ('ADMIN','USER') NULL,
    KEY idx_user_roles_username (username),
    CONSTRAINT fk_user_roles_username FOREIGN KEY (username) REFERENCES app_user (username)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;
