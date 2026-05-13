-- À exécuter dans SQL Server Management Studio
CREATE OR ALTER VIEW Vue_Rapport_Economique AS
SELECT 
    p.destination AS Destination, 
    COUNT(r.id) AS Nombre_Reservations, 
    ISNULL(SUM(p.prix), 0) AS Total_Revenus
FROM Reservation r
JOIN PackVoyage p ON r.id_pack = p.id
WHERE r.statut = 'Payé'
GROUP BY p.destination;