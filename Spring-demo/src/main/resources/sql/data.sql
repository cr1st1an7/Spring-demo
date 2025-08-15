-- Insertar artistas
INSERT INTO artista (nombre, pais_origen, genero_musical, fecha_debut) VALUES
('Coldplay', 'UK', 'Rock', '2000-01-01'),
('Adele', 'UK', 'Pop', '2006-01-01'),
('Bad Bunny', 'Puerto Rico', 'Reggaeton', '2016-01-01');

-- Insertar canciones
INSERT INTO cancion (titulo, duracion, fecha_lanzamiento, numero_reproducciones, artista_id) VALUES
('Viva la Vida', 240, '2008-06-12', 1000, 1),
('Skyfall', 300, '2012-10-05', 800, 2),
('Tití Me Preguntó', 200, '2022-05-06', 1500, 3),
('Yellow', 250, '2000-06-26', 900, 1),
('Rolling in the Deep', 230, '2010-11-29', 1200, 2);

