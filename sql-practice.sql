-- Topic 27: SQL Practice - Food Delivery Database (MySQL 8+)

CREATE DATABASE IF NOT EXISTS food_delivery_db;
USE food_delivery_db;

DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS menu_items;
DROP TABLE IF EXISTS restaurants;
DROP TABLE IF EXISTS customers;

CREATE TABLE customers (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    name        VARCHAR(100) NOT NULL,
    city        VARCHAR(60) NOT NULL,
    phone       VARCHAR(15) NOT NULL UNIQUE
);

CREATE TABLE restaurants (
    restaurant_id INT PRIMARY KEY AUTO_INCREMENT,
    name          VARCHAR(100) NOT NULL,
    cuisine       VARCHAR(50) NOT NULL,
    city          VARCHAR(60) NOT NULL,
    rating        DECIMAL(2, 1) CHECK (rating BETWEEN 1.0 AND 5.0)
);

CREATE TABLE menu_items (
    item_id       INT PRIMARY KEY AUTO_INCREMENT,
    restaurant_id INT NOT NULL,
    item_name     VARCHAR(100) NOT NULL,
    price         DECIMAL(8, 2) NOT NULL,
    is_veg        BOOLEAN NOT NULL DEFAULT TRUE,
    FOREIGN KEY (restaurant_id) REFERENCES restaurants(restaurant_id)
);

CREATE TABLE orders (
    order_id      INT PRIMARY KEY AUTO_INCREMENT,
    customer_id   INT NOT NULL,
    restaurant_id INT NOT NULL,
    status        VARCHAR(30) NOT NULL,
    ordered_at    DATETIME NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
    FOREIGN KEY (restaurant_id) REFERENCES restaurants(restaurant_id)
);

CREATE TABLE order_items (
    order_item_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id      INT NOT NULL,
    item_id       INT NOT NULL,
    quantity      INT NOT NULL CHECK (quantity > 0),
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (item_id) REFERENCES menu_items(item_id)
);

-- Seed Data
INSERT INTO customers (name, city, phone) VALUES
    ('Arjun Mehta', 'Hyderabad', '9876543210'),
    ('Priya Nair', 'Bengaluru', '9876543211'),
    ('Rohan Verma', 'Hyderabad', '9876543212');

INSERT INTO restaurants (name, cuisine, city, rating) VALUES
    ('Spice Junction', 'South Indian', 'Hyderabad', 4.6),
    ('Pasta Street', 'Italian', 'Bengaluru', 4.4),
    ('Biryani House', 'Hyderabadi', 'Hyderabad', 4.8);

INSERT INTO menu_items (restaurant_id, item_name, price, is_veg) VALUES
    (1, 'Masala Dosa', 120.00, TRUE),
    (1, 'Filter Coffee', 60.00, TRUE),
    (2, 'Arrabbiata Pasta', 340.00, TRUE),
    (3, 'Chicken Biryani', 320.00, FALSE),
    (3, 'Paneer Biryani', 280.00, TRUE);

INSERT INTO orders (customer_id, restaurant_id, status, ordered_at) VALUES
    (1, 3, 'DELIVERED', '2026-03-01 13:15:00'),
    (2, 2, 'DELIVERED', '2026-03-01 19:45:00'),
    (3, 1, 'DELIVERED', '2026-03-02 09:10:00'),
    (1, 1, 'CANCELLED', '2026-03-03 08:30:00');

INSERT INTO order_items (order_id, item_id, quantity) VALUES
    (1, 4, 2),
    (1, 5, 1),
    (2, 3, 2),
    (3, 1, 2),
    (3, 2, 2),
    (4, 1, 1);

-- 1. Total bill per delivered order
SELECT o.order_id,
       c.name AS customer_name,
       r.name AS restaurant_name,
       SUM(oi.quantity * m.price) AS total_amount
FROM orders o
JOIN customers c   ON o.customer_id = c.customer_id
JOIN restaurants r ON o.restaurant_id = r.restaurant_id
JOIN order_items oi ON o.order_id = oi.order_id
JOIN menu_items m   ON oi.item_id = m.item_id
WHERE o.status = 'DELIVERED'
GROUP BY o.order_id, c.name, r.name
ORDER BY total_amount DESC;

-- 2. Revenue per restaurant (HAVING filter)
SELECT r.name AS restaurant_name,
       SUM(oi.quantity * m.price) AS revenue
FROM restaurants r
JOIN orders o       ON r.restaurant_id = o.restaurant_id
JOIN order_items oi ON o.order_id = oi.order_id
JOIN menu_items m   ON oi.item_id = m.item_id
WHERE o.status = 'DELIVERED'
GROUP BY r.restaurant_id, r.name
HAVING revenue > 300;

-- 3. Vegetarian menu items priced above average item price
SELECT item_name, price
FROM menu_items
WHERE is_veg = TRUE
  AND price > (SELECT AVG(price) FROM menu_items);
