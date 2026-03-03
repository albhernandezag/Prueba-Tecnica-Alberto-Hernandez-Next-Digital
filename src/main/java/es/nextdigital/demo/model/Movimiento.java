package es.nextdigital.demo.model;

import es.nextdigital.demo.model.enums.MovimientoTipo;
import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "movimientos")
public class Movimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal cantidad;
    @Enumerated(EnumType.STRING)
    private MovimientoTipo tipo;
    private LocalDateTime fecha;
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "cuenta_id")
    private Cuenta cuenta;
}