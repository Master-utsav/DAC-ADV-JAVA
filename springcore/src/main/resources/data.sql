
INSERT INTO users (full_name, email, password)
VALUES ('user', 'usera@gmail.com', 'user');

-- Insert more categories
INSERT INTO categories (name, description) VALUES
('Electronics', 'Devices, gadgets, and accessories'),
('Books', 'Fiction, non-fiction, and technical books'),
('Clothing', 'Apparel, footwear, and fashion accessories'),
('Home & Kitchen', 'Appliances, cookware, and home essentials');

-- Insert more products
INSERT INTO products (category_id, name, description, price, stock) VALUES
(1, 'Wireless Mouse', 'Ergonomic 2.4GHz optical mouse', 29.99, 50),
(1, 'Mechanical Keyboard', 'RGB backlit mechanical keyboard with blue switches', 79.99, 35),
(1, 'USB-C Hub', '7-in-1 multiport adapter with HDMI and Ethernet', 39.50, 60),
(2, 'Effective Java', 'Best practices for the Java platform by Joshua Bloch', 45.00, 25),
(2, 'Clean Code', 'Handbook of agile software craftsmanship', 42.00, 20),
(3, 'Cotton T-Shirt', '100% organic cotton crew neck t-shirt', 19.99, 100),
(3, 'Running Shoes', 'Lightweight breathable sneakers for daily runs', 64.99, 40),
(4, 'Stainless Steel Water Bottle', 'Insulated 1L bottle, keeps drinks cold for 24 hours', 24.99, 80),
(4, 'Electric Kettle', '1.7L rapid boil cordless kettle with auto shut-off', 34.99, 30);