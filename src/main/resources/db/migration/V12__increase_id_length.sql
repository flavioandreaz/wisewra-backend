-- V12__increase_id_length.sql
-- Corrige o erro de tamanho dos campos para UUID (36 caracteres)
ALTER TABLE completed_lessons
    ALTER COLUMN id TYPE VARCHAR(36),
    ALTER COLUMN lesson_id TYPE VARCHAR(36),
    ALTER COLUMN course_id TYPE VARCHAR(36),
    ALTER COLUMN user_id TYPE VARCHAR(36);
