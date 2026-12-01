-- Clínica: esquema mínimo viable (MySQL/MariaDB)
-- Ejecutar en phpMyAdmin (XAMPP) o: mysql -u root < schema.sql

DROP DATABASE IF EXISTS clinica;
CREATE DATABASE clinica CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE clinica;

CREATE TABLE especialidad (
  id          INT AUTO_INCREMENT PRIMARY KEY,
  nombre      VARCHAR(80)  NOT NULL UNIQUE,
  descripcion VARCHAR(150) NULL
) ENGINE=InnoDB;

CREATE TABLE medico (
  id              INT AUTO_INCREMENT PRIMARY KEY,
  nombres         VARCHAR(100) NOT NULL,
  cmp             VARCHAR(20)  NOT NULL UNIQUE,
  especialidad_id INT          NOT NULL,
  CONSTRAINT fk_medico_especialidad FOREIGN KEY (especialidad_id)
    REFERENCES especialidad(id)
) ENGINE=InnoDB;

CREATE TABLE paciente (
  id       INT AUTO_INCREMENT PRIMARY KEY,
  dni      CHAR(8)      NOT NULL UNIQUE,
  nombres  VARCHAR(100) NOT NULL,
  telefono VARCHAR(15)  NULL,
  correo   VARCHAR(100) NULL
) ENGINE=InnoDB;

CREATE TABLE cita (
  id          INT AUTO_INCREMENT PRIMARY KEY,
  paciente_id INT  NOT NULL,
  medico_id   INT  NOT NULL,
  fecha       DATE NOT NULL,
  hora        TIME NOT NULL,
  estado      ENUM('PROGRAMADA','CONFIRMADA','ATENDIDA','CANCELADA')
              NOT NULL DEFAULT 'PROGRAMADA',
  motivo      VARCHAR(150) NULL,
  CONSTRAINT fk_cita_paciente FOREIGN KEY (paciente_id) REFERENCES paciente(id),
  CONSTRAINT fk_cita_medico   FOREIGN KEY (medico_id)   REFERENCES medico(id)
) ENGINE=InnoDB;

CREATE INDEX ix_cita_agenda ON cita(medico_id, fecha, hora);
CREATE INDEX ix_cita_fecha  ON cita(fecha);
CREATE INDEX ix_cita_estado ON cita(estado);
-- La regla "un médico no tiene 2 citas vigentes a la misma hora" se valida en CitaDAO
-- para que una cita CANCELADA libere el horario.

-- Usuario de aplicación (opcional; el mínimo puede usar root de XAMPP)
-- CREATE USER 'clinica'@'localhost' IDENTIFIED BY 'clinica123';
-- GRANT ALL PRIVILEGES ON clinica.* TO 'clinica'@'localhost';
