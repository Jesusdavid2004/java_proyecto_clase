package co.ucc.apipedidos.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pagos")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private double monto;

    @Column(nullable = false)
    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPago estado;

    @OneToOne
    @JoinColumn(name = "pedido_id", nullable = false, unique = true)
    @JsonBackReference("pedido-pago")
    private Pedido pedido;

    @OneToMany(mappedBy = "pago", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("pago-devoluciones")
    private List<Devolucion> devoluciones = new ArrayList<>();

    public Pago() {
        this.fecha = LocalDate.now();
        this.estado = EstadoPago.PENDIENTE;
    }

    public Pago(double monto, Pedido pedido) {
        this();
        this.monto = monto;
        this.pedido = pedido;
    }

    public void procesarPago() {
        if (!esMontoValido()) {
            cambiarEstado(EstadoPago.RECHAZADO);
            throw new IllegalStateException("El monto del pago debe ser mayor que cero");
        }

        if (pedido != null && monto < pedido.calcularTotal()) {
            cambiarEstado(EstadoPago.RECHAZADO);
            throw new IllegalStateException("El monto pagado es menor que el total del pedido");
        }

        cambiarEstado(EstadoPago.APROBADO);
    }

    public boolean esMontoValido() {
        return monto > 0;
    }

    private void cambiarEstado(EstadoPago nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public void agregarDevolucion(Devolucion devolucion) {
        devolucion.setPago(this);
        this.devoluciones.add(devolucion);
    }

    public Long getId() {
        return id;
    }

    public double getMonto() {
        return monto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public EstadoPago getEstado() {
        return estado;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public List<Devolucion> getDevoluciones() {
        return devoluciones;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setEstado(EstadoPago estado) {
        this.estado = estado;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public void setDevoluciones(List<Devolucion> devoluciones) {
        this.devoluciones = devoluciones;
    }
}
