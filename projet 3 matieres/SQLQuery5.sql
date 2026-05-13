USE AgenceVoyage;
GO

CREATE OR ALTER VIEW Vue_Liste_Reservations AS
SELECT 
    R.id AS ID_Reservation,
    U.nom AS Nom_Client,
    P.titre AS Voyage,
    R.date_reservation AS Date_Achat,
    R.statut AS Statut
FROM Reservation R
JOIN Utilisateur U ON R.id_utilisateur = U.id
JOIN PackVoyage P ON R.id_pack = P.id;
GO