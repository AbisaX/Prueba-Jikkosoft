-- Insertar libros de ejemplo
INSERT INTO libros (id, isbn, titulo, autor, fecha_publicacion, disponible) VALUES
                                                                                ('550e8400-e29b-41d4-a716-446655440001', '9780134685991', 'Java Efectivo', 'Joshua Bloch', '2018-01-06', true),
                                                                                ('550e8400-e29b-41d4-a716-446655440002', '9780132350884', 'Código Limpio', 'Robert C. Martin', '2008-08-01', true),
                                                                                ('550e8400-e29b-41d4-a716-446655440003', '9780201633610', 'Patrones de Diseño', 'Gang of Four', '1994-10-31', true),
                                                                                ('550e8400-e29b-41d4-a716-446655440004', '9780596007126', 'Patrones de Diseño Head First', 'Eric Freeman', '2004-10-25', true),
                                                                                ('550e8400-e29b-41d4-a716-446655440005', '9780137081073', 'El Programador Limpio', 'Robert C. Martin', '2011-05-23', true);

-- Insertar miembros de ejemplo
INSERT INTO miembros (id, nombre, correo_electronico, fecha_registro, activo) VALUES
                                                                                  ('650e8400-e29b-41d4-a716-446655440001', 'Juan Pérez', 'juan.perez@ejemplo.com', CURRENT_DATE - INTERVAL '30 days', true),
                                                                                  ('650e8400-e29b-41d4-a716-446655440002', 'María García', 'maria.garcia@ejemplo.com', CURRENT_DATE - INTERVAL '20 days', true),
                                                                                  ('650e8400-e29b-41d4-a716-446655440003', 'Carlos López', 'carlos.lopez@ejemplo.com', CURRENT_DATE - INTERVAL '10 days', true);