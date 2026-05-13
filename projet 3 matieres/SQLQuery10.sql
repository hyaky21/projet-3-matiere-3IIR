CREATE OR ALTER VIEW Vue_Rapport_Economique AS
SELECT 
    p.destination AS Destination, 
    COUNT(r.id) AS Nombre_Reservations, 
    SUM(p.prix) AS Total_Revenus
FROM Reservation r
JOIN PackVoyage p ON r.id_pack = p.id  -- Ici le nom est bien PackVoyage
WHERE r.statut = 'Payé'
GROUP BY p.destination;
SELECT * FROM Vue_Rapport_Economique;