-- =============================================
--  Base de datos: arriendos_db
--  Ejercicio: Gestión de Arriendos de Vehículos
-- =============================================
SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS arriendos_db
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE arriendos_db;

DROP TABLE IF EXISTS arriendo;

CREATE TABLE arriendo (
    codigo      VARCHAR(7)  NOT NULL PRIMARY KEY,
    cliente     VARCHAR(60) NOT NULL,
    dias        INT(11)     NOT NULL,
    valorDiario INT(11)     NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
