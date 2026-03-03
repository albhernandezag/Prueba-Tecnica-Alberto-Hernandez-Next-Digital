package es.nextdigital.demo.exception;

public class CajeroExternoException extends BankException {
    public CajeroExternoException() {
        super("Esta operacion no esta permitida en cajeros de otras entidades");
    }
}
