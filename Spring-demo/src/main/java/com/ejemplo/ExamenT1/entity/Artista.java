package com.ejemplo.ExamenT1.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "artista")
public class Artista {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @Column(name = "pais_origen", length = 50, nullable = false)
    private String paisOrigen;

    @Column(name = "genero_musical", length = 50, nullable = false)
    private String generoMusical;

    @Column(name = "fecha_debut", nullable = false)
    private LocalDate fechaDebut;

    @OneToMany(mappedBy = "artista", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cancion> cancionList = new ArrayList<>();

    public Artista() {
    }

    public Artista(Long id, String nombre, String paisOrigen, String generoMusical, LocalDate fechaDebut, List<Cancion> cancionList) {
        this.id = id;
        this.nombre = nombre;
        this.paisOrigen = paisOrigen;
        this.generoMusical = generoMusical;
        this.fechaDebut = fechaDebut;
        this.cancionList = cancionList;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public String getGeneroMusical() {
        return generoMusical;
    }

    public void setGeneroMusical(String generoMusical) {
        this.generoMusical = generoMusical;
    }

    public LocalDate getFechaDebut() {
        return fechaDebut;
    }

    public void setFechaDebut(LocalDate fechaDebut) {
        this.fechaDebut = fechaDebut;
    }

    public List<Cancion> getCancionList() {
        return cancionList;
    }

    public void setCancionList(List<Cancion> cancionList) {
        this.cancionList = cancionList;
    }
}