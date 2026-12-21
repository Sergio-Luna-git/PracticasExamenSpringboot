-- 1. Insertar Clubes
INSERT INTO club (id, nombre, ciudad, copas, namePresidente) VALUES (1, 'Club Atlético Valencia', 'Valencia', 12, 'Sergio Luna');
INSERT INTO club (id, nombre, ciudad, copas, namePresidente) VALUES (2, 'Polideportivo Aldaia', 'Aldaia', 5, 'Marta Pérez');
INSERT INTO club (id, nombre, ciudad, copas, namePresidente) VALUES (3, 'Club Norte', 'Valencia', 8, 'David Soto');

-- 2. Insertar Socios
-- `elClub` representa la relación ManyToOne; `club` representa la relación OneToOne
INSERT INTO socio (id, nombre, activo, elClub, club) VALUES (1, 'Sergio Luna', true, 1, 'Sergio Luna');
INSERT INTO socio (id, nombre, activo, elClub, club) VALUES (2, 'Laura Gómez', true, 1, NULL);
INSERT INTO socio (id, nombre, activo, elClub, club) VALUES (3, 'Carlos Ruiz', false, 1, NULL);
INSERT INTO socio (id, nombre, activo, elClub, club) VALUES (4, 'Marta Pérez', true, 2, 'Marta Pérez');
INSERT INTO socio (id, nombre, activo, elClub, club) VALUES (5, 'David Soto', false, 3, 'David Soto');

-- 4. Insertar Eventos (fechas variadas para probar el orden y el filtro >= fecha)
INSERT INTO evento (id, titulo, fecha) VALUES (1, 'Torneo de Invierno', '2026-12-20');
INSERT INTO evento (id, titulo, fecha) VALUES (2, 'Maratón Popular', '2027-01-15');
INSERT INTO evento (id, titulo, fecha) VALUES (3, 'Carrera Nocturna', '2027-02-10');

-- 5. Relación N:N pura (tabla intermedia socio_evento)
INSERT INTO SocioEvento (idSocio, idEvento) VALUES (1, 1);
INSERT INTO SocioEvento (idSocio, idEvento) VALUES (2, 1);
INSERT INTO SocioEvento (idSocio, idEvento) VALUES (4, 1);
INSERT INTO SocioEvento (idSocio, idEvento) VALUES (1, 2);
INSERT INTO SocioEvento (idSocio, idEvento) VALUES (2, 3);