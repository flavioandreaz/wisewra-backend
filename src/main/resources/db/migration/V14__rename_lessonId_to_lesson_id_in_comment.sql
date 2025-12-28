-- V14__rename_lessonId_to_lesson_id_in_comment.sql
-- Renomeia a coluna lessonId para lesson_id na tabela comment
ALTER TABLE comment RENAME COLUMN "lessonId" TO lesson_id;
