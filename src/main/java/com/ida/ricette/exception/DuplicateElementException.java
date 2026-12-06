package com.ida.ricette.exception;

public class DuplicateElementException extends RuntimeException {
    private final String campo;
    private final String messaggioCampo;

    public DuplicateElementException(String campo, String messaggioCampo) {
        super("Elemento già esistente");
        this.campo = campo;
        this.messaggioCampo = messaggioCampo;
    }

    public String getCampo() {
        return campo;
    }

    public String getMessaggioCampo() {
        return messaggioCampo;
    }
}
