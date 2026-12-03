-- =====================================================================
-- empresa de capacitación - Base de datos (MySQL 8)
-- Crea la base de datos capacitacion, sus tablas y los datos iniciales.
-- Ejecuta el script completo. No lo modifiques.
-- =====================================================================

DROP DATABASE IF EXISTS capacitacion;
CREATE DATABASE capacitacion CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE capacitacion;

-- Catálogo de tipos
CREATE TABLE tipo_curso (
    id_tipo      INT          NOT NULL,
    descripcion  VARCHAR(30)  NOT NULL,
    CONSTRAINT pk_tipo_curso PRIMARY KEY (id_tipo),
    CONSTRAINT uq_tipo_curso_descripcion UNIQUE (descripcion)
);

-- Registros.
-- entidad, evaluacion_al_dia, otorga_diploma se usan solo para Curso Certificado;
-- inscritos se usa solo para Curso Libre.
CREATE TABLE curso (
    id                    INT           NOT NULL AUTO_INCREMENT,
    id_tipo               INT           NOT NULL,
    codigo                VARCHAR(80)   NOT NULL,
    duracion              INT           NOT NULL,
    cupo_maximo           INT           NOT NULL,
    entidad               VARCHAR(80)   NULL,
    evaluacion_al_dia     BOOLEAN       NULL,
    otorga_diploma        BOOLEAN       NULL,
    inscritos             INT           NULL,
    CONSTRAINT pk_curso PRIMARY KEY (id),
    CONSTRAINT fk_curso_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_curso (id_tipo),
    CONSTRAINT ck_curso_duracion CHECK (duracion BETWEEN 4 AND 200),
    CONSTRAINT ck_curso_cupo_maximo CHECK (cupo_maximo > 0),
    CONSTRAINT ck_curso_inscritos CHECK (inscritos >= 0)
);

-- Datos iniciales
INSERT INTO tipo_curso (id_tipo, descripcion) VALUES (1, 'Curso Certificado');
INSERT INTO tipo_curso (id_tipo, descripcion) VALUES (2, 'Curso Libre');
