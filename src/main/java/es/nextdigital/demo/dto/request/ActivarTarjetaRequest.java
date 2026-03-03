package es.nextdigital.demo.dto.request;

import lombok.Data;

@Data
public class ActivarTarjetaRequest {
    private String numeroTarjeta;
    private String pin;
}