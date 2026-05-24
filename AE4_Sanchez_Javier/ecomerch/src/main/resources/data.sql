
INSERT INTO categoria (nombre, descripcion) VALUES (
        'Alimentación', 
        'Productos alimenticios ecológicos'
        );

INSERT INTO categoria (nombre, descripcion) VALUES (
        'Higiene personal', 
        'Productos de higiene fabricados con materiales naturales'
        );

INSERT INTO categoria (nombre, descripcion) VALUES (
        'Hogar', 
        'Artículos sostenibles para el hogar y la limpieza'
        );


INSERT INTO producto (nombre, descripcion, precio, stock, categoria_id) VALUES (
    'Aceite de oliva', 'Aceite de oliva virgen extra', 8.95, 150, 1);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria_id) VALUES (
    'Miel', 'Miel 100% natural sin aditivos', 6.50, 80, 1);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria_id) VALUES (
    'Pasta de dientes', 'Sin fluor ni químicos', 4.99, 200, 2);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria_id) VALUES (
    'Champú', 'Champú sin químicos', 7.25, 120, 2);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria_id) VALUES (
    'Estropajo', 'Esponja vegetal biodegradable', 3.50, 300, 3);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria_id) VALUES (
    'Detergente', 'Sin fosfatos ni parabenos', 5.75, 90, 3);
