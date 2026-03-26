package co.ucc.apipedidos.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPedido estado;

    @Column(nullable = false)
    private double subtotal;

    @Column(nullable = false)
    private double total;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    @JsonBackReference("cliente-pedidos")
    private Cliente cliente;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("pedido-detalles")
    private List<DetallePedido> detalles = new ArrayList<>();

    @OneToOne(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("pedido-pago")
    private Pago pago;

    @OneToOne(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("pedido-envio")
    private Envio envio;

    public Pedido() {
        this.fecha = LocalDate.now();
        this.estado = EstadoPedido.CREADO;
        this.subtotal = 0;
        this.total = 0;
    }

    public Pedido(Cliente cliente) {
        this();
        this.cliente = cliente;
    }

    public void agregarDetalle(DetallePedido detalle) {
        detalle.setPedido(this);
        this.detalles.add(detalle);
        recalcularMontos();
    }

    public double calcularSubtotal() {
        this.subtotal = detalles.stream()
                .mapToDouble(DetallePedido::calcularSubtotal)
                .sum();
        return subtotal;
    }

    public double calcularPesoTotal() {
        return detalles.stream()
                .mapToDouble(DetallePedido::calcularPeso)
                .sum();
    }

    public double calcularTotal() {
        double costoEnvio = envio != null ? envio.getCosto() : 0;
        this.total = calcularSubtotal() + costoEnvio;
        return total;
    }

    public void confirmar() {
        this.estado = EstadoPedido.CONFIRMADO;
    }

    public void marcarPagado() {
        this.estado = EstadoPedido.PAGADO;
    }

    public void marcarEnviado() {
        this.estado = EstadoPedido.ENVIADO;
    }

    public void setEnvio(Envio envio) {
        this.envio = envio;
        if (envio != null) {
            envio.setPedido(this);
            envio.setPesoTotalKg(Math.max(0.1, calcularPesoTotal()));
        }
        recalcularMontos();
    }

    public void asociarPago(Pago pago) {
        this.pago = pago;
        if (pago != null) {
            pago.setPedido(this);
        }
    }

    private void recalcularMontos() {
        calcularSubtotal();
        calcularTotal();
    }

    public Long getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getTotal() {
        return total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public Pago getPago() {
        return pago;
    }

    public Envio getEnvio() {
        return envio;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setDetalles(List<DetallePedido> detalles) {
        this.detalles = detalles;
    }

    public void setPago(Pago pago) {
        this.pago = pago;
    }
}
