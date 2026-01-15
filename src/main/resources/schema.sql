-- Créer la base de données avec le bon encodage si elle n'existe pas
CREATE DATABASE IF NOT EXISTS fs_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

-- Sélectionner la base de données
USE fs_db;

-- Désactiver les vérifications de clé étrangère
SET FOREIGN_KEY_CHECKS = 0;

-- Si la base existe déjà mais avec le mauvais encodage, on force l'encodage
ALTER DATABASE fs_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Définir InnoDB comme moteur de stockage par défaut pour cette base
SET default_storage_engine=InnoDB;

-- Obtenir la liste des tables et les convertir

ALTER TABLE IF EXISTS fs_users CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE IF EXISTS fs_roles CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE IF EXISTS fs_categories CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE IF EXISTS fs_comments CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE IF EXISTS fs_media_recipes CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE IF EXISTS fs_ratings CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE IF EXISTS fs_recipes CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE IF EXISTS fs_steps CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE IF EXISTS fs_recipe_categories CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE IF EXISTS fs_ingredients CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE IF EXISTS fs_measuring_units CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

ALTER TABLE fs_recipes MODIFY COLUMN user_id BIGINT NULL;
ALTER TABLE fs_media_recipes MODIFY COLUMN recipe_id BIGINT NULL;
ALTER TABLE fs_steps MODIFY COLUMN recipe_id BIGINT NULL;

-- Réactiver les vérifications de clé étrangère
SET FOREIGN_KEY_CHECKS = 1;

-- Test de recipe en créant manuellement toutes les autres tables



