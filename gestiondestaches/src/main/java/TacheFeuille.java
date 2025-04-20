import java.util.List;

class TacheFeuille extends TacheComponent {

    protected int basicScore, proScore;

    public TacheFeuille(int id, String nom, TypeTache type, String description, int idOrganisation, String date) {
        super(id, nom, type, description, idOrganisation, date);
    }

    public TacheFeuille(int id, String nom, int score) {
        super(id, nom, score);
    }

    public TacheFeuille(int id, String nom) {
        super(id, nom);
        this.basicScore = basicScore;
        this.proScore = proScore;
    }

    @Override
    public int getScore() {
        return professionnel ? proScore : basicScore;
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
    public void doneSubTaches() {
        System.out.println("la tache feuille n'a pas des sous taches");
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
    protected void changerEtat(EtatTache done) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'changerEtat'");
    }
}
