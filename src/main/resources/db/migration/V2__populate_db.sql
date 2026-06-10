INSERT INTO clients (name) VALUES
('Lennie Alchin'),
('Don Cerro'),
('Ambrosius Arkcoll'),
('Cameron Stigger'),
('Caitlin Lillegard'),
('Saundra Thiem'),
('Gerry Breissan'),
('Courtney Harefoot'),
('Karina Coggings'),
('Hilliary Frediani');

INSERT INTO planets (id, name) VALUES
('MER', 'Mercury'),
('VEN', 'Venus'),
('EAR', 'EARTH'),
('MARS', 'Mars'),
('JUP', 'Jupiter');

INSERT INTO tickets (client_id, from_planet_id, to_planet_id) VALUES
(1, 'EAR', 'MARS'),
(2, 'VEN', 'MER'),
(3, 'JUP', 'EAR'),
(4, 'MARS', 'VEN'),
(5, 'MER', 'EAR'),
(6, 'VEN', 'MER'),
(7, 'EAR', 'MARS'),
(8, 'EAR', 'VEN'),
(9, 'JUP', 'MARS'),
(10, 'MER', 'JUP');
