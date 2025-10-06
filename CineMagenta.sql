-- Crear la base de datos
CREATE DATABASE IF NOT EXISTS cineMagenta;
USE cineMagenta;

-- Crear tabla de películas
CREATE TABLE IF NOT EXISTS cartelera (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    director VARCHAR(50),
    anio INT NOT NULL,
    duracion_min INT NOT NULL,
    genero VARCHAR(50) NOT NULL
);

-- Procedimiento para insertar una película
DELIMITER //
CREATE PROCEDURE sp_insertar_pelicula(
    IN p_titulo VARCHAR(150),
    IN p_director VARCHAR(50),
    IN p_anio INT,
    IN p_duracion INT,
    IN p_genero VARCHAR(50),
    OUT p_id INT
)
BEGIN
    INSERT INTO cartelera(titulo, director, anio, duracion_min, genero)
    VALUES (p_titulo, p_director, p_anio, p_duracion, p_genero);
    SET p_id = LAST_INSERT_ID();
END;
//
DELIMITER ;

-- Procedimiento para listar todas las películas
DELIMITER //
CREATE PROCEDURE sp_listar_peliculas()
BEGIN
    SELECT * FROM cartelera;
END;
//
DELIMITER ;
