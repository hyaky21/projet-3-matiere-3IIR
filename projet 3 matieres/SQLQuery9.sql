ALTER VIEW Vue_Rapport_Economique AS
SELECT 
    p.destination AS Destination,
    COUNT(r.id) AS Nombre_Reservations,
    SUM(p.prix) AS Total_Revenus
FROM Reservation r
JOIN PackVoyage p ON r.id_pack = p.id
WHERE r.statut = 'Payée' 
GROUP BY p.destination;