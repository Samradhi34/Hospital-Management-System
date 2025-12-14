

INSERT INTO patient(name, gender, birth_date, email, blood_group)
VALUES
('Arnav sharma', 'MALE', '1990-01-08', 'arnav@gmail.com', 'O_POSITIVE'),
('Mahi gupta', 'FEMALE', '2000-03-07', 'Mahi@gmail.com','A_POSITIVE'),
('vedansh Bhatia', 'MALE', '2005-09-08', 'vedansh@example.com','AB_NEGATIVE'),
('Sahil joshi', 'MALE', '1995-05-18', 'sahil@gmail.com','O_NEGATIVE'),
('Rahul Vyas', 'MALE', '1998-02-15', 'rahul@gmail.com', 'O_POSITIVE'),
('Anjali soni', 'FEMALE', '2004-04-21', 'Anjali@example.com','B_POSITIVE');


INSERT INTO doctor(name, specialization, email) VALUES 
('Dr. rakesh Mehta', 'cardiology', 'rakesh.mehta@example.com'),
('Dr. Sneha Kapoor', 'Dermatology', 'sneha.kapoor@example.com'),
('Dr. Arjun Nair', 'Orthopedics', 'arjun.nair@example.com');

INSERT INTO appointment(appointment_time, reason, doctor_id, patient_id) VALUES
('2025-07-01 10:30:00','General Checkup', 1, 2),
('2025-07-02 11:00:00','Skin Rash', 2, 2),
('2025-07-03 09:45:00','Knee Pain', 3, 3),
('2025-07-04 14:00:00','Follow-up Visit', 1, 1),
('2025-07-05 16:15:00','Consultation', 1, 4),
('2025-07-06 08:30:00','Allergy Treatment', 2, 5);