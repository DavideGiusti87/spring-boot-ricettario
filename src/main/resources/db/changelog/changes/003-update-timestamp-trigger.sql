--liquibase formatted sql
--changeset com.ida:003-update-timestamp-trigger

-- ida."RICETTA" Triggers
create trigger trg_aggiorna_data_ultimo_aggiornamento before
update
    on
    ida."RICETTA" for each row execute function ida.aggiorna_data_ultimo_aggiornamento();