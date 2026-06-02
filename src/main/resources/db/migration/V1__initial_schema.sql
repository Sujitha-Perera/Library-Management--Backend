DROP DATABASE IF EXISTS library_db;
CREATE DATABASE library_db;
USE library_db;

-- USERS
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('LIBRARIAN', 'USER') NOT NULL,

    active BOOLEAN DEFAULT TRUE,

    is_blacklisted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- CATEGORIES
CREATE TABLE categories (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE
);

-- BOOKS
CREATE TABLE books (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    genre VARCHAR(100),
    language VARCHAR(50),
    isbn VARCHAR(13) UNIQUE,

    status ENUM('AVAILABLE', 'RESERVED') DEFAULT 'AVAILABLE',
    image_url VARCHAR(512),

    category_id BIGINT,

    CONSTRAINT fk_book_category
        FOREIGN KEY (category_id)
        REFERENCES categories(id)
        ON DELETE SET NULL
);

-- RESERVATIONS
CREATE TABLE reservations (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,

    user_id BIGINT NOT NULL,
    book_id BIGINT NOT NULL,

    reservation_date DATE NOT NULL,
    due_date DATE NOT NULL,

    status ENUM('ACTIVE', 'RETURNED') DEFAULT 'ACTIVE',

    CONSTRAINT fk_reservation_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_reservation_book
        FOREIGN KEY (book_id)
        REFERENCES books(id)
        ON DELETE CASCADE
);

-- INDEXES (important for performance)
CREATE INDEX idx_books_category ON books(category_id);
CREATE INDEX idx_reservations_user ON reservations(user_id);
CREATE INDEX idx_reservations_book ON reservations(book_id);