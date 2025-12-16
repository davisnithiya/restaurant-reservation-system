-- Realistic Restaurant Reservation System Seed Data

-- 1. Restaurants
INSERT INTO restaurants (id, name, description, address, phone, email, total_tables, cuisine, opening_time, closing_time, created_at, updated_at)
VALUES
  (1, 'The Modern Diner', 'A real New Jersey classic.', '123 Main St, Newark, NJ', '555-123-4567', 'contact@moderndiner.com', 8, 'American', '08:00', '22:00', NOW(), NOW()),
  (2, 'Sushi House', 'Fresh sushi and sashimi.', '456 Ocean Ave, Jersey City, NJ', '555-987-6543', 'info@sushihouse.com', 12, 'Japanese', '11:00', '23:00', NOW(), NOW()),
  (3, 'Pasta Palace', 'Authentic Italian pasta dishes.', '789 Pasta Rd, Hoboken, NJ', '555-222-3333', 'hello@pastapalace.com', 10, 'Italian', '10:00', '21:00', NOW(), NOW());

-- 2. Tables
INSERT INTO tables (id, restaurant_id, table_number, capacity, created_at, updated_at)
VALUES
  (1, 1, 'A1', 2, NOW(), NOW()),
  (2, 1, 'A2', 2, NOW(), NOW()),
  (3, 1, 'B1', 4, NOW(), NOW()),
  (4, 1, 'B2', 4, NOW(), NOW()),
  (5, 1, 'C1', 6, NOW(), NOW()),
  (6, 2, 'S1', 2, NOW(), NOW()),
  (7, 2, 'S2', 2, NOW(), NOW()),
  (8, 2, 'S3', 4, NOW(), NOW()),
  (9, 2, 'S4', 4, NOW(), NOW()),
  (10, 2, 'S5', 6, NOW(), NOW()),
  (11, 3, 'P1', 2, NOW(), NOW()),
  (12, 3, 'P2', 2, NOW(), NOW()),
  (13, 3, 'P3', 4, NOW(), NOW()),
  (14, 3, 'P4', 4, NOW(), NOW()),
  (15, 3, 'P5', 6, NOW(), NOW());

-- 3. Users
INSERT INTO users (id, email, password, full_name, phone_number, role, created_at, updated_at)
VALUES
  (1, 'test@example.com', '$2a$10$7QJ8Qw1Qw1Qw1Qw1Qw1QwOQw1Qw1Qw1Qw1Qw1Qw1Qw1Qw1Qw1Qw1', 'Test User', '555-000-1111', 'CUSTOMER', NOW(), NOW()),
  (2, 'admin@example.com', '$2a$10$7QJ8Qw1Qw1Qw1Qw1Qw1QwOQw1Qw1Qw1Qw1Qw1Qw1Qw1Qw1Qw1Qw1', 'Admin User', '555-000-2222', 'ADMIN', NOW(), NOW());

-- 4. Reservations
INSERT INTO reservations (id, user_id, restaurant_id, table_id, reservation_date_time, number_of_guests, status, special_requests, created_at, updated_at)
VALUES
  (1, 1, 1, 1, '2025-12-20 19:00:00', 2, 'CONFIRMED', 'Window seat', NOW(), NOW()),
  (2, 1, 2, 6, '2025-12-21 20:00:00', 2, 'CONFIRMED', '', NOW(), NOW()),
  (3, 2, 3, 13, '2025-12-22 18:30:00', 4, 'CONFIRMED', 'Birthday', NOW(), NOW());
