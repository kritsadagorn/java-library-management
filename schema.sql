-- Database schema for the Library Management System
-- PostgreSQL

CREATE TABLE IF NOT EXISTS books (
    id           SERIAL PRIMARY KEY,
    title        VARCHAR(255) NOT NULL,
    author       VARCHAR(255) NOT NULL,
    is_available BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS members (
    id    SERIAL PRIMARY KEY,
    name  VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS loans (
    id          SERIAL PRIMARY KEY,
    book_id     INTEGER NOT NULL REFERENCES books(id),
    member_id   INTEGER NOT NULL REFERENCES members(id),
    borrow_date DATE NOT NULL,
    return_date DATE
);

-- Sample data
INSERT INTO books (title, author) VALUES
    ('Harry Potter and the Philosopher''s Stone', 'J.K. Rowling'),
    ('Clean Code', 'Robert C. Martin'),
    ('Effective Java', 'Joshua Bloch')
ON CONFLICT DO NOTHING;

INSERT INTO members (name, email) VALUES
    ('Krit', 'krit@example.com'),
    ('Alice', 'alice@example.com')
ON CONFLICT (email) DO NOTHING;
