CREATE DATABASE IF NOT EXISTS black_market;
USE black_market;

-- 1. user
CREATE TABLE `user` (
    userId INT AUTO_INCREMENT PRIMARY KEY,
    userName VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    role VARCHAR(50) NOT NULL DEFAULT 'USER’'
);

-- 2. category
CREATE TABLE `category` (
    categoryId INT AUTO_INCREMENT PRIMARY KEY,
    categoryName VARCHAR(100) NOT NULL UNIQUE,
    categoryImageUrl VARCHAR(255),
    createdBy INT,
    FOREIGN KEY (createdBy) REFERENCES `user`(userId) ON DELETE SET NULL,
	createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 3. product (columns inferred — collapsed in screenshot)
CREATE TABLE `product` (
    productId INT AUTO_INCREMENT PRIMARY KEY,
    productName VARCHAR(150) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    imageUrl VARCHAR(255),
    categoryId INT,
    createdBy INT,
    FOREIGN KEY (createdBy) REFERENCES `user`(userId) ON DELETE SET NULL,
    FOREIGN KEY (categoryId) REFERENCES `category`(categoryId) ON DELETE SET NULL,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 4. card
CREATE TABLE `card` (
    cardId INT AUTO_INCREMENT PRIMARY KEY,
    cardHolderName VARCHAR(45) NOT NULL,
    cardNumber VARCHAR(19) NOT NULL UNIQUE,
    expiry VARCHAR(7) NOT NULL, -- e.g., MM/YY or MM/YYYY
    cvv VARCHAR(4) NOT NULL,
    balance DECIMAL(12, 2) NOT NULL DEFAULT 0.00,
    userId INT NOT NULL,
    FOREIGN KEY (userId) REFERENCES `user`(userId) ON DELETE CASCADE
);

-- 5. cart
CREATE TABLE `cart` (
    cartId INT AUTO_INCREMENT PRIMARY KEY,
    userId INT NOT NULL UNIQUE,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (userId) REFERENCES `user`(userId) ON DELETE CASCADE
);

-- 6. cart_items
CREATE TABLE `cart_items` (
    cartItemId INT AUTO_INCREMENT PRIMARY KEY,
    cartId INT NOT NULL,
    productId INT NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (cartId) REFERENCES `cart`(cartId) ON DELETE CASCADE,
    FOREIGN KEY (productId) REFERENCES `product`(productId) ON DELETE CASCADE
);

-- 7. order (columns inferred — collapsed in screenshot; backticks required as ORDER is a reserved keyword)
CREATE TABLE `order` (
    orderId INT AUTO_INCREMENT PRIMARY KEY,
    userId INT NOT NULL,
    transactionId INT NOT NULL,
    totalAmount DECIMAL(12, 2) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (userId) REFERENCES `user`(userId) ON DELETE CASCADE
);

-- 8. transaction (columns inferred — collapsed in screenshot)
CREATE TABLE `transaction` (
    transactionId INT AUTO_INCREMENT PRIMARY KEY,
    orderId INT NOT NULL,
    cardId INT,
    userId INT,
    amount DECIMAL(12, 2) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'completed',
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (orderId) REFERENCES `order`(orderId) ON DELETE CASCADE,
    FOREIGN KEY (cardId) REFERENCES `card`(cardId) ON DELETE SET NULL,
    FOREIGN KEY (userId) REFERENCES `user`(userId) ON DELETE CASCADE
);

ALTER TABLE `black_market`.`order` 
ADD INDEX `order_ibfk_2_idx` (`transactionId` ASC) VISIBLE;
;
ALTER TABLE `black_market`.`order` 
ADD CONSTRAINT `order_ibfk_2`
  FOREIGN KEY (`transactionId`)
  REFERENCES `black_market`.`transaction` (`transactionId`)
  ON DELETE CASCADE
  ON UPDATE CASCADE;

USE black_market;

SET FOREIGN_KEY_CHECKS = 0;

-- 1. Users
INSERT INTO `user` (userId, userName, password, email, role) VALUES
(1, 'admin', 'admin', 'admin@example.com', 'ADMIN'),
(2, 'user', 'user', 'user@example.com', 'USER'),
(3, 'maya_lin', '$2b$10$examplehashuser0223456789012345678901234567890', 'maya.lin@example.com', 'USER'),
(4, 'liam_thorne', '$2b$10$examplehashuser0323456789012345678901234567890', 'liam.thorne@example.com', 'USER');

-- 2. Categories
INSERT INTO `category` (categoryId, categoryName, categoryImageUrl, createdBy) VALUES
(1, 'Hardware & Optics', 'https://example.com/images/cat-hardware.png', 1),
(2, 'Field Gear & Packs', 'https://example.com/images/cat-gear.png', 1),
(3, 'Audio & Comms', 'https://example.com/images/cat-audio.png', 1),
(4, 'Collectibles & Artifacts', 'https://example.com/images/cat-artifacts.png', 2);

-- 3. Products
INSERT INTO `product` (productId, productName, description, price, stock, imageUrl, categoryId, createdBy) VALUES
(1, 'Kestrel Thermal Monocular', 'Compact handheld thermal imaging monocular with USB-C charging.', 489.99, 15, 'https://example.com/images/prod-monocular.png', 1, 1),
(2, 'Vanguard 35L Weatherproof Pack', 'Ballistic nylon rucksack with modular pouches and rain cover.', 179.50, 28, 'https://example.com/images/prod-pack.png', 2, 1),
(3, 'EchoMesh Long-Range Transceiver', 'Off-grid encrypted text and telemetry mesh radio node.', 129.00, 40, 'https://example.com/images/prod-radio.png', 3, 1),
(4, 'ChronoBrass Pocket Compass', 'Machined solid brass liquid-filled pocket compass.', 64.00, 50, 'https://example.com/images/prod-compass.png', 4, 2),
(5, 'Aegis Faraday Pouch Set', 'Multi-size signal-shielded pouches for key fobs and devices.', 34.99, 75, 'https://example.com/images/prod-faraday.png', 2, 1);

-- 4. Cards
INSERT INTO `card` (cardId, cardHolderName, cardNumber, expiry, cvv, balance, userId) VALUES
(1, 'Alex Mercer', '4532-0192-8841-1001', '08/28', '412', 2500.00, 2),
(2, 'Maya Lin', '4916-7730-5529-2002', '11/29', '889', 1850.50, 3),
(3, 'Liam Thorne', '5412-6640-9012-3003', '03/27', '194', 620.00, 4);

-- 5. Carts (one per user due to UNIQUE userId)
INSERT INTO `cart` (cartId, userId) VALUES
(1, 2),
(2, 3),
(3, 4);

-- 6. Cart Items
INSERT INTO `cart_items` (cartItemId, cartId, productId, quantity) VALUES
(1, 1, 1, 1),
(2, 1, 5, 2),
(3, 2, 2, 1),
(4, 3, 3, 1),
(5, 3, 4, 2);

-- 7. Orders (referencing transactionId 1 and 2)
INSERT INTO `order` (orderId, userId, transactionId, totalAmount, status) VALUES
(1, 2, 1, 524.99, 'COMPLETED'),
(2, 3, 2, 179.50, 'PENDING');

-- 8. Transactions (referencing orderId 1 and 2)
INSERT INTO `transaction` (transactionId, orderId, cardId, userId, amount, status) VALUES
(1, 1, 1, 2, 524.99, 'completed'),
(2, 2, 2, 3, 179.50, 'completed');

SET FOREIGN_KEY_CHECKS = 1;

