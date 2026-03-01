-- Создание таблицы profile
CREATE TABLE IF NOT EXISTS profile (
    id BIGSERIAL PRIMARY KEY,
    login VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL);

-- Создание таблицы plant
CREATE TABLE IF NOT EXISTS plant (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    age INTEGER NOT NULL CHECK (age >= 0),
    profile_id BIGINT NOT NULL,
CONSTRAINT fk_plant_profile  FOREIGN KEY (profile_id) REFERENCES profile(id)
ON DELETE CASCADE
ON UPDATE CASCADE);