-- V17__change_comment_datetime_types.sql
-- Altera os tipos de dados dos campos de data na tabela comment para timestamp with time zone
ALTER TABLE comment ALTER COLUMN created_at TYPE TIMESTAMP WITH TIME ZONE;
ALTER TABLE comment ALTER COLUMN updated_at TYPE TIMESTAMP WITH TIME ZONE;
