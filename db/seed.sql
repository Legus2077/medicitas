USE clinica;

INSERT INTO especialidad (nombre, descripcion) VALUES
('Medicina General', 'Consulta general y derivaciones'),
('Pediatría',        'Atención de niños y adolescentes'),
('Cardiología',      'Diagnóstico y control cardiovascular');

INSERT INTO medico (nombres, cmp, especialidad_id) VALUES
('Ana Torres Rojas',    'CMP1001', 1),
('Luis Ramírez Soto',   'CMP1002', 2),
('Carla Mendoza Vega',  'CMP1003', 3);

INSERT INTO paciente (dni, nombres, telefono, correo) VALUES
('70123456', 'José Pérez Lima',    '987654321', 'jose@correo.com'),
('71234567', 'María Flores Cruz',  '976543210', 'maria@correo.com'),
('72345678', 'Carlos Rojas Díaz',  '965432109', 'carlos@correo.com'),
('73456789', 'Lucía Vargas Ramos', '954321098', 'lucia@correo.com');

INSERT INTO cita (paciente_id, medico_id, fecha, hora, estado, motivo) VALUES
(1, 1, CURDATE(),                       '09:00:00', 'PROGRAMADA', 'Dolor de cabeza'),
(2, 2, CURDATE(),                       '10:30:00', 'CONFIRMADA', 'Control pediátrico'),
(3, 3, DATE_ADD(CURDATE(), INTERVAL 1 DAY), '08:00:00', 'PROGRAMADA', 'Chequeo cardíaco'),
(4, 1, DATE_ADD(CURDATE(), INTERVAL 1 DAY), '11:00:00', 'ATENDIDA',   'Malestar general'),
(1, 3, DATE_ADD(CURDATE(), INTERVAL 2 DAY), '15:00:00', 'CANCELADA',  'Dolor en el pecho');
