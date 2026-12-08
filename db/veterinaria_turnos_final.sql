-- =====================================================================
--  VETERINARIA TURNOS - ENTREGA FINAL (multitabla)
-- =====================================================================
--  Crea la base "veterinaria_turnos" completa con 4 tablas relacionadas:
--
--    cuidadores (1) ──< mascotas (1) ──< turnos >── (1) veterinarios
--
--  - Una mascota pertenece a UN cuidador   (mascotas.idcuidador)
--  - Un turno es de UNA mascota            (turnos.idmascota)
--  - Un turno lo atiende UN veterinario    (turnos.idveterinario)
--  - El cuidador del turno se obtiene a través de la mascota (no se repite).
--
--  Cómo importarlo: en phpMyAdmin, pestaña "Importar" y elegir este archivo
--  (no hace falta seleccionar una base antes, el script la crea).
--
--  ATENCIÓN: borra y vuelve a crear las tablas, así que se pierden los
--  datos que hubiera cargados en la base veterinaria_turnos.
-- =====================================================================

CREATE DATABASE IF NOT EXISTS `veterinaria_turnos`
  DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `veterinaria_turnos`;

SET NAMES utf8mb4;

-- Se borran en orden inverso a las dependencias (primero las "hijas")
DROP TABLE IF EXISTS `turnos`;
DROP TABLE IF EXISTS `mascotas`;
DROP TABLE IF EXISTS `veterinarios`;
DROP TABLE IF EXISTS `cuidadores`;

-- ---------------------------------------------------------------------
-- Tabla cuidadores (dueños de las mascotas)
-- ---------------------------------------------------------------------
CREATE TABLE `cuidadores` (
  `idcuidador` int(11) NOT NULL AUTO_INCREMENT,
  `nombre` varchar(50) NOT NULL,
  `dni` varchar(15) DEFAULT NULL,
  `telefono` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`idcuidador`),
  UNIQUE KEY `uk_cuidador_nombre` (`nombre`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ---------------------------------------------------------------------
-- Tabla veterinarios
-- ---------------------------------------------------------------------
CREATE TABLE `veterinarios` (
  `idveterinario` int(11) NOT NULL AUTO_INCREMENT,
  `nombre` varchar(50) NOT NULL,
  `matricula` varchar(20) DEFAULT NULL,
  `telefono` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`idveterinario`),
  UNIQUE KEY `uk_veterinario_nombre` (`nombre`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ---------------------------------------------------------------------
-- Tabla mascotas (cada una pertenece a un cuidador)
-- ---------------------------------------------------------------------
CREATE TABLE `mascotas` (
  `idmascota` int(11) NOT NULL AUTO_INCREMENT,
  `nombre` varchar(50) NOT NULL,
  `especie` varchar(30) DEFAULT NULL,
  `idcuidador` int(11) NOT NULL,
  PRIMARY KEY (`idmascota`),
  UNIQUE KEY `uk_mascota_cuidador` (`nombre`, `idcuidador`),
  CONSTRAINT `fk_mascota_cuidador` FOREIGN KEY (`idcuidador`)
    REFERENCES `cuidadores` (`idcuidador`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ---------------------------------------------------------------------
-- Tabla turnos (relaciona una mascota con un veterinario en fecha y hora)
-- ---------------------------------------------------------------------
CREATE TABLE `turnos` (
  `idturno` int(11) NOT NULL AUTO_INCREMENT,
  `idmascota` int(11) NOT NULL,
  `idveterinario` int(11) NOT NULL,
  `fecha` date NOT NULL,
  `hora` time NOT NULL,
  `estado` varchar(20) NOT NULL DEFAULT 'ACTIVO',
  PRIMARY KEY (`idturno`),
  CONSTRAINT `fk_turno_mascota` FOREIGN KEY (`idmascota`)
    REFERENCES `mascotas` (`idmascota`),
  CONSTRAINT `fk_turno_veterinario` FOREIGN KEY (`idveterinario`)
    REFERENCES `veterinarios` (`idveterinario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ---------------------------------------------------------------------
-- Datos de ejemplo (los mismos turnos de la entrega anterior)
-- ---------------------------------------------------------------------
INSERT INTO `cuidadores` (`idcuidador`, `nombre`, `dni`, `telefono`) VALUES
(1, 'Juan Perez',       '30111222', '351-4001122'),
(2, 'Maria Gomez',      '28333444', '351-4003344'),
(3, 'Carlos Rodriguez', '33555666', '351-4005566'),
(4, 'Sofia Diaz',       '35777888', '351-4007788'),
(5, 'Pedro Alvarez',    '27999000', '351-4009900');

INSERT INTO `veterinarios` (`idveterinario`, `nombre`, `matricula`, `telefono`) VALUES
(1, 'Ana Fernandez',  'MP-1021', '351-5001010'),
(2, 'Martin Lopez',   'MP-1187', '351-5002020'),
(3, 'Laura Gonzalez', 'MP-1345', '351-5003030');

INSERT INTO `mascotas` (`idmascota`, `nombre`, `especie`, `idcuidador`) VALUES
(1,  'Rocky',  'Perro',  1),
(2,  'Luna',   'Gato',   2),
(3,  'Toby',   'Perro',  3),
(4,  'Nala',   'Gato',   1),
(5,  'Carlos', 'Loro',   4),
(6,  'Mia',    'Gato',   5),
(7,  'Simon',  'Perro',  4),
(8,  'Coco',   'Conejo', 2),
(9,  'Bella',  'Perro',  3),
(10, 'Thor',   'Perro',  5);

INSERT INTO `turnos` (`idturno`, `idmascota`, `idveterinario`, `fecha`, `hora`, `estado`) VALUES
(1,  1,  1, '2026-10-10', '10:30:00', 'ACTIVO'),
(2,  2,  2, '2026-10-10', '10:30:00', 'ACTIVO'),
(3,  3,  3, '2026-10-10', '10:30:00', 'ACTIVO'),
(4,  4,  1, '2026-10-11', '15:00:00', 'ACTIVO'),
(5,  5,  2, '2026-10-12', '09:30:00', 'ACTIVO'),
(6,  6,  3, '2026-10-12', '14:00:00', 'ACTIVO'),
(7,  7,  1, '2026-10-13', '10:00:00', 'ACTIVO'),
(8,  8,  2, '2026-10-13', '16:30:00', 'ACTIVO'),
(9,  9,  3, '2026-10-14', '09:00:00', 'ACTIVO'),
(10, 10, 1, '2026-10-15', '11:30:00', 'CANCELADO');
