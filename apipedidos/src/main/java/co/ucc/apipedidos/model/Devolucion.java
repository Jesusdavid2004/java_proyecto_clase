package co.ucc.apipedidos.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "devoluciones")
public class Devolucion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false)
    private String motivo;

    @Column(nullable = false)
    private double monto;

    @ManyToOne(optional = false)
    @JoinColumn(name = "pago_id", nullable = false)
    @JsonBackReference("pago-devoluciones")
    private Pago pago;

    public Devolucion() {
        this.fecha = LocalDate.now();
    }

    public Devolucion(String motivo, double monto, Pago pago) {
        this();
        this.motivo = motivo;
        this.monto = monto;
        this.pago = pago;
    }

    public void procesarDevolucion() {
        if (!esMontoValido()) {
            throw new IllegalStateException("El monto de la devolución no es válido");
        }
    }

    public boolean esMontoValido() {
        return pago != null && monto > 0 && monto <= pago.getMonto();
    }

    public Long getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public double getMonto() {
        return monto;
    }

    public Pago getPago() {
        return pago;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public void setPago(Pago pago) {
        this.pago = pago;
    }
}
