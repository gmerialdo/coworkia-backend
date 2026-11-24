-- COWORKIA - DONNEES DE DEMONSTRATION POUR LE MVP - SITE DE PARIS REPUBLIQUE

--ROLES
INSERT INTO roles (id, name)
VALUES
    (1, 'ROLE_USER'),
    (2, 'ROLE_MANAGER');

--USERS
INSERT INTO users (id, username, first_name, last_name, password_hash)
VALUES
    (1, 'user_demo', 'Utilisateur', 'Demo', '$2a$10$ARqTAHPb2fkWOMSenS92EeS4I5H6foslNATqN.MHHeBAC8iSpYwEK'),
    (2, 'manager_demo', 'Manager', 'Demo', '$2a$10$fM0AB3Five.NyVkbRc63Xer4A9T.sM8Z9HjSWzNKtseC3tCNViBBW');

--SITES
INSERT INTO sites (id, name, address)
VALUES
    (1, 'Coworkia Paris République', 'Paris République, Paris, France');

--USER_SITES
INSERT INTO user_sites (user_id, site_id, role_id)
VALUES
    (1, 1, 1), --user_demo utilisateur sur le site de Paris
    (2, 1, 2); --manager_demo manager sur le site de Paris

--ZONES
INSERT INTO zones (id, name, description, site_id)
VALUES
    (1, 'Atlas', 'Zone Atlas - 20 postes', 1),
    (2, 'Boréal', 'Zone Boréal - 20 postes', 1),
    (3, 'Calypso', 'Zone Calypso - 15 postes', 1),
    (4, 'Delta', 'Zone Delta - 15 postes', 1),
    (5, 'Echo', 'Zone Echo - 10 postes', 1),
    (6, 'Fjord', 'Zone Fjord - 10 postes', 1),
    (7, 'Gaïa', 'Zone Gaïa - 5 postes', 1),
    (8, 'Hélios', 'Zone Hélios - 5 postes', 1);

--WORKSPACES
-- ATLAS : 20 postes
INSERT INTO workspaces (zone_id, code)
VALUES
    --ATLAS : 20 postes
    (1, 'AT-A'),
    (1, 'AT-B'),
    (1, 'AT-C'),
    (1, 'AT-D'),
    (1, 'AT-E'),
    (1, 'AT-F'),
    (1, 'AT-G'),
    (1, 'AT-H'),
    (1, 'AT-I'),
    (1, 'AT-J'),
    (1, 'AT-K'),
    (1, 'AT-L'),
    (1, 'AT-M'),
    (1, 'AT-N'),
    (1, 'AT-O'),
    (1, 'AT-P'),
    (1, 'AT-Q'),
    (1, 'AT-R'),
    (1, 'AT-S'),
    (1, 'AT-T'),
    --BOREAL : 20 postes
    (2, 'BO-A'),
    (2, 'BO-B'),
    (2, 'BO-C'),
    (2, 'BO-D'),
    (2, 'BO-E'),
    (2, 'BO-F'),
    (2, 'BO-G'),
    (2, 'BO-H'),
    (2, 'BO-I'),
    (2, 'BO-J'),
    (2, 'BO-K'),
    (2, 'BO-L'),
    (2, 'BO-M'),
    (2, 'BO-N'),
    (2, 'BO-O'),
    (2, 'BO-P'),
    (2, 'BO-Q'),
    (2, 'BO-R'),
    (2, 'BO-S'),
    (2, 'BO-T'),
    -- CALYPSO : 15 postes
    (3, 'CA-A'),
    (3, 'CA-B'),
    (3, 'CA-C'),
    (3, 'CA-D'),
    (3, 'CA-E'),
    (3, 'CA-F'),
    (3, 'CA-G'),
    (3, 'CA-H'),
    (3, 'CA-I'),
    (3, 'CA-J'),
    (3, 'CA-K'),
    (3, 'CA-L'),
    (3, 'CA-M'),
    (3, 'CA-N'),
    (3, 'CA-O'),
    -- DELTA : 15 postes
    (4, 'DE-A'),
    (4, 'DE-B'),
    (4, 'DE-C'),
    (4, 'DE-D'),
    (4, 'DE-E'),
    (4, 'DE-F'),
    (4, 'DE-G'),
    (4, 'DE-H'),
    (4, 'DE-I'),
    (4, 'DE-J'),
    (4, 'DE-K'),
    (4, 'DE-L'),
    (4, 'DE-M'),
    (4, 'DE-N'),
    (4, 'DE-O'),
    -- ECHO : 10 postes
    (5, 'EC-A'),
    (5, 'EC-B'),
    (5, 'EC-C'),
    (5, 'EC-D'),
    (5, 'EC-E'),
    (5, 'EC-F'),
    (5, 'EC-G'),
    (5, 'EC-H'),
    (5, 'EC-I'),
    (5, 'EC-J'),
    -- FJORD : 10 postes
    (6, 'FJ-A'),
    (6, 'FJ-B'),
    (6, 'FJ-C'),
    (6, 'FJ-D'),
    (6, 'FJ-E'),
    (6, 'FJ-F'),
    (6, 'FJ-G'),
    (6, 'FJ-H'),
    (6, 'FJ-I'),
    (6, 'FJ-J'),
    -- GAIA : 5 postes
    (7, 'GA-A'),
    (7, 'GA-B'),
    (7, 'GA-C'),
    (7, 'GA-D'),
    (7, 'GA-E'),
    -- HELIOS : 5 postes
    (8, 'HE-A'),
    (8, 'HE-B'),
    (8, 'HE-C'),
    (8, 'HE-D'),
    (8, 'HE-E');
