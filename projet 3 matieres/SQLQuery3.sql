USE AgenceVoyage; -- On s'assure d'être dans la bonne base
GO

-- 1. On recrée la fonction proprement (le GO est obligatoire)
CREATE OR ALTER FUNCTION TotalPaiements (@id_user INT)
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

-- 2. On insère le pack Dubai si il n'existe pas déjà
IF NOT EXISTS (SELECT 1 FROM PackVoyage WHERE titre = 'Voyage Dubai')
BEGIN
    INSERT INTO PackVoyage (titre, description, prix, destination, date_depart, date_retour, id_agence)
    VALUES ('Voyage Dubai', 'Safari Desert', 9000, 'Dubai', '2026-08-15', '2026-08-25', 2);
END;
GO

-- 3. VERIFICATION FINALE
SELECT * FROM PackVoyage;
SELECT dbo.TotalPaiements(1) as TotalPaye;