-- =========================
-- SUPPRESSION + RECREATION
-- =========================
USE master;
GO

IF DB_ID('AgenceVoyage') IS NOT NULL
BEGIN
    ALTER DATABASE AgenceVoyage SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE AgenceVoyage;
END;
GO

CREATE DATABASE AgenceVoyage;
GO

USE AgenceVoyage;
GO

-- =========================
-- UTILISATEUR
-- =========================
CREATE TABLE Utilisateur (
    id INT PRIMARY KEY IDENTITY,
    nom NVARCHAR(100) NOT NULL,
    email NVARCHAR(100) UNIQUE NOT NULL,
    mot_de_passe NVARCHAR(255) NOT NULL,
    role NVARCHAR(50) NOT NULL
        CHECK (role IN ('touriste','admin','agence'))
);

-- =========================
-- PACK VOYAGE
-- =========================
CREATE TABLE PackVoyage (
    id INT PRIMARY KEY IDENTITY,
    titre NVARCHAR(100) NOT NULL,
    description NVARCHAR(MAX),
    prix DECIMAL(10,2) NOT NULL,
    destination NVARCHAR(100) NOT NULL,
    date_depart DATE,
    date_retour DATE,
    id_agence INT,
    FOREIGN KEY (id_agence) REFERENCES Utilisateur(id)
);

-- =========================
-- RESERVATION
-- =========================
CREATE TABLE Reservation (
    id INT PRIMARY KEY IDENTITY,
    id_utilisateur INT,
    id_pack INT,
    date_reservation DATETIME DEFAULT GETDATE(),
    statut NVARCHAR(50) DEFAULT 'en attente',
    FOREIGN KEY (id_utilisateur) REFERENCES Utilisateur(id),
    FOREIGN KEY (id_pack) REFERENCES PackVoyage(id)
);

-- =========================
-- PAIEMENT
-- =========================
CREATE TABLE Paiement (
    id INT PRIMARY KEY IDENTITY,
    id_reservation INT,
    montant DECIMAL(10,2),
    methode NVARCHAR(50),
    statut NVARCHAR(50),
    date_paiement DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (id_reservation) REFERENCES Reservation(id)
);

-- =========================
-- NOTIFICATION
-- =========================
CREATE TABLE Notification (
    id INT PRIMARY KEY IDENTITY,
    id_utilisateur INT,
    message NVARCHAR(255),
    date_envoi DATETIME DEFAULT GETDATE(),
    statut NVARCHAR(20) DEFAULT 'non lu',
    FOREIGN KEY (id_utilisateur) REFERENCES Utilisateur(id)
);

-- =========================
-- DONNEES TEST
-- =========================
INSERT INTO Utilisateur (nom,email,mot_de_passe,role)
VALUES
('Ali','ali@mail.com','1234','touriste'),
('Sara','sara@mail.com','1234','agence');

INSERT INTO PackVoyage (titre,description,prix,destination,date_depart,date_retour,id_agence)
VALUES
('Voyage Paris','Tour Eiffel',5000,'Paris','2026-07-01','2026-07-10',2);

INSERT INTO Reservation (id_utilisateur,id_pack)
VALUES (1,1);

INSERT INTO Paiement (id_reservation,montant,methode,statut)
VALUES (1,5000,'carte','validé');

INSERT INTO Notification (id_utilisateur,message)
VALUES (1,'Réservation confirmée');

-- =========================
-- SELECT
-- =========================
SELECT * FROM Utilisateur;
SELECT * FROM PackVoyage;
SELECT * FROM Reservation;

-- =========================
-- UPDATE
-- =========================
UPDATE PackVoyage
SET prix = 5500
WHERE id = 1;

-- =========================
-- DELETE
-- =========================
DELETE FROM Paiement WHERE id = 1;

-- =========================
-- JOINTURE
-- =========================
SELECT U.nom, P.titre, R.date_reservation
FROM Reservation R
JOIN Utilisateur U ON R.id_utilisateur = U.id
JOIN PackVoyage P ON R.id_pack = P.id;

-- =========================
-- SOUS REQUETE
-- =========================
SELECT nom
FROM Utilisateur
WHERE id IN (SELECT id_utilisateur FROM Reservation);

-- =========================
-- VUE
-- =========================
GO
CREATE VIEW Vue_Reservations AS
SELECT U.nom, P.titre, R.date_reservation
FROM Reservation R
JOIN Utilisateur U ON R.id_utilisateur = U.id
JOIN PackVoyage P ON R.id_pack = P.id;
GO

-- =========================
-- PROCEDURE
-- =========================
GO
CREATE PROCEDURE AjouterReservation
@id_user INT,
@id_pack INT
AS
BEGIN
    INSERT INTO Reservation(id_utilisateur,id_pack)
    VALUES (@id_user,@id_pack);
END;
GO

-- =========================
-- TRIGGER
-- =========================
GO
CREATE TRIGGER Trigger_Notification
ON Reservation
AFTER INSERT
AS
BEGIN
    INSERT INTO Notification(id_utilisateur,message)
    SELECT id_utilisateur,'Nouvelle réservation effectuée'
    FROM inserted;
END;
GO

-- =========================
-- INDEX
-- =========================
CREATE INDEX idx_email ON Utilisateur(email);
CREATE INDEX idx_destination ON PackVoyage(destination);

-- =========================
-- FONCTION
-- =========================
GO
CREATE FUNCTION TotalPaiements (@id_user INT)
RETURNS DECIMAL(10,2)
AS
BEGIN
    DECLARE @total DECIMAL(10,2);

    SELECT @total = SUM(P.montant)
    FROM Paiement P
    JOIN Reservation R ON P.id_reservation = R.id
    WHERE R.id_utilisateur = @id_user;

    RETURN ISNULL(@total,0);
END;
GO

-- TEST FONCTION
