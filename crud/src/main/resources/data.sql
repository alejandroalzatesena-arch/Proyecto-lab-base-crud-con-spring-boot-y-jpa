CREATE DATABASE IF NOT EXISTS crud_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_general_ci;

USE crud_db;


CREATE TABLE IF NOT EXISTS personas (
    documento VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    edad INT,
    profesion VARCHAR(100),
    password VARCHAR(255),
    tipo TINYINT
);


INSERT IGNORE INTO personas
(documento, nombre, telefono, edad, profesion, password, tipo)
VALUES
('admin', 'Administrador', 'NA', 0, 'NA', 'admin', 1);

INSERT IGNORE INTO personas
(documento, nombre, telefono, edad, profesion, password, tipo)
VALUES
('111', 'Cristian David Henao', '345345', 33, 'Ingeniero', '111', 1);

INSERT IGNORE INTO personas
(documento, nombre, telefono, edad, profesion, password, tipo)
VALUES
('222', 'Juan Martin Orozco', '2342342', 21, 'Estudiante', '222', 2);