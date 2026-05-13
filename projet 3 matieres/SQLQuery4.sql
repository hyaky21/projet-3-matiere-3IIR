USE AgenceVoyage;
GO
-- Ajout de la colonne avec une valeur par défaut de 20 places
ALTER TABLE PackVoyage 
ADD places_disponibles INT DEFAULT 20;
GO
-- Mise à jour des packs existants
UPDATE PackVoyage SET places_disponibles = 15;