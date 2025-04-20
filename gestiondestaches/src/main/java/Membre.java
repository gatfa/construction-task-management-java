
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Membre extends Utilisateur {

    private Set<TacheComponent> taches;

    List<Evaluation_Taches> evaluations;

    // constricteur

    public Membre(int id, String name, String prenom, String type, int idOrganisation, String date) {
        super(id, name, prenom, type, idOrganisation, date);

        taches = new HashSet<>();
        evaluations = new ArrayList<>();
    }

    public Set<TacheComponent> geTaches() {
        return taches;
    }

    public void ajouterEvalutions(List<Evaluation_Taches> evaluation) {
        this.evaluations.addAll(evaluation);
    }

    public void ajouterTache(TacheComponent tache) {
        taches.add(tache);
    }

    // calculer et recuperer le score d'un membre
    public int scoreTotal() {
        int score = 0;
        for (Evaluation_Taches evaluation : evaluations) {
            if (this.getId() == evaluation.getIdMember()) {
                score += evaluation.getScore();
            }
        }

        return score;
    }

    /** methode pour emprunter un outil */

    public boolean emprunter(Outils outil) {
        if (outil.isEstdisponible()) {
            outil.occupation(this);

            System.out.println(this.getNom() + "(ID : " + this.getId() + ") occupe l'outil " + outil.getNom() + "(ID : "
                    + outil.getId() + ").");
            return true;
        } else {
            System.out.println("L'outil " + outil.getNom() + ", " + outil.getId() + " n'est pas disponible");
            return false;

        }
    }

    /** methode pour emprunter un outil */

    public void retourner(Outils outil) {
        if (!outil.isEstdisponible()) {
            outil.liberation(this);
            System.out.println(
                    this.getNom() + "(ID : " + this.getId() + ") libère l'outil " + outil.getNom() + "(ID : "
                            + outil.getId() + ").");
        } else {
            System.out.println("L'outil n'est pas occupé.");
        }
    }

    public void commencerTache(TacheComponent tache) {
        tache.startTache();

    }

    public void terminerTache(int idTache, List<Rapport_Taches> rapports) {

        for (Rapport_Taches rapport : rapports) {
            if (rapport.getIdTache() == idTache && rapport.getEtat() != "Done") {
                rapport.setEtat("Done");
                System.out.println("vous avez terminer la tache");
                return;
            } else if (rapport.getEtat().equals("Done")) {
                System.out.println("la tache est deja terminer");

            }
        }

        System.out.println("tache n'existe pas");
    }

    /** Ajouter un outil à une tâche (en s'assurant qu'il a été emprunté) */

    public void ajouterOutil(Outils outil, TacheComponent tache, List<Outils> outils, List<TacheComponent> taches,
            List<OutilAssigne> outilsTaches) {
        if (outils.contains(outil) && outil.getDisponibilite().equals("Disponible")) {
            outilsTaches.add(new OutilAssigne(tache.getId(), outil.getId()));
            tache.ajouterOutil(outil); // Ajouter l'outil à la tâche
            System.out.println(outilsTaches);
        }
    }

    /** Méthode pour voir la liste des tâches du membre */

    public List<TacheComponent> afficherTachesMembre(List<Evaluation_Taches> evaluaions, List<TacheComponent> taches) {

        List<TacheComponent> tachesMembre = new ArrayList<>();
        for (Evaluation_Taches evaluation : evaluaions) {
            if (this.getId() == evaluation.getIdMember()) {
                int idTache = evaluation.getIdTache();

                TacheComponent tache = Organisation.getTache(idTache, taches);
                tachesMembre.add(tache);

            }
        }
        System.out.println(tachesMembre);
        return tachesMembre;

    }

    /** Retourner le nombre de tâches effectuées (tâches dont l'état est "Done") */

    public int nombreTachesEffectuees() {
        int count = 0;
        for (TacheComponent tache : taches) {
            if (tache.getEtat().equals(EtatTache.DONE)) { /** Vérifier si la tâche est terminée */
                count++;
            }
        }
        return count;
    }

    /** éthode pour ajouter un commentaire à une tâche spécifique */

    public void ajouterCommentATache(int idTache, String comment, List<Rapport_Taches> rapports) {
        Boolean trouver = false;
        for (Rapport_Taches rapport : rapports) {

            if (rapport.getIdTache() == idTache) {
                rapport.ajouterComment(comment);
                System.out.println("vous avez ajouter un commentaire, " + rapport);
                trouver = true;
                break;
            }
        }

        if (trouver = false) {
            System.out.println("Tâche n'est pas trouver trouvée.");
        }
    }

    /** Méthode pour chercher une tache par son id */

    public TacheComponent chercherTacheParId(int id, List<TacheComponent> taches) {
        for (TacheComponent tache : taches) {
            if (id == tache.getId()) {
                return tache;
            }
        }
        return null;
    }

    /** Méthode pour chercher un outil par son id */

    public Outils chercherOutil(int idOutil, List<Outils> outils) {
        for (Outils outil : outils) {
            if (idOutil == outil.getId()) {
                return outil;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Membre{id: " + this.getId() + ", nom:" + this.getNom() + " , id Organisation: "
                + this.getIdOrganisation() + "  sore: " + scoreTotal() + "}";
    }

    /** Afficher les informations d'un membre(emplyé ou bénevole) */

    public void afficherInfos() {
        System.out.println("Membre{id: " + this.getId() + "', nom: " + this.getNom() + ", id Organisation: "
                + this.getIdOrganisation() + "dateAdhesion: " + this.getDateAdhesion() + ", type=" + this.getType()
                + "  sore: " + scoreTotal() + "}");

    }

    @Override
    public void voirAvancement(TacheComponent tache) {
        System.out.println("Memmbre " + getNom() + " - Avancement: " + tache.getAvancement() + "%");
    }

    @Override
    public void consulterEtat(TacheComponent tache) {
        System.out.println("Memmbre " + getNom() + " - État: " + tache.getEtat());
    }

    @Override
    public void ajouterSousTache(TacheComposite parent, TacheComponent sousTache) {
        parent.add(sousTache);
        System.out.println("Memmbre " + getNom() + " a ajouté une sous-tâche à : " + parent.nom);
    }

    /** Méthode pour afficher le menu du employé et bénevole */
    @Override
    public void afficherMenu() {
        System.out.println("\nBienvenue,  dans menu Membre ! ");
        System.out.println("1. Afficher outils disponibles");
        System.out.println("2. Emprunter un outil");
        System.out.println("3. Libérer un outil");
        System.out.println("4. Lister les taches que vous avez effectuées");
        System.out.println("5. Ajouter outil a une tache");
        System.out.println("6. Voir la liste des outils utilisés dans une tâche. ");
        System.out.println("7. Terminer une tâche. ");
        System.out.println("8. Ajouter des commentaires à une tâche. ");
        System.out.println("9.  Voir vos informations et votre score. ");
        System.out.println("10. retour au menu principal");
        System.out.println("11. voir l'avancememt d'une tâche");
        System.out.println("12. Quitter");
    }

}
