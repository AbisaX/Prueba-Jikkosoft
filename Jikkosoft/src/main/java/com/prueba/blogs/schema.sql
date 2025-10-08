CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE OR REPLACE FUNCTION set_actualizado_en()
RETURNS TRIGGER AS $$
BEGIN
  NEW.actualizado_en = NOW();
  RETURN NEW;
END; $$ LANGUAGE plpgsql;

CREATE TABLE IF NOT EXISTS usuarios (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  nombre VARCHAR(120) NOT NULL,
  usuario VARCHAR(60) NOT NULL,
  email VARCHAR(180) NOT NULL,
  hash_password TEXT NOT NULL,
  rol VARCHAR(30) NOT NULL DEFAULT 'autor',
  bio TEXT,
  avatar_url TEXT,
  esta_activo BOOLEAN NOT NULL DEFAULT TRUE,
  creado_en TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  actualizado_en TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  CONSTRAINT uq_usuarios_usuario UNIQUE (usuario),
  CONSTRAINT uq_usuarios_email UNIQUE (email)
);

CREATE TRIGGER tg_usuarios_mtime
BEFORE UPDATE ON usuarios
FOR EACH ROW EXECUTE FUNCTION set_actualizado_en();

CREATE TABLE IF NOT EXISTS publicaciones (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  autor_id UUID NOT NULL,
  titulo VARCHAR(180) NOT NULL,
  slug VARCHAR(200) NOT NULL,
  resumen TEXT,
  contenido_md TEXT,
  contenido_html TEXT,
  estado SMALLINT NOT NULL DEFAULT 0,
  publicado_en TIMESTAMPTZ,
  es_comentable BOOLEAN NOT NULL DEFAULT TRUE,
  creado_en TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  actualizado_en TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  CONSTRAINT fk_publicaciones_autor FOREIGN KEY (autor_id) REFERENCES usuarios(id) ON DELETE RESTRICT,
  CONSTRAINT uq_publicaciones_slug UNIQUE (slug),
  CONSTRAINT ck_publicaciones_estado CHECK (estado IN (0,1,2))
);

CREATE TRIGGER tg_publicaciones_mtime
BEFORE UPDATE ON publicaciones
FOR EACH ROW EXECUTE FUNCTION set_actualizado_en();

CREATE INDEX IF NOT EXISTS idx_publicaciones_autor ON publicaciones (autor_id);
CREATE INDEX IF NOT EXISTS idx_publicaciones_estado_fecha ON publicaciones (estado, publicado_en DESC);

CREATE TABLE IF NOT EXISTS etiquetas (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  nombre VARCHAR(80) NOT NULL,
  slug VARCHAR(100) NOT NULL,
  descripcion TEXT,
  creado_en TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  actualizado_en TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  CONSTRAINT uq_etiquetas_nombre UNIQUE (nombre),
  CONSTRAINT uq_etiquetas_slug UNIQUE (slug)
);

CREATE TRIGGER tg_etiquetas_mtime
BEFORE UPDATE ON etiquetas
FOR EACH ROW EXECUTE FUNCTION set_actualizado_en();

CREATE TABLE IF NOT EXISTS publicaciones_etiquetas (
  publicacion_id UUID NOT NULL,
  etiqueta_id UUID NOT NULL,
  CONSTRAINT pk_publicaciones_etiquetas PRIMARY KEY (publicacion_id, etiqueta_id),
  CONSTRAINT fk_pe_publicacion FOREIGN KEY (publicacion_id) REFERENCES publicaciones(id) ON DELETE CASCADE,
  CONSTRAINT fk_pe_etiqueta FOREIGN KEY (etiqueta_id) REFERENCES etiquetas(id) ON DELETE RESTRICT
);

CREATE INDEX IF NOT EXISTS idx_pe_etiqueta ON publicaciones_etiquetas (etiqueta_id);

CREATE OR REPLACE VIEW v_publicaciones_publicadas AS
SELECT *
FROM publicaciones
WHERE estado = 1 AND (publicado_en IS NULL OR publicado_en <= NOW());
