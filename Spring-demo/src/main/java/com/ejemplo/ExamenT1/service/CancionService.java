package com.ejemplo.ExamenT1.service;

import com.ejemplo.ExamenT1.entity.Cancion;
import com.ejemplo.ExamenT1.repository.CancionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CancionService {
    @Autowired
    private CancionRepository cancionRepository;

    public List<Cancion> listarCanciones() {
        return (List<Cancion>) cancionRepository.findAll();
    }

    public Cancion obtenerCancion(Long id) {
        return cancionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Canción no encontrada"));
    }

    public Cancion crearCancion(Cancion cancion) {
        boolean existe = cancionRepository.verificarCancionesPorId(cancion.getTitulo(), cancion.getArtista().getId());
        if (existe) {
            throw new RuntimeException("Ya existe una canción con ese título para este artista");
        }
        return cancionRepository.save(cancion);
    }

    public void eliminarCancion(Long id) {
        cancionRepository.deleteById(id);
    }
}