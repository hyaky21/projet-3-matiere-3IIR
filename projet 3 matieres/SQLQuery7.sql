USE AgenceVoyage;
GO

CREATE TABLE Parametres (
    cle VARCHAR(50) PRIMARY KEY,
    valeur VARCHAR(255)
);

-- Paramètres par défaut
INSERT INTO Parametres (cle, valeur) VALUES 
('NomAgence', 'Bader Travel'),
('Devise', 'MAD'),
('StatutSysteme', 'Ouvert'),
('ContactSupport', 'support@badertravel.ma');
GO