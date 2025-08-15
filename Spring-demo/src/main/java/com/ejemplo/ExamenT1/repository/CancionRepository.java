package com.ejemplo.ExamenT1.repository;

import com.ejemplo.ExamenT1.entity.Cancion;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Repository
public interface CancionRepository extends CrudRepository<Cancion, Long> {

    @Query("SELECT COUNT(c) > 0 FROM Cancion c WHERE c.titulo = :titulo AND c.artista.id = :artistaId")
    boolean verificarCancionesPorId(String titulo, Long artistaId);

    @Query("SELECT c FROM Cancion c WHERE c.artista.generoMusical = :genero")
    List<Cancion> findByGeneroArtista(String genero);

    @Query("SELECT c FROM Cancion c ORDER BY c.numeroReproducciones DESC")
    List<Cancion> findCancionMasReproducida(Pageable pageable);

    @Query("SELECT c.artista.generoMusical, AVG(c.duracion) FROM Cancion c GROUP BY c.artista.generoMusical")
    List<Object[]> promedioDuracionPorGenero();

    @Query("SELECT c.artista.paisOrigen, SUM(c.numeroReproducciones) FROM Cancion c GROUP BY c.artista.paisOrigen")
    List<Object[]> totalReproduccionesPorPais();
}