CREATE DATABASE IF NOT EXISTS railway_db;
USE railway_db;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    full_name VARCHAR(100) NOT NULL,
    phone VARCHAR(15),
    role ENUM('ROLE_PASSENGER','ROLE_ADMIN') NOT NULL DEFAULT 'ROLE_PASSENGER',
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS stations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(10) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    city VARCHAR(100),
    state VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS trains (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    train_number VARCHAR(10) NOT NULL UNIQUE,
    train_name VARCHAR(100) NOT NULL,
    train_type ENUM('EXPRESS','SUPERFAST','RAJDHANI','SHATABDI','DURONTO','LOCAL'),
    total_seats_sleeper INT DEFAULT 0,
    total_seats_3ac INT DEFAULT 0,
    total_seats_2ac INT DEFAULT 0,
    total_seats_1ac INT DEFAULT 0,
    fare_sleeper DOUBLE DEFAULT 0,
    fare_3ac DOUBLE DEFAULT 0,
    fare_2ac DOUBLE DEFAULT 0,
    fare_1ac DOUBLE DEFAULT 0,
    active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS routes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    train_id BIGINT NOT NULL,
    station_id BIGINT NOT NULL,
    stop_number INT NOT NULL,
    arrival_time TIME,
    departure_time TIME,
    distance_from_origin INT DEFAULT 0,
    day_number INT DEFAULT 1,
    FOREIGN KEY (train_id) REFERENCES trains(id),
    FOREIGN KEY (station_id) REFERENCES stations(id)
);

CREATE TABLE IF NOT EXISTS schedules (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    train_id BIGINT NOT NULL,
    source_station_id BIGINT NOT NULL,
    destination_station_id BIGINT NOT NULL,
    travel_date DATE NOT NULL,
    departure_time TIME NOT NULL,
    arrival_time TIME NOT NULL,
    duration_minutes INT,
    available_sleeper INT DEFAULT 0,
    available_3ac INT DEFAULT 0,
    available_2ac INT DEFAULT 0,
    available_1ac INT DEFAULT 0,
    status ENUM('ON_TIME','DELAYED','CANCELLED') DEFAULT 'ON_TIME',
    FOREIGN KEY (train_id) REFERENCES trains(id),
    FOREIGN KEY (source_station_id) REFERENCES stations(id),
    FOREIGN KEY (destination_station_id) REFERENCES stations(id)
);

CREATE TABLE IF NOT EXISTS bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    pnr VARCHAR(20) NOT NULL UNIQUE,
    user_id BIGINT NOT NULL,
    schedule_id BIGINT NOT NULL,
    seat_class ENUM('SLEEPER','AC_3','AC_2','AC_1') NOT NULL,
    total_fare DOUBLE NOT NULL,
    booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM('CONFIRMED','CANCELLED','WAITLISTED') NOT NULL DEFAULT 'CONFIRMED',
    contact_email VARCHAR(100),
    contact_phone VARCHAR(15),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (schedule_id) REFERENCES schedules(id)
);

CREATE TABLE IF NOT EXISTS passengers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    booking_id BIGINT,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    gender ENUM('MALE','FEMALE','OTHER') NOT NULL,
    id_proof_type VARCHAR(50),
    id_proof_number VARCHAR(50),
    berth_preference ENUM('LOWER','MIDDLE','UPPER','SIDE_LOWER','SIDE_UPPER','NO_PREFERENCE') DEFAULT 'NO_PREFERENCE',
    seat_number VARCHAR(10),
    status ENUM('CONFIRMED','WAITLISTED','CANCELLED') DEFAULT 'CONFIRMED',
    FOREIGN KEY (booking_id) REFERENCES bookings(id)
);

CREATE TABLE IF NOT EXISTS cancellations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    booking_id BIGINT NOT NULL UNIQUE,
    cancellation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    refund_amount DOUBLE,
    cancellation_charges DOUBLE,
    refund_percentage INT,
    refund_status ENUM('PENDING','PROCESSED','FAILED') DEFAULT 'PENDING',
    reason VARCHAR(500),
    FOREIGN KEY (booking_id) REFERENCES bookings(id)
);
