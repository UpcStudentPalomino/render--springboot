INSERT INTO roles (name) VALUES ('ROLE_USER');
INSERT INTO roles (name) VALUES ('ROLE_ADMIN');
-- USER 1
INSERT INTO users(username, password) VALUES ('user','$2a$12$1k34YdrmxBkVborQvZLh2OUvX1S80GVVQjZJ5H55y1eez7XV.nV06');
INSERT INTO user_roles (user_id, role_id) VALUES (1, 1); -- user1 with ROLE_USER
-- USER 2
INSERT INTO users(username, password) VALUES ('admin','$2a$12$1k34YdrmxBkVborQvZLh2OUvX1S80GVVQjZJ5H55y1eez7XV.nV06');
INSERT INTO user_roles (user_id, role_id) VALUES (2, 2); -- admin with ROLE_ADMIN
-- USER 3
INSERT INTO users(username, password) VALUES ('ana.ramirez', '$2a$12$1k34YdrmxBkVborQvZLh2OUvX1S80GVVQjZJ5H55y1eez7XV.nV06');
INSERT INTO user_roles (user_id, role_id) VALUES (3, 1);

-- USER 4
INSERT INTO users(username, password) VALUES ('luis.fernandez', '$2a$12$1k34YdrmxBkVborQvZLh2OUvX1S80GVVQjZJ5H55y1eez7XV.nV06');
INSERT INTO user_roles (user_id, role_id) VALUES (4, 1);

-- USER 5
INSERT INTO users(username, password) VALUES ('maria.gomez', '$2a$12$1k34YdrmxBkVborQvZLh2OUvX1S80GVVQjZJ5H55y1eez7XV.nV06');
INSERT INTO user_roles (user_id, role_id) VALUES (5, 1);

-- USER 6
INSERT INTO users(username, password) VALUES ('carlos.vargas', '$2a$12$1k34YdrmxBkVborQvZLh2OUvX1S80GVVQjZJ5H55y1eez7XV.nV06');
INSERT INTO user_roles (user_id, role_id) VALUES (6, 1);

-- USER 7
INSERT INTO users(username, password) VALUES ('lucia.torres', '$2a$12$1k34YdrmxBkVborQvZLh2OUvX1S80GVVQjZJ5H55y1eez7XV.nV06');
INSERT INTO user_roles (user_id, role_id) VALUES (7, 1);

-- USER 8
INSERT INTO users(username, password) VALUES ('pedro.salazar', '$2a$12$1k34YdrmxBkVborQvZLh2OUvX1S80GVVQjZJ5H55y1eez7XV.nV06');
INSERT INTO user_roles (user_id, role_id) VALUES (8, 1);

-- USER 9
INSERT INTO users(username, password) VALUES ('fernanda.perez', '$2a$12$1k34YdrmxBkVborQvZLh2OUvX1S80GVVQjZJ5H55y1eez7XV.nV06');
INSERT INTO user_roles (user_id, role_id) VALUES (9, 1);

-- USER 10
INSERT INTO users(username, password) VALUES ('diego.lopez', '$2a$12$1k34YdrmxBkVborQvZLh2OUvX1S80GVVQjZJ5H55y1eez7XV.nV06');
INSERT INTO user_roles (user_id, role_id) VALUES (10, 1);

-- USER 11
INSERT INTO users(username, password) VALUES ('valeria.quispe', '$2a$12$1k34YdrmxBkVborQvZLh2OUvX1S80GVVQjZJ5H55y1eez7XV.nV06');
INSERT INTO user_roles (user_id, role_id) VALUES (11, 1);

