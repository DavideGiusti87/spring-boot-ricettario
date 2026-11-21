--liquibase formatted sql
--changeset com.ida:002-update-timestamp-function splitStatements:false

-- ida."RICETTA" Funzione aggiorna data_ultimo_aggiornamento
CREATE OR REPLACE FUNCTION ida.aggiorna_data_ultimo_aggiornamento()
 RETURNS trigger
 LANGUAGE plpgsql
AS $function$
BEGIN
    NEW.data_ultimo_aggiornamento = NOW();
    RETURN NEW;
END;
$function$
;