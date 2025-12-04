-- ============================================
-- SCRIPT DML - INSERCIÓN DE DATOS DE PRUEBA
-- Base de datos: rapidexpress
-- ============================================

USE rapidexpress;

-- ============================================
-- TABLA VEHÍCULOS (20 registros - flota más realista)
-- ============================================
INSERT INTO vehiculos (placa, marca, modelo, anio, capacidad, estado) VALUES
('ABC123', 'Chevrolet', 'NPR', 2022, 3500, 'Disponible'),
('DEF456', 'Chevrolet', 'NPR', 2021, 3500, 'Disponible'),
('GHI789', 'Chevrolet', 'NPR', 2023, 3800, 'En Ruta'),
('JKL012', 'Chevrolet', 'NPR', 2020, 3200, 'Disponible'),
('MNO345', 'Chevrolet', 'NPR', 2022, 3500, 'En Mantenimiento'),
('PQR678', 'Nissan', 'Cabstar', 2021, 2500, 'Disponible'),
('STU901', 'Nissan', 'Cabstar', 2023, 3000, 'En Ruta'),
('VWX234', 'Nissan', 'Cabstar', 2022, 2800, 'Disponible'),
('YZA567', 'Hino', '300 Series', 2020, 3300, 'Disponible'),
('BCD890', 'Hino', '300 Series', 2023, 4000, 'En Ruta'),
('EFG123', 'Hino', '300 Series', 2021, 3500, 'Disponible'),
('HIJ456', 'Isuzu', 'NQR', 2022, 3800, 'Disponible'),
('KLM789', 'Isuzu', 'NQR', 2023, 4200, 'En Mantenimiento'),
('NOP012', 'Isuzu', 'NQR', 2020, 3600, 'Disponible'),
('TUV678', 'Chevrolet', 'NPR', 2022, 3600, 'Disponible'),
('WXY901', 'Nissan', 'Cabstar', 2023, 2900, 'Disponible'),
('ZAB234', 'Hino', '300 Series', 2021, 3700, 'Disponible'),
('CDE567', 'Isuzu', 'NQR', 2022, 3900, 'Disponible'),
('FGH890', 'Ford', 'Cargo', 2023, 3100, 'Disponible'),
('QRS345', 'Ford', 'Cargo', 2021, 3000, 'Disponible');

-- ============================================
-- TABLA MANTENIMIENTOS (20 registros)
-- ============================================
INSERT INTO mantenimientos (vehiculo_id, fecha, descripcion, costo) VALUES
(1, '2024-01-15', 'Cambio de aceite y filtros', 250000.00),
(2, '2024-01-20', 'Revisión de frenos', 180000.00),
(3, '2024-02-05', 'Reparación de sistema eléctrico', 450000.00),
(4, '2024-02-10', 'Cambio de llantas delanteras', 800000.00),
(5, '2024-02-15', 'Mantenimiento preventivo completo', 650000.00),
(6, '2024-03-01', 'Alineación y balanceo', 150000.00),
(7, '2024-03-08', 'Cambio de batería', 280000.00),
(8, '2024-03-15', 'Reparación de suspensión', 520000.00),
(9, '2024-03-22', 'Cambio de aceite y revisión general', 300000.00),
(10, '2024-04-05', 'Reparación de sistema de refrigeración', 380000.00),
(11, '2024-04-12', 'Cambio de embrague', 950000.00),
(12, '2024-04-18', 'Revisión y ajuste de frenos', 220000.00),
(13, '2024-05-02', 'Reparación de transmisión', 1200000.00),
(14, '2024-05-10', 'Cambio de aceite y filtros', 260000.00),
(15, '2024-05-20', 'Mantenimiento de sistema de escape', 340000.00),
(1, '2024-06-01', 'Cambio de llantas traseras', 900000.00),
(2, '2024-06-10', 'Revisión eléctrica completa', 420000.00),
(3, '2024-06-20', 'Cambio de pastillas de freno', 280000.00),
(5, '2024-07-05', 'Reparación de dirección hidráulica', 680000.00),
(13, '2024-07-15', 'Mantenimiento de caja de cambios', 890000.00);

