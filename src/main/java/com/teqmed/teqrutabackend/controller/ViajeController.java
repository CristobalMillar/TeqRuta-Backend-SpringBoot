package com.teqmed.teqrutabackend.controller;

import com.teqmed.teqrutabackend.model.Viaje;
import com.teqmed.teqrutabackend.repository.ViajeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/viajes")
@CrossOrigin(origins = "*")
public class ViajeController {

    private final ViajeRepository repository;

    public ViajeController(ViajeRepository repository) {
        this.repository = repository;
    }

    // READ: Listar todos los viajes
    @GetMapping
    public List<Viaje> listarViajes() {
        return repository.findAll();
    }

    // CREATE: Registrar nuevo viaje desde Android
    @PostMapping
    public Viaje crearViaje(@RequestBody Viaje viaje) {
        if (viaje.getEstado() == null || viaje.getEstado().isEmpty()) {
            viaje.setEstado("REGISTRADO");
        }
        return repository.save(viaje);
    }

    // UPDATE: Actualizar estado o kilometraje de un viaje existente
    @PutMapping("/{id}")
    public ResponseEntity<Viaje> actualizarViaje(@PathVariable Long id, @RequestBody Viaje datosActualizados) {
        return repository.findById(id)
                .map(viaje -> {
                    viaje.setOdometro(datosActualizados.getOdometro());
                    viaje.setCostoEstimado(datosActualizados.getCostoEstimado());
                    viaje.setEstado(datosActualizados.getEstado());
                    return ResponseEntity.ok(repository.save(viaje));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: Eliminar un viaje
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarViaje(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}