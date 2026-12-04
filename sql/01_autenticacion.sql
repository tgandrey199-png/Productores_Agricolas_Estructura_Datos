-- =========================================================
-- AgroConecta - Tablas de autenticación (usuarios y roles)
-- Usadas por /api/auth/** y /api/usuarios
-- Seguro de ejecutar varias veces (IF NOT EXISTS / ON CONFLICT)
-- =========================================================

CREATE TABLE IF NOT EXISTS roles (
    id_rol      SERIAL PRIMARY KEY,
    nombre_rol  VARCHAR(40)  NOT NULL UNIQUE,
    descripcion VARCHAR(200),
    estado      VARCHAR(20)  NOT NULL DEFAULT 'activo'
);

CREATE TABLE IF NOT EXISTS usuarios (
    id_usuario      SERIAL PRIMARY KEY,
    nombre_usuario  VARCHAR(80)  NOT NULL,
    correo          VARCHAR(120) NOT NULL UNIQUE,
    contrasena_hash VARCHAR(100) NOT NULL,          -- hash BCrypt, nunca la contraseña en texto
    telefono        VARCHAR(20),
    fecha_registro  TIMESTAMP    NOT NULL DEFAULT NOW(),
    ultimo_acceso   TIMESTAMP,
    estado          VARCHAR(20)  NOT NULL DEFAULT 'activo',
    id_rol          INT          NOT NULL REFERENCES roles(id_rol)
);

INSERT INTO roles (nombre_rol, descripcion) VALUES
    ('admin',        'Administra usuarios y catálogos de la plataforma'),
    ('Agricultores', 'Productor agrícola: registra y edita sus cultivos'),
    ('Compradores',  'Consulta productos y realiza pedidos')
ON CONFLICT (nombre_rol) DO NOTHING;

-- Los usuarios se crean con POST /api/auth/registro (rol por defecto: Agricultores).
-- Para convertir un usuario registrado en admin:
--   UPDATE usuarios SET id_rol = (SELECT id_rol FROM roles WHERE nombre_rol = 'admin')
--   WHERE correo = 'admin@agroconecta.com';
