package es.nextdigital.demo.controller;

import es.nextdigital.demo.dto.request.*;
import es.nextdigital.demo.model.Cuenta;
import es.nextdigital.demo.model.Movimiento;
import es.nextdigital.demo.service.CajeroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CajeroController {
    private final CajeroService cajeroService;

    @GetMapping("/cuentas/{cuentaId}/movimientos")
    public ResponseEntity<List<Movimiento>> consultarMovimientos(@PathVariable Long cuentaId){
        return ResponseEntity.ok(cajeroService.consultarMovimientos(cuentaId));
    }

    @PostMapping("/retirar")
    public ResponseEntity<Void> retirarDinero(@RequestBody RetiradaRequest request){
        cajeroService.retirarDinero(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/ingresar")
    public ResponseEntity<Void> ingresarDinero(@RequestBody IngresoRequest request){
        cajeroService.ingresarDinero(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/tarjetas/activar")
    public ResponseEntity<Void> activarTarjeta(@RequestBody ActivarTarjetaRequest request){
        cajeroService.activarTarjeta(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/tarjetas/cambiar-pin")
    public ResponseEntity<Void> cambiarPin(@RequestBody CambiarPinRequest request){
        cajeroService.cambiarPin(request);
        return ResponseEntity.ok().build();
    }

}
