import java.util.ArrayList;
import java.util.List;

class TacheComposite extends TacheComponent {

    private List<TacheComponent> sousTaches = new ArrayList<>();

    public TacheComposite(int id, String nom, TypeTache type, String description, int idOrganisation, String date) {
        super(id, nom, type, description, idOrganisation, date);
    }

    public TacheComposite(int id, String nom, String description, TypeTache type) {
        super(id, nom, description, type);
    }

    public TacheComposite(int id, String nom, int score, TypeTache type) {
        super(id, nom, score);
        this.type = type;
    }

    public TacheComposite() {
        super();
    }

    public TacheComposite(int id, String nom) {
        super(id, nom);
    }

    public TacheComposite(int id, String nom, int score) {
        super(id, nom, score);
    }

    @Override
    public void add(TacheComponent t) {
        sousTaches.add(t);
    }

    @Override
    public void remove(TacheComponent t) {
        sousTaches.remove(t);

    }

    @Override
    public TacheComponent getChild(int index) {
        if (index >= 0 && index < sousTaches.size()) {
            return sousTaches.get(index);
        }
        throw new IndexOutOfBoundsException("Indice invalide pour getChild().");
    }

    @Override
    public int getScore() {

        if (sousTaches.isEmpty()) {
            return this.score;
        }
        return sousTaches.stream().mapToInt(TacheComponent::getScore).sum();
    }

    @Override
    public void setEtat(EtatTache etat) {
        this.etat = etat;
        if (etat == EtatTache.DONE) {
            for (TacheComponent t : sousTaches) {
                t.setEtat(EtatTache.DONE);
            }
        }
    }

    @Override
    public double getAvancement() {
        if (sousTaches.isEmpty()) {
            switch (etat) {
                case DONE:
                    return 100.0;
                case IN_PROGRESS:
                    return 50.0;
                default:
                    return 0.0;
            }
        }
        return sousTaches.stream()
                .mapToDouble(TacheComponent::getAvancement)
                .average()
                .orElse(0.0);
    }

    /**
     * @Override
     *           protected void doneSubTaches() {
     *           for (TacheComponent tache : sousTaches) {
     *           if (!tache.etat.equals(EtatTache.DONE)) {
     *           tache.doneTache();
     *           }
     *           }
     *           }
     */

    // Lorsqu'un utilisateur se connecte ou consulte l'état d'une tâche

    @Override
    public void refreshEtat() {
        for (TacheComponent tache : sousTaches) {
            tache.refreshEtat();
        }
        boolean toutesTerminees = true;
        for (TacheComponent tache : sousTaches) {
            if (!tache.etat.equals(EtatTache.DONE)) {
                toutesTerminees = false;
                break;
            }
        }
        if (toutesTerminees && !sousTaches.isEmpty()) {
            etat = EtatTache.DONE;
        }
    }

    public EtatTache getEtatGlobal() {
        boolean toutesDone = true;
        boolean enCours = false;

        for (TacheComponent t : sousTaches) {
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

    @Override
    public void afficher() {
        System.out.println("TacheComposite { id=" + id +
                ", nom='" + nom + '\'' +
                /**
                 * ", description='" + description + '\'' +
                 * ", etat='" + etat + '\'' +
                 * ", type=" + type +
                 * ", durée='" + duree + '\'' +
                 * ", avancement=" + getAvancement() + "%" +
                 * ", score total=" + getScore() +
                 */
                " }");
        System.out.println("   Sous-tâches de '" + nom + "':");
        for (TacheComponent enfant : sousTaches) {
            enfant.afficher();
        }
    }

    public List<TacheComponent> getSousTaches() {
        return sousTaches;
    }

    @Override
    public void changerEtat(EtatTache nouvelEtat) {
        this.etat = nouvelEtat;

        // Si DONE, marquer toutes sous-tâches DONE
        if (nouvelEtat == EtatTache.DONE) {
            for (TacheComponent t : sousTaches) {
                t.changerEtat(EtatTache.DONE);
            }

            // Activer tâche suivante si on est dans une séquence connue
            if (parentSequence != null) {
                activerTacheSuivante(parentSequence, this);
            }

        }
    }

    private void activerTacheSuivante(List<TacheComponent> sequence, TacheComponent current) {
        int index = sequence.indexOf(current);
        if (index != -1 && index + 1 < sequence.size()) {
            TacheComponent suivante = sequence.get(index + 1);
            if (suivante.getEtat() == EtatTache.PLANNED) {
                suivante.changerEtat(EtatTache.IN_PROGRESS);
                System.out.println("✅ Tâche suivante activée : " + suivante.getNom());
            }
        }
    }

}