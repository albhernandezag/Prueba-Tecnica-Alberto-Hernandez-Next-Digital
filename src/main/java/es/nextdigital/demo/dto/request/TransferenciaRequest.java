package es.nextdigital.demo.dto.request;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class TransferenciaRequest {
    private String numeroTarjeta;
    private String ibanDestino;
    private BigDecimal cantidad;
}