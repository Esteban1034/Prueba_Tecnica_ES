package com.esteban.prueba_tecnica.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.esteban.prueba_tecnica.model.Transaccion;
import com.esteban.prueba_tecnica.service.TransaccionService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/Transaccions")
@CrossOrigin(origins = "http://localhost:4200")
public class TransaccionController {
private final TransaccionService svc;
public TransaccionController(TransaccionService svc) 
{ this.svc = svc; }


    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Transaccion t) {
        var saved = svc.createTransaccion(t);
        return ResponseEntity.status(201).body(Map.of(
        "code","00","message","Compra exitosa","TransaccionState",saved.getEstado(),"reference",saved.getReferenceNumber()
        ));
    }


    @PutMapping("/annul")
    public ResponseEntity<?> annul(@RequestBody Map<String,Object> req) {
        String id = (String) req.get("identifier");
        String ref = (String) req.get("referenceNumber");
        Double total = Double.valueOf(req.get("total").toString());
        var t = svc.annulTransaccion(id, ref, total);
        return ResponseEntity.ok(Map.of("code","00","message","Compra anulada","reference",t.getReferenceNumber()));
    }
}
