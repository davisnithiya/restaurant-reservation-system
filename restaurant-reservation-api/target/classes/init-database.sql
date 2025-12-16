-- Create Database
CREATE DATABASE IF NOT EXISTS restaurant_db;
USE restaurant_db;

-- Create Users Table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(255) NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    role ENUM('CUSTOMER', 'ADMIN') DEFAULT 'CUSTOMER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_email (email)
);

-- Create Restaurants Table
CREATE TABLE IF NOT EXISTS restaurants (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    address VARCHAR(500) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(255) NOT NULL,
    total_tables INT DEFAULT 0,
    cuisine VARCHAR(100) NOT NULL,
    opening_time VARCHAR(10),
    closing_time VARCHAR(10),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_name (name),
    INDEX idx_cuisine (cuisine)
);

-- Create Tables Table
CREATE TABLE IF NOT EXISTS tables (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    restaurant_id BIGINT NOT NULL,
    table_number VARCHAR(50) NOT NULL,
    capacity INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (restaurant_id) REFERENCES restaurants(id) ON DELETE CASCADE,
    INDEX idx_restaurant_id (restaurant_id),
    UNIQUE KEY uk_table_number (restaurant_id, table_number)
);

-- Create Reservations Table
CREATE TABLE IF NOT EXISTS reservations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    restaurant_id BIGINT NOT NULL,
    table_id BIGINT NOT NULL,
    reservation_date_time DATETIME NOT NULL,
    number_of_guests INT NOT NULL,
    status ENUM('PENDING', 'CONFIRMED', 'CANCELLED', 'COMPLETED') DEFAULT 'PENDING',
    special_requests TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (restaurant_id) REFERENCES restaurants(id) ON DELETE CASCADE,
    FOREIGN KEY (table_id) REFERENCES tables(id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_restaurant_id (restaurant_id),
    INDEX idx_table_id (table_id),
    INDEX idx_reservation_date_time (reservation_date_time)
);

-- Sample Data: Restaurants
INSERT INTO restaurants (name, description, address, phone, email, total_tables, cuisine, opening_time, closing_time) VALUES
('Pizza Palace', 'Authentic Italian pizza restaurant', '123 Main St', '555-0001', 'info@pizzapalace.com', 10, 'Italian', '11:00', '23:00'),
('Sushi Delight', 'Premium Japanese sushi bar', '456 Oak Ave', '555-0002', 'info@sushidelight.com', 15, 'Japanese', '12:00', '22:00'),
('Burger House', 'Gourmet burgers and fries', '789 Pine Rd', '555-0003', 'info@burgerhouse.com', 8, 'American', '10:00', '23:30');

-- Sample Data: Tables for Pizza Palace (Restaurant ID 1)
INSERT INTO tables (restaurant_id, table_number, capacity) VALUES
(1, 'T1', 2),
(1, 'T2', 2),
(1, 'T3', 4),
(1, 'T4', 4),
(1, 'T5', 6);

-- Sample Data: Tables for Sushi Delight (Restaurant ID 2)
INSERT INTO tables (restaurant_id, table_number, capacity) VALUES
(2, 'T1', 2),
(2, 'T2', 4),
(2, 'T3', 4),
(2, 'T4', 6),
(2, 'T5', 8);

-- Sample Data: Tables for Burger House (Restaurant ID 3)
INSERT INTO tables (restaurant_id, table_number, capacity) VALUES
(3, 'T1', 2),
(3, 'T2', 4),
(3, 'T3', 6);
