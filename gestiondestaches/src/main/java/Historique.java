
import java.time.LocalDateTime;

public class Historique {
    private Utilisateur utilisateur;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;

    public Historique(Utilisateur utilisateur, LocalDateTime dateDebut) {
        this.utilisateur = utilisateur;
        this.dateDebut = dateDebut;
        this.dateFin = null;
    }

    // getters
    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    // pour retourner le nom de l'utilisteur
    @Override
    public String toString() {
        return utilisateur.getNom();
    }

    public LocalDateTime getdateDebut() {
        return dateDebut;
    }

    public LocalDateTime getDateFin() {
        return dateFin;
    }

    // modifier datefin
    public void liberer(LocalDateTime dateFin) {
        this.dateFin = dateFin;
    }

    public String afficherHistorique() {
        return utilisateur.getNom() + "(ID : " + utilisateur.getId() + "): Occupé le: " + dateDebut.toLocalDate()
                + " à "
                + dateDebut.toLocalTime() + ", retourner le: "
                + (dateFin == null ? "En cours" : dateFin.toLocalDate() + " à " + dateFin.toLocalTime());// si l'outil
                                                                                                         // est
                                                                                                         // encore
                                                                                                         // occupé,
                                                                                                         // date fin est
                                                                                                         // null
    }
}
