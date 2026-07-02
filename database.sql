CREATE DATABASE pos_db;
USE pos_db;

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50),
    password VARCHAR(50)
);

CREATE TABLE products (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    price DOUBLE
);

-- Tambahkan tabel lainnya (customers, transactions, dll) sesuai kebutuhan