package es.nextdigital.demo.model;

import es.nextdigital.demo.model.enums.TarjetaTipo;
import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity
@Table(name = "tarjetas")
public class Tarjeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private String pin;
    private Boolean activa;
    private Boolean pinCambiado;
    @Enumerated(EnumType.STRING)
    private TarjetaTipo tipo;
    private BigDecimal limite;
    private BigDecimal limiteCredito;

    @ManyToOne
    @JoinColumn(name = "cuenta_id")
    private Cuenta cuenta;
}