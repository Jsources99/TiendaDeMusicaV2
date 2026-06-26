CREATE TABLE cart (
                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                      user_id BIGINT NOT NULL UNIQUE
);

CREATE TABLE cart_item (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           cart_id BIGINT NOT NULL,
                           product_id BIGINT NOT NULL,
                           quantity INT NOT NULL,
                           price DOUBLE NOT NULL,
    CONSTRAINT fk_cart
            FOREIGN KEY (cart_id)
            REFERENCES cart(id)
            ON DELETE CASCADE,
    CONSTRAINT uq_cart_product
            UNIQUE (cart_id, product_id)
);