CREATE TABLE product (
    product_id UUID PRIMARY KEY,
    product_name VARCHAR(255) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    status VARCHAR(255),
    quantity INTEGER
);

CREATE TABLE purchase (
    purchase_id UUID PRIMARY KEY,
    employee_name VARCHAR(255) NOT NULL,
    purchase_date_time TIMESTAMP NOT NULL,
    total DECIMAL(10, 2) NOT NULL
);

CREATE TABLE purchase_detail (
    purchase_id UUID NOT NULL,
    product_id UUID NOT NULL,
    quantity INTEGER NOT NULL,
    PRIMARY KEY (purchase_id, product_id),
    FOREIGN KEY (purchase_id) REFERENCES purchase(purchase_id),
    FOREIGN KEY (product_id) REFERENCES product(product_id)
);