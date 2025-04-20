enum TypeTache {
    BASIC(5, 5), // Pour Basic : score pour la première tâche en mode Basic
    PROFESSIONNEL(18, 18), // Pour Professionnel
    MEDIUM(18, 0);

    private final int points;
    private final int pointsSequence;

    TypeTache(int points, int pointsSequence) {
        this.points = points;
        this.pointsSequence = pointsSequence;
    }

    public int getPoints() {
        return points;
    }

    public int getPointsSequence() {
        return pointsSequence;
    }
}

package com.example.projet3.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

@Entity
public class Tache {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    @Enumerated(EnumType.STRING)
    private TypeTache type;

    @Enumerated(EnumType.STRING)
    private EtatTache etat;

    private String description;

    // Relation Many‑to‑Many vers Membre
    @ManyToMany
    @JoinTable(name = "tache_membre", joinColumns = @JoinColumn(name = "tache_id"), inverseJoinColumns = @JoinColumn(name = "membre_id"))
    private List<Membre> membres = new ArrayList<>();

    private int dureeEstimee;

    @ManyToOne
    @JoinColumn(name = "organisation_id")
    private Organisation organisation;

    @ManyToMany(fetch = FetchType.EAGER, cascade = {
            CascadeType.PERSIST,
            CascadeType.MERGE })

    @JoinTable(name = "tache_outil", joinColumns = @JoinColumn(name = "tache_id"), inverseJoinColumns = @JoinColumn(name = "outil_id"))
    private List<Outil> outils = new ArrayList<>();

    // Constructeurs, getters et setters

    public Tache(String nom, TypeTache type, String description, int dureeEstimee, Organisation organisation) {
        this.nom = nom;
        this.type = type;
        this.description = description;
        this.dureeEstimee = dureeEstimee;
        this.organisation = organisation;
    }

    // Getters et Setters
    public void setOutils(List<Outil> outils) {
        this.outils = outils;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Tache tache = (Tache) o;
        return id.equals(tache.id);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setType(TypeTache type) {
        this.type = type;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDureeEstimee(int dureeEstimee) {
        this.dureeEstimee = dureeEstimee;
    }

    public void setOrganisation(Organisation organisation) {
        this.organisation = organisation;
    }

    public String getNom() {
        return nom;
    }

    public TypeTache getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public int getDureeEstimee() {
        return dureeEstimee;
    }

    public Organisation getOrganisation() {
        return organisation;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public Tache() {
    }

    @Override
    public String toString() {
        return "Tache [id=" + id + ", nom=" + nom + ", type=" + type + ", description=" + description
                + ", dureeEstimee=" + dureeEstimee + ", organisation=" + organisation + "]";
    }

    public List<Outil> getOutils() {
        return outils;
    }

    public EtatTache getEtat() {
        return etat;
    }

    public void setEtat(EtatTache etat) {
        this.etat = etat;
    }

    public void removeOutil(Outil outil) {
        outils.remove(outil);
        outil.getTaches().remove(this);
    }

    public void addOutil(Outil outil) {
        outils.add(outil);
        outil.getTaches().add(this);
    }

    public List<Membre> getMembres() {
        return membres;
    }

    public void setMembres(List<Membre> membres) {
        this.membres = membres;
    }

}
