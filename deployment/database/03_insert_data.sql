INSERT INTO "estados" ("nombre", "descripcion") VALUES
('Pendiente de revision', 'La solicitud ha sido recibida y está en espera de revisión.'),
('Aprobada', 'La solicitud ha sido aprobada y el préstamo será desembolsado.'),
('Rechazada', 'La solicitud no cumple con los requisitos y ha sido rechazada.'),
('Desembolsada', 'El monto del préstamo ha sido transferido al solicitante.');

INSERT INTO "tipos_prestamo" ("nombre", "monto_minimo", "monto_maximo", "tasa_interes", "validacion_automatica") VALUES
('Préstamo Personal', 1000000.00, 10000000.00, 0.12, TRUE),
('Crédito Hipotecario', 5000000.00, 50000000.00, 0.05, FALSE),
('Crédito para Auto', 5000000.00, 30000000.00, 0.08, TRUE);