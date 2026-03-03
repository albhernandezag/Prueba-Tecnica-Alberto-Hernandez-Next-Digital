package es.nextdigital.demo.exception;

public class IbanInvalidoException extends BankException {
    public IbanInvalidoException() {
        super("El IBAN de destino no es válido");
    }
}
