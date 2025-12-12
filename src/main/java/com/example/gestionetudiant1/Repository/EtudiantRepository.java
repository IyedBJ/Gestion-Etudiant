package com.example.gestionetudiant1.Repository;

import com.example.gestionetudiant1.Entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Etudiant findByEmail(String email);

    boolean existsByEmail(String email);
    boolean existsByNumeroEtudiant(String numeroEtudiant);


}