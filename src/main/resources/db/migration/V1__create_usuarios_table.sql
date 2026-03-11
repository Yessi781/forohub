-- ============================================
-- MIGRACIÓN V1: Creación de tabla usuarios
-- ============================================

CREATE TABLE IF NOT EXISTS usuarios (
    id          BIGINT          NOT NULL AUTO_INCREMENT,
    nombre      VARCHAR(100)    NOT NULL,
    correo      VARCHAR(150)    NOT NULL UNIQUE,
    contrasena  VARCHAR(300)    NOT NULL,
    PRIMARY KEY (id)
);

-- Usuario de prueba: contraseña = "123456" (encriptada con BCrypt)
INSERT INTO usuarios (nombre, correo, contrasena)
VALUES ('Admin', 'admin@forohub.com', '$2a$10$Y50UaMFOxteibQEYLrwuHeehHYfcoafCopUazP12.rqB41bsolF5.');
