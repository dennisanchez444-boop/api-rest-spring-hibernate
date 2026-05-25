package com.krakedev.peliculas.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.krakedev.peliculas.entidades.Pelicula;
import com.krakedev.peliculas.repository.PeliculaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioPelicula {

    @Autowired
    private PeliculaRepository repository;

    // Crear
    public Pelicula crear(Pelicula pelicula) {
        return repository.save(pelicula);
    }

    // Listar
    public List<Pelicula> listar() {
        return repository.findAll();
    }

    // Buscar por ID
    public Pelicula buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Actualizar
    public Pelicula actualizar(Long id, Pelicula peliculaActualizada) {
        Optional<Pelicula> peliculaExistente = repository.findById(id);

        if (peliculaExistente.isPresent()) {
            Pelicula p = peliculaExistente.get();
            p.setNombre(peliculaActualizada.getNombre());
            p.setDirector(peliculaActualizada.getDirector());
            p.setGenero(peliculaActualizada.getGenero());
            p.setDuracion(peliculaActualizada.getDuracion());
            p.setDisponible(peliculaActualizada.isDisponible());

            return repository.save(p);
        }

        return null;
    }

    // Eliminar
    public boolean eliminar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    // Buscar por género
    public List<Pelicula> buscarPorGenero(String genero) {
        return repository.findByGenero(genero);
    }

    // Buscar por disponibilidad
    public List<Pelicula> buscarPorDisponible(boolean disponible) {
        return repository.findByDisponible(disponible);
    }
}