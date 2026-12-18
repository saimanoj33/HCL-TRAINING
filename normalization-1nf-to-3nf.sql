-- Topic 22: Database Normalization (1NF -> 2NF -> 3NF)

CREATE DATABASE IF NOT EXISTS normalization_db;
USE normalization_db;

/*
  Unnormalized (UNF) example:
  OrderRaw(order_id, customer_name, customer_city, items_csv)
  Problems: repeating groups in items_csv, partial & transitive dependencies.
*/

-- 1NF: Atomic columns, no repeating groups, composite primary key (order_id, item_id)
CREATE TABLE orders_1nf (
    order_id      INT NOT NULL,
    item_id       INT NOT NULL,
    customer_id   INT NOT NULL,
    customer_name VARCHAR(100) NOT NULL,
    item_name     VARCHAR(100) NOT NULL,
    item_price    DECIMAL(8, 2) NOT NULL,
    qty           INT NOT NULL,
    PRIMARY KEY (order_id, item_id)
);

-- 2NF: Remove partial dependencies (attributes depend on the full composite key)
CREATE TABLE orders_2nf (
    order_id      INT PRIMARY KEY,
    customer_id   INT NOT NULL,
    customer_name VARCHAR(100) NOT NULL,
    customer_city VARCHAR(80) NOT NULL
);

CREATE TABLE items_2nf (
    item_id    INT PRIMARY KEY,
    item_name  VARCHAR(100) NOT NULL,
    item_price DECIMAL(8, 2) NOT NULL
);

CREATE TABLE order_lines_2nf (
    order_id INT NOT NULL,
    item_id  INT NOT NULL,
    qty      INT NOT NULL,
    PRIMARY KEY (order_id, item_id),
    FOREIGN KEY (order_id) REFERENCES orders_2nf(order_id),
    FOREIGN KEY (item_id)  REFERENCES items_2nf(item_id)
);

-- 3NF: Remove transitive dependencies (customer_name/city depend on customer_id, not order_id)
CREATE TABLE customers_3nf (
    customer_id   INT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    customer_city VARCHAR(80) NOT NULL
);

CREATE TABLE orders_3nf (
    order_id    INT PRIMARY KEY,
    customer_id INT NOT NULL,
    order_date  DATE NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customers_3nf(customer_id)
);
