package es.nextdigital.demo.service.impl;

import es.nextdigital.demo.dto.request.*;
import es.nextdigital.demo.exception.*;
import es.nextdigital.demo.model.*;
import es.nextdigital.demo.model.enums.TarjetaTipo;
import es.nextdigital.demo.model.enums.MovimientoTipo;
import es.nextdigital.demo.repository.*;
import es.nextdigital.demo.service.CajeroService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CajeroServiceImpl implements CajeroService {
    private final TarjetaRepository tarjetaRepository;
    private final CajeroRepository cajeroRepository;
    private final MovimientoRepository movimientoRepository;
    private final CuentaRepository cuentaRepository;

    @Override
    public List<Movimiento> consultarMovimientos(Long cuentaId){
        cuentaRepository.findById(cuentaId).orElseThrow(() -> new EntidadNoEncontradaException("Cuenta"));
        return movimientoRepository.findByCuentaId(cuentaId);
    }

    @Override
    @Transactional
    public void retirarDinero(RetiradaRequest request){
        Tarjeta tarjeta = obtenerTarjetaValidada(request.getNumeroTarjeta());
        Cajero cajero = cajeroRepository.findById(request.getCajeroId()).orElseThrow(() -> new EntidadNoEncontradaException("Cajero"));

        BigDecimal cantidad = request.getCantidad();

        // Validar el límite de la tarjeta
        if(cantidad.compareTo(tarjeta.getLimite()) > 0){
            throw new LimiteExcedidoException();
        }

        // Validar segun el tipo de tarjeta
        // DEBITO: Solo podrá sacar dinero si tiene saldo suficiente.
        // CREDITO: Podrá sacar también cuando no supere el máximo de crédito del que puede disponer.
        Cuenta cuenta = tarjeta.getCuenta();
        if(tarjeta.getTipo() == TarjetaTipo.DEBITO){
            if (cuenta.getSaldo().compareTo(cantidad) < 0){
                throw new SaldoInsuficienteException();
            }
        } else {
            if (cantidad.compareTo(tarjeta.getLimiteCredito()) > 0){
                throw new LimiteExcedidoException();
            }
        }

        // Aplicar comisión dependiendo de la entidad bancaria
        BigDecimal cantidadFinal = cantidad;
        if(!cajero.getEsPropio()) {
            cantidadFinal = cantidad.add(cajero.getComision());
            if (tarjeta.getTipo() == TarjetaTipo.DEBITO && cuenta.getSaldo().compareTo(cantidadFinal) < 0){
                throw new SaldoInsuficienteException();
            }
            guardarMovimiento(cuenta, cajero.getComision(), MovimientoTipo.COMISION, "Comision cajero externo " + cajero.getBanco());
        }

        cuenta.setSaldo(cuenta.getSaldo().subtract(cantidadFinal));
        cuentaRepository.save(cuenta);
        guardarMovimiento(cuenta, cantidad, MovimientoTipo.RETIRADA, "Retirada de dinero");
    }

    @Override
    @Transactional
    public void ingresarDinero(IngresoRequest request){
        Tarjeta tarjeta = obtenerTarjetaValidada(request.getNumeroTarjeta());
        Cajero cajero = cajeroRepository.findById(request.getCajeroId()).orElseThrow(() -> new EntidadNoEncontradaException("Cajero"));

        // Solo en la cuenta a la que esté asociada la tarjeta que ha introducido
        // Solo si el cajero es del mismo banco. No se puede ingresar dinero desde cajeros de otras entidades.
        if(!cajero.getEsPropio()) {
            throw new CajeroExternoException();
        }

        Cuenta cuenta = tarjeta.getCuenta();
        cuenta.setSaldo(cuenta.getSaldo().add(request.getCantidad()));
        cuentaRepository.save(cuenta);
        guardarMovimiento(cuenta, request.getCantidad(), MovimientoTipo.INGRESO, "Ingreso de dinero");
    }

    @Override
    @Transactional
    public void activarTarjeta(ActivarTarjetaRequest request){
        Tarjeta tarjeta = tarjetaRepository.findByNumero(request.getNumeroTarjeta()).orElseThrow(() -> new EntidadNoEncontradaException("Tarjeta"));

        if(tarjeta.getActiva()) {
            throw new BankException("La tarjeta ya está activada");
        }

        tarjeta.setPin(request.getPin());
        tarjeta.setActiva(true);
        tarjeta.setPinCambiado(false);
        tarjetaRepository.save(tarjeta);
    }

    @Override
    @Transactional
    public void cambiarPin(CambiarPinRequest request){
        Tarjeta tarjeta = obtenerTarjetaValidada(request.getNumeroTarjeta());

        if(!tarjeta.getPin().equals(request.getPinActual())){
            throw new BankException("El PIN actual no es correcto");
        }

        tarjeta.setPin(request.getPinNuevo());
        tarjeta.setPinCambiado(true);
        tarjetaRepository.save(tarjeta);
    }

    // Metodo privado para obtener la tarjeta validada y poder usarlo en los diferentes metodos
    private Tarjeta obtenerTarjetaValidada(String numeroTarjeta){
        Tarjeta tarjeta = tarjetaRepository.findByNumero(numeroTarjeta).orElseThrow(() -> new EntidadNoEncontradaException("Tarjeta"));

        if(!tarjeta.getActiva()){
            throw new TarjetaNoActivaException();
        }

        if (!tarjeta.getPinCambiado()) {
            throw new BankException("Debe cambiar su PIN antes de realizar cualquier operación");
        }

        return tarjeta;
    }

    private void guardarMovimiento (Cuenta cuenta, BigDecimal cantidad, MovimientoTipo tipo, String descripcion){
        Movimiento movimiento = new Movimiento();
        movimiento.setCuenta(cuenta);
        movimiento.setCantidad(cantidad);
        movimiento.setTipo(tipo);
        movimiento.setDescripcion(descripcion);
        movimiento.setFecha(LocalDateTime.now());
        movimientoRepository.save(movimiento);
    }
}
