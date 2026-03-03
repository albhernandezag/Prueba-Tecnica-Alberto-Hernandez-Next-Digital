package es.nextdigital.demo.exception;

public class SaldoInsuficienteException extends BankException {
    public SaldoInsuficienteException() {
        super("Saldo insuficiente");
    }
}
