-- ============================================
-- MIGRACIÓN V2: Creación de tabla tópicos
-- ============================================

CREATE TABLE IF NOT EXISTS topicos (
    id              BIGINT          NOT NULL AUTO_INCREMENT,
    titulo          VARCHAR(200)    NOT NULL,
    mensaje         TEXT            NOT NULL,
    fecha_creacion  DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status          VARCHAR(50)     NOT NULL DEFAULT 'ABIERTO',
    autor           VARCHAR(100)    NOT NULL,
    curso           VARCHAR(100)    NOT NULL,
    PRIMARY KEY (id)
);

-- El índice usa prefijo de 100 caracteres del mensaje para evitar el error de MySQL con TEXT
CREATE UNIQUE INDEX uk_titulo_mensaje ON topicos (titulo, mensaje(100));