package es.nextdigital.demo.dto.request;

import lombok.Data;

@Data
public class CambiarPinRequest {
    private String numeroTarjeta;
    private String pinActual;
    private String pinNuevo;
}