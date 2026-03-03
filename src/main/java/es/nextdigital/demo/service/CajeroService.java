package es.nextdigital.demo.service;

import es.nextdigital.demo.dto.request.*;
import es.nextdigital.demo.model.Movimiento;
import java.util.List;

public interface CajeroService {
    List<Movimiento> consultarMovimientos(Long cuentaId);
    void retirarDinero(RetiradaRequest request);
    void ingresarDinero(IngresoRequest request);
    void activarTarjeta(ActivarTarjetaRequest request);
    void cambiarPin(CambiarPinRequest request);
}
