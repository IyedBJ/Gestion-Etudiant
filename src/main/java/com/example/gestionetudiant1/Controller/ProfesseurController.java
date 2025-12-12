package com.example.gestionetudiant1.Controller;

import com.example.gestionetudiant1.Entity.Professeur;
import com.example.gestionetudiant1.Repository.ProfesseurRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professeurs")
@CrossOrigin("*")
public class ProfesseurController {

    private final ProfesseurRepository professeurRepository;

    public ProfesseurController(ProfesseurRepository professeurRepository) {
        this.professeurRepository = professeurRepository;
    }

    @GetMapping("/all")
    public List<Professeur> getAllProfesseurs() {
        return professeurRepository.findAll();
    }

    @GetMapping("/get/{id}")
    public Professeur getProfesseurById(@PathVariable Long id) {
        try {
            Professeur professeur = professeurRepository.findById(id).orElse(null);

            if (professeur == null) {
                System.out.println("Professeur non trouvé avec l'ID: " + id);
            }

            return professeur;
        } catch (Exception e) {
            System.out.println("Erreur lors de la recherche du professeur: " + e.getMessage());
            return null;
        }
    }

    @PostMapping("/save")
    public Professeur addProfesseur(@Valid @RequestBody Professeur professeur) {
        try {
            if (professeurRepository.existsByEmail(professeur.getEmail())) {
                System.out.println("Un professeur avec cet email existe déjà");
                return null;
            }

            if (professeur.getNumeroEmploye() != null &&
                    professeurRepository.existsByNumeroEmploye(professeur.getNumeroEmploye())) {
                System.out.println("Un professeur avec ce numéro existe déjà");
                return null;
            }

            professeur.setId(null);
            return professeurRepository.save(professeur);
        } catch (Exception e) {
            System.out.println("Erreur lors de l'ajout du professeur: " + e.getMessage());
            return null;
        }
    }

    @PutMapping("/update")
    public Professeur updateProfesseur(@Valid @RequestBody Professeur professeur) {
        try {
            if (professeur.getId() == null) {
                System.out.println("L'ID est requis pour la mise à jour");
                return null;
            }

            Professeur existing = professeurRepository.findById(professeur.getId()).orElse(null);

            if (existing == null) {
                System.out.println("Professeur non trouvé avec l'ID: " + professeur.getId());
                return null;
            }

            if (!existing.getEmail().equals(professeur.getEmail())
                    && professeurRepository.existsByEmail(professeur.getEmail())) {
                System.out.println("Un professeur avec cet email existe déjà");
                return null;
            }

            existing.setNom(professeur.getNom());
            existing.setPrenom(professeur.getPrenom());
            existing.setEmail(professeur.getEmail());
            existing.setTelephone(professeur.getTelephone());
            existing.setSpecialite(professeur.getSpecialite());
            existing.setNumeroEmploye(professeur.getNumeroEmploye());

            return professeurRepository.save(existing);
        } catch (Exception e) {
            System.out.println("Erreur lors de la mise à jour du professeur: " + e.getMessage());
            return null;
        }
    }

    @DeleteMapping("/{id}")
    public void deleteProfesseur(@PathVariable Long id) {
        try {
            if (!professeurRepository.existsById(id)) {
                System.out.println("Professeur non trouvé avec l'ID: " + id);
                return;
            }

            professeurRepository.deleteById(id);
            System.out.println("Professeur supprimé avec succès");
        } catch (Exception e) {
            System.out.println("Erreur lors de la suppression du professeur: " + e.getMessage());
        }
    }

    @GetMapping("/email/{email}")
    public Professeur getProfesseurByEmail(@PathVariable String email) {
        try {
            Professeur professeur = professeurRepository.findByEmail(email);

            if (professeur == null) {
                System.out.println("Professeur non trouvé avec l'email: " + email);
            }

            return professeur;
        } catch (Exception e) {
            System.out.println("Erreur lors de la recherche par email: " + e.getMessage());
            return null;
        }
    }
}