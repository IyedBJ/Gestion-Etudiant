package com.example.gestionetudiant1.Repository;

import com.example.gestionetudiant1.Entity.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalleRepository extends JpaRepository<Salle, Long> {
    Salle findByNumeroSalle(String numeroSalle);
    boolean existsByNumeroSalle(String numeroSalle);


}