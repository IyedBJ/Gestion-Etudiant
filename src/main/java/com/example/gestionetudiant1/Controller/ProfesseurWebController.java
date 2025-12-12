package com.example.gestionetudiant1.Controller;

import com.example.gestionetudiant1.Entity.Professeur;
import com.example.gestionetudiant1.Repository.ProfesseurRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/web/professeurs")
public class ProfesseurWebController {

    private final ProfesseurRepository professeurRepository;

    public ProfesseurWebController(ProfesseurRepository professeurRepository) {
        this.professeurRepository = professeurRepository;
    }

    @GetMapping
    public String listeProfesseurs(Model model) {
        List<Professeur> professeurs = professeurRepository.findAll();
        model.addAttribute("professeurs", professeurs);
        return "professeurs/liste";
    }

    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("professeur", new Professeur());
        return "professeurs/formulaire";
    }

    @PostMapping("/creer")
    public String creerProfesseur(@ModelAttribute Professeur professeur) {
        professeur.setId(null);
        professeurRepository.save(professeur);
        return "redirect:/web/professeurs";
    }

    @GetMapping("/{id}")
    public String detailProfesseur(@PathVariable Long id, Model model) {
        Professeur professeur = professeurRepository.findById(id).orElse(null);
        if (professeur == null) {
            return "redirect:/web/professeurs";
        }
        model.addAttribute("professeur", professeur);
        return "professeurs/detail";
    }

    @GetMapping("/modifier/{id}")
    public String formulaireModification(@PathVariable Long id, Model model) {
        Professeur professeur = professeurRepository.findById(id).orElse(null);
        if (professeur == null) {
            return "redirect:/web/professeurs";
        }
        model.addAttribute("professeur", professeur);
        return "professeurs/formulaire";
    }

    @PostMapping("/modifier/{id}")
    public String modifierProfesseur(@PathVariable Long id, @ModelAttribute Professeur professeur) {
        professeur.setId(id);
        professeurRepository.save(professeur);
        return "redirect:/web/professeurs";
    }

    @PostMapping("/supprimer/{id}")
    public String supprimerProfesseur(@PathVariable Long id) {
        if (professeurRepository.existsById(id)) {
            professeurRepository.deleteById(id);
        }
        return "redirect:/web/professeurs";
    }
}