package edu.sofia.ExamenRestJpaCine.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity 
@Table(name = "pelicula")
public class Pelicula {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pelicula_id")
    private Long peliculaId;

    @Column(length = 150, nullable = false, unique = true)
    private String titulo;

    @Column(nullable = false, length = 100)
    private String director;

    @Column
    private Integer anio;

    @Column 
    private Integer duracion;

    @OneToMany(mappedBy = "pelicula", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Reparto> reparto = new ArrayList<>();

    public Pelicula() {
    }

    public Pelicula(String titulo, String director, Integer anio, Integer duracion) {
        this.titulo = titulo;
        this.director = director;
        this.anio = anio;
        this.duracion = duracion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    public List<Reparto> getReparto() {
        return reparto;
    }

    public void setReparto(List<Reparto> reparto) {
        this.reparto = reparto;
    }

    public Long getPeliculaId() {
        return peliculaId;
    }

    public void setPeliculaId(Long peliculaId) {
        this.peliculaId = peliculaId;
    }

    public void addReparto(Reparto r){
        reparto.add(r);
        r.setPelicula(this);
    }

    @Override
    public String toString() {
        return "Pelicula [peliculaId=" + peliculaId + ", titulo=" + titulo + ", director=" + director + ", anio="
                + anio + ", duracion=" + duracion + ", reparto=" + reparto + "]";
    }

    


}
