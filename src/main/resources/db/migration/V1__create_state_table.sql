CREATE TABLE state(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    code VARCHAR(5) NOT NULL,
    type VARCHAR(20) NOT NULL,

    CONSTRAINT uq_state_name UNIQUE ( name ),
    CONSTRAINT uq_state_code UNIQUE ( code ),
    CONSTRAINT ck_state_type CHECK ( type IN ('STATE', 'UNION_TERRITORY') )
);