-- ============================================
-- TABLA CONDUCTORES (20 registros)
-- ============================================
INSERT INTO conductores (identificacion, nombre, tipo_licencia, numero_contacto, estado) VALUES
('1098765432', 'Carlos Andrés Martínez', 'C2', '3101234567', 'Activo'),
('1098765433', 'María Fernanda López', 'C2', '3201234568', 'Activo'),
('1098765434', 'Juan Pablo Rodríguez', 'C3', '3301234569', 'Activo'),
('1098765435', 'Ana María González', 'C2', '3401234570', 'De Vacaciones'),
('1098765436', 'Luis Fernando Pérez', 'C3', '3501234571', 'Activo'),
('1098765437', 'Diana Carolina Ramírez', 'C2', '3601234572', 'Activo'),
('1098765438', 'Jorge Alberto Castro', 'C3', '3701234573', 'Activo'),
('1098765439', 'Laura Sofía Herrera', 'C2', '3801234574', 'Activo'),
('1098765440', 'Ricardo José Morales', 'C3', '3901234575', 'Inactivo'),
('1098765441', 'Claudia Patricia Vargas', 'C2', '3102234576', 'Activo'),
('1098765442', 'Miguel Ángel Ruiz', 'C3', '3202234577', 'Activo'),
('1098765443', 'Sandra Milena Torres', 'C2', '3302234578', 'Activo'),
('1098765444', 'Andrés Felipe Díaz', 'C3', '3402234579', 'Activo'),
('1098765445', 'Patricia Elena Gutiérrez', 'C2', '3502234580', 'De Vacaciones'),
('1098765446', 'Oscar Mauricio Sánchez', 'C3', '3602234581', 'Activo'),
('1098765447', 'Valentina Andrea Melo', 'C2', '3103234582', 'Activo'),
('1098765448', 'Sebastián Eduardo Ríos', 'C3', '3203234583', 'Activo'),
('1098765449', 'Natalia Carolina Suárez', 'C2', '3303234584', 'Inactivo'),
('1098765450', 'Camilo Esteban Fajardo', 'C3', '3403234585', 'Activo'),
('1098765451', 'Juliana Paola Cárdenas', 'C2', '3503234586', 'Activo');


