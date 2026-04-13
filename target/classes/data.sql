-- Admin user (password: admin123)
-- BCrypt hash of 'admin123'
INSERT IGNORE INTO users (username, password, email, full_name, phone, role, enabled)
VALUES ('admin', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'admin@railway.com', 'System Admin', '9999999999', 'ROLE_ADMIN', true);

-- Sample passenger (password: password)
INSERT IGNORE INTO users (username, password, email, full_name, phone, role, enabled)
VALUES ('john', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'john@example.com', 'John Doe', '9876543210', 'ROLE_PASSENGER', true);

-- Stations
INSERT IGNORE INTO stations (code, name, city, state) VALUES
('NDLS', 'New Delhi Railway Station', 'New Delhi', 'Delhi'),
('MMCT', 'Mumbai Central', 'Mumbai', 'Maharashtra'),
('MAS',  'Chennai Central', 'Chennai', 'Tamil Nadu'),
('HWH',  'Howrah Junction', 'Kolkata', 'West Bengal'),
('SBC',  'KSR Bengaluru City', 'Bengaluru', 'Karnataka'),
('BPL',  'Bhopal Junction', 'Bhopal', 'Madhya Pradesh'),
('ADI',  'Ahmedabad Junction', 'Ahmedabad', 'Gujarat'),
('PUNE', 'Pune Junction', 'Pune', 'Maharashtra'),
('HYB',  'Hyderabad Deccan', 'Hyderabad', 'Telangana'),
('JP',   'Jaipur Junction', 'Jaipur', 'Rajasthan');

-- Trains
INSERT IGNORE INTO trains (train_number, train_name, train_type, total_seats_sleeper, total_seats_3ac, total_seats_2ac, total_seats_1ac, fare_sleeper, fare_3ac, fare_2ac, fare_1ac, active)
VALUES
('12951', 'Mumbai Rajdhani', 'RAJDHANI', 0, 200, 100, 50, 0, 1500, 2200, 3500, true),
('12301', 'Howrah Rajdhani', 'RAJDHANI', 0, 180, 90, 40, 0, 1400, 2100, 3300, true),
('12627', 'Karnataka Express', 'EXPRESS', 400, 200, 100, 50, 600, 1200, 1800, 2800, true),
('12001', 'Bhopal Shatabdi', 'SHATABDI', 0, 300, 150, 0, 0, 900, 1400, 0, true),
('12431', 'Thiruvananthapuram Rajdhani', 'RAJDHANI', 0, 160, 80, 40, 0, 1600, 2400, 3800, true);

-- Schedules: NDLS -> MMCT (next 7 days)
INSERT IGNORE INTO schedules (train_id, source_station_id, destination_station_id, travel_date, departure_time, arrival_time, duration_minutes, available_sleeper, available_3ac, available_2ac, available_1ac, status)
SELECT t.id, src.id, dst.id, DATE_ADD(CURDATE(), INTERVAL 1 DAY), '16:55:00', '08:35:00', 940, 0, 200, 100, 50, 'ON_TIME'
FROM trains t, stations src, stations dst WHERE t.train_number='12951' AND src.code='NDLS' AND dst.code='MMCT';

INSERT IGNORE INTO schedules (train_id, source_station_id, destination_station_id, travel_date, departure_time, arrival_time, duration_minutes, available_sleeper, available_3ac, available_2ac, available_1ac, status)
SELECT t.id, src.id, dst.id, DATE_ADD(CURDATE(), INTERVAL 2 DAY), '16:55:00', '08:35:00', 940, 0, 200, 100, 50, 'ON_TIME'
FROM trains t, stations src, stations dst WHERE t.train_number='12951' AND src.code='NDLS' AND dst.code='MMCT';

INSERT IGNORE INTO schedules (train_id, source_station_id, destination_station_id, travel_date, departure_time, arrival_time, duration_minutes, available_sleeper, available_3ac, available_2ac, available_1ac, status)
SELECT t.id, src.id, dst.id, DATE_ADD(CURDATE(), INTERVAL 3 DAY), '16:55:00', '08:35:00', 940, 0, 200, 100, 50, 'ON_TIME'
FROM trains t, stations src, stations dst WHERE t.train_number='12951' AND src.code='NDLS' AND dst.code='MMCT';

