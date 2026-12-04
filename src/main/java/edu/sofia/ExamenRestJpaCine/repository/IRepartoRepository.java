package edu.sofia.ExamenRestJpaCine.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.sofia.ExamenRestJpaCine.entities.Reparto;


public interface IRepartoRepository extends JpaRepository<Reparto,Long>{

    boolean existsByPersonaje(String personaje);

}
