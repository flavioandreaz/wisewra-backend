-- V15__rename_fields_in_comment_table.sql
-- Renomeia os campos para snake_case na tabela comment
ALTER TABLE comment RENAME COLUMN "userId" TO user_id;
ALTER TABLE comment RENAME COLUMN "parentId" TO parent_id;
ALTER TABLE comment RENAME COLUMN "createdAt" TO created_at;
ALTER TABLE comment RENAME COLUMN "updatedAt" TO updated_at;
