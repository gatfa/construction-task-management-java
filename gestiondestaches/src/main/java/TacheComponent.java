import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

abstract class TacheComponent {
    protected int id;
    protected String nom;
    protected String description;
    protected LocalDateTime date;
    protected EtatTache etat; // "Planned", "In Progress", "Done"
    protected TypeTache type;
    protected int score;

    protected boolean professionnel = false; // un boolean true = professionnel sion basic
    protected String duree;
    protected Optional<String> commentaire; // champ optionel peut etre vide
    protected int IdOrganisation;
    protected List<Outils> outils = new ArrayList<>();
    protected List<Rapport_Taches> rapports = new ArrayList<>();
    protected Membre createur;
    protected TacheComponent parent;

    // Pour la gestion de la séquence (si c'est une tâche principale)
    protected List<TacheComponent> parentSequence; // -1 si tâche ordinaire

    public TacheComponent(int id, String nom, TypeTache type, String description, int idOrganisation, String date) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.duree = date;
        this.etat = EtatTache.valueOf("PLANNED"); // l'etat initial d'une tache est Planned
        this.IdOrganisation = idOrganisation;
        this.type = type;
        this.date = LocalDateTime.now();
        this.commentaire = Optional.empty(); // champ vide par default

    }

    public TacheComponent(int id, String nom, String description, TypeTache type) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.type = type;
    }

    public TacheComponent(int id, String nom) {
        this.id = id;
        this.nom = nom;

    }

    public TacheComponent(int id, String nom, int score) {
        this.id = id;
        this.nom = nom;
        this.score = score;
        this.etat = EtatTache.PLANNED;
    }

    public TacheComponent() {
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public void setType(TypeTache type) {
        this.type = type;
    }

    public void setDuree(String duree) {
        this.duree = duree;
    }

    public void setCommentaire(Optional<String> commentaire) {
        this.commentaire = commentaire;
    }

    public void setIdOrganisation(int idOrganisation) {
        IdOrganisation = idOrganisation;
    }

    public void setOutils(List<Outils> outils) {
        this.outils = outils;
    }

    public void setRapports(List<Rapport_Taches> rapports) {
        this.rapports = rapports;
    }

    public List<TacheComponent> getParentSequence() {
        return this.parentSequence;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public EtatTache getEtat() {
        return etat;
    }

    public TypeTache getType() {
        return type;
    }

    public String getDuree() {
        return duree;
    }

    public Optional<String> getCommentaire() {
        return commentaire;
    }

    public int getIdOrganisation() {
        return IdOrganisation;
    }

    public List<Outils> getOutils() {
        return outils;
    }

    public List<Rapport_Taches> getRapports() {
        return rapports;
    }

    public void setParentSequence(List<TacheComponent> sequence) {
        this.parentSequence = sequence;
    }

    public void setCreateur(Membre membre) {
        this.createur = membre;
    }

    public Membre getCreateur() {
        return createur;
    }

    // Gestion composite : par défaut, on lève des exceptions pour la feuille.
    public void add(TacheComponent t) {
        throw new UnsupportedOperationException("add() n'est pas supporté par ce composant.");
    }

    public void remove(TacheComponent t) {
        throw new UnsupportedOperationException("remove() n'est pas supporté par ce composant.");
    }

    public TacheComponent getChild(int index) {
        throw new UnsupportedOperationException("getChild() n'est pas supporté par ce composant.");
    }

    /**
     * Méthode pour démarrer la tâche.
     */
    public void startTache() {
        if (etat.equals(EtatTache.PLANNED)) {
            etat = EtatTache.IN_PROGRESS;
            System.out.println("La tâche '" + nom + "' a été démarrée.");
        } else {
            System.out.println("La tâche '" + nom + "' ne peut être démarrée car son état est: " + etat);
        }
    }

    public void ajouterRapport(List<Rapport_Taches> rapport) {
        this.rapports.addAll(rapport);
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
    public void afficherOutils(List<Outils> outils, TacheComponent tache) {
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
        TacheComponent tache = (TacheComponent) obj;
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
                + duree + " , etat: " + getEtat() + "}";
    }

    public void setEtat(EtatTache nouveau) {
        this.etat = nouveau;
    }

    public void setProfessionnel(boolean professionnel) {
        this.professionnel = professionnel;
    }

    public void setParent(TacheComponent parent) {
        this.parent = parent;
    }

    public boolean isProfessionnel() {
        return professionnel;
    }

    public TacheComponent getParent() {
        return parent;
    }
    /*
     * private void metAJourEtatSelonEnfants() {
     * if (!enfants.isEmpty()
     * && enfants.stream().allMatch(c -> c.etat == EtatTache.DONE)) {
     * this.etat = EtatTache.DONE;
     * if (parent != null) {
     * parent.metAJourEtatSelonEnfants();
     * }
     * }
     * }
     */

    public abstract int getScore();

    public abstract List<TacheComponent> getSousTaches();

    public abstract double getAvancement();

    public abstract void refreshEtat();

    public abstract void afficher();

    protected void doneSubTaches() {
        // A surcharger dans TacheComposite.
    }

    public void afficherTaches(TacheComponent tache, String prefixe) {
        System.out.println(prefixe + "- " + tache.getId() + " , " + tache.getNom() + " | État : " + tache.getEtat()
                + " | Avancement : " + String.format("%.2f", tache.getAvancement()) + "%"
                + " | Score : " + tache.getScore());

        if (tache instanceof TacheComposite composite) {
            for (TacheComponent enfant : composite.getSousTaches()) {
                afficherTaches(enfant, prefixe + "   ");
            }
        }
    }

    public TacheComponent rechercherTacheParId(TacheComponent tache, int id) {
        if (tache.getId() == id) {
            return tache;
        }
        if (tache instanceof TacheComposite composite) {
            for (TacheComponent enfant : composite.getSousTaches()) {
                TacheComponent result = rechercherTacheParId(enfant, id);
                if (result != null)
                    return result;
            }
        }
        return null;
    }

    protected abstract void changerEtat(EtatTache done);

}