import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Tache  {
    private int id;
    private String nom;
    private String description;
    private LocalDateTime date;
    private String etat; // "Planned", "In Progress", "Done"
    private TypeTache type;
    private String duree;
    private Optional<String> commentaire; // champ optionel peut etre vide
    private int IdOrganisation;
    private List<Outils> outils;
    private List<Rapport_Taches> rapports;

    public Tache(int id, String nom, TypeTache type, String description, int idOrganisation, String date) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.duree = date;
        this.etat = "Planned"; // l'etat initial d'une tache est Planned
        this.IdOrganisation = idOrganisation;
        this.type = type;
        this.date = LocalDateTime.now();
        this.commentaire = Optional.empty(); // champ vide par default
        this.outils = new ArrayList<>();
        rapports = new ArrayList<>();
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setType(TypeTache type) {
        this.type = type;
    }

    public void ajouterRapport(List<Rapport_Taches> rapport) {
        this.rapports.addAll(rapport);
    }

    public void setDuree(String dateEstime) {
        this.duree = dateEstime;
    }

    public String getDuree() {
        return duree;
    }

    public int getIdOrganisation() {
        return IdOrganisation;
    }

    // Getter pour le type de tâche
    public TypeTache getType() {
        return type;
    }

    // Calculer le score basé sur le type de tâche
    public int getScore() {
        return type.getPoints();
    }

    // Getter et Setter
    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getEtat() {
        return etat;
    }

    public String getNom() {
        return nom;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public int getOrganisation() {
        return IdOrganisation;
    }

    public LocalDateTime gDate() {
        return date;
    }

    public int getPoints() {
        return type.getPoints();
    }

    public Optional<String> getCommentaire() {
        return commentaire;

    }

    public String etatTache() {
        String etat = null;
        for (Rapport_Taches rapport : rapports) {
            if (this.getId() == rapport.getIdTache()) {
                etat = rapport.getEtat();

            }
        }
        return etat;

    }

    // Méthode pour commencer la tâche (changer l'état à "In Progress")
    public void startTache() {
        if (this.etat.equals("Planned")) {
            this.etat = "In Progress";
            System.out.println("La tâche est commencé.");
        } else {
            System.out.println("La tâche ne peut pas être Commencé");
        }
    }

    // Méthode pour terminer la tâche (changer l'état à "Done")
    public void doneTache() {
        if (this.etat.equals("In Progress")) {
            this.etat = "Done";
            System.out.println("La tâche est terminée.");
        } else {
            System.out.println("La tâche ne peut pas être terminée car elle n'est pas commencé.");
        }
    }

    // Ajouter un outil à la tâche après l'avoir emprunté
    public void ajouterOutil(Outils outil) {
        if (!outils.contains(outil)) {
            outils.add(outil);
            System.out.println("L'outil '" + outil.getNom() + "' a été ajouté à la tâche '" + description + "'.");
        } else {
            System.out.println("L'outil '" + outil.getNom() + "' doit être emprunté avant d'être ajouté à la tâche.");
        }
    }

    // Méthode pour afficher les outils utilisés dans la tâche
    public void afficherOutils(List<Outils> outils, Tache tache) {
        if (outils.isEmpty()) {
            System.out.println("Aucun outil utilisé dans la tâche " + id);
        } else {
            System.out.println("Le(s) outil(s) utilisés dans la tâche " + tache + " sont: ");
            for (Outils outil : outils) {
                System.out.println(outil.getNom());
            }
        }
    }

    // Méthode pour récupérer les outils associés à une tâche donnée
    public List<Outils> getOutilsTache(List<OutilAssigne> outilsAssignes, List<Outils> outils, int idTache) {
        List<Outils> outilsAssocies = new ArrayList<>();

        // Trouver les outils assignés à la tâche
        for (OutilAssigne outilAssigne : outilsAssignes) {
            if (outilAssigne.getIdTache() == idTache) {
                for (Outils outil : outils) {
                    if (outil.getId() == outilAssigne.getIdOutil()) {
                        outilsAssocies.add(outil);
                    }
                }
            }
        }

        return outilsAssocies;
    }

    // recuperer les rapports d'une tache
    public List<Rapport_Taches> getRapports(List<Rapport_Taches> rapports, int idTache) {
        List<Rapport_Taches> rapportTache = new ArrayList<>();

        for (Rapport_Taches rapport : rapports) {
            if (rapport.getIdTache() == idTache) {
                rapportTache.add(rapport);
            }
        }
        return rapportTache;
    }

    public void affichInfodTache() {
        System.out.println(
                "Tache{id:" + id + " , nom: " + nom + " description:" + description + ", type:" + type + ", date:"
                        + date + " , commentaire: "
                        + (commentaire.isPresent() ? commentaire.get() : "Aucun commentaire") + "}");
    }

    // pour comaprer deux tache ,2 outils avec le meme id sont equals
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Tache tache = (Tache) obj;
        return id == tache.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    // Afficher détails de la tâche
    @Override
    public String toString() {
        return "Tache{id:" + id + " , nom: " + nom + ",  description= " + description + ", type:" + type + ", dureé:"
                + duree + " , etat: " + etatTache() + "}";
    }
}
