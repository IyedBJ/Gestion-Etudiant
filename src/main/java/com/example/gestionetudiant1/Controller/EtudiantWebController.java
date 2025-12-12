package com.example.gestionetudiant1.Controller;

import com.example.gestionetudiant1.Entity.Etudiant;
import com.example.gestionetudiant1.Repository.EtudiantRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/web/etudiants")
public class EtudiantWebController {

    private final EtudiantRepository etudiantRepository;

    public EtudiantWebController(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }

    @GetMapping
    public String listeEtudiants(Model model) {
        List<Etudiant> etudiants = etudiantRepository.findAll();
        model.addAttribute("etudiants", etudiants);
        return "etudiants/liste";
    }

    @GetMapping("/nouveau")
    public String formulaireCreation(Model model) {
        model.addAttribute("etudiant", new Etudiant());
        return "etudiants/formulaire";
    }

    @PostMapping("/creer")
    public String creerEtudiant(@Valid @ModelAttribute Etudiant etudiant,
                                BindingResult result,
                                RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "etudiants/formulaire";
        }

        if (etudiantRepository.existsByEmail(etudiant.getEmail())) {
            result.rejectValue("email", "error.email", "Cet email existe déjà");
            return "etudiants/formulaire";
        }

        etudiant.setId(null);
        etudiantRepository.save(etudiant);

        redirectAttributes.addFlashAttribute("success", "Étudiant créé avec succès !");
        return "redirect:/web/etudiants";
    }

    @GetMapping("/{id}")
    public String detailEtudiant(@PathVariable Long id, Model model) {
        Etudiant etudiant = etudiantRepository.findById(id).orElse(null);
        if (etudiant == null) {
            return "redirect:/web/etudiants";
        }
        model.addAttribute("etudiant", etudiant);
        return "etudiants/detail";
    }

    @GetMapping("/modifier/{id}")
    public String formulaireModification(@PathVariable Long id, Model model) {
        Etudiant etudiant = etudiantRepository.findById(id).orElse(null);
        if (etudiant == null) {
            return "redirect:/web/etudiants";
        }
        model.addAttribute("etudiant", etudiant);
        return "etudiants/formulaire";
    }

    @PostMapping("/modifier/{id}")
    public String modifierEtudiant(@PathVariable Long id,
                                   @Valid @ModelAttribute Etudiant etudiant,
                                   BindingResult result,
                                   RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "etudiants/formulaire";
        }

        etudiant.setId(id);
        etudiantRepository.save(etudiant);

        redirectAttributes.addFlashAttribute("success", "Étudiant modifié avec succès !");
        return "redirect:/web/etudiants";
    }

    @PostMapping("/supprimer/{id}")
    public String supprimerEtudiant(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (etudiantRepository.existsById(id)) {
            etudiantRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Étudiant supprimé avec succès !");
        } else {
            redirectAttributes.addFlashAttribute("error", "Étudiant non trouvé !");
        }
        return "redirect:/web/etudiants";
    }
}