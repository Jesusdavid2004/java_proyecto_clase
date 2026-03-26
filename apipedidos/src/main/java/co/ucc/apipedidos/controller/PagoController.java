package co.ucc.apipedidos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.ucc.apipedidos.dto.CrearPagoRequest;
import co.ucc.apipedidos.model.Pago;
import co.ucc.apipedidos.service.IPagoService;

@RestController
@RequestMapping("/pagos")
public class PagoController {

    private final IPagoService pagoService;

    @Autowired
    public PagoController(IPagoService pagoService) {
        this.pagoService = pagoService;
    }

    @GetMapping
    public ResponseEntity<List<Pago>> listarPagos() {
        return ResponseEntity.ok(pagoService.listarPagos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pago> obtenerPagoPorId(@PathVariable Long id) {
        return pagoService.obtenerPagoPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pago> crearPago(@RequestBody CrearPagoRequest request) {
        Pago pago = pagoService.crearPago(request.monto(), request.pedidoId());
        return ResponseEntity.status(HttpStatus.CREATED).body(pago);
    }
}
