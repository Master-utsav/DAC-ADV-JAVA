CREATE DATABASE IF NOT EXISTS black_market;
USE black_market;

-- 1. user
CREATE TABLE `user` (
    userId INT AUTO_INCREMENT PRIMARY KEY,
    userName VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    role VARCHAR(50) NOT NULL DEFAULT 'USER'
);

-- 2. category
CREATE TABLE `category` (
    categoryId INT AUTO_INCREMENT PRIMARY KEY,
    categoryName VARCHAR(100) NOT NULL UNIQUE,
    categoryImageUrl VARCHAR(255),
    createdBy INT,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (createdBy) REFERENCES `user`(userId) ON DELETE SET NULL
);

-- 3. product
CREATE TABLE `product` (
    productId INT AUTO_INCREMENT PRIMARY KEY,
    productName VARCHAR(150) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    imageUrl VARCHAR(255),
    categoryId INT,
    createdBy INT,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (createdBy) REFERENCES `user`(userId) ON DELETE SET NULL,
    FOREIGN KEY (categoryId) REFERENCES `category`(categoryId) ON DELETE SET NULL
);

-- 4. card
CREATE TABLE `card` (
    cardId INT AUTO_INCREMENT PRIMARY KEY,
    cardHolderName VARCHAR(45) NOT NULL,
    cardNumber VARCHAR(19) NOT NULL UNIQUE,
    expiry VARCHAR(7) NOT NULL,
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

-- 7. order (transactionId nullable initially to resolve circular FK with transaction)
CREATE TABLE `order` (
    orderId INT AUTO_INCREMENT PRIMARY KEY,
    userId INT NOT NULL,
    transactionId INT NULL,
    totalAmount DECIMAL(12, 2) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (userId) REFERENCES `user`(userId) ON DELETE CASCADE
);

-- 8. transaction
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
ADD INDEX `order_ibfk_2_idx` (`transactionId` ASC) VISIBLE,
ADD CONSTRAINT `order_ibfk_2`
    FOREIGN KEY (`transactionId`)
    REFERENCES `black_market`.`transaction` (`transactionId`)
    ON DELETE SET NULL
    ON UPDATE CASCADE;