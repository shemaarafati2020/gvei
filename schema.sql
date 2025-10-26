CREATE DATABASE gvei;

USE gvei;

CREATE TABLE users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(150) NOT NULL,
  email VARCHAR(150) UNIQUE NOT NULL,
  password VARCHAR(150) NOT NULL,
  role ENUM('citizen','admin') DEFAULT 'citizen'
);

CREATE TABLE vehicles (
  vehicle_id INT AUTO_INCREMENT PRIMARY KEY,
  owner_id INT NOT NULL,
  plate_no VARCHAR(50) NOT NULL,
  vehicle_type VARCHAR(50),
  fuel_type VARCHAR(50),
  year INT,
  mileage INT,
  FOREIGN KEY (owner_id) REFERENCES users(user_id) ON DELETE CASCADE
);

CREATE TABLE exchange_offers (
  offer_id INT AUTO_INCREMENT PRIMARY KEY,
  vehicle_id INT NOT NULL,
  exchange_value DECIMAL(12,2),
  subsidy_percent DECIMAL(5,2),
  status ENUM('pending','approved','rejected') DEFAULT 'pending',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (vehicle_id) REFERENCES vehicles(vehicle_id) ON DELETE CASCADE
);
