-- =========================================================
-- AgroConecta - Datos de prueba para los módulos
-- Ejecutar solo en una base vacía (después de 02_modulos.sql)
-- =========================================================

INSERT INTO Localidades (Nombre_comunidad, Municipio, Codigo_postal, Latitud, Longitud) VALUES
    ('San Andrés Cholula', 'San Andrés Cholula', '72810', 19.051400, -98.300800),
    ('Atlixco Centro',     'Atlixco',            '74200', 18.908200, -98.437000);

INSERT INTO Agricultores (Nombre, Ap, Am, Telefono, Correo, Calle, Num_calle, Colonia, IDLocalidad) VALUES
    ('Juan', 'Pérez', 'López', '2221234567', 'juan@agro.com', 'Av. Reforma', '12', 'Centro', 1),
    ('María', 'García', 'Ruiz', '2449876543', 'maria@agro.com', 'Calle Hidalgo', '45', 'La Joya', 2);

INSERT INTO Terrenos (Nombre_terreno, Superficie_hectareas, Tipo_suelo, Sistema_riego, Latitud, Longitud, IDAgricultor, IDLocalidad) VALUES
    ('Parcela El Llano', 3.50, 'Arcilloso', 'Goteo',    19.050000, -98.300000, 1, 1),
    ('Parcela La Loma',  2.00, 'Franco',    'Temporal', 18.900000, -98.430000, 2, 2);

INSERT INTO Tipo_Cultivo (Nombre_cultivo, Descripcion, Temporada_siembra, Duracion_ciclo) VALUES
    ('Maíz',   'Cereal básico de temporal', 'Primavera-Verano', 120),
    ('Frijol', 'Leguminosa de ciclo corto', 'Verano',            90),
    ('Tomate', 'Hortaliza',                 'Todo el año',       80);

INSERT INTO Cultivos (Fecha_siembra, Fecha_estimada_cosecha, Superficie_sembrada, Cantidad_semillas, Estado_cultivo, IDTerreno, IDTipo_cultivo) VALUES
    ('2026-06-01', '2026-10-01', 2.50, 50, 'En crecimiento', 1, 1),
    ('2026-07-15', '2026-10-15', 1.00, 30, 'Sembrado',       2, 2);

INSERT INTO Categoria_Producto (Nombre_categoria, Descripcion) VALUES
    ('Cereales',   'Maíz, trigo, avena'),
    ('Legumbres',  'Frijol, haba, lenteja'),
    ('Hortalizas', 'Tomate, chile, calabaza'),
    ('Frutas',     'Aguacate, manzana');

INSERT INTO Productos (Nombre_producto, Descripcion, Unidad_medida, Temporada_produccion, IDCategoria) VALUES
    ('Maíz blanco',   'Maíz blanco en grano',     'kg', 'Otoño',       1),
    ('Frijol negro',  'Frijol negro seco',        'kg', 'Otoño',       2),
    ('Jitomate',      'Jitomate saladet',         'kg', 'Todo el año', 3),
    ('Aguacate Hass', 'Aguacate Hass de primera', 'kg', 'Todo el año', 4);

INSERT INTO Tipo_Comprador (Nombre_tipo, Descripcion) VALUES
    ('Restaurante', 'Negocio de comida'),
    ('Mercado',     'Puesto en mercado local'),
    ('Persona',     'Consumidor final');

INSERT INTO Clientes (Nombre_comprador, Telefono, Correo, Calle, Num_calle, Colonia, CP, IDTipo_comprador) VALUES
    ('Restaurante La Milpa', '2225550001', 'compras@lamilpa.com', 'Calle 5 de Mayo', '100', 'Centro', '72000', 1),
    ('Ana Torres',           '2225550002', 'ana@correo.com',      'Av. Juárez',      '25',  'La Paz', '72160', 3);

INSERT INTO Pedidos (Fecha_pedido, Fecha_entrega_solicitada, Calle_entrega, Num_calle_entrega, Colonia_entrega, CP_entrega, Importe_total, Estado_pedido, Observaciones, Precio_unitario, IDClientes) VALUES
    ('2026-11-20', '2026-11-25', 'Calle 5 de Mayo', '100', 'Centro', '72000', 720.00, 'Entregado', '50 kg de maíz', 14.40, 1),
    ('2026-12-01', '2026-12-05', 'Av. Juárez',      '25',  'La Paz', '72160', 235.00, 'Pendiente', '5 kg de aguacate', 47.00, 2);