-- ============================================
-- TABLA PERSONAS (30 registros - remitentes y destinatarios)
-- ============================================
INSERT INTO personas (nombre, direccion, telefono, email) VALUES
-- Remitentes (empresas/tiendas)
('Almacenes Éxito Bucaramanga', 'Carrera 27 #34-89, Bucaramanga', '6076234567', 'envios@exito.com'),
('Mercado Libre Colombia', 'Calle 45 #23-15, Bucaramanga', '6076123456', 'logistica@mercadolibre.com'),
('Tienda Falabella', 'Centro Comercial Cacique, Local 234', '6076789012', 'despachos@falabella.com'),
('Amazon Colombia', 'Carrera 33 #45-12, Bucaramanga', '6076890123', 'entregas@amazon.com'),
('Homecenter', 'Autopista Floridablanca Km 3', '6076123457', 'envios@homecenter.com'),
('Electrónica Sony Store', 'Carrera 27 #42-67, Bucaramanga', '6076678902', 'ventas@sonystore.com'),
('Librería Panamericana', 'Calle 35 #19-67, Bucaramanga', '6076678901', 'pedidos@panamericana.com'),
('Drogas La Rebaja', 'Carrera 15 #89-34, Floridablanca', '6076567890', 'farmacia@larebaja.com'),
('Alkosto', 'Calle 42 #18-34, Bucaramanga', '6076234568', 'logistica@alkosto.com'),
('Olímpica', 'Avenida Quebrada Seca #78-23, Bucaramanga', '6076456789', 'entregas@olimpica.com'),
('Apple Store Bucaramanga', 'Centro Comercial Megamall, Local 145', '6076567891', 'envios@apple.com'),
('Adidas Colombia', 'Carrera 27 #38-90, Bucaramanga', '6076012345', 'despachos@adidas.com'),
('Nike Store', 'Calle 48 #15-89, Floridablanca', '6076789013', 'logistica@nike.com'),
('Zara Bucaramanga', 'Carrera 19 #34-12, Bucaramanga', '6076890124', 'envios@zara.com'),
('Samsung Colombia', 'Calle 52 #28-45, Girón', '6076901235', 'pedidos@samsung.com'),
-- Destinatarios (personas naturales)
('Pedro Antonio Gómez García', 'Carrera 8 #12-45, Apto 301, Cúcuta', '3151234567', 'pedro.gomez@gmail.com'),
('María Alejandra Rojas Suárez', 'Calle 23 #45-67, Casa 5, Pamplona', '3251234568', 'maria.rojas@hotmail.com'),
('Carlos Eduardo Suárez Díaz', 'Avenida 5 #78-90, Barrio Centro, San Gil', '3351234569', 'carlos.suarez@outlook.com'),
('Ana Lucía Parra Mendoza', 'Carrera 12 #34-56, Torre 2, Socorro', '3451234570', 'ana.parra@yahoo.com'),
('José Miguel Hernández López', 'Calle 18 #23-89, Conjunto Arboleda, Barrancabermeja', '3551234571', 'jose.hernandez@gmail.com'),
('Luz Dary Cáceres Torres', 'Carrera 6 #45-12, Casa 15, Málaga', '3651234572', 'luz.caceres@hotmail.com'),
('Roberto Carlos Díaz Rueda', 'Calle 9 #67-34, Apto 502, Vélez', '3751234573', 'roberto.diaz@gmail.com'),
('Sandra Patricia Rueda Castro', 'Avenida 3 #89-23, Casa B, Barbosa', '3851234574', 'sandra.rueda@outlook.com'),
('Fernando José López Vargas', 'Carrera 15 #12-78, Conjunto Los Pinos, Zapatoca', '3951234575', 'fernando.lopez@gmail.com'),
('Gloria Marina Torres Silva', 'Calle 7 #34-90, Casa 8, Lebrija', '3152234576', 'gloria.torres@hotmail.com'),
('Héctor Fabio Mendoza Reyes', 'Carrera 10 #56-45, Apto 201, Rionegro', '3252234577', 'hector.mendoza@gmail.com'),
('Isabel Cristina Vargas Ortiz', 'Calle 14 #78-12, Urbanización El Bosque, Piedecuesta', '3352234578', 'isabel.vargas@yahoo.com'),
('Jairo Alfonso Castro Jiménez', 'Avenida 7 #23-67, Torre 3, Girón', '3452234579', 'jairo.castro@gmail.com'),
('Liliana Andrea Moreno Gutiérrez', 'Carrera 9 #45-89, Casa 22, Floridablanca', '3552234580', 'liliana.moreno@hotmail.com'),
('Marco Antonio Silva Ramírez', 'Calle 11 #67-23, Conjunto Campestre, Los Santos', '3652234581', 'marco.silva@outlook.com');

