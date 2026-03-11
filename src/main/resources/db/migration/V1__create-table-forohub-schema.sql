-- 1. Tablas independientes (Maestras)
CREATE TABLE perfiles (
                          id BIGINT NOT NULL AUTO_INCREMENT,
                          nombre VARCHAR(250) NOT NULL,
                          PRIMARY KEY(id)
);

CREATE TABLE categorias (
                            id BIGINT NOT NULL AUTO_INCREMENT,
                            nombre VARCHAR(250) NOT NULL,
                            PRIMARY KEY(id)
);

CREATE TABLE mensajes (
                          id BIGINT NOT NULL AUTO_INCREMENT,
                          detalleMensaje VARCHAR(250) NOT NULL,
                          PRIMARY KEY(id)
);

CREATE TABLE titulos (
                         id BIGINT NOT NULL AUTO_INCREMENT,
                         detalleTitulo VARCHAR(250) NOT NULL,
                         PRIMARY KEY(id)
);

CREATE TABLE soluciones (
                            id BIGINT NOT NULL AUTO_INCREMENT,
                            detalleSolucion VARCHAR(250) NOT NULL,
                            PRIMARY KEY(id)
);

-- 2. Tablas con dependencias básicas
CREATE TABLE usuarios (
                          id BIGINT NOT NULL AUTO_INCREMENT,
                          nombre VARCHAR(250) NOT NULL,
                          email VARCHAR(250) NOT NULL UNIQUE,
                          contrasena VARCHAR(255) NOT NULL,
                          idsPerfiles JSON,
                          PRIMARY KEY(id)
);

CREATE TABLE cursos (
                        id BIGINT NOT NULL AUTO_INCREMENT,
                        nombre VARCHAR(250) NOT NULL,
                        idCategoria BIGINT,
                        PRIMARY KEY(id),
                        CONSTRAINT fk_cursos_categoria FOREIGN KEY(idCategoria) REFERENCES categorias(id)
);

-- 3. Tablas principales del foro
CREATE TABLE topicos (
                         id BIGINT NOT NULL AUTO_INCREMENT,
                         idTitulo BIGINT NOT NULL,
                         idMensaje BIGINT NOT NULL,
                         fechaCreacion DATETIME NOT NULL,
                         activo TINYINT NOT NULL DEFAULT 1,
                         idUsuario BIGINT NOT NULL,
                         idCurso BIGINT NOT NULL,
                         idsRespuestas JSON,
                         PRIMARY KEY(id),
                         CONSTRAINT fk_topicos_titulo FOREIGN KEY(idTitulo) REFERENCES titulos(id),
                         CONSTRAINT fk_topicos_mensaje FOREIGN KEY(idMensaje) REFERENCES mensajes(id),
                         CONSTRAINT fk_topicos_usuario FOREIGN KEY(idUsuario) REFERENCES usuarios(id),
                         CONSTRAINT fk_topicos_curso FOREIGN KEY(idCurso) REFERENCES cursos(id)
);

CREATE TABLE respuestas (
                            id BIGINT NOT NULL AUTO_INCREMENT,
                            idMensaje BIGINT NOT NULL,
                            idTopico BIGINT NOT NULL,
                            fechaCreacion DATETIME NOT NULL,
                            idAutor BIGINT NOT NULL,
                            idSolucion BIGINT,
                            PRIMARY KEY(id),
                            CONSTRAINT fk_respuestas_mensaje FOREIGN KEY(idMensaje) REFERENCES mensajes(id),
                            CONSTRAINT fk_respuestas_topico FOREIGN KEY(idTopico) REFERENCES topicos(id),
                            CONSTRAINT fk_respuestas_autor FOREIGN KEY(idAutor) REFERENCES usuarios(id),
                            CONSTRAINT fk_respuestas_solucion FOREIGN KEY(idSolucion) REFERENCES soluciones(id)
);