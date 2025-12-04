CREATE DATABASE IF NOT EXISTS rapidexpress;
USE rapidexpress;

-- TABLA VEHÍCULOS (con campos adicionales)
CREATE TABLE IF NOT EXISTS vehiculos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    placa VARCHAR(20) NOT NULL UNIQUE,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    anio INT NOT NULL,
    capacidad INT NOT NULL,
    estado VARCHAR(50) NOT NULL DEFAULT 'Disponible',
    CHECK (estado IN ('Disponible', 'En Ruta', 'En Mantenimiento'))
);

-- TABLA MANTENIMIENTOS
CREATE TABLE IF NOT EXISTS mantenimientos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    vehiculo_id INT NOT NULL,
    fecha DATE NOT NULL,
    descripcion VARCHAR(255) NOT NULL,
    costo DECIMAL(10,2),
    FOREIGN KEY (vehiculo_id) REFERENCES vehiculos(id) ON DELETE CASCADE
);

-- TABLA CONDUCTORES (con campos adicionales)
CREATE TABLE IF NOT EXISTS conductores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    identificacion VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    tipo_licencia VARCHAR(10) NOT NULL,
    numero_contacto VARCHAR(20) NOT NULL,
    estado VARCHAR(50) NOT NULL DEFAULT 'Activo',
    CHECK (estado IN ('Activo', 'De Vacaciones', 'Inactivo'))
);

-- TABLA PERSONAS (para remitentes y destinatarios)
CREATE TABLE IF NOT EXISTS personas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    direccion VARCHAR(200) NOT NULL,
    telefono VARCHAR(20),
    email VARCHAR(100)
);

-- TABLA PAQUETES (con campos adicionales)
CREATE TABLE IF NOT EXISTS paquetes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo_seguimiento VARCHAR(50) NOT NULL UNIQUE,
    descripcion VARCHAR(150),
    peso DECIMAL(10,2) NOT NULL,
    dimensiones VARCHAR(50),
    direccion_origen VARCHAR(200) NOT NULL,
    direccion_destino VARCHAR(200) NOT NULL,
    remitente_id INT NOT NULL,
    destinatario_id INT NOT NULL,
    estado VARCHAR(50) NOT NULL DEFAULT 'En Bodega',
    CHECK (estado IN ('En Bodega', 'Asignado a Ruta', 'En Tránsito', 'Entregado', 'Devuelto')),
    FOREIGN KEY (remitente_id) REFERENCES personas(id) ON DELETE RESTRICT,
    FOREIGN KEY (destinatario_id) REFERENCES personas(id) ON DELETE RESTRICT
);

-- TABLA RUTAS
CREATE TABLE IF NOT EXISTS rutas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    vehiculo_id INT NOT NULL,
    conductor_id INT NOT NULL,
    fecha DATE NOT NULL,
    estado VARCHAR(50) NOT NULL DEFAULT 'Planificada',
    CHECK (estado IN ('Planificada', 'En Curso', 'Finalizada')),
    FOREIGN KEY (vehiculo_id) REFERENCES vehiculos(id) ON DELETE CASCADE,
    FOREIGN KEY (conductor_id) REFERENCES conductores(id) ON DELETE CASCADE
);

-- TABLA ENTREGAS (con timestamp)
CREATE TABLE IF NOT EXISTS entregas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ruta_id INT NOT NULL,
    paquete_id INT NOT NULL,
    estado VARCHAR(50) NOT NULL DEFAULT 'Pendiente',
    fecha_entrega DATETIME,
    CHECK (estado IN ('Pendiente', 'En Tránsito', 'Entregado', 'Devuelto')),
    FOREIGN KEY (ruta_id) REFERENCES rutas(id) ON DELETE CASCADE,
    FOREIGN KEY (paquete_id) REFERENCES paquetes(id) ON DELETE CASCADE
);

-- TABLA AUDITORÍA
CREATE TABLE IF NOT EXISTS auditoria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    fecha_hora DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    operacion VARCHAR(100) NOT NULL,
    entidad VARCHAR(50) NOT NULL,
    entidad_id INT,
    detalles TEXT,
    usuario VARCHAR(50) DEFAULT 'SYSTEM'
);