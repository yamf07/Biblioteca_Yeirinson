// Registrar usuario
INSERT INTO usuario (nombre, cedula) VALUES (?,?);

// Actualizar usuario
UPDATE usuario SET nombre = ? WHERE cedula = ?;

// Elimina usuario
DELETE FROM usuario WHERE cedula = ?;

// Consulta usuarios y lista en tabla modelo
SELECT * FROM usuario


// Registrar libro
INSERT INTO libro (titulo, anio, editorial, autor) VALUES (?,?,?,?);

// Actualiza libro
UPDATE libro SET titulo = ?, anio = ?, editorial = ?, autor = ? WHERE id = ?;

// Elimina libro
DELETE FROM libro WHERE id = ?;

// Consulta libros y lista en tabla modelo
SELECT * FROM libro;


// Registra inicio de prestamo
INSERT INTO prestamo (libro_id, cedula_uk, fecha_prestamo) VALUES (?,?,?);

// Modifica prestamo - devolución
UPDATE prestamo SET fecha_devuelto = ? WHERE prestamo.id = ?

// Consulta prestamos realizados y lista en tabla modelo
SELECT * FROM prestamo;

// Consulta prestamos por devolver y lista en tabla modelo
SELECT * FROM prestamo WHERE fecha_devuelto IS NULL;

// Consulta usuario por su cedula y verifica si existe en DB
SELECT COUNT(*) FROM usuario WHERE cedula = ?