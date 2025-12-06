-- Migration: Altera tamanho do campo clerk_user_id para 32 caracteres
ALTER TABLE users
    ALTER COLUMN clerk_user_id TYPE character varying(32);
