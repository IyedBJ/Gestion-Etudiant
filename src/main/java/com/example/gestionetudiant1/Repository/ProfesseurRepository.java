package com.example.gestionetudiant1.Repository;

import com.example.gestionetudiant1.Entity.Professeur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProfesseurRepository extends JpaRepository<Professeur, Long> {
    Professeur findByEmail(String email);

    boolean existsByEmail(String email);
    boolean existsByNumeroEmploye(String numeroEmploye);


}