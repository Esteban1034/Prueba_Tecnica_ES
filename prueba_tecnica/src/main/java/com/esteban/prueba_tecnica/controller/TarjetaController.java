package com.esteban.prueba_tecnica.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.esteban.prueba_tecnica.model.Tarjeta;
import com.esteban.prueba_tecnica.service.TarjetaService;
import com.esteban.prueba_tecnica.util.HashUtils;
import com.esteban.prueba_tecnica.util.PanUtils;
import com.esteban.prueba_tecnica.exepcion.*;

import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;

import java.time.LocalDate;
import java.util.Map;
import java.util.Random;


@RestController
@RequestMapping("/api/tarjetas")
@CrossOrigin(origins = "http://localhost:4200")
@Validated
public class TarjetaController {
    private final TarjetaService TarjetaService;


    public TarjetaController(TarjetaService TarjetaService) {this.TarjetaService = TarjetaService;}


    // Crear tarjeta
    @PostMapping
    public ResponseEntity<?> crearTarjeta(@RequestBody Tarjeta request) {
        try {
            // Generar número de validación aleatorio entre 1 y 100
            int numeroValidacion = new Random().nextInt(100) + 1;

            // Crear identificador hash (PAN + fecha)
            String identificador = HashUtils.hashPanAndDate(request.getPan() + LocalDate.now());

            // Enmascarar PAN
            String panEnmascarado = request.getPan().substring(0, 6)
                    + "****"
                    + request.getPan().substring(request.getPan().length() - 4);

            // Guardar en BD
            request.setValidationNumber(numeroValidacion);
            request.setIdentifier(identificador);
            TarjetaService.create(request);

            // Armar respuesta
            return ResponseEntity.status(HttpStatus.CREATED).body("00 no fue creada con exito");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("01 Fallido");
        }
    }


    // Enrolar
    @PutMapping("/enroll")
    public ResponseEntity<?> enroll(@RequestBody Map<String, Object> req) {
        String id = (String) req.get("identifier");
        Integer val = (Integer) req.get("validationNumber");
        Tarjeta enrolled = TarjetaService.enroll(id, val);
        return ResponseEntity.ok(Map.of("code","00","message","Éxito","panMasked",PanUtils.maskPan(enrolled.getPan())));
    }


    // Consultar
    @GetMapping
    public ResponseEntity<?> getTarjeta(@RequestParam String identifier) {
        Tarjeta c = TarjetaService.find(identifier);
        return ResponseEntity.ok(Map.of(
        "panMasked", PanUtils.maskPan(c.getPan()),
        "titular", c.getTitular(),
        "cedula", c.getCedula(),
        "telefono", c.getTelefono(),
        "estado", c.getEstado()
        ));
    }


    // Eliminar (borrado lógico)
    @DeleteMapping
    public ResponseEntity<?> delete(@RequestBody Map<String, String> req) {
        String id = req.get("identifier");
        boolean ok = TarjetaService.delete(id);
        if (ok) return ResponseEntity.ok(Map.of("code","00","message","Se ha eliminado la tarjeta"));
        else return ResponseEntity.status(404).body(Map.of("code","01","message","No se ha eliminado la tarjeta"));
    }
}
