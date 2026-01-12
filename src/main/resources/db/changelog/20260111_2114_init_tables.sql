CREATE TABLE x6_order.orders (
                           order_id SERIAL PRIMARY KEY,
                           order_name VARCHAR,
                           order_date DATE,
                           user_id BIGINT NOT NULL
    );

CREATE TABLE x6_order.order_lines (
                                 line_id SERIAL PRIMARY KEY,
                                 order_id BIGINT NOT NULL,
                                 product_id BIGINT NOT NULL ,
                                 quantity DECIMAL(10,2) NOT NULL,
                                 price DECIMAL(10,2) NOT NULL,
                                 CONSTRAINT fk_order_lines_order
                                     FOREIGN KEY (order_id)
                                         REFERENCES x6_order.orders(order_id)
                                         ON DELETE CASCADE
);