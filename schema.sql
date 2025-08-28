CREATE TABLE estados (
    id_estado BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    descripcion VARCHAR (100)
);

CREATE TABLE tipo_prestamo (
    id_tipo_prestamo BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    monto_minimo DOUBLE PRECISION,
    monto_maximo DOUBLE PRECISION,
    tasa_interes DOUBLE PRECISION,
    validacion_automatica BOOLEAN
);

CREATE TABLE solicitud (
    id_solicitud BIGSERIAL PRIMARY KEY,
    monto DOUBLE PRECISION NOT NULL,
    plazo INTEGER,
    email VARCHAR(50) NOT NULL,
    id_estado BIGINT NOT NULL,
    id_tipo_prestamo BIGINT NOT NULL,
    CONSTRAINT fk_estado FOREIGN KEY (id_estado) REFERENCES estados (id_estado) ON DELETE CASCADE,
    CONSTRAINT fk_tipo_prestamo FOREIGN KEY (id_tipo_prestamo) REFERENCES tipo_prestamo (id_tipo_prestamo) ON DELETE CASCADE
);