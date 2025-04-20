
import java.util.List;

public abstract class Utilisateur {

    private String nom;
    private String prenom;
    private int id;
    private String dateAdhesion;
    private String type; // ADMIN ,employe ou benevole
    private int idOrganisation;

    // constructeur
    public Utilisateur(int id, String nom, String prenom, String type, int IdOrganisation, String date) {
        this.id = id;
        this.nom = nom;
        this.type = type;
        this.dateAdhesion = date;
        this.prenom = prenom;

        this.idOrganisation = IdOrganisation;
    }

    // getters et setters
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getIdOrganisation() {
        return idOrganisation;
    }

    public String getDateAdhesion() {
        return dateAdhesion;
    }

    public String getType() {
        return type;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDateAdhesion(String dateAdhesion) {
        this.dateAdhesion = dateAdhesion;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setIdOrganisation(int idOrganisation) {
        this.idOrganisation = idOrganisation;
    }

    /**
     * liste des methodes commun pour tous les utilisateurs(admin, employes et
     * benevoles)
     */

    /** Méthode pour afficher les outils disponibles */
    public void afficherOutilsDisponibles(List<Outils> outils) {
        for (Outils outil : outils) {
            if (outil.getDisponibilite().equals("Disponible")) {
                System.out.println("Outils disponible: " + outil);
            }
        }
    }

    // disponiblité apres plusieurs uitlisations
    public void afficherdisponibilité(List<Outils> outils) {
        for (Outils outil : outils) {
            if (outil.getDisponibilite().equals("Disponible")) {
                System.out.println("Outils disponible: " + outil);

            } else {
                System.out.println(outil);
            }
        }
    }

    @Override
    public String toString() {
        return "Utilisateur [nom=" + nom + ", prenom=" + prenom + ", id=" + id + ", dateAdhesion=" + dateAdhesion
                + ", type=" + type + ", idOrganisation=" + idOrganisation + "]";
    }

    public abstract void afficherMenu();

    public abstract void voirAvancement(TacheComponent tache);

    public abstract void consulterEtat(TacheComponent tache);

    public abstract void ajouterSousTache(TacheComposite parent, TacheComponent sousTache);

}