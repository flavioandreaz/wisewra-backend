-- V16__fix_comment_lesson_fk.sql
-- Corrige a foreign key de lesson_id na tabela comment para referenciar lesson(id) ao invés de course(id)
ALTER TABLE comment DROP CONSTRAINT IF EXISTS comment_lessonId_fkey;
ALTER TABLE comment DROP CONSTRAINT IF EXISTS comment_lesson_id_fkey;
ALTER TABLE comment ADD CONSTRAINT comment_lesson_id_fkey FOREIGN KEY (lesson_id) REFERENCES lesson(id) ON DELETE CASCADE ON UPDATE CASCADE;
