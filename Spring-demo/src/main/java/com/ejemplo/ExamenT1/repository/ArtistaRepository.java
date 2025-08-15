package com.ejemplo.ExamenT1.repository;

import com.ejemplo.ExamenT1.dto.TopArtistaDTO;
import com.ejemplo.ExamenT1.entity.Artista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArtistaRepository extends JpaRepository<Artista,Long> {

    @Query("SELECT a FROM Artista a ORDER BY size(a.cancionList) DESC")
    List<Artista> findArtistasOrdenadosPorCantidadCanciones();

    @Query("SELECT new com.ejemplo.ExamenT1.dto.TopArtistaDTO(a.nombre, SUM(c.numeroReproducciones)) " +
            "FROM Artista a JOIN a.cancionList c " +
            "GROUP BY a.nombre " +
            "ORDER BY SUM(c.numeroReproducciones) DESC")
    List<TopArtistaDTO> findTopArtistasPorReproducciones();

}