package es.nextdigital.demo.dto.request;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class RetiradaRequest {
    private String numeroTarjeta;
    private Long cajeroId;
    private BigDecimal cantidad;
}