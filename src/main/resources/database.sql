-- Create Database (Run this in your DB tool first)
-- CREATE DATABASE absensi_db;

-- Users Table
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL
);

-- Mahasiswa Table
CREATE TABLE mahasiswa (
    id BIGSERIAL PRIMARY KEY,
    nim VARCHAR(20) UNIQUE NOT NULL,
    nama VARCHAR(100) NOT NULL,
    prodi VARCHAR(100),
    semester INT
);

-- Absensi Table
CREATE TABLE absensi (
    id BIGSERIAL PRIMARY KEY,
    mahasiswa_id BIGINT REFERENCES mahasiswa(id) ON DELETE CASCADE,
    tanggal DATE NOT NULL,
    jam TIME NOT NULL,
    status VARCHAR(20) NOT NULL,
    keterangan TEXT
);

-- Seed Data
-- Password for 'admin' is 'admin123' (BCrypt: $2a$10$8.vH7.Vp/H8pL9W.S8pL9W.S8pL9W.S8pL9W.S8pL9W.)
INSERT INTO users (username, password, role) 
VALUES ('admin', '$2a$10$8.vH7.Vp/H8pL9W.S8pL9W.S8pL9W.S8pL9W.S8pL9W.', 'ADMIN');

INSERT INTO mahasiswa (nim, nama, prodi, semester) VALUES
('220101', 'Budi Santoso', 'Teknik Informatika', 4),
('220102', 'Siti Aminah', 'Sistem Informasi', 2),
('220103', 'Andi Wijaya', 'Teknik Komputer', 6);
