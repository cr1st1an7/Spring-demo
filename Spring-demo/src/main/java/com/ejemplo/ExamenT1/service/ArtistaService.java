package com.ejemplo.ExamenT1.service;

import com.ejemplo.ExamenT1.entity.Artista;
import com.ejemplo.ExamenT1.repository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArtistaService {

    @Autowired
    private ArtistaRepository artistaRepository;

    public List<Artista> listarTodos() {
        return artistaRepository.findAll();
    }

    public Artista guardar(Artista artista) {
        return artistaRepository.save(artista);
    }

    public Optional<Artista> buscarPorId(Long id) {
        return artistaRepository.findById(id);
    }

    public void eliminar(Long id) {
        artistaRepository.deleteById(id);
    }
}