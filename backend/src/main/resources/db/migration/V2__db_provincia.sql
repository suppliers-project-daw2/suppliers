CREATE TABLE provincia (
    codigo VARCHAR(2) NOT NULL PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    comunidad_autonoma_codigo VARCHAR(2) NOT NULL,
    CONSTRAINT fk_provincia_comunidad_autonoma FOREIGN KEY (comunidad_autonoma_codigo) REFERENCES comunidad_autonoma(codigo)
);

INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('01', 'Alava', '01');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('02', 'Albacete', '02');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('03', 'Alicante', '03');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('04', 'Almeria', '04');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('05', 'Asturias', '05');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('06', 'Avila', '06');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('07', 'Badajoz', '07');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('08', 'Balears, Illes', '08');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('09', 'Barcelona', '09');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('10', 'Burgos', '10');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('11', 'Cáceres', '11');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('12', 'Cádiz', '12');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('13', 'Cantabria', '13');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('14', 'Castellón', '14');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('15', 'Ceuta', '15');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('16', 'Ciudad Real', '16');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('17', 'Córdoba', '17');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('18', 'Girona', '18');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('19', 'Granada', '19');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('20', 'Guadalajara', '20');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('21', 'Guipúzcoa', '21');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('22', 'Huelva', '22');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('23', 'Huesca', '23');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('24', 'Islas Baleares', '24');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('25', 'Jaén', '25');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('26', 'Lleida', '26');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('27', 'Lugo', '27');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('28', 'Madrid', '28');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('29', 'Málaga', '29');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('30', 'Murcia', '30');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('31', 'Navarra', '31');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('32', 'Ourense', '32');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('33', 'Palencia', '33');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('34', 'Las Palmas', '34');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('35', 'Pontevedra', '35');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('36', 'Rioja, La', '36');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('37', 'Salamanca', '37');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('38', 'Santa Cruz de Tenerife', '38');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('39', 'Cantabria', '39');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('40', 'Segovia', '40');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('41', 'Sevilla', '41');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('42', 'Soria', '42');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('43', 'Tarragona', '43');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('44', 'Teruel', '44');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('45', 'Toledo', '45');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('46', 'Valencia', '46');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('47', 'Valladolid', '47');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('48', 'Vizcaya', '48');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('49', 'Zamora', '49');
INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES ('50', 'Zaragoza', '50');