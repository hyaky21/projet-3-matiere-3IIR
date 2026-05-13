USE AgenceVoyage;
GO

-- 1. On s'assure d'avoir une colonne 'role' (si pas déjà fait)
IF NOT EXISTS (SELECT * FROM sys.columns WHERE object_id = OBJECT_ID('Utilisateur') AND name = 'role')
BEGIN
    ALTER TABLE Utilisateur ADD role VARCHAR(20) DEFAULT 'touriste';
END
GO

-- 2. Création de l'administrateur UNIQUE
-- Remplace 'admin@agence.com' et 'Admin123' par ce que tu veux
DELETE FROM Utilisateur WHERE email = 'admin@agence.com'; -- Nettoyage
INSERT INTO Utilisateur (nom, email, mot_de_passe, role) 
VALUES ('Administrateur Principal', 'admin@agence.com', 'Admin123', 'admin');
GO