INSERT INTO condominios (nombre, url_imagen, direccion) VALUES ('Condominio Las Flores','condominio1.png', 'Av. Primavera 123');
INSERT INTO condominios (nombre, url_imagen, direccion) VALUES ('Condominio El Sol', 'condominio2.png', 'Calle Los Olivos 456');
INSERT INTO condominios (nombre, url_imagen, direccion) VALUES ('Condominio Jardines del Sur', 'condominio3.png', 'Av. Surco 890');
INSERT INTO condominios (nombre, url_imagen, direccion) VALUES ('Condominio Los Pinos', 'condominio4.png', 'Jr. Los Pinos 321');
INSERT INTO condominios (nombre, url_imagen, direccion) VALUES ('Condominio Villa Serena', 'condominio5.png', 'Av. La Molina 222');
INSERT INTO condominios (nombre, url_imagen, direccion) VALUES ('Condominio Alto Prado', 'condominio6.png', 'Calle Prado Alto 111');
INSERT INTO condominios (nombre, url_imagen, direccion) VALUES ('Condominio Monteverde', 'condominio7.png', 'Av. El Bosque 654');
INSERT INTO condominios (nombre, url_imagen, direccion) VALUES ('Condominio Río Verde', 'condominio8.png', 'Pasaje El Río 202');
INSERT INTO condominios (nombre, url_imagen, direccion) VALUES ('Condominio Las Palmeras', 'condominio9.png', 'Calle Palmeras 789');
INSERT INTO condominios (nombre, url_imagen, direccion) VALUES ('Condominio Costa Azul', 'condominio10.png', 'Av. Costanera 101');
INSERT INTO condominios (nombre, url_imagen, direccion) VALUES ('Condominio Horizonte', 'condominio11.png', 'Av. Mirador 505');
INSERT INTO bloques (letra_bloque, condominio_id) VALUES ('A', 1);
INSERT INTO bloques (letra_bloque, condominio_id) VALUES ('B', 1);
INSERT INTO bloques (letra_bloque, condominio_id) VALUES ('A', 2);
INSERT INTO bloques (letra_bloque, condominio_id) VALUES ('B', 2);

