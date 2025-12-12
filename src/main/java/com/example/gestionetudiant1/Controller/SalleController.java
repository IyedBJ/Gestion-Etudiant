package com.example.gestionetudiant1.Controller;

import com.example.gestionetudiant1.Entity.Salle;
import com.example.gestionetudiant1.Repository.SalleRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salles")
@CrossOrigin("*")
public class SalleController {

    private final SalleRepository salleRepository;

    public SalleController(SalleRepository salleRepository) {
        this.salleRepository = salleRepository;
    }

    @GetMapping("/all")
    public List<Salle> getAllSalles() {
        return salleRepository.findAll();
    }

    @GetMapping("/get/{id}")
    public Salle getSalleById(@PathVariable Long id) {
        try {
            Salle salle = salleRepository.findById(id).orElse(null);
            if (salle == null) {
                System.out.println("Salle non trouvée avec l'ID: " + id);
            }
            return salle;
        } catch (Exception e) {
            System.out.println("Erreur lors de la recherche de la salle: " + e.getMessage());
            return null;
        }
    }

    @PostMapping("/save")
    public Salle addSalle(@RequestBody Salle salle) {
        try {
            if (salleRepository.existsByNumeroSalle(salle.getNumeroSalle())) {
                System.out.println("Une salle avec ce numéro existe déjà");
                return null;
            }

            salle.setId(null);
            return salleRepository.save(salle);
        } catch (Exception e) {
            System.out.println("Erreur lors de l'ajout de la salle: " + e.getMessage());
            return null;
        }
    }

    @PutMapping("/update")
    public Salle updateSalle(@RequestBody Salle salle) {
        try {
            if (salle.getId() == null) {
                System.out.println("L'ID est requis pour la mise à jour");
                return null;
            }

            Salle existing = salleRepository.findById(salle.getId()).orElse(null);
            if (existing == null) {
                System.out.println("Salle non trouvée avec l'ID: " + salle.getId());
                return null;
            }

            if (!existing.getNumeroSalle().equals(salle.getNumeroSalle()) &&
                    salleRepository.existsByNumeroSalle(salle.getNumeroSalle())) {
                System.out.println("Une salle avec ce numéro existe déjà");
                return null;
            }

            existing.setNumeroSalle(salle.getNumeroSalle());
            existing.setCapacite(salle.getCapacite());
            existing.setEquipements(salle.getEquipements());
            existing.setBatiment(salle.getBatiment());

            return salleRepository.save(existing);
        } catch (Exception e) {
            System.out.println("Erreur lors de la mise à jour de la salle: " + e.getMessage());
            return null;
        }
    }

    @DeleteMapping("/{id}")
    public void deleteSalle(@PathVariable Long id) {
        try {
            if (!salleRepository.existsById(id)) {
                System.out.println("Salle non trouvée avec l'ID: " + id);
                return;
            }
            salleRepository.deleteById(id);
            System.out.println("Salle supprimée avec succès");
        } catch (Exception e) {
            System.out.println("Erreur lors de la suppression de la salle: " + e.getMessage());
        }
    }

    @GetMapping("/numero/{numeroSalle}")
    public Salle getSalleByNumero(@PathVariable String numeroSalle) {
        try {
            Salle salle = salleRepository.findByNumeroSalle(numeroSalle);
            if (salle == null) {
                System.out.println("Salle non trouvée avec le numéro: " + numeroSalle);
            }
            return salle;
        } catch (Exception e) {
            System.out.println("Erreur lors de la recherche par numéro: " + e.getMessage());
            return null;
        }
    }
}