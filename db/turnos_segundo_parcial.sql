-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 15-10-2026 a las 01:07:58
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `veterinaria_turnos`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `turnos`
--

CREATE TABLE `turnos` (
  `idturno` int(11) NOT NULL,
  `mascota` varchar(50) NOT NULL,
  `veterinario` varchar(50) NOT NULL,
  `cuidador` varchar(50) NOT NULL,
  `fecha` date NOT NULL,
  `hora` time NOT NULL,
  `estado` varchar(20) NOT NULL DEFAULT 'ACTIVO'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `turnos`
--

INSERT INTO `turnos` (`idturno`, `mascota`, `veterinario`, `cuidador`, `fecha`, `hora`, `estado`) VALUES
(1, 'Rocky', 'Ana Fernandez', 'Juan Perez', '2026-10-10', '10:30:00', 'ACTIVO'),
(2, 'Luna', 'Martin Lopez', 'Maria Gomez', '2026-10-10', '10:30:00', 'ACTIVO'),
(3, 'Toby', 'Laura Gonzalez', 'Carlos Rodriguez', '2026-10-10', '10:30:00', 'ACTIVO'),
(4, 'Nala', 'Ana Fernandez', 'Juan Perez', '2026-10-11', '15:00:00', 'ACTIVO'),
(5, 'carlos', 'Martin Lopez', 'Sofia Diaz', '2026-10-12', '09:30:00', 'ACTIVO'),
(6, 'Mia', 'Laura Gonzalez', 'Pedro Alvarez', '2026-10-12', '14:00:00', 'ACTIVO'),
(7, 'Simon', 'Ana Fernandez', 'Sofia Diaz', '2026-10-13', '10:00:00', 'ACTIVO'),
(8, 'Coco', 'Martin Lopez', 'Maria Gomez', '2026-10-13', '16:30:00', 'ACTIVO'),
(9, 'Bella', 'Laura Gonzalez', 'Carlos Rodriguez', '2026-10-14', '09:00:00', 'ACTIVO'),
(10, 'Thor', 'Ana Fernandez', 'Pedro Alvarez', '2026-10-15', '11:30:00', 'CANCELADO');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `turnos`
--
ALTER TABLE `turnos`
  ADD PRIMARY KEY (`idturno`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `turnos`
--
ALTER TABLE `turnos`
  MODIFY `idturno` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
