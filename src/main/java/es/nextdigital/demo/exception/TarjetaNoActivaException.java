package es.nextdigital.demo.exception;

public class TarjetaNoActivaException extends BankException {
    public TarjetaNoActivaException() {

        super("La tarjeta no está activada. Por favor activa la tarjeta");
    }
}