INSERT INTO usuarios (nombre, apellido, numero_telefono, correo, numero_departamento, bloque_id, user_id) VALUES ('Jose', 'Sanchez', 986923070, 'jose.sanchez@example.com', 100, 2, 1);
INSERT INTO usuarios (nombre, apellido, numero_telefono, correo, numero_departamento, bloque_id, user_id) VALUES ('Miguel', 'Reyes', 986946070, 'miguel.reyes@example.com', 111, 1, 2);
INSERT INTO usuarios (nombre, apellido, numero_telefono, correo, numero_departamento, bloque_id, user_id) VALUES ('Ana', 'Ramírez', 958123456, 'ana.ramirez@example.com', 102, 1, 3);
INSERT INTO usuarios (nombre, apellido, numero_telefono, correo, numero_departamento, bloque_id, user_id) VALUES ('Luis', 'Fernández', 912345678, 'luis.fernandez@example.com', 205, 2, 4);
INSERT INTO usuarios (nombre, apellido, numero_telefono, correo, numero_departamento, bloque_id, user_id) VALUES ('María', 'Gómez', 934567890, 'maria.gomez@example.com', 303, 3, 5);
INSERT INTO usuarios (nombre, apellido, numero_telefono, correo, numero_departamento, bloque_id, user_id) VALUES ('Carlos', 'Vargas', 987654321, 'carlos.vargas@example.com', 402, 4, 6);
INSERT INTO usuarios (nombre, apellido, numero_telefono, correo, numero_departamento, bloque_id, user_id) VALUES ('Lucía', 'Torres', 945612378, 'lucia.torres@example.com', 105, 3, 7);
INSERT INTO usuarios (nombre, apellido, numero_telefono, correo, numero_departamento, bloque_id, user_id) VALUES ('Pedro', 'Salazar', 978901234, 'pedro.salazar@example.com', 209, 2, 8);
INSERT INTO usuarios (nombre, apellido, numero_telefono, correo, numero_departamento, bloque_id, user_id) VALUES ('Fernanda', 'Pérez', 923456789, 'fernanda.perez@example.com', 307, 3, 9);
INSERT INTO usuarios (nombre, apellido, numero_telefono, correo, numero_departamento, bloque_id, user_id) VALUES ('Diego', 'López', 965478123, 'diego.lopez@example.com', 410, 4, 10);
INSERT INTO usuarios (nombre, apellido, numero_telefono, correo, numero_departamento, bloque_id, user_id) VALUES ('Valeria', 'Quispe', 987123654, 'valeria.quispe@example.com', 110, 1, 11);
INSERT INTO avisos (titulo, descripcion, url_imagen, fecha_publicacion, usuario_id) VALUES ('Actualización del Reglamento', 'Se ha actualizado el reglamento interno. Revisa el documento adjunto.', 'ima1.png', '2025-04-05', 1);
INSERT INTO avisos (titulo, descripcion, url_imagen, fecha_publicacion, usuario_id) VALUES ( 'Jornada de Limpieza', 'Participa en la jornada de limpieza del parque el 18 de abril.', 'ima2.png', '2025-04-10', 2);
INSERT INTO avisos (titulo, descripcion, url_imagen, fecha_publicacion, usuario_id) VALUES ('Nuevo Horario de Gimnasio', 'El gimnasio estará abierto de 6:00 a 22:00 a partir del 1 de junio.', 'ima3.png', '2025-06-01', 3);
INSERT INTO avisos (titulo, descripcion, url_Imagen, fecha_publicacion, usuario_id) VALUES ('Corte de Agua Programado', 'Habrá un corte de agua el 12 de mayo de 8:00 a 12:00.', 'ima4.png', '2025-05-12', 4);
INSERT INTO avisos (titulo, descripcion, url_imagen, fecha_publicacion, usuario_id) VALUES ('Clases de Yoga Gratis', 'Clases de yoga para todos los residentes los sábados a las 10:00.', 'ima5.png', '2025-05-15', 5);
INSERT INTO avisos (titulo, descripcion, url_imagen, fecha_publicacion, usuario_id) VALUES ('Inspección de Gas', 'Se realizará una inspección de gas en todos los departamentos el 20 de junio.', 'ima6.png', '2025-06-20', 1);
INSERT INTO avisos (titulo, descripcion, url_imagen, fecha_publicacion, usuario_id) VALUES ('Fiesta de Fin de Año', 'Te invitamos a la fiesta de fin de año en el salón comunal.', 'ima7.png', '2025-12-31', 2);
INSERT INTO avisos (titulo, descripcion, url_imagen, fecha_publicacion, usuario_id) VALUES ('Reparación de Ascensores', 'El ascensor del bloque B estará en mantenimiento el 5 de julio.', 'ima8.png', '2025-07-05', 3);
INSERT INTO avisos (titulo, descripcion, url_imagen, fecha_publicacion, usuario_id) VALUES ('Jornada de Donación de Sangre', 'Únete a la jornada de donación de sangre el 15 de septiembre.', 'ima9.png', '2025-09-15', 4);
INSERT INTO avisos (titulo, descripcion, url_imagen, fecha_publicacion, usuario_id) VALUES ('Fiesta de Halloween para Niños', 'Ven disfrazado a la fiesta de Halloween el 31 de octubre.', 'ima10.png', '2025-10-31', 5);
INSERT INTO reuniones (tema, fecha_reunion, descripcion, usuario_id) VALUES ('Reunión Mensual de Propietarios', '2025-05-05', 'Se discutirá el mantenimiento y las mejoras del condominio.', 1);
INSERT INTO reuniones (tema, fecha_reunion, descripcion, usuario_id) VALUES ('Revisión de Normativas Internas', '2025-05-10', 'Se analizarán las normativas y posibles actualizaciones.', 2);
INSERT INTO reuniones (tema, fecha_reunion, descripcion, usuario_id) VALUES ('Planificación de Actividades Sociales', '2025-05-12', 'Se organizarán las actividades recreativas para el próximo semestre.', 3);
INSERT INTO reuniones (tema, fecha_reunion, descripcion, usuario_id) VALUES ('Elección del Comité de Seguridad', '2025-05-15', 'Los propietarios elegirán a los nuevos miembros del comité de seguridad.', 4);
INSERT INTO reuniones (tema, fecha_reunion, descripcion, usuario_id) VALUES ('Revisión del Presupuesto Anual', '2025-05-18', 'Se presentará el presupuesto para el próximo año.', 5);
INSERT INTO reuniones (tema, fecha_reunion, descripcion, usuario_id) VALUES ('Evaluación de Proveedores de Servicios', '2025-05-20', 'Se evaluarán los proveedores de limpieza y seguridad.', 1);
INSERT INTO reuniones (tema, fecha_reunion, descripcion, usuario_id) VALUES ('Plan de Contingencia para Emergencias', '2025-05-22', 'Se establecerán protocolos para emergencias.', 2);
INSERT INTO reuniones (tema, fecha_reunion, descripcion, usuario_id) VALUES ('Revisión del Reglamento de Mascotas', '2025-05-25', 'Se discutirá el reglamento y se escucharán sugerencias.', 3);
INSERT INTO reuniones (tema, fecha_reunion, descripcion, usuario_id) VALUES ('Cierre de Mes y Balance de Gestión', '2025-05-28', 'Se presentará el balance de actividades y finanzas.', 4);
INSERT INTO reuniones (tema, fecha_reunion, descripcion, usuario_id) VALUES ('Reunión de Bienvenida para Nuevos Propietarios', '2025-05-30', 'Se dará la bienvenida a los nuevos residentes del condominio.', 5);
-- Recordatorios de Pagos para usuario
INSERT INTO recordatorio_pagos (fecha_luz, fecha_agua, fecha_internet, fecha_gas, usuario_id) VALUES ('2025-06-01', '2025-06-02', '2025-06-03', '2025-06-04', 1);
INSERT INTO recordatorio_pagos (fecha_luz, fecha_agua, fecha_internet, fecha_gas, usuario_id) VALUES ('2025-06-05', '2025-06-06', '2025-06-07', '2025-06-08', 2);
INSERT INTO recordatorio_pagos (fecha_luz, fecha_agua, fecha_internet, fecha_gas, usuario_id) VALUES ('2025-06-09', '2025-06-10', '2025-06-11', '2025-06-12', 3);
INSERT INTO recordatorio_pagos (fecha_luz, fecha_agua, fecha_internet, fecha_gas, usuario_id) VALUES ('2025-06-13', '2025-06-14', '2025-06-15', '2025-06-16', 4);
INSERT INTO recordatorio_pagos (fecha_luz, fecha_agua, fecha_internet, fecha_gas, usuario_id) VALUES ('2025-06-17', '2025-06-18', '2025-06-19', '2025-06-20', 5);
INSERT INTO recordatorio_pagos (fecha_luz, fecha_agua, fecha_internet, fecha_gas, usuario_id) VALUES ('2025-06-21', '2025-06-22', '2025-06-23', '2025-06-24', 6);
INSERT INTO recordatorio_pagos (fecha_luz, fecha_agua, fecha_internet, fecha_gas, usuario_id) VALUES ('2025-06-25', '2025-06-26', '2025-06-27', '2025-06-28', 7);
INSERT INTO recordatorio_pagos (fecha_luz, fecha_agua, fecha_internet, fecha_gas, usuario_id) VALUES ('2025-06-29', '2025-06-30', '2025-07-01', '2025-07-02', 8);
INSERT INTO recordatorio_pagos (fecha_luz, fecha_agua, fecha_internet, fecha_gas, usuario_id) VALUES ('2025-07-03', '2025-07-04', '2025-07-05', '2025-07-06', 9);
INSERT INTO recordatorio_pagos (fecha_luz, fecha_agua, fecha_internet, fecha_gas, usuario_id) VALUES ('2025-07-07', '2025-07-08', '2025-07-09', '2025-07-10', 10);
INSERT INTO recordatorio_pagos (fecha_luz, fecha_agua, fecha_internet, fecha_gas, usuario_id) VALUES ('2025-07-11', '2025-07-12', '2025-07-13', '2025-07-14', 11);
