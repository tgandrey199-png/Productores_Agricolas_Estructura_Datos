-- =========================================================
-- AgroConecta - Tablas de los módulos de la API
-- (Productos, Cultivos y Pedidos, con sus catálogos relacionados)
-- Nombres iguales a los del frontend (src/js/esquemas.js).
-- Seguro de ejecutar varias veces: no borra ni modifica tablas existentes.
-- =========================================================

CREATE TABLE IF NOT EXISTS Localidades (
    IDLocalidad       SERIAL PRIMARY KEY,
    Nombre_comunidad  VARCHAR(100) NOT NULL,
    Municipio         VARCHAR(100) NOT NULL,
    Codigo_postal     VARCHAR(10),
    Latitud           NUMERIC(9,6),
    Longitud          NUMERIC(9,6),
    Estado_comunidad  VARCHAR(30) DEFAULT 'Activa'
);

CREATE TABLE IF NOT EXISTS Agricultores (
    IDAgricultor    SERIAL PRIMARY KEY,
    Nombre          VARCHAR(80) NOT NULL,
    Ap              VARCHAR(80),
    Am              VARCHAR(80),
    Telefono        VARCHAR(20),
    Correo          VARCHAR(120),
    Calle           VARCHAR(120),
    Num_calle       VARCHAR(10),
    Colonia         VARCHAR(100),
    Fecha_registro  DATE DEFAULT CURRENT_DATE,
    IDUsuario       INT,
    IDLocalidad     INT REFERENCES Localidades(IDLocalidad)
);

CREATE TABLE IF NOT EXISTS Terrenos (
    IDTerreno             SERIAL PRIMARY KEY,
    Nombre_terreno        VARCHAR(100) NOT NULL,
    Superficie_hectareas  NUMERIC(10,2) CHECK (Superficie_hectareas > 0),
    Tipo_suelo            VARCHAR(50),
    Sistema_riego         VARCHAR(50),
    Latitud               NUMERIC(9,6),
    Longitud              NUMERIC(9,6),
    Estado_terreno        VARCHAR(30) DEFAULT 'Activo',
    IDAgricultor          INT REFERENCES Agricultores(IDAgricultor),
    IDLocalidad           INT REFERENCES Localidades(IDLocalidad)
);

CREATE TABLE IF NOT EXISTS Tipo_Cultivo (
    IDTipo_cultivo     SERIAL PRIMARY KEY,
    Nombre_cultivo     VARCHAR(80) NOT NULL,
    Descripcion        VARCHAR(250),
    Temporada_siembra  VARCHAR(60),
    Duracion_ciclo     INT,
    Estado_registro    VARCHAR(30) DEFAULT 'Activo'
);

CREATE TABLE IF NOT EXISTS Cultivos (
    IDCultivo               SERIAL PRIMARY KEY,
    Fecha_siembra           DATE NOT NULL,
    Fecha_estimada_cosecha  DATE,
    Superficie_sembrada     NUMERIC(10,2) CHECK (Superficie_sembrada > 0),
    Cantidad_semillas       NUMERIC(12,2),
    Estado_cultivo          VARCHAR(30) DEFAULT 'Sembrado',
    IDTerreno               INT NOT NULL REFERENCES Terrenos(IDTerreno),
    IDTipo_cultivo          INT NOT NULL REFERENCES Tipo_Cultivo(IDTipo_cultivo)
);

CREATE TABLE IF NOT EXISTS Categoria_Producto (
    IDCategoria       SERIAL PRIMARY KEY,
    Nombre_categoria  VARCHAR(60) NOT NULL,
    Descripcion       VARCHAR(250),
    Estado            VARCHAR(30) DEFAULT 'Activo'
);

CREATE TABLE IF NOT EXISTS Productos (
    IDProducto            SERIAL PRIMARY KEY,
    Nombre_producto       VARCHAR(100) NOT NULL,
    Descripcion           VARCHAR(250),
    Unidad_medida         VARCHAR(20) NOT NULL,
    Temporada_produccion  VARCHAR(60),
    Estado                VARCHAR(30) DEFAULT 'Activo',
    IDCategoria           INT NOT NULL REFERENCES Categoria_Producto(IDCategoria)
);

CREATE TABLE IF NOT EXISTS Tipo_Comprador (
    IDTipo_comprador  SERIAL PRIMARY KEY,
    Nombre_tipo       VARCHAR(60) NOT NULL,
    Descripcion       VARCHAR(250),
    Estado            VARCHAR(30) DEFAULT 'Activo'
);

CREATE TABLE IF NOT EXISTS Clientes (
    IDClientes        SERIAL PRIMARY KEY,
    Nombre_comprador  VARCHAR(120) NOT NULL,
    Telefono          VARCHAR(20),
    Correo            VARCHAR(120),
    Calle             VARCHAR(120),
    Num_calle         VARCHAR(10),
    Colonia           VARCHAR(100),
    CP                VARCHAR(10),
    Fecha_registro    DATE DEFAULT CURRENT_DATE,
    IDTipo_comprador  INT REFERENCES Tipo_Comprador(IDTipo_comprador),
    IDUsuario         INT
);

CREATE TABLE IF NOT EXISTS Pedidos (
    IDPedido                  SERIAL PRIMARY KEY,
    Fecha_pedido              DATE NOT NULL DEFAULT CURRENT_DATE,
    Fecha_entrega_solicitada  DATE,
    Calle_entrega             VARCHAR(120) NOT NULL,
    Num_calle_entrega         VARCHAR(10),
    Colonia_entrega           VARCHAR(100) NOT NULL,
    CP_entrega                VARCHAR(10),
    Importe_total             NUMERIC(12,2) NOT NULL CHECK (Importe_total >= 0),
    Estado_pedido             VARCHAR(30) DEFAULT 'Pendiente',
    Observaciones             VARCHAR(300),
    Precio_unitario           NUMERIC(12,2),
    IDClientes                INT NOT NULL REFERENCES Clientes(IDClientes)
);
