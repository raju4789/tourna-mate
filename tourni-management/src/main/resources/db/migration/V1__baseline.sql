-- Baseline schema for the management service (management_db).
-- Captures the schema previously created by Hibernate's ddl-auto=update so that
-- the schema is now owned by Flyway and Hibernate only validates it.

CREATE TABLE tournament_type (
    tournament_type_id  BIGINT       NOT NULL AUTO_INCREMENT,
    is_active           BIT(1)       NOT NULL,
    record_created_by   VARCHAR(255) NOT NULL,
    record_created_date DATETIME(6)  NOT NULL,
    record_updated_by   VARCHAR(255) NULL,
    record_updated_date DATETIME(6)  NULL,
    version             BIGINT       NULL,
    tournament_type     VARCHAR(255) NOT NULL,
    PRIMARY KEY (tournament_type_id),
    CONSTRAINT uk_tournament_type_type UNIQUE (tournament_type)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE tournament (
    tournament_id            BIGINT       NOT NULL AUTO_INCREMENT,
    is_active                BIT(1)       NOT NULL,
    record_created_by        VARCHAR(255) NOT NULL,
    record_created_date      DATETIME(6)  NOT NULL,
    record_updated_by        VARCHAR(255) NULL,
    record_updated_date      DATETIME(6)  NULL,
    version                  BIGINT       NULL,
    maximum_overs_per_match  INT          NOT NULL,
    tournament_description   VARCHAR(255) NULL,
    tournament_name          VARCHAR(255) NOT NULL,
    tournament_type_id       BIGINT       NOT NULL,
    tournament_year          INT          NOT NULL,
    PRIMARY KEY (tournament_id),
    CONSTRAINT uk_tournament_name UNIQUE (tournament_name)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE team (
    team_id            BIGINT       NOT NULL AUTO_INCREMENT,
    is_active          BIT(1)       NOT NULL,
    record_created_by  VARCHAR(255) NOT NULL,
    record_created_date DATETIME(6) NOT NULL,
    record_updated_by  VARCHAR(255) NULL,
    record_updated_date DATETIME(6) NULL,
    version            BIGINT       NULL,
    team_name          VARCHAR(255) NOT NULL,
    team_owner         VARCHAR(255) NOT NULL,
    PRIMARY KEY (team_id),
    CONSTRAINT uk_team_name UNIQUE (team_name)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE team_to_tournament_mapping (
    mapping_id          BIGINT      NOT NULL AUTO_INCREMENT,
    is_active           BIT(1)      NOT NULL,
    record_created_by   VARCHAR(255) NOT NULL,
    record_created_date DATETIME(6) NOT NULL,
    record_updated_by   VARCHAR(255) NULL,
    record_updated_date DATETIME(6) NULL,
    version             BIGINT      NULL,
    team_id             BIGINT      NULL,
    tournament_id       BIGINT      NULL,
    PRIMARY KEY (mapping_id),
    CONSTRAINT uk_team_tournament UNIQUE (team_id, tournament_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE team_stats (
    team_stats_id       BIGINT      NOT NULL AUTO_INCREMENT,
    is_active           BIT(1)      NOT NULL,
    record_created_by   VARCHAR(255) NOT NULL,
    record_created_date DATETIME(6) NOT NULL,
    record_updated_by   VARCHAR(255) NULL,
    record_updated_date DATETIME(6) NULL,
    version             BIGINT      NULL,
    team_id             BIGINT      NOT NULL,
    total_overs_bowled  DOUBLE      NOT NULL,
    total_runs_conceded INT         NOT NULL,
    total_runs_scored   INT         NOT NULL,
    total_overs_played  DOUBLE      NOT NULL,
    tournament_id       BIGINT      NOT NULL,
    PRIMARY KEY (team_stats_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE points_table (
    points_table_id     BIGINT      NOT NULL AUTO_INCREMENT,
    is_active           BIT(1)      NOT NULL,
    record_created_by   VARCHAR(255) NOT NULL,
    record_created_date DATETIME(6) NOT NULL,
    record_updated_by   VARCHAR(255) NULL,
    record_updated_date DATETIME(6) NULL,
    version             BIGINT      NULL,
    lost                INT         NOT NULL,
    net_match_rate      DOUBLE      NOT NULL,
    no_result           INT         NOT NULL,
    played              INT         NOT NULL,
    points              INT         NOT NULL,
    team_id             BIGINT      NOT NULL,
    tied                INT         NOT NULL,
    tournament_id       BIGINT      NOT NULL,
    won                 INT         NOT NULL,
    PRIMARY KEY (points_table_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE match_result (
    match_id               BIGINT       NOT NULL AUTO_INCREMENT,
    is_active              BIT(1)       NOT NULL,
    record_created_by      VARCHAR(255) NOT NULL,
    record_created_date    DATETIME(6)  NOT NULL,
    record_updated_by      VARCHAR(255) NULL,
    record_updated_date    DATETIME(6)  NULL,
    version                BIGINT       NULL,
    loser_team_id          BIGINT       NOT NULL,
    match_number           BIGINT       NOT NULL,
    match_result_status    VARCHAR(255) NOT NULL,
    team_one_id            BIGINT       NOT NULL,
    team_one_overs_played  DOUBLE       NOT NULL,
    team_one_score         INT          NOT NULL,
    team_one_wickets       INT          NOT NULL,
    team_two_id            BIGINT       NOT NULL,
    team_two_overs_played  DOUBLE       NOT NULL,
    team_two_score         INT          NOT NULL,
    team_two_wickets       INT          NOT NULL,
    tournament_id          BIGINT       NOT NULL,
    winner_team_id         BIGINT       NOT NULL,
    PRIMARY KEY (match_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;
