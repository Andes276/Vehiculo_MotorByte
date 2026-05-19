CREATE TABLE vehiculo (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    marca VARCHAR(230),
    modelo VARCHAR(230),
    ano INT,
    color VARCHAR(200),
    kilometraje INT,
    tipo_combustible VARCHAR(255)
);

CREATE TABLE history_vehiculo (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    descripcion VARCHAR(255),
    vehiculo_id BIGINT,
    FOREIGN KEY (vehiculo_id) REFERENCES vehiculo(id)
);

/*alter table history_vehiculo
  ADD constraint fk_history_vehiculo_vehiculo_id
     foreign key (vehiculo_id) REFERENCES vehiculo(id) on DELETE no action;
*/
INSERT INTO vehiculo (marca, modelo, ano, color, kilometraje, tipo_combustible) VALUES
('Toyota', 'Corolla', 2020, 'Rojo', 15000, 'Gasolina'),
('Honda', 'Civic', 2019, 'Azul', 20000, 'Gasolina'),
('Ford', 'Focus', 2018, 'Negro', 25000, 'Diésel'),
('Chevrolet', 'Cruze', 2021, 'Blanco', 10000, 'Gasolina'),
('Nissan', 'Sentra', 2020, 'Gris', 12000, 'Gasolina');  

INSERT INTO history_vehiculo (descripcion, vehiculo_id) VALUES
('Mantenimiento preventivo', 1),
('Reemplazo de neumáticos', 2),
('Servicio de revisión técnica', 3),
('Limpieza y detailing', 4),
('Reemplazo de aceite', 5); 