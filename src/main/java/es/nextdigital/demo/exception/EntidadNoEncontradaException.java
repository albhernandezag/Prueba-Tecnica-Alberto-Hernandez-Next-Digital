package es.nextdigital.demo.exception;

public class EntidadNoEncontradaException extends BankException {
    public EntidadNoEncontradaException(String recurso) {
        super(recurso + " no encontrado.");
    }
}