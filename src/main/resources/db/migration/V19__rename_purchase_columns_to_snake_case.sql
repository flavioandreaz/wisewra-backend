-- V19__rename_purchase_columns_to_snake_case.sql
-- Renomeia colunas camelCase para snake_case na tabela purchase

ALTER TABLE purchase RENAME COLUMN "createdAt" TO created_at;
ALTER TABLE purchase RENAME COLUMN "updatedAt" TO updated_at;
ALTER TABLE purchase RENAME COLUMN "courseId" TO course_id;
ALTER TABLE purchase RENAME COLUMN "userId" TO user_id;
-- Se houver "purchaseDate" ou "amount" em camelCase, renomeie também:
-- ALTER TABLE purchase RENAME COLUMN "purchaseDate" TO purchase_date;
-- ALTER TABLE purchase RENAME COLUMN "amount" TO amount; -- (se necessário)
