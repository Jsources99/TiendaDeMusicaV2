CREATE TABLE pago (

                      id BIGINT PRIMARY KEY AUTO_INCREMENT,
                      id_carrito BIGINT NOT NULL,
                      id_cliente BIGINT NOT NULL,
                      precio_total DOUBLE NOT NULL,
                      estado_pago VARCHAR(50),
                      fecha_pago TIMESTAMP
);