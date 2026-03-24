INSERT IGNORE INTO role (role_id, name) VALUES (1, 'ADMIN');
INSERT IGNORE INTO role (role_id, name) VALUES (2, 'PATIENT');

INSERT INTO patient (id, username, password, email)
VALUES (1, 'admin', 'admin123', 'admin@clinic.local')
ON DUPLICATE KEY UPDATE password = VALUES(password), email = VALUES(email);

INSERT INTO patient (id, username, password, email)
VALUES (2, 'patient1', '123456', 'patient1@clinic.local')
ON DUPLICATE KEY UPDATE password = VALUES(password), email = VALUES(email);

INSERT INTO patient_role (patient_id, role_id) VALUES (1, 1)
ON DUPLICATE KEY UPDATE patient_id = VALUES(patient_id), role_id = VALUES(role_id);

INSERT INTO patient_role (patient_id, role_id) VALUES (2, 2)
ON DUPLICATE KEY UPDATE patient_id = VALUES(patient_id), role_id = VALUES(role_id);

INSERT IGNORE INTO department (id, name) VALUES (1, 'Noi tong quat');
INSERT IGNORE INTO department (id, name) VALUES (2, 'Nhi');
INSERT IGNORE INTO department (id, name) VALUES (3, 'Tim mach');

INSERT IGNORE INTO doctor (id, name, image, specialty, department_id) VALUES
(1, 'BS Nguyen Van A', 'https://images.unsplash.com/photo-1612349316228-5942a9b489c2?auto=format&fit=crop&w=600&q=80', 'Noi khoa', 1),
(2, 'BS Tran Thi B', 'https://images.unsplash.com/photo-1559839734-2b71ea197ec2?auto=format&fit=crop&w=600&q=80', 'Nhi khoa', 2),
(3, 'BS Le Van C', 'https://images.unsplash.com/photo-1582750433449-648ed127bb54?auto=format&fit=crop&w=600&q=80', 'Tim mach can thiep', 3),
(4, 'BS Pham Thi D', 'https://images.unsplash.com/photo-1594824388853-2c5f44f1048f?auto=format&fit=crop&w=600&q=80', 'Noi tiet', 1),
(5, 'BS Do Van E', 'https://images.unsplash.com/photo-1612531386530-97286d97c2d2?auto=format&fit=crop&w=600&q=80', 'Nhi so sinh', 2),
(6, 'BS Hoang Thi F', 'https://images.unsplash.com/photo-1537368910025-700350fe46c7?auto=format&fit=crop&w=600&q=80', 'Kham tim', 3),
(7, 'BS Vu Van G', 'https://images.unsplash.com/photo-1622253692010-333f2da6031d?auto=format&fit=crop&w=600&q=80', 'Noi than', 1),
(8, 'BS Dang Thi H', 'https://images.unsplash.com/photo-1651008376811-b90baee60c1f?auto=format&fit=crop&w=600&q=80', 'Nhi tong quat', 2),
(9, 'BS Bui Van I', 'https://images.unsplash.com/photo-1618498082410-b4aa22193b38?auto=format&fit=crop&w=600&q=80', 'Tim mach hoc', 3),
(10, 'BS Truong Thi K', 'https://images.unsplash.com/photo-1622902046580-2b47f47f5471?auto=format&fit=crop&w=600&q=80', 'Gan mat', 1),
(11, 'BS Ngo Van L', 'https://images.unsplash.com/photo-1584467735871-8f470e0606d5?auto=format&fit=crop&w=600&q=80', 'Nhi cap cuu', 2),
(12, 'BS Phan Thi M', 'https://images.unsplash.com/photo-1591604466107-ec97de577aff?auto=format&fit=crop&w=600&q=80', 'Suy tim', 3);