INSERT IGNORE INTO schedules (train_id, source_station_id, destination_station_id, travel_date, departure_time, arrival_time, duration_minutes, available_sleeper, available_3ac, available_2ac, available_1ac, status)
SELECT t.id, src.id, dst.id, DATE_ADD(CURDATE(), INTERVAL 5 DAY), '16:55:00', '08:35:00', 940, 0, 200, 100, 50, 'ON_TIME'
FROM trains t, stations src, stations dst WHERE t.train_number='12951' AND src.code='NDLS' AND dst.code='MMCT';

-- Schedules: NDLS -> HWH
INSERT IGNORE INTO schedules (train_id, source_station_id, destination_station_id, travel_date, departure_time, arrival_time, duration_minutes, available_sleeper, available_3ac, available_2ac, available_1ac, status)
SELECT t.id, src.id, dst.id, DATE_ADD(CURDATE(), INTERVAL 1 DAY), '17:05:00', '09:55:00', 1010, 0, 180, 90, 40, 'ON_TIME'
FROM trains t, stations src, stations dst WHERE t.train_number='12301' AND src.code='NDLS' AND dst.code='HWH';

INSERT IGNORE INTO schedules (train_id, source_station_id, destination_station_id, travel_date, departure_time, arrival_time, duration_minutes, available_sleeper, available_3ac, available_2ac, available_1ac, status)
SELECT t.id, src.id, dst.id, DATE_ADD(CURDATE(), INTERVAL 3 DAY), '17:05:00', '09:55:00', 1010, 0, 180, 90, 40, 'ON_TIME'
FROM trains t, stations src, stations dst WHERE t.train_number='12301' AND src.code='NDLS' AND dst.code='HWH';

-- Schedules: NDLS -> SBC
INSERT IGNORE INTO schedules (train_id, source_station_id, destination_station_id, travel_date, departure_time, arrival_time, duration_minutes, available_sleeper, available_3ac, available_2ac, available_1ac, status)
SELECT t.id, src.id, dst.id, DATE_ADD(CURDATE(), INTERVAL 2 DAY), '22:30:00', '06:00:00', 450, 400, 200, 100, 50, 'ON_TIME'
FROM trains t, stations src, stations dst WHERE t.train_number='12627' AND src.code='NDLS' AND dst.code='SBC';

INSERT IGNORE INTO schedules (train_id, source_station_id, destination_station_id, travel_date, departure_time, arrival_time, duration_minutes, available_sleeper, available_3ac, available_2ac, available_1ac, status)
SELECT t.id, src.id, dst.id, DATE_ADD(CURDATE(), INTERVAL 4 DAY), '22:30:00', '06:00:00', 450, 400, 200, 100, 50, 'ON_TIME'
FROM trains t, stations src, stations dst WHERE t.train_number='12627' AND src.code='NDLS' AND dst.code='SBC';

-- Schedules: NDLS -> BPL (Shatabdi)
INSERT IGNORE INTO schedules (train_id, source_station_id, destination_station_id, travel_date, departure_time, arrival_time, duration_minutes, available_sleeper, available_3ac, available_2ac, available_1ac, status)
SELECT t.id, src.id, dst.id, DATE_ADD(CURDATE(), INTERVAL 1 DAY), '06:00:00', '14:00:00', 480, 0, 300, 150, 0, 'ON_TIME'
FROM trains t, stations src, stations dst WHERE t.train_number='12001' AND src.code='NDLS' AND dst.code='BPL';

INSERT IGNORE INTO schedules (train_id, source_station_id, destination_station_id, travel_date, departure_time, arrival_time, duration_minutes, available_sleeper, available_3ac, available_2ac, available_1ac, status)
SELECT t.id, src.id, dst.id, DATE_ADD(CURDATE(), INTERVAL 2 DAY), '06:00:00', '14:00:00', 480, 0, 300, 150, 0, 'ON_TIME'
FROM trains t, stations src, stations dst WHERE t.train_number='12001' AND src.code='NDLS' AND dst.code='BPL';

-- Sample booking with known PNR for testing PNR search
INSERT IGNORE INTO bookings (pnr, user_id, schedule_id, seat_class, total_fare, status, contact_email, contact_phone)
SELECT 'PNR0000000001', u.id, s.id, 'AC_3', 1500.00, 'CONFIRMED', 'john@example.com', '9876543210'
FROM users u, schedules s
JOIN trains t ON s.train_id = t.id
WHERE u.username = 'john' AND t.train_number = '12951'
LIMIT 1;

INSERT IGNORE INTO passengers (booking_id, name, age, gender, berth_preference, status)
SELECT b.id, 'John Doe', 30, 'MALE', 'LOWER', 'CONFIRMED'
FROM bookings b WHERE b.pnr = 'PNR0000000001';
