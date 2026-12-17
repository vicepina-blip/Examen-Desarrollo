DROP DATABASE visualSur;
CREATE DATABASE visualSur;



DROP TABLE cliente CASCADE CONSTRAINTS;

CREATE TABLE cliente(
    id_cliente INT NOT NULL AUTO_INCREMENT,
    codigo_cliente VARCHAR(20) NOT NULL UNIQUE,
    nombre_cliente VARCHAR(50) NOT NULL,
    CONSTRAINT pk_cliente PRIMARY KEY (id_cliente)
);

CREATE TABLE tipo(
    id_tipo INT NOT NULL AUTO_INCREMENT,
    nombre_tipo VARCHAR(50)NOT NULL,
    CONSTRAINT pk_tipo PRIMARY KEY (id_tipo)
);


CREATE TABLE arriendo(
    codigo_arriendo VARCHAR(7) NOT NULL,
    descripcion VARCHAR (100) NOT NULL,
    fecRegistro VARCHAR (10) NOT NULL,
    dias INT  NOT NULL,
    estado VARCHAR(20) NOT NULL,
    resolucion INT,
    sensor VARCHAR(20),
    seguro BOOLEAN,
    canales INT,
    conexion VARCHAR(20),
    cantFocos INT,
    tipoLuz VARCHAR(20),
    id_tipo INT NOT NULL,
    id_cliente INT NOT NULL,
    CONSTRAINT pk_arriendo PRIMARY KEY (codigo_arriendo)
);

ALTER TABLE arriendo
    ADD CONSTRAINT fk_arriendo_cliente FOREIGN KEY (id_cliente)
    REFERENCES cliente (id_cliente);

ALTER TABLE arriendo
    ADD CONSTRAINT fk_arriendo_tipo FOREIGN KEY (id_tipo)
    REFERENCES tipo (id_tipo);


INSERT INTO tipo (nombre_tipo) VALUES ('CAMARA');
INSERT INTO tipo (nombre_tipo) VALUES ('SISTEMA DE AUDIO');
INSERT INTO tipo (nombre_tipo) VALUES ('ILUMINACION');

INSERT INTO cliente (codigo_cliente, nombre_cliente) VALUES ('CL-001','PRODUCTORA ANDES');
INSERT INTO cliente (codigo_cliente, nombre_cliente) VALUES ('CL-002','EVENTOS AUSTRAL');

INSERT INTO arriendo (codigo_arriendo,descripcion,fecRegistro,dias,estado,resolucion,sensor,seguro,canales,conexion,cantFocos,tipoLuz,id_tipo,id_cliente)
    VALUES ('AV-0001','Camara para Matrimonio', '16-12-2026',3,'Registrado',48,'FULL FRAME',TRUE,NULL,NULL,NULL,NULL,1,1);

INSERT INTO arriendo (codigo_arriendo,descripcion,fecRegistro,dias,estado,resolucion,sensor,seguro,canales,conexion,cantFocos,tipoLuz,id_tipo,id_cliente)
    VALUES ('AV-0002','Audio para Cumpleaños', '16-12-2026',2,'en Proceso',NULL,NULL,NULL,8,'Inalambrica',NULL,NULL,2,2);

INSERT INTO arriendo (codigo_arriendo,descripcion,fecRegistro,dias,estado,resolucion,sensor,seguro,canales,conexion,cantFocos,tipoLuz,id_tipo,id_cliente)
    VALUES ('AV-0003','Luces para Set', '16-12-2026',4,'Listo',NULL,NULL,NULL,NULL,NULL,6,'LED',3,1);

