import java.util.ArrayList;
import java.util.List;

public class Projet {
    private String nom;
    private List<TacheComponent> tachesPrincipales;

    public Projet(String nom) {
        this.nom = nom;
        this.tachesPrincipales = new ArrayList<>();
    }

    public void ajouterTachePrincipale(TacheComponent tache) {
        tachesPrincipales.add(tache);
    }

    public double getAvancement() {
        if (tachesPrincipales.isEmpty())
            return 0.0;
        double total = 0.0;
        for (TacheComponent t : tachesPrincipales) {
            total += t.getAvancement();
        }
        return total / tachesPrincipales.size();
    }

    public EtatTache getEtatGlobal() {
        boolean toutesDone = true;
        boolean enCours = false;

        for (TacheComponent t : tachesPrincipales) {
            EtatTache etat = t.getEtat();
            if (etat != EtatTache.DONE)
                toutesDone = false;
            if (etat == EtatTache.IN_PROGRESS)
                enCours = true;
        }

        if (toutesDone)
            return EtatTache.DONE;
        if (enCours)
            return EtatTache.IN_PROGRESS;
        return EtatTache.PLANNED;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setTachesPrincipales(List<TacheComponent> tachesPrincipales) {
        this.tachesPrincipales = tachesPrincipales;
    }

    public String getNom() {
        return nom;
    }

    public List<TacheComponent> getTachesPrincipales() {
        return tachesPrincipales;
    }

    public void afficher() {
        System.out.println("Projet: " + nom);
        for (TacheComponent t : tachesPrincipales) {
            t.afficher();
        }
        System.out.println("État global: " + getEtatGlobal() + " - Avancement: " + getAvancement() + "%");
    }
}
