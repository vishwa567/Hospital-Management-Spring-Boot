INSERT INTO patient (name, email, gender, blood_group, birth_date) VALUES
('Vishwas', 'vishwas@gmail.com', 'Male', 'A_POSITIVE', '2004-12-07'),
('Anjali Patel', 'anjali.patel@gmail.com', 'Female', 'B_POSITIVE', '1999-05-14'),
('Rohit Sharma', 'rohit.sharma@yahoo.com', 'Male', 'O_NEGATIVE', '1988-11-03'),
('Neha Mehta', 'neha.mehta@gmail.com', 'Female', 'AB_POSITIVE', '1995-02-20'),
('Arjun Kumar', 'arjun.kumar@outlook.com', 'Male', 'A_NEGATIVE', '2001-08-12');



INSERT INTO doctor (name, specialization, email) VALUES
('Dr. Rohan Mehta', 'Cardiology', 'rohan.mehta@hospital.com'),
('Dr. Sneha Iyer', 'Neurology', 'sneha.iyer@hospital.com'),
('Dr. Arjun Desai', 'Orthopedics', 'arjun.desai@hospital.com');



INSERT INTO appointment (appointment_date_time, reason, patient_id, doctor_id) VALUES
('2025-11-14 10:30:00', 'General Checkup', 1, 1),
('2025-11-15 15:00:00', 'Cardiac Follow-up', 2, 1),
('2025-11-16 09:00:00', 'Knee Pain Consultation', 3, 3),
('2025-11-17 11:45:00', 'Migraine Evaluation', 4, 2),
('2025-11-18 14:15:00', 'Routine Health Check', 5, 1);
