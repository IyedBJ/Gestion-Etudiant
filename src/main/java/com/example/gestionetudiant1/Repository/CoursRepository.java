package com.example.gestionetudiant1.Repository;

import com.example.gestionetudiant1.Entity.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {
    List<Cours> findByProfesseurId(Long professeurId);
    List<Cours> findBySalleId(Long salleId);

}