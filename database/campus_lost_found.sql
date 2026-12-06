-- Campus Lost and Found Platform
-- Database setup script

CREATE DATABASE IF NOT EXISTS campus_lost_found;

USE campus_lost_found;


-- 1. Users Table

CREATE TABLE IF NOT EXISTS users (
    user_id INT NOT NULL,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL,
    phone VARCHAR(15) DEFAULT NULL,
    role ENUM('STUDENT', 'ADMIN') DEFAULT 'STUDENT',

    PRIMARY KEY (user_id),
    UNIQUE KEY email (email)

) ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_0900_ai_ci;


-- 2. Lost Items Table

CREATE TABLE IF NOT EXISTS lost_items (
    lost_id INT NOT NULL AUTO_INCREMENT,
    user_id INT NOT NULL,
    item_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    brand VARCHAR(50) DEFAULT NULL,
    color VARCHAR(30) DEFAULT NULL,
    description TEXT,
    lost_location VARCHAR(150) NOT NULL,
    lost_date DATE NOT NULL,
    image_path VARCHAR(255) DEFAULT NULL,
    status ENUM('ACTIVE', 'MATCHED', 'CLAIMED', 'CLOSED')
        DEFAULT 'ACTIVE',

    PRIMARY KEY (lost_id),
    KEY user_id (user_id),

    CONSTRAINT lost_items_ibfk_1
        FOREIGN KEY (user_id)
        REFERENCES users (user_id)

) ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_0900_ai_ci;


-- 3. Found Items Table

CREATE TABLE IF NOT EXISTS found_items (
    found_id INT NOT NULL AUTO_INCREMENT,
    user_id INT NOT NULL,
    item_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    brand VARCHAR(50) DEFAULT NULL,
    color VARCHAR(30) DEFAULT NULL,
    description TEXT,
    found_location VARCHAR(150) NOT NULL,
    found_date DATE NOT NULL,
    image_path VARCHAR(255) DEFAULT NULL,
    status ENUM('AVAILABLE', 'MATCHED', 'CLAIMED', 'RETURNED')
        DEFAULT 'AVAILABLE',

    PRIMARY KEY (found_id),
    KEY user_id (user_id),

    CONSTRAINT found_items_ibfk_1
        FOREIGN KEY (user_id)
        REFERENCES users (user_id)

) ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_0900_ai_ci;


-- 4. Matches Table

CREATE TABLE IF NOT EXISTS matches (
    match_id INT NOT NULL AUTO_INCREMENT,
    lost_id INT NOT NULL,
    found_id INT NOT NULL,
    match_score DECIMAL(5,2) NOT NULL,
    match_status ENUM('PENDING', 'CONFIRMED', 'REJECTED')
        DEFAULT 'PENDING',

    PRIMARY KEY (match_id),

    UNIQUE KEY lost_id (lost_id, found_id),
    KEY found_id (found_id),

    CONSTRAINT matches_ibfk_1
        FOREIGN KEY (lost_id)
        REFERENCES lost_items (lost_id),

    CONSTRAINT matches_ibfk_2
        FOREIGN KEY (found_id)
        REFERENCES found_items (found_id)

) ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_0900_ai_ci;