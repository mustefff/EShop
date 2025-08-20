-- Script d'initialisation simple pour E-shop

-- Données de test pour les catégories
INSERT INTO categories (name, description, created_at) VALUES
('Electronics', 'Electronic devices and gadgets', NOW()),
('Clothing', 'Fashion and apparel', NOW()),
('Books', 'Books and literature', NOW()),
('Home & Garden', 'Home improvement and garden supplies', NOW());

-- Données de test pour les utilisateurs
INSERT INTO users (email, password, first_name, last_name, phone, address, created_at) VALUES
('john.doe@example.com', 'password123', 'John', 'Doe', '+1234567890', '123 Main St, City, Country', NOW()),
('jane.smith@example.com', 'password123', 'Jane', 'Smith', '+1234567891', '456 Oak Ave, City, Country', NOW());

-- Données de test pour les produits
INSERT INTO products (name, description, price, stock_quantity, category_id, created_at) VALUES
('Smartphone', 'Latest model smartphone with advanced features', 699.99, 50, 1, NOW()),
('Laptop', 'High-performance laptop for work and gaming', 1299.99, 25, 1, NOW()),
('T-Shirt', 'Comfortable cotton t-shirt', 19.99, 100, 2, NOW()),
('Jeans', 'Classic blue jeans', 49.99, 75, 2, NOW()),
('Programming Book', 'Learn programming with this comprehensive guide', 39.99, 30, 3, NOW());
