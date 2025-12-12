package com.example.gestionetudiant1.Controller;

import com.example.gestionetudiant1.Entity.Cours;
import com.example.gestionetudiant1.Entity.Etudiant;
import com.example.gestionetudiant1.Entity.Professeur;
import com.example.gestionetudiant1.Entity.Salle;
import com.example.gestionetudiant1.Repository.CoursRepository;
import com.example.gestionetudiant1.Repository.EtudiantRepository;
import com.example.gestionetudiant1.Repository.ProfesseurRepository;
import com.example.gestionetudiant1.Repository.SalleRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/web/cours")
public class CoursWebController {

    private final CoursRepository coursRepository;
    private final ProfesseurRepository professeurRepository;
    private final SalleRepository salleRepository;
    private final EtudiantRepository etudiantRepository;

    public CoursWebController(CoursRepository coursRepository,
                              ProfesseurRepository professeurRepository,
                              SalleRepository salleRepository,
                              EtudiantRepository etudiantRepository) {
        this.coursRepository = coursRepository;
        this.professeurRepository = professeurRepository;
        this.salleRepository = salleRepository;
        this.etudiantRepository = etudiantRepository;
    }

    @GetMapping
    public String listeCours(Model model) {
        List<Cours> cours = coursRepository.findAll();
        model.addAttribute("cours", cours);
        return "cours/liste";
    }

    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("cours", new Cours());


        List<Professeur> professeurs = professeurRepository.findAll();
        List<Salle> salles = salleRepository.findAll();
        List<Etudiant> etudiants = etudiantRepository.findAll();

        model.addAttribute("professeurs", professeurs);
        model.addAttribute("salles", salles);
        model.addAttribute("etudiants", etudiants);

        return "cours/formulaire";
    }

    @PostMapping("/creer")
    public String creerCours(@ModelAttribute Cours cours,
                             @RequestParam(required = false) Long professeurId,
                             @RequestParam(required = false) Long salleId) {

        if (professeurId != null) {
            Professeur professeur = professeurRepository.findById(professeurId).orElse(null);
            cours.setProfesseur(professeur);
        }

        if (salleId != null) {
            Salle salle = salleRepository.findById(salleId).orElse(null);
            cours.setSalle(salle);
        }

        cours.setId(null);
        coursRepository.save(cours);
        return "redirect:/web/cours";
    }

    @GetMapping("/{id}")
    public String detailCours(@PathVariable Long id, Model model) {
        Cours cours = coursRepository.findById(id).orElse(null);
        if (cours == null) {
            return "redirect:/web/cours";
        }
        model.addAttribute("cours", cours);
        return "cours/detail";
    }

    @PostMapping("/supprimer/{id}")
    public String supprimerCours(@PathVariable Long id) {
        if (coursRepository.existsById(id)) {
            coursRepository.deleteById(id);
        }
        return "redirect:/web/cours";
    }
}