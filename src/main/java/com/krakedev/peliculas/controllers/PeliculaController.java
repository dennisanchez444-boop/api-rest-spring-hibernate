package com.krakedev.peliculas.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.krakedev.peliculas.entidades.Pelicula;
import com.krakedev.peliculas.services.ServicioPelicula;

import java.util.List;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    @Autowired
    private ServicioPelicula service;

    @PostMapping
    public ResponseEntity<Pelicula> crear(@RequestBody Pelicula pelicula) {
        return ResponseEntity.ok(service.crear(pelicula));
    }

    @GetMapping
    public ResponseEntity<List<Pelicula>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> actualizar(@PathVariable Long id,
                                               @RequestBody Pelicula pelicula) {
        return ResponseEntity.ok(service.actualizar(id, pelicula));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        return service.eliminar(id)
                ? ResponseEntity.ok("Eliminado correctamente")
                : ResponseEntity.badRequest().body("No existe el ID");
    }

    @GetMapping("/genero")
    public ResponseEntity<List<Pelicula>> porGenero(@RequestParam String genero) {
        return ResponseEntity.ok(service.buscarPorGenero(genero));
    }

    @GetMapping("/disponible")
    public ResponseEntity<List<Pelicula>> porDisponible(@RequestParam boolean disponible) {
        return ResponseEntity.ok(service.buscarPorDisponible(disponible));
    }
}