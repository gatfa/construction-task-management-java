
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Outils {
    private int id;
    private String nom;
    private String type;
    private boolean estdisponible;
    protected int idOrganisation;
    private List<Historique> historiques;
    private String dateAchat;
    private int nombreutilasation;
    private String disponibilite;

    // constricteur

    public Outils(int id, String nom, String type, int idOrganisation) {
        this.id = id;
        this.nom = nom;
        this.type = type;
        this.idOrganisation = idOrganisation;
        this.nombreutilasation = 0;
        this.estdisponible = true;
        this.historiques = new ArrayList<>();
    }

    public Outils(int id, String nom, String type, int idOrganisation, String disponibilité, String date, int nbr) {
        this.id = id;
        this.nom = nom;
        this.type = type;
        this.idOrganisation = idOrganisation;
        this.disponibilite = disponibilité;
        this.dateAchat = date;
        this.nombreutilasation = nbr;
    }

    // getters
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    // verifier disponibilite d'un outil
    public String getDisponibilite() {
        return disponibilite;
    }

    // returm la liste d'historique d'outil

    public String getType() {
        return type;
    }

    public boolean isEstdisponible() {
        return estdisponible;
    }

    public int getIdOrganisation() {
        return idOrganisation;
    }

    public List<Historique> getHistoriques() {
        return historiques;
    }

    public String getDateAchat() {
        return dateAchat;
    }

    public int getNombreutilasation() {
        return nombreutilasation;
    }

    public List<Historique> getHistoriquesOutils() {
        return historiques;
    }
    // emprunter un outil et mettre a jour l'historique

    public void occupation(Membre membre) {
        if (this.estdisponible) {

            // Création d'un nouvel historique
            Historique historique = new Historique(membre, LocalDateTime.now());
            this.estdisponible = false;
            // ajouter le nouveau historique dans la liste des historiques d.outil
            this.historiques.add(historique);
        }

        else {
            System.out.println("L'outil " + nom + " est occupé.");
        }
    }

    // retourner un outil et mettre a jour l'historique

    public void liberation(Membre membre) {
        if (!this.estdisponible) {
            for (Historique historique : historiques) {
                // verifier que l'utilisateur a deja occupé l'outil et met à jour la date de fin
                // avec la date et l'heure actuelles
                if (historique.getUtilisateur().equals(membre) && historique.getDateFin() == null) {
                    historique.liberer(LocalDateTime.now());
                    this.estdisponible = true;
                    break;
                } else {
                    System.out.println("L'outil " + nom + " n'était pas occupé.");
                }
            }
        }

    }

    public void afficherHistoriques() {
        for (Historique historique : historiques) {

            System.out.println("Historique de l'ouitl (ID :" + this.getId() + "):\n");
            System.out.println(historique.afficherHistorique());
        }
    }

    // pour comaprer deux outils ,2 outils avec le meme id sont equals
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Outils outil = (Outils) obj;
        return id == outil.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    public void afficherInfos() {
        System.out.println("Outil{id='" + id + "', nom='" + nom + "', type=" + type + "}");
        ;

    }

    @Override
    public String toString() {
        return "outil{id:" + id + " , nom: " + nom + ",  organisation: " + idOrganisation + ", disponibilité:"
                + disponibilite + ", date d'achat:"
                + dateAchat + ", nombre d'utilisations: " + nombreutilasation + " , Type: " + type + "}";
    }

}
