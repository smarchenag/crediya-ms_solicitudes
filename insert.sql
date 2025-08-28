INSERT INTO estados (nombre,descripcion) VALUE ('Pendiente de revisión','La solicitud fue enviada y será revisada');

INSERT INTO tipo_prestamo (nombre,monto_minimo,monto_maximo,tasa_interes,validacion_automatica)
VALUES ('prestamo lite',500000,2000000,15,FALSE),
('prestamo medium',2000000,7000000,14,FALSE),
('prestamo premiun',7000000,15000000,13,FALSE);