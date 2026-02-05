CREATE DATABASE quanligdnd;
USE quanligdnd;

CREATE TABLE customer
(
    id    BIGINT AUTO_INCREMENT PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    phone VARCHAR(20)  NOT NULL,
    email VARCHAR(100) NOT NULL
);

CREATE TABLE transaction
(
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    code             VARCHAR(20)             NOT NULL UNIQUE, -- MGD-XXXX
    service_type     ENUM ('DAT', 'NHA_DAT') NOT NULL,
    transaction_date DATE                    NOT NULL,
    price            BIGINT                  NOT NULL,
    area             DOUBLE                  NOT NULL,

    customer_id      BIGINT                  NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customer (id)
);

INSERT INTO customer (name, phone, email)
VALUES ('Nguyễn Văn A', '0901111111', 'a@gmail.com'),
       ('Trần Thị B', '0902222222', 'b@gmail.com'),
       ('Lê Văn C', '0903333333', 'c@gmail.com');
INSERT INTO transaction (code, service_type, transaction_date, price, area, customer_id)
VALUES ('MGD-1001', 'DAT', '2026-12-01', 600000, 50, 1),
       ('MGD-1002', 'NHA_DAT', '2026-12-05', 1200000, 80, 2),
       ('MGD-1003', 'DAT', '2026-12-10', 700000, 40, 1);
