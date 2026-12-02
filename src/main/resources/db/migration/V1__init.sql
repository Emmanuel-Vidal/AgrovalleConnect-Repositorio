CREATE TABLE IF NOT EXISTS usuarios (
    cedula VARCHAR(255) PRIMARY KEY,
    nombre VARCHAR(255),
    correo VARCHAR(255),
    password VARCHAR(255),
    rol VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS productos (
    id BIGINT PRIMARY KEY,
    nombre VARCHAR(255),
    descripcion TEXT,
    precio NUMERIC(38,2),
    cantidad_kg INTEGER,
    municipio VARCHAR(255),
    categoria VARCHAR(255)
);