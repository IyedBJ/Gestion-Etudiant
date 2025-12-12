package com.example.gestionetudiant1.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "salles")
public class Salle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_salle", unique = true, nullable = false)
    private String numeroSalle;

    @Column(name = "capacite")
    private Integer capacite;

    @Column(name = "equipements")
    private String equipements;

    @Column(name = "batiment")
    private String batiment;

    @OneToMany(mappedBy = "salle", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Cours> cours = new ArrayList<>();


    public Salle() {}

    public Salle(Long id, String numeroSalle, Integer capacite, String equipements, String batiment) {
        this.id = id;
        this.numeroSalle = numeroSalle;
        this.capacite = capacite;
        this.equipements = equipements;
        this.batiment = batiment;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNumeroSalle() { return numeroSalle; }
    public void setNumeroSalle(String numeroSalle) { this.numeroSalle = numeroSalle; }

    public Integer getCapacite() { return capacite; }
    public void setCapacite(Integer capacite) { this.capacite = capacite; }

    public String getEquipements() { return equipements; }
    public void setEquipements(String equipements) { this.equipements = equipements; }

    public String getBatiment() { return batiment; }
    public void setBatiment(String batiment) { this.batiment = batiment; }

    public List<Cours> getCours() { return cours; }
    public void setCours(List<Cours> cours) { this.cours = cours; }
}