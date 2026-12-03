package edu.sofia.ExamenRestJpaCine.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import edu.sofia.ExamenRestJpaCine.entities.Pelicula;


public interface IPeliculaRepository extends JpaRepository<Pelicula, Long>{

    boolean existsByTitulo(String titulo);
    List<Pelicula> findByAnioGreaterThanOrderByAnioAsc(Integer anio);
}
