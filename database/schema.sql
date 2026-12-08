CREATE DATABASE IF NOT EXISTS pizzeria_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pizzeria_db;
CREATE TABLE IF NOT EXISTS producto (
 id INT AUTO_INCREMENT PRIMARY KEY,
 nombre VARCHAR(100) NOT NULL,
 descripcion VARCHAR(255),
 precio DECIMAL(10,2) NOT NULL,
 categoria VARCHAR(60) NOT NULL,
 CONSTRAINT chk_precio CHECK (precio >= 0)
);
INSERT INTO producto(nombre,descripcion,precio,categoria)
SELECT 'Pizza Hawaiana','Jamon, pina y queso',28000.00,'Pizza'
WHERE NOT EXISTS (SELECT 1 FROM producto WHERE nombre='Pizza Hawaiana');
