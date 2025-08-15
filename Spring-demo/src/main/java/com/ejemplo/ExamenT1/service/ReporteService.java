package com.ejemplo.ExamenT1.service;

import com.ejemplo.ExamenT1.dto.TopArtistaDTO;
import com.ejemplo.ExamenT1.entity.Artista;
import com.ejemplo.ExamenT1.entity.Cancion;
import com.ejemplo.ExamenT1.repository.ArtistaRepository;
import com.ejemplo.ExamenT1.repository.CancionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReporteService {
    @Autowired
    private CancionRepository cancionRepository;

    @Autowired
    private ArtistaRepository artistaRepository;

    public List<Cancion> filtrarPorGenero(String genero) {
        return cancionRepository.findByGeneroArtista(genero);
    }

    public Cancion cancionMasReproducida() {
        return cancionRepository.findCancionMasReproducida(PageRequest.of(0, 1)).get(0);
    }

    public List<Object[]> promedioDuracionPorGenero() {
        return cancionRepository.promedioDuracionPorGenero();
    }

    public List<Object[]> totalReproduccionesPorPais() {
        return cancionRepository.totalReproduccionesPorPais();
    }

    public Artista artistaConMasCanciones() {
        return artistaRepository.findArtistasOrdenadosPorCantidadCanciones().get(0);
    }

    public List<TopArtistaDTO> obtenerTopArtistasPorReproducciones() {
        return artistaRepository.findTopArtistasPorReproducciones();
    }
}