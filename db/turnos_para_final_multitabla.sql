-- =====================================================================
--  ENTREGA FINAL - NO IMPORTAR TODAVÍA
-- =====================================================================
--  Agrega las tablas mascotas, cuidadores y veterinarios a la base
--  "veterinaria_turnos" y las llena con los datos que ya existen en la
--  tabla "turnos". No modifica ni borra nada de la tabla "turnos", así
--  que la aplicación sigue funcionando igual después de ejecutarlo.
--
--  Para activar la funcionalidad:
--    1. Importar este script en phpMyAdmin (con la base
--       veterinaria_turnos seleccionada).
--    2. En src/conexion/Config.java poner MODO_MULTITABLA = true.
--
--  Se puede ejecutar más de una vez sin duplicar datos.
-- =====================================================================

CREATE TABLE IF NOT EXISTS `cuidadores` (
  `idcuidador` int(11) NOT NULL AUTO_INCREMENT,
  `nombre` varchar(50) NOT NULL,
  `dni` varchar(15) DEFAULT NULL,
  `telefono` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`idcuidador`),
  UNIQUE KEY `uk_cuidador_nombre` (`nombre`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS `veterinarios` (
  `idveterinario` int(11) NOT NULL AUTO_INCREMENT,
  `nombre` varchar(50) NOT NULL,
  `matricula` varchar(20) DEFAULT NULL,
  `telefono` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`idveterinario`),
  UNIQUE KEY `uk_veterinario_nombre` (`nombre`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS `mascotas` (
  `idmascota` int(11) NOT NULL AUTO_INCREMENT,
  `nombre` varchar(50) NOT NULL,
  `especie` varchar(30) DEFAULT NULL,
  `idcuidador` int(11) NOT NULL,
  PRIMARY KEY (`idmascota`),
  UNIQUE KEY `uk_mascota_cuidador` (`nombre`, `idcuidador`),
  CONSTRAINT `fk_mascota_cuidador` FOREIGN KEY (`idcuidador`)
    REFERENCES `cuidadores` (`idcuidador`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Pasa los datos que ya están cargados en los turnos a las tablas nuevas
INSERT IGNORE INTO `cuidadores` (`nombre`)
  SELECT DISTINCT `cuidador` FROM `turnos`;

INSERT IGNORE INTO `veterinarios` (`nombre`)
  SELECT DISTINCT `veterinario` FROM `turnos`;

INSERT IGNORE INTO `mascotas` (`nombre`, `idcuidador`)
  SELECT DISTINCT t.`mascota`, c.`idcuidador`
  FROM `turnos` t
  JOIN `cuidadores` c ON c.`nombre` = t.`cuidador`;
