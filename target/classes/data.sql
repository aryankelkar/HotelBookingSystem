-- Sample room data for the Hotel Booking System
-- This file will be executed automatically when the application starts

-- Note: The phone and email columns are automatically created by JPA/Hibernate
-- based on the Booking entity annotations

-- Insert 9 rooms across 3 floors (budget-friendly prices in INR)
-- Floor 1: Standard Rooms
INSERT INTO rooms (room_no, type, price, status) VALUES ('101', 'Standard', 800.00, 'AVAILABLE');
INSERT INTO rooms (room_no, type, price, status) VALUES ('102', 'Standard', 800.00, 'AVAILABLE');
INSERT INTO rooms (room_no, type, price, status) VALUES ('103', 'Standard', 800.00, 'AVAILABLE');

-- Floor 2: Deluxe Rooms  
INSERT INTO rooms (room_no, type, price, status) VALUES ('201', 'Deluxe', 1200.00, 'AVAILABLE');
INSERT INTO rooms (room_no, type, price, status) VALUES ('202', 'Deluxe', 1200.00, 'AVAILABLE');
INSERT INTO rooms (room_no, type, price, status) VALUES ('203', 'Deluxe', 1200.00, 'AVAILABLE');

-- Floor 3: Suite Rooms
INSERT INTO rooms (room_no, type, price, status) VALUES ('301', 'Suite', 1800.00, 'AVAILABLE');
INSERT INTO rooms (room_no, type, price, status) VALUES ('302', 'Suite', 1800.00, 'AVAILABLE');
INSERT INTO rooms (room_no, type, price, status) VALUES ('303', 'Suite', 1800.00, 'AVAILABLE');
