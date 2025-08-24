-- Consulta 1: Cantidad de equipos por liga (ordenado descendente)
SELECT 
    l.nombre AS liga, 
    l.codigo AS codigo_liga, 
    COUNT(e.id) AS cantidad_equipos
FROM liga l
LEFT JOIN equipo e ON e.liga_id = l.id
GROUP BY l.id, l.nombre, l.codigo
ORDER BY cantidad_equipos DESC;

-- Consulta 2: Cantidad de equipos por país (ordenado ascendente por nombre de país)
SELECT 
    p.nombre AS pais, 
    p.codigo AS codigo_pais, 
    COUNT(e.id) AS cantidad_equipos
FROM pais p
LEFT JOIN liga l ON l.pais_id = p.id
LEFT JOIN equipo e ON e.liga_id = l.id
GROUP BY p.id, p.nombre, p.codigo
ORDER BY p.nombre ASC;
