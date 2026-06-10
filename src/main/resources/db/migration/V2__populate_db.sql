INSERT INTO clients (id, name) VALUES
(1, 'Don Cerro'),
(2, 'Ambrosius Arkcoll'),
(3, 'Cameron Stigger'),
(4, 'Caitlin Lillegard'),
(5, 'Saundra Thiem'),
(6, 'Gerry Breissan'),
(7, 'Courtney Harefoot'),
(8, 'Karina Coggings'),
(9, 'Hilliary Frediani'),
(10, 'Lennie Alchin');

ALTER TABLE clients ALTER COLUMN id RESTART WITH 11;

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
