package com.example.gestionetudiant1.Controller;

import com.example.gestionetudiant1.Entity.Etudiant;
import com.example.gestionetudiant1.Repository.EtudiantRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
@CrossOrigin("*")
public class EtudiantController {

    private final EtudiantRepository etudiantRepository;

    public EtudiantController(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }

    @GetMapping("/all")
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }

    @GetMapping("/get/{id}")
    public Etudiant getEtudiantById(@PathVariable Long id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    @PostMapping("/save")
    public Etudiant addEtudiant(@RequestBody Etudiant etudiant) {
        try {
            if (etudiantRepository.existsByEmail(etudiant.getEmail())) {
                System.out.println("Un etudiant avec cet email existe déjà: " + etudiant.getEmail());
                return null;
            }

            if (etudiant.getNumeroEtudiant() != null &&
                    etudiantRepository.existsByNumeroEtudiant(etudiant.getNumeroEtudiant())) {
                System.out.println("Un etudiant avec ce numéro existe déjà: " + etudiant.getNumeroEtudiant());
                return null;
            }

            etudiant.setId(null);
            return etudiantRepository.save(etudiant);
        } catch (Exception e) {
            System.out.println("Erreur lors de l'ajout de l'étudiant: " + e.getMessage());
            return null;
        }
    }

    @PutMapping("/update")
    public Etudiant updateEtudiant(@RequestBody Etudiant etudiant) {
        try {
            if (etudiant.getId() == null) {
                System.out.println("L'ID est requis pour la mise à jour");
                return null;
            }

            Etudiant existing = etudiantRepository.findById(etudiant.getId()).orElse(null);
            if (existing == null) {
                System.out.println("Etudiant non trouvé avec l'ID: " + etudiant.getId());
                return null;
            }

            if (!existing.getEmail().equals(etudiant.getEmail()) &&
                    etudiantRepository.existsByEmail(etudiant.getEmail())) {
                System.out.println("Un etudiant avec cet email existe déjà: " + etudiant.getEmail());
                return null;
            }

            if (etudiant.getNumeroEtudiant() != null &&
                    existing.getNumeroEtudiant() != null &&
                    !existing.getNumeroEtudiant().equals(etudiant.getNumeroEtudiant()) &&
                    etudiantRepository.existsByNumeroEtudiant(etudiant.getNumeroEtudiant())) {
                System.out.println("Un etudiant avec ce numéro existe déjà: " + etudiant.getNumeroEtudiant());
                return null;
            }

            existing.setNom(etudiant.getNom());
            existing.setPrenom(etudiant.getPrenom());
            existing.setEmail(etudiant.getEmail());
            existing.setTelephone(etudiant.getTelephone());
            existing.setNumeroEtudiant(etudiant.getNumeroEtudiant());

            return etudiantRepository.save(existing);
        } catch (Exception e) {
            System.out.println("Erreur lors de la mise à jour de l'etudiant: " + e.getMessage());
            return null;
        }
    }

    @DeleteMapping("/{id}")
    public void deleteEtudiant(@PathVariable Long id) {
        try {
            if (!etudiantRepository.existsById(id)) {
                System.out.println("Etudiant non trouvé avec l'ID: " + id);
                return;
            }
            etudiantRepository.deleteById(id);
            System.out.println("Etudiant supprimé avec succès");
        } catch (Exception e) {
            System.out.println("Erreur lors de la suppression de l'étudiant: " + e.getMessage());
        }
    }

    @GetMapping("/email/{email}")
    public Etudiant getEtudiantByEmail(@PathVariable String email) {
        try {
            return etudiantRepository.findByEmail(email);
        } catch (Exception e) {
            System.out.println("Erreur lors de la recherche par email: " + e.getMessage());
            return null;
        }
    }
}