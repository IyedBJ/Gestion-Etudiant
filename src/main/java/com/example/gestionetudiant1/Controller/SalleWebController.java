package com.example.gestionetudiant1.Controller;

import com.example.gestionetudiant1.Entity.Salle;
import com.example.gestionetudiant1.Repository.SalleRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/web/salles")
public class SalleWebController {

    private final SalleRepository salleRepository;

    public SalleWebController(SalleRepository salleRepository) {
        this.salleRepository = salleRepository;
    }

    @GetMapping
    public String listeSalles(Model model) {
        List<Salle> salles = salleRepository.findAll();
        model.addAttribute("salles", salles);
        return "salles/liste";
    }

    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("salle", new Salle());
        return "salles/formulaire";
    }

    @PostMapping("/creer")
    public String creerSalle(@ModelAttribute Salle salle) {
        salle.setId(null);
        salleRepository.save(salle);
        return "redirect:/web/salles";
    }

    @GetMapping("/{id}")
    public String detailSalle(@PathVariable Long id, Model model) {
        Salle salle = salleRepository.findById(id).orElse(null);
        if (salle == null) {
            return "redirect:/web/salles";
        }
        model.addAttribute("salle", salle);
        return "salles/detail";
    }

    @GetMapping("/modifier/{id}")
    public String formulaireModification(@PathVariable Long id, Model model) {
        Salle salle = salleRepository.findById(id).orElse(null);
        if (salle == null) {
            return "redirect:/web/salles";
        }
        model.addAttribute("salle", salle);
        return "salles/formulaire";
    }

    @PostMapping("/modifier/{id}")
    public String modifierSalle(@PathVariable Long id, @ModelAttribute Salle salle) {
        salle.setId(id);
        salleRepository.save(salle);
        return "redirect:/web/salles";
    }

    @PostMapping("/supprimer/{id}")
    public String supprimerSalle(@PathVariable Long id) {
        if (salleRepository.existsById(id)) {
            salleRepository.deleteById(id);
        }
        return "redirect:/web/salles";
    }
}