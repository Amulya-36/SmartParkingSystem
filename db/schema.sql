CREATE DATABASE smart_parking;
USE smart_parking;

CREATE TABLE users (
                       user_id INT AUTO_INCREMENT PRIMARY KEY,
                       name VARCHAR(100) NOT NULL,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       password VARCHAR(100) NOT NULL,
                       vehicle_type ENUM('Electric', 'Hybrid', 'Petrol', 'Diesel') NOT NULL
);

CREATE TABLE parking_slots (
                               slot_id VARCHAR(10) PRIMARY KEY,
                               status INT DEFAULT 0,
                               slot_type ENUM('General', 'EV-Charging') DEFAULT 'General'
);

CREATE TABLE bookings (
                          booking_id INT AUTO_INCREMENT PRIMARY KEY,
                          user_id INT,
                          slot_id VARCHAR(10),
                          booking_code VARCHAR(10),
                          start_time DATETIME,
                          end_time DATETIME,
                          total_fee DOUBLE,
                          FOREIGN KEY (user_id) REFERENCES users(user_id),
                          FOREIGN KEY (slot_id) REFERENCES parking_slots(slot_id)
);

INSERT INTO users (name, email, password, vehicle_type) VALUES
                                                            ('Ravi Kumar', 'ravi@gmail.com', 'ravi123', 'Electric'),
                                                            ('Sneha Reddy', 'sneha@gmail.com', 'sneha123', 'Petrol'),
                                                            ('Arjun Mehta', 'arjun@gmail.com', 'arjun123', 'Diesel'),
                                                            ('Priya Singh', 'priya@gmail.com', 'priya123', 'Hybrid'),
                                                            ('Karan Patel', 'karan@gmail.com', 'karan123', 'Electric'),
                                                            ('Divya Sharma', 'divya@gmail.com', 'divya123', 'Petrol'),
                                                            ('Rohit Nair', 'rohit@gmail.com', 'rohit123', 'Diesel'),
                                                            ('Ananya Das', 'ananya@gmail.com', 'ananya123', 'Hybrid'),
                                                            ('Vikram Joshi', 'vikram@gmail.com', 'vikram123', 'Electric'),
                                                            ('Meera Iyer', 'meera@gmail.com', 'meera123', 'Petrol');

INSERT INTO parking_slots VALUES
                              ('A1', 0, 'General'),
                              ('A2', 0, 'General'),
                              ('A3', 1, 'General'),
                              ('A4', 0, 'EV-Charging'),
                              ('A5', 1, 'EV-Charging'),
                              ('A6', 0, 'General'),
                              ('A7', 0, 'General'),
                              ('A8', 1, 'General'),
                              ('A9', 0, 'EV-Charging'),
                              ('A10', 0, 'General');

INSERT INTO bookings (user_id, slot_id, booking_code, start_time, end_time, total_fee) VALUES
                                                                                           (3, 'A3', 'BK001', '2026-06-10 09:00:00', '2026-06-10 11:00:00', 40.00),
                                                                                           (5, 'A5', 'BK002', '2026-06-10 08:30:00', '2026-06-10 10:30:00', 20.00),
                                                                                           (8, 'A8', 'BK003', '2026-06-10 10:00:00', '2026-06-10 12:00:00', 40.00);