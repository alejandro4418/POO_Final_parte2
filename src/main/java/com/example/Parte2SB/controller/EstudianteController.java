package com.example.Parte2SB.controller;

import com.example.Parte2SB.modelo.Estudiante;
import com.example.Parte2SB.repository.EstudianteRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {
    private final EstudianteRepository repository;
    public EstudianteController(EstudianteRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Estudiante guardar(@Valid @RequestBody Estudiante estudiante) {
        return repository.save(estudiante);
    }

    @GetMapping
    public List<Estudiante> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> buscarPorId(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElseGet(()-> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(@PathVariable Long id, @Valid @RequestBody Estudiante datosNuevos) {
        return repository.findById(id).map(estudiante ->  {
            estudiante.setNombre(datosNuevos.getNombre());
            estudiante.setApellido(datosNuevos.getApellido());
            estudiante.setCarrera(datosNuevos.getCarrera());
            estudiante.setEdad(datosNuevos.getEdad());
            return ResponseEntity.ok(repository.save(estudiante));
        }).orElseGet(()-> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if(!repository.existsById(id)){
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
