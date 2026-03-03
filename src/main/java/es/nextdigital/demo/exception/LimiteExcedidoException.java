package es.nextdigital.demo.exception;

public class LimiteExcedidoException extends BankException {
    public LimiteExcedidoException() {
        super("La operación supera el límite configurado de su tarjeta");
    }
}
