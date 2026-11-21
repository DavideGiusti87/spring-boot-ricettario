--liquibase formatted sql
--changeset com.ida:001-initial-schema

--SCHEMA ida definition;
CREATE SCHEMA IF NOT EXISTS ida;

-- ida."CATEGORIA" definition
CREATE TABLE ida."CATEGORIA" (
	id uuid DEFAULT uuidv7() NOT NULL,
	nome varchar NOT NULL,
	descrizione varchar NULL,
	CONSTRAINT categoria_pk PRIMARY KEY (id),
	CONSTRAINT categoria_unique UNIQUE (nome)
);

-- ida."INGREDIENTE" definition
CREATE TABLE ida."INGREDIENTE" (
	id uuid DEFAULT uuidv7() NOT NULL,
	nome varchar NOT NULL,
	CONSTRAINT _ingrediente__pk PRIMARY KEY (id),
	CONSTRAINT _ingrediente__unique UNIQUE (nome)
);

-- ida."RICETTA" definition
CREATE TABLE ida."RICETTA" (
	id uuid DEFAULT uuidv7() NOT NULL,
	id_categoria uuid NULL,
	titolo_originale varchar NULL,
	porzioni int4 NULL,
	tempo_preparazione_originale varchar NULL,
	tempo_cottura_originale varchar NULL,
	metodo_cottura_originale varchar NULL,
	temperatura_originale varchar NULL,
	note_originali text NULL,
	fonte_originale varchar NULL,
	data_inserimento timestamptz DEFAULT CURRENT_TIMESTAMP NOT NULL,
	data_ultimo_aggiornamento timestamptz DEFAULT CURRENT_TIMESTAMP NOT NULL,
	CONSTRAINT ricetta_pk PRIMARY KEY (id),
	CONSTRAINT ricetta_categoria_fk FOREIGN KEY (id_categoria) REFERENCES ida."CATEGORIA"(id)
);

-- ida."RICETTA_INGREDIENTE" definition
CREATE TABLE ida."RICETTA_INGREDIENTE" (
	id uuid DEFAULT uuidv7() NOT NULL,
	id_ricetta uuid NOT NULL,
	id_ingrediente uuid NOT NULL,
	descrizione_originale varchar NULL,
	quantita numeric(10, 3) NULL,
	quantita_originale varchar NULL,
	unita_misura varchar NULL,
	note_originali varchar NULL,
	ordine int4 NOT NULL,
	CONSTRAINT _ricetta_ingrediente__pk PRIMARY KEY (id),
	CONSTRAINT _ricetta_ingrediente__unique UNIQUE (id_ricetta, ordine),
	CONSTRAINT _ricetta_ingrediente__ingrediente_fk FOREIGN KEY (id_ingrediente) REFERENCES ida."INGREDIENTE"(id),
	CONSTRAINT _ricetta_ingrediente__ricetta_fk FOREIGN KEY (id_ricetta) REFERENCES ida."RICETTA"(id)
);

-- ida."PROCEDIMENTO" definition
CREATE TABLE ida."PROCEDIMENTO" (
	id uuid DEFAULT uuidv7() NOT NULL,
	id_ricetta uuid NOT NULL,
	ordine int4 NOT NULL,
	descrizione_originale text NOT NULL,
	CONSTRAINT newtable_pk PRIMARY KEY (id),
	CONSTRAINT _procedimento__ricetta_fk FOREIGN KEY (id_ricetta) REFERENCES ida."RICETTA"(id)
);

-- ida."ARRICCHIMENTO_IA" definition
CREATE TABLE ida."ARRICCHIMENTO_IA" (
	id uuid DEFAULT uuidv7() NOT NULL,
	id_ricetta uuid NOT NULL,
	provider varchar NOT NULL,
	modello varchar NOT NULL,
	contenuto jsonb NOT NULL,
	versione_prompt varchar NULL,
	stato varchar NOT NULL,
	data_creazione timestamptz DEFAULT CURRENT_TIMESTAMP NOT NULL,
	CONSTRAINT _arricchimento_ia__pk PRIMARY KEY (id),
	CONSTRAINT _arricchimento_ia__ricetta_fk FOREIGN KEY (id_ricetta) REFERENCES ida."RICETTA"(id)
);
