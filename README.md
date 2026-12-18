CREATE DATABASE cmjdpos;

USE cmjdpos;

CREATE TABLE customer (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100),
    address VARCHAR(255)
);

CREATE TABLE item (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    qty INT NOT NULL,
    unitPrice DECIMAL(10,2) NOT NULL
);

CREATE TABLE orders (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    order_date DATE,
    customer_id INT,
    FOREIGN KEY (customer_id) REFERENCES customer(id)
);

CREATE TABLE order_detail (
   id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    order_id INT,
    item_id INT,
    qty INT,
    unit_price DECIMAL(10,2),
    FOREIGN KEY (order_id) REFERENCES orders(id),
    FOREIGN KEY (item_id) REFERENCES item(id)
);



INSERT INTO item (name, qty, unitPrice) VALUES
('Rice (1kg)', 50, 250.00),
('Sugar (1kg)', 30, 280.00),
('Dhal (1kg)', 25, 320.00),
('Wheat Flour (1kg)', 40, 220.00),
('Milk Powder (400g)', 20, 1100.00),
('Coconut Oil (1L)', 15, 850.00),
('Sunflower Oil (1L)', 18, 1200.00),
('Tea (200g)', 25, 650.00),
('Coffee (100g)', 10, 950.00),
('Salt (1kg)', 35, 150.00),
('Potatoes (1kg)', 20, 300.00),
('Onions (1kg)', 25, 280.00),
('Carrots (1kg)', 15, 250.00),
('Tomatoes (1kg)', 20, 350.00),
('Green Chillies (250g)', 10, 180.00),
('Eggs (1 pack)', 30, 450.00),
('Bread (1 loaf)', 20, 180.00),
('Butter (200g)', 12, 750.00),
('Margarine (250g)', 15, 420.00),
('Yoghurt (1 cup)', 40, 100.00),
('Biscuits (200g)', 25, 180.00),
('Noodles (1 pack)', 50, 120.00),
('Tomato Sauce (400g)', 12, 550.00),
('Chickpeas (1kg)', 15, 480.00),
('Canned Fish (425g)', 20, 650.00);
