import java.util.List;

class TacheFeuille extends TacheComponent {

    protected int basicScore, proScore;

    public TacheFeuille(int id, String nom, TypeTache type, String description, int idOrganisation, String date) {
        super(id, nom, type, description, idOrganisation, date);
    }

    public TacheFeuille(int id, String nom, int score) {
        super(id, nom, score);
    }

    public TacheFeuille(int id, String nom, int score, TypeTache type) {
        super(id, nom, score);
        this.type = type;
    }

    public TacheFeuille(int id, String nom) {
        super(id, nom);
    }

    @Override
    public void setEtat(EtatTache etat) {
        this.etat = etat;
    }

    @Override
    public int getScore() {
        return type.getPoints();
    }

    @Override
    public double getAvancement() {
        return switch (etat) {
            case DONE -> 100;
            case IN_PROGRESS -> 50;
            default -> 0;
        };
    }

    @Override
    public List<TacheComponent> getSousTaches() {
        return null; // Pas de sous-tâches pour une feuille
    }

    @Override
    public void afficher() {
        System.out.println("TacheFeuille { id=" + this.getId() +
                ", nom='" + this.getNom() + '\'' +
                /**
                 * ", description='" + this.getDescription() + '\'' +
                 * ", etat='" + this.getEtat() + '\'' +
                 * ", type=" + this.getType() +
                 * ", durée='" + this.getDuree() + '\'' +
                 * ", avancement=" + getAvancement() + "%" +
                 * ", score=" + getScore() +
                 */
                " }");
    }

    @Override
    public void refreshEtat() {
        // Pas de sous-tâches pour une feuille.

    }

    @Override
    public void changerEtat(EtatTache nouvelEtat) {
        this.etat = nouvelEtat;
        System.out.println("État de la tâche '" + getNom() + "' changé à : " + nouvelEtat);
    }
}
