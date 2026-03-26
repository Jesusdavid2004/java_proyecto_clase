package co.ucc.apipedidos.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "envios")
public class Envio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoEnvio tipo;

    @Column(nullable = false)
    private double pesoTotalKg;

    @Column(nullable = false)
    private double costo;

    @OneToOne
    @JoinColumn(name = "pedido_id", nullable = false, unique = true)
    @JsonBackReference("pedido-envio")
    private Pedido pedido;

    public Envio() {
    }

    public Envio(TipoEnvio tipo, double pesoTotalKg) {
        this.tipo = tipo;
        this.pesoTotalKg = pesoTotalKg;
        this.costo = calcularCosto();
    }

    public double calcularCosto() {
        return switch (tipo) {
            case ESTANDAR -> pesoTotalKg * 5000;
            case EXPRESS -> pesoTotalKg * 8000;
            case INTERNACIONAL -> pesoTotalKg * 15000;
            case DRON -> pesoTotalKg * 12000;
        };
    }

    public Long getId() {
        return id;
    }

    public TipoEnvio getTipo() {
        return tipo;
    }

    public double getPesoTotalKg() {
        return pesoTotalKg;
    }

    public double getCosto() {
        this.costo = calcularCosto();
        return costo;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setTipo(TipoEnvio tipo) {
        this.tipo = tipo;
        this.costo = calcularCosto();
    }

    public void setPesoTotalKg(double pesoTotalKg) {
        this.pesoTotalKg = pesoTotalKg;
        this.costo = calcularCosto();
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
}
