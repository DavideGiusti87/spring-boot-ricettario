--liquibase formatted sql
--changeset com.ida:004-rename-tables

ALTER TABLE ida."CATEGORIA" RENAME TO categoria;
ALTER TABLE ida."INGREDIENTE" RENAME TO ingrediente;
ALTER TABLE ida."RICETTA" RENAME TO ricetta;
ALTER TABLE ida."RICETTA_INGREDIENTE" RENAME TO ricetta_ingrediente;
ALTER TABLE ida."PROCEDIMENTO" RENAME TO procedimento;
ALTER TABLE ida."ARRICCHIMENTO_IA" RENAME TO arricchimento_ia;