package com.example.gestionetudiant1.Controller;

import com.example.gestionetudiant1.Entity.Cours;
import com.example.gestionetudiant1.Repository.CoursRepository;
import com.example.gestionetudiant1.Repository.ProfesseurRepository;
import com.example.gestionetudiant1.Repository.SalleRepository;
import com.example.gestionetudiant1.Repository.EtudiantRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cours")
@CrossOrigin("*")
public class CoursController {

    private final CoursRepository coursRepository;
    private final ProfesseurRepository professeurRepository;
    private final SalleRepository salleRepository;
    private final EtudiantRepository etudiantRepository;

    public CoursController(CoursRepository coursRepository,
                           ProfesseurRepository professeurRepository,
                           SalleRepository salleRepository,
                           EtudiantRepository etudiantRepository) {
        this.coursRepository = coursRepository;
        this.professeurRepository = professeurRepository;
        this.salleRepository = salleRepository;
        this.etudiantRepository = etudiantRepository;
    }

    @GetMapping("/all")
    public List<Cours> getAllCours() {
        return coursRepository.findAll();
    }

    @GetMapping("/get/{id}")
    public Cours getCoursById(@PathVariable Long id) {
        return coursRepository.findById(id).orElse(null);
    }

    @PostMapping("/save")
    public Cours addCours(@RequestBody Cours cours) {
        try {
            cours.setId(null);
            return coursRepository.save(cours);
        } catch (Exception e) {
            System.out.println("Erreur lors de l'ajout du cours: " + e.getMessage());
            return null;
        }
    }

    @PutMapping("/update")
    public Cours updateCours(@RequestBody Cours cours) {
        try {
            if (cours.getId() == null) {
                System.out.println("Erreur: L'ID est requis pour la mise à jour");
                return null;
            }

            if (!coursRepository.existsById(cours.getId())) {
                System.out.println("Erreur: Cours non trouvé avec l'ID: " + cours.getId());
                return null;
            }

            return coursRepository.save(cours);
        } catch (Exception e) {
            System.out.println("Erreur lors de la mise à jour du cours: " + e.getMessage());
            return null;
        }
    }

    @DeleteMapping("/{id}")
    public void deleteCours(@PathVariable Long id) {
        try {
            if (!coursRepository.existsById(id)) {
                System.out.println("Erreur: Cours non trouvé avec l'ID: " + id);
                return;
            }
            coursRepository.deleteById(id);
            System.out.println("Cours supprimé avec succès");
        } catch (Exception e) {
            System.out.println("Erreur lors de la suppression du cours: " + e.getMessage());
        }
    }

    @GetMapping("/professeur/{professeurId}")
    public List<Cours> getCoursByProfesseur(@PathVariable Long professeurId) {
        try {
            return coursRepository.findByProfesseurId(professeurId);
        } catch (Exception e) {
            System.out.println("Erreur lors de la récupération des cours: " + e.getMessage());
            return null;
        }
    }

    @GetMapping("/salle/{salleId}")
    public List<Cours> getCoursBySalle(@PathVariable Long salleId) {
        try {
            return coursRepository.findBySalleId(salleId);
        } catch (Exception e) {
            System.out.println("Erreur lors de la récupération des cours: " + e.getMessage());
            return null;
        }
    }
}