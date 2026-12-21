CREATE TABLE comunidad_autonoma (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo_ine VARCHAR(2) NOT NULL UNIQUE,
    nombre VARCHAR(255) NOT NULL
);


INSERT INTO comunidad_autonoma (codigo_ine, nombre) VALUES
('01', 'Andalucía'),
('02', 'Aragón'),
('03', 'Asturias, Principado de'),
('04', 'Balears, Illes'),
('05', 'Canarias'),
('06', 'Cantabria'),
('07', 'Castilla y León'),
('08', 'Castilla - La Mancha'),
('09', 'Cataluña'),
('10', 'Comunitat Valenciana'),
('11', 'Extremadura'),
('12', 'Galicia'),
('13', 'Madrid, Comunidad de'),
('14', 'Murcia, Región de'),
('15', 'Navarra, Comunidad Foral de'),
('16', 'País Vasco'),
('17', 'Rioja, La'),
('18', 'Ceuta'),
('19', 'Melilla');