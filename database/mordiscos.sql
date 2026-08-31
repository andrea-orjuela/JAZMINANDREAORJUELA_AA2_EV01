CREATE DATABASE IF NOT EXISTS mordiscos
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE mordiscos;

CREATE TABLE IF NOT EXISTS categoria (
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL UNIQUE,
    descripcion VARCHAR(200)
);

CREATE TABLE IF NOT EXISTS producto (
    id_producto INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(250),
    precio DECIMAL(10,2) NOT NULL,
    disponible BOOLEAN NOT NULL DEFAULT TRUE,
    id_categoria INT NOT NULL,
    CONSTRAINT fk_producto_categoria
        FOREIGN KEY (id_categoria)
        REFERENCES categoria(id_categoria)
);

CREATE TABLE IF NOT EXISTS cliente (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(30) NOT NULL,
    direccion VARCHAR(200)
);

CREATE TABLE IF NOT EXISTS pedido (
    id_pedido INT AUTO_INCREMENT PRIMARY KEY,
    fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    estado VARCHAR(30) NOT NULL DEFAULT 'PENDIENTE',
    total DECIMAL(10,2) NOT NULL DEFAULT 0,
    id_cliente INT NOT NULL,
    CONSTRAINT fk_pedido_cliente
        FOREIGN KEY (id_cliente)
        REFERENCES cliente(id_cliente)
);

CREATE TABLE IF NOT EXISTS detalle_pedido (
    id_detalle INT AUTO_INCREMENT PRIMARY KEY,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    id_pedido INT NOT NULL,
    id_producto INT NOT NULL,
    CONSTRAINT fk_detalle_pedido
        FOREIGN KEY (id_pedido)
        REFERENCES pedido(id_pedido),
    CONSTRAINT fk_detalle_producto
        FOREIGN KEY (id_producto)
        REFERENCES producto(id_producto)
);

INSERT IGNORE INTO categoria (id_categoria, nombre, descripcion) VALUES
(1, 'Hamburguesas', 'Hamburguesas de la carta de Mordiscos'),
(2, 'Perros', 'Perros calientes y especiales'),
(3, 'Salchipapas', 'Salchipapas y preparaciones similares'),
(4, 'Papas', 'Porciones de papas'),
(5, 'Bebidas', 'Bebidas frías');

INSERT INTO producto (nombre, descripcion, precio, disponible, id_categoria) VALUES
('Hamburguesa clásica', 'Hamburguesa con carne, queso y vegetales', 12000, TRUE, 1),
('Perro especial', 'Perro caliente con ingredientes especiales', 10000, TRUE, 2),
('Salchipapa', 'Papas con salchicha y salsas', 11000, TRUE, 3),
('Papas', 'Porción de papas fritas', 6000, TRUE, 4),
('Bebida', 'Bebida fría', 4000, TRUE, 5);