-- ============================================
-- TABLA PAQUETES (25 registros)
-- ============================================
INSERT INTO paquetes (codigo_seguimiento, descripcion, peso, dimensiones, direccion_origen, direccion_destino, remitente_id, destinatario_id, estado) VALUES
('PKG-A1B2C3', 'Computador portátil Dell', 2.50, '40x30x8 cm', 'Carrera 33 #45-12, Bucaramanga', 'Carrera 8 #12-45, Apto 301, Cúcuta', 4, 16, 'En Tránsito'),
('PKG-D4E5F6', 'Libros universitarios (pack 5)', 3.20, '35x25x15 cm', 'Calle 35 #19-67, Bucaramanga', 'Calle 23 #45-67, Casa 5, Pamplona', 7, 17, 'Entregado'),
('PKG-G7H8I9', 'Zapatillas Nike Air Max', 1.50, '35x25x15 cm', 'Calle 48 #15-89, Floridablanca', 'Avenida 5 #78-90, Barrio Centro, San Gil', 13, 18, 'En Tránsito'),
('PKG-J1K2L3', 'Tablet Samsung Galaxy', 0.80, '25x20x5 cm', 'Calle 52 #28-45, Girón', 'Carrera 12 #34-56, Torre 2, Socorro', 15, 19, 'Entregado'),
('PKG-M4N5O6', 'Medicamentos (caja)', 1.20, '30x20x15 cm', 'Carrera 15 #89-34, Floridablanca', 'Calle 18 #23-89, Conjunto Arboleda, Barrancabermeja', 8, 20, 'Asignado a Ruta'),
('PKG-P7Q8R9', 'Auriculares Sony WH-1000XM4', 0.50, '25x20x10 cm', 'Carrera 27 #42-67, Bucaramanga', 'Carrera 6 #45-12, Casa 15, Málaga', 6, 21, 'En Bodega'),
('PKG-S1T2U3', 'Cafetera Oster', 3.80, '35x30x35 cm', 'Carrera 27 #34-89, Bucaramanga', 'Calle 9 #67-34, Apto 502, Vélez', 1, 22, 'Asignado a Ruta'),
('PKG-V4W5X6', 'Juego de ollas (6 piezas)', 4.50, '40x40x30 cm', 'Autopista Floridablanca Km 3', 'Avenida 3 #89-23, Casa B, Barbosa', 5, 23, 'En Tránsito'),
('PKG-Y7Z8A9', 'Taladro Bosch + accesorios', 2.80, '40x30x20 cm', 'Autopista Floridablanca Km 3', 'Carrera 15 #12-78, Conjunto Los Pinos, Zapatoca', 5, 24, 'Entregado'),
('PKG-B1C2D3', 'Reloj inteligente Apple Watch', 0.30, '20x15x8 cm', 'Centro Comercial Megamall, Local 145', 'Calle 7 #34-90, Casa 8, Lebrija', 11, 25, 'En Tránsito'),
('PKG-E4F5G6', 'Balón de fútbol Adidas + guayos', 2.10, '40x30x25 cm', 'Carrera 27 #38-90, Bucaramanga', 'Carrera 10 #56-45, Apto 201, Rionegro', 12, 26, 'En Bodega'),
('PKG-H7I8J9', 'Smartphone iPhone 14', 0.60, '20x15x10 cm', 'Centro Comercial Megamall, Local 145', 'Calle 14 #78-12, Urbanización El Bosque, Piedecuesta', 11, 27, 'Asignado a Ruta'),
('PKG-K1L2M3', 'Set de maquillaje MAC', 1.80, '30x25x20 cm', 'Centro Comercial Cacique, Local 234', 'Avenida 7 #23-67, Torre 3, Girón', 3, 28, 'En Tránsito'),
('PKG-N4O5P6', 'Cuadernos y útiles escolares', 2.50, '35x30x15 cm', 'Calle 35 #19-67, Bucaramanga', 'Carrera 9 #45-89, Casa 22, Floridablanca', 7, 29, 'Entregado'),
('PKG-Q7R8S9', 'Cama para perro grande', 5.20, '80x60x20 cm', 'Calle 42 #18-34, Bucaramanga', 'Calle 11 #67-23, Conjunto Campestre, Los Santos', 9, 30, 'Devuelto'),
('PKG-T1U2V3', 'Guitarra acústica Yamaha', 3.50, '110x40x15 cm', 'Carrera 19 #34-12, Bucaramanga', 'Carrera 8 #12-45, Apto 301, Cúcuta', 14, 16, 'En Tránsito'),
('PKG-W4X5Y6', 'Vitaminas y suplementos', 1.00, '25x20x15 cm', 'Carrera 15 #89-34, Floridablanca', 'Calle 23 #45-67, Casa 5, Pamplona', 8, 17, 'En Bodega'),
('PKG-Z7A8B9', 'Pantalones Jean Levi\s (pack 2)', 1.80, '35x30x10 cm', 'Carrera 19 #34-12, Bucaramanga', 'Avenida 5 #78-90, Barrio Centro, San Gil', 14, 18, 'Asignado a Ruta'),
('PKG-C1D2E3', 'Tenis Adidas Superstar', 1.30, '35x25x15 cm', 'Carrera 27 #38-90, Bucaramanga', 'Carrera 12 #34-56, Torre 2, Socorro', 12, 19, 'En Tránsito'),
('PKG-F4G5H6', 'Herramientas Stanley (set básico)', 4.20, '45x35x20 cm', 'Autopista Floridablanca Km 3', 'Calle 18 #23-89, Conjunto Arboleda, Barrancabermeja', 5, 20, 'Entregado'),
('PKG-I7J8K9', 'Microondas Samsung', 12.50, '50x40x30 cm', 'Calle 42 #18-34, Bucaramanga', 'Carrera 6 #45-12, Casa 15, Málaga', 9, 21, 'En Bodega'),
('PKG-L1M2N3', 'Colchón inflable doble', 6.80, '60x50x25 cm', 'Avenida Quebrada Seca #78-23, Bucaramanga', 'Calle 9 #67-34, Apto 502, Vélez', 10, 22, 'Asignado a Ruta'),
('PKG-O4P5Q6', 'Productos de limpieza (pack)', 8.30, '45x40x35 cm', 'Carrera 27 #34-89, Bucaramanga', 'Avenida 3 #89-23, Casa B, Barbosa', 1, 23, 'En Tránsito'),
('PKG-R7S8T9', 'Camisetas Adidas (pack 3)', 0.90, '30x25x8 cm', 'Carrera 27 #38-90, Bucaramanga', 'Carrera 15 #12-78, Conjunto Los Pinos, Zapatoca', 12, 24, 'Entregado'),
('PKG-U1V2W3', 'Smart TV Samsung 43 pulgadas', 15.20, '100x60x15 cm', 'Calle 52 #28-45, Girón', 'Calle 7 #34-90, Casa 8, Lebrija', 15, 25, 'En Tránsito');

