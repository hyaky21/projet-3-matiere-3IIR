USE AgenceVoyage;
GO

CREATE OR ALTER VIEW Vue_Rapport_Economique AS
SELECT 
    P.destination AS Destination,
    COUNT(R.id) AS Nombre_Reservations,
    SUM(P.prix) AS Total_Revenus
FROM Reservation R
JOIN PackVoyage P ON R.id_pack = P.id
WHERE R.statut != 'Annulée'
GROUP BY P.destination;
GO