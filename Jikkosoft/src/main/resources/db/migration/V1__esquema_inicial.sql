-- V1__esquema_inicial.sql

-- Crear tabla de libros
CREATE TABLE libros (
                        id UUID PRIMARY KEY,
                        isbn VARCHAR(20) UNIQUE NOT NULL,
                        titulo VARCHAR(255) NOT NULL,
                        autor VARCHAR(255) NOT NULL,
                        fecha_publicacion DATE,
                        disponible BOOLEAN NOT NULL DEFAULT true,
                        creado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        actualizado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Crear tabla de miembros
CREATE TABLE miembros (
                          id UUID PRIMARY KEY,
                          nombre VARCHAR(255) NOT NULL,
                          correo_electronico VARCHAR(255) UNIQUE NOT NULL,
                          fecha_registro DATE NOT NULL,
                          activo BOOLEAN NOT NULL DEFAULT true,
                          creado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          actualizado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Crear tabla de préstamos
CREATE TABLE prestamos (
                           id BIGSERIAL PRIMARY KEY,
                           libro_id UUID NOT NULL,
                           miembro_id UUID NOT NULL,
                           fecha_prestamo DATE NOT NULL,
                           fecha_vencimiento DATE NOT NULL,
                           fecha_devolucion DATE,
                           creado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                           actualizado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                           CONSTRAINT fk_prestamo_libro FOREIGN KEY (libro_id) REFERENCES libros(id) ON DELETE CASCADE,
                           CONSTRAINT fk_prestamo_miembro FOREIGN KEY (miembro_id) REFERENCES miembros(id) ON DELETE CASCADE
);

-- Índices para mejorar el rendimiento de las consultas
CREATE INDEX idx_libros_isbn ON libros(isbn);
CREATE INDEX idx_libros_disponible ON libros(disponible);
CREATE INDEX idx_miembros_correo ON miembros(correo_electronico);
CREATE INDEX idx_miembros_activo ON miembros(activo);
CREATE INDEX idx_prestamos_libro_id ON prestamos(libro_id);
CREATE INDEX idx_prestamos_miembro_id ON prestamos(miembro_id);
CREATE INDEX idx_prestamos_fecha_devolucion ON prestamos(fecha_devolucion);
CREATE INDEX idx_prestamos_fecha_vencimiento ON prestamos(fecha_vencimiento);

-- Función para actualizar timestamp automáticamente
CREATE OR REPLACE FUNCTION actualizar_timestamp()
    RETURNS TRIGGER AS $$
BEGIN
    NEW.actualizado_en = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Triggers para actualización automática de timestamps
CREATE TRIGGER actualizar_libros_timestamp
    BEFORE UPDATE ON libros
    FOR EACH ROW EXECUTE FUNCTION actualizar_timestamp();

CREATE TRIGGER actualizar_miembros_timestamp
    BEFORE UPDATE ON miembros
    FOR EACH ROW EXECUTE FUNCTION actualizar_timestamp();

CREATE TRIGGER actualizar_prestamos_timestamp
    BEFORE UPDATE ON prestamos
    FOR EACH ROW EXECUTE FUNCTION actualizar_timestamp();