-- ============================================
-- TABLA RUTAS (20 registros)
-- ============================================
INSERT INTO rutas (vehiculo_id, conductor_id, fecha, estado) VALUES
(3, 61, '2024-11-01', 'Finalizada'),
(7, 63, '2024-11-05', 'Finalizada'),
(10, 66, '2024-11-10', 'Finalizada'),
(3, 68, '2024-11-15', 'Finalizada'),
(7, 71, '2024-11-20', 'Finalizada'),
(1, 62, '2024-11-25', 'En Curso'),
(4, 64, '2024-11-26', 'En Curso'),
(6, 67, '2024-11-27', 'En Curso'),
(8, 69, '2024-11-28', 'En Curso'),
(11, 72, '2024-11-29', 'En Curso'),
(2, 73, '2024-12-01', 'Planificada'),
(9, 74, '2024-12-02', 'Planificada'),
(12, 75, '2024-12-03', 'Planificada'),
(14, 61, '2024-12-04', 'Planificada'),
(15, 63, '2024-12-05', 'Planificada'),
(5, 65, '2024-12-06', 'Finalizada'),
(6, 70, '2024-12-07', 'En Curso'),
(9, 64, '2024-12-08', 'Planificada'),
(2, 67, '2024-12-09', 'En Curso'),
(13, 68, '2024-12-10', 'Planificada');



-- ============================================
-- TABLA ENTREGAS (20 registros)
-- ============================================
INSERT INTO rutas (vehiculo_id, conductor_id, fecha, estado) VALUES
(3, 61, '2024-11-01', 'Finalizada'),
(7, 63, '2024-11-05', 'Finalizada'),
(10, 66, '2024-11-10', 'Finalizada'),
(3, 67, '2024-11-15', 'Finalizada'),
(7, 70, '2024-11-20', 'Finalizada'),
(1, 62, '2024-11-25', 'En Curso'),
(4, 64, '2024-11-26', 'En Curso'),
(6, 67, '2024-11-27', 'En Curso'),
(8, 68, '2024-11-28', 'En Curso'),
(11, 71, '2024-11-29', 'En Curso'),
(2, 72, '2024-12-01', 'Planificada'),
(9, 73, '2024-12-02', 'Planificada'),
(12, 74, '2024-12-03', 'Planificada'),
(14, 61, '2024-12-04', 'Planificada'),
(15, 63, '2024-12-05', 'Planificada'),
(5, 76, '2024-12-06', 'Finalizada'),
(6, 77, '2024-12-07', 'En Curso'),
(9, 64, '2024-12-08', 'Planificada'),
(2, 67, '2024-12-09', 'En Curso'),
(13, 68, '2024-12-10', 'Planificada');


-- ============================================
-- TABLA AUDITORÍA (20 registros)
-- ============================================
INSERT INTO auditoria (fecha_hora, operacion, entidad, entidad_id, detalles, usuario) VALUES
('2024-01-15 08:30:00', 'CREAR_VEHICULO', 'VEHICULO', 1, 'Vehículo creado: ABC123 - Chevrolet NPR (2022)', 'SYSTEM'),
('2024-01-15 09:15:00', 'CREAR_CONDUCTOR', 'CONDUCTOR', 1, 'Conductor creado: 1098765432 - Carlos Andrés Martínez', 'SYSTEM'),
('2024-01-20 10:45:00', 'REGISTRAR_MANTENIMIENTO', 'MANTENIMIENTO', 1, 'Mantenimiento registrado para vehículo ID:1 - Cambio de aceite y filtros', 'SYSTEM'),
('2024-02-05 14:20:00', 'CAMBIO_ESTADO_VEHICULO', 'VEHICULO', 5, 'Estado cambiado de \'Disponible\' a \'En Mantenimiento\'', 'SYSTEM'),
('2024-02-10 11:30:00', 'CREAR_PAQUETE', 'PAQUETE', 1, 'Paquete creado: PKG-A1B2C3 - Peso: 2.50 kg - Destino: Carrera 8 #12-45, Apto 301, Cúcuta', 'SYSTEM'),
('2024-02-15 13:45:00', 'CREAR_RUTA', 'RUTA', 1, 'Ruta creada - Vehículo ID:3 - Conductor ID:1 - Fecha:2024-11-01', 'SYSTEM'),
('2024-03-01 09:00:00', 'CAMBIO_ESTADO_CONDUCTOR', 'CONDUCTOR', 4, 'Estado cambiado de \'Activo\' a \'De Vacaciones\'', 'SYSTEM'),
('2024-03-08 15:30:00', 'ASIGNAR_PAQUETES', 'RUTA', 1, 'Asignados 2 paquetes - Peso total: 6.30 kg / 3800 kg', 'SYSTEM'),
('2024-03-15 10:20:00', 'INICIAR_RUTA', 'RUTA', 1, 'Ruta iniciada - 2 entregas en tránsito', 'SYSTEM'),
('2024-03-22 16:45:00', 'ACTUALIZAR_ENTREGA', 'ENTREGA', 1, 'Entrega actualizada de \'En Tránsito\' a \'Entregado\' - Paquete: PKG-A1B2C3', 'SYSTEM'),
('2024-04-05 08:15:00', 'FINALIZAR_RUTA', 'RUTA', 1, 'Ruta finalizada - Vehículo y conductor liberados', 'SYSTEM'),
('2024-04-12 12:30:00', 'CREAR_VEHICULO', 'VEHICULO', 10, 'Vehículo creado: BCD890 - Hino 300 Series (2023)', 'SYSTEM'),
('2024-04-18 14:50:00', 'ACTUALIZAR_VEHICULO', 'VEHICULO', 3, 'Vehículo actualizado: GHI789', 'SYSTEM'),
('2024-05-02 09:30:00', 'REGISTRAR_MANTENIMIENTO', 'MANTENIMIENTO', 13, 'Mantenimiento registrado para vehículo ID:13 - Reparación de transmisión', 'SYSTEM'),
('2024-05-10 11:20:00', 'CREAR_PAQUETE', 'PAQUETE', 15, 'Paquete creado: PKG-Q7R8S9 - Peso: 5.20 kg - Destino: Calle 11 #67-23, Conjunto Campestre, Los Santos', 'SYSTEM'),
('2024-05-20 15:40:00', 'ACTUALIZAR_ENTREGA', 'ENTREGA', 9, 'Entrega actualizada de \'En Tránsito\' a \'Devuelto\' - Paquete: PKG-Q7R8S9', 'SYSTEM'),
('2024-06-01 08:50:00', 'CREAR_CONDUCTOR', 'CONDUCTOR', 15, 'Conductor creado: 1098765446 - Oscar Mauricio Sánchez', 'SYSTEM'),
('2024-06-10 13:25:00', 'CAMBIO_ESTADO_VEHICULO', 'VEHICULO', 7, 'Estado cambiado de \'Disponible\' a \'En Ruta\'', 'SYSTEM'),
('2024-06-20 10:10:00', 'CREAR_RUTA', 'RUTA', 8, 'Ruta creada - Vehículo ID:8 - Conductor ID:9 - Fecha:2024-11-28', 'SYSTEM'),
('2024-07-05 16:30:00', 'GENERAR_REPORTE', 'REPORTE', NULL, 'Reporte de entregas - Conductor ID:1 - Entregas: 3', 'SYSTEM');
