
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Organisation {
    private int id;
    private String nom;
    private Set<Outils> outils;
    /** ensembles des outils */

    private Set<Utilisateur> utilisateurs;
    /** ensembles des employs et des bénévoles et un admin */

    private Set<TacheComponent> taches;

    /** ensembles des taches effectuées par les membres */
    private List<Evaluation_Taches> evaluations;

    // constricteur

    public Organisation(int id, String name) {
        this.id = id;
        this.nom = name;
        outils = new HashSet<>();
        utilisateurs = new HashSet<>();
        taches = new HashSet<>();
        evaluations = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void ajouterOutil(Outils outil) {
        outils.add(outil);
    }

    public void ajouterOutils(List<Outils> ouitls) {
        ouitls.addAll(ouitls);
    }

    public void ajouterTache(TacheComponent tache) {
        taches.add(tache);
    }

    public void ajouterTaches(List<TacheComponent> taches) {
        taches.addAll(taches);
    }
    // ajouter un utilisateur

    public void ajouterUtiliateur(Utilisateur utilisateur) {
        utilisateurs.add(utilisateur);
    }
    // ajouter des utilisateur

    public void ajouterUtilisateurs(List<Utilisateur> utilisateurs) {
        this.utilisateurs.addAll(utilisateurs);
    }

    // ajouter des evaluations
    public void ajouterEvalutions(List<Evaluation_Taches> evaluation) {
        this.evaluations.addAll(evaluation);
    }

    // retourner liste des outils
    public Set<Outils> getOutils() {
        return outils;
    }

    public Set<TacheComponent> getTaches() {
        return taches;
    }
    // retourner liste des utilisateur

    public Utilisateur getUtilisateur(int idMemb, List<Utilisateur> utilisateurs) {
        return utilisateurs.stream()
                .filter(user -> user.getId() == idMemb)
                .findFirst()
                .orElse(null); // Retourne null si l'utilisateur n'est pas trouvée
    }

    public Membre getMembre(int idMemb, List<Membre> membres) {
        return membres.stream()
                .filter(user -> user.getId() == idMemb)
                .findFirst()
                .orElse(null); // Retourne null si l'utilisateur n'est pas trouvée
    }

    // Méthode pour obtenir l'organisation par son ID
    public static Organisation getOrganisation(int id, List<Organisation> organisations) {
        return organisations.stream()
                .filter(org -> org.getId() == id)
                .findFirst()
                .orElse(null); // Retourne null si l'organisation n'est pas trouvée
    }
    // recuperer la liste des membre de l'organisation

    public List<Membre> getOrgMembre(List<Membre> membres, int idOrganisation) {
        return membres.stream()
                .filter(member -> member.getIdOrganisation() == idOrganisation)
                .collect(Collectors.toList());
    }

    /** return la liste des employés */
    public Set<Membre> getEmployes(List<Membre> membres) {
        Set<Membre> employes = new HashSet<>();
        for (Membre membre : membres) {
            if (membre instanceof Employe) {
                employes.add((Membre) membre);
            }
        }
        return employes;
    }

    /** return la liste des Bénévoles */
    public Set<Membre> getBenevoles(List<Membre> membres) {
        Set<Membre> benevoles = new HashSet<>();
        for (Membre membre : membres) {
            if (membre instanceof Benevole) {
                benevoles.add((Membre) membre);
            }
        }
        return benevoles;
    }
    // recuperer la liste des evaluation de l'organisation

    public List<Evaluation_Taches> getEvaluation(List<Evaluation_Taches> evaluations, int idMember) {
        List<Evaluation_Taches> evaluationMember = new ArrayList<>();

        for (Evaluation_Taches evaluation : evaluations) {
            if (evaluation.getIdMember() == idMember) {
                evaluationMember.add(evaluation);
            }
        }
        return evaluationMember;
    }
    // chercher une tache et affiche ses informations

    public static TacheComponent getTache(int idTache, List<TacheComponent> taches) {
        return taches.stream()
                .filter(task -> task.getId() == idTache)
                .findFirst()
                .orElse(null); // Retourne null si la tache n'est pas trouvée
    }

    // chercher un outil et affiche ses informations
    public Outils getOutil(int idOuitl, List<Outils> outils) {
        return outils.stream()
                .filter(tool -> tool.getId() == idOuitl)
                .findFirst()
                .orElse(null); // Retourne null si l'outil n'est pas trouvée
    }

    public void afficherHistoriques() {
        if (outils.isEmpty()) {
            System.out.println("Aucun outil dans l'organisation.");
        } else {
            for (Outils outil : outils) {
                System.out.println("L'istorique de l'outil " + outil.getNom() + "(ID : " + outil.getId() + "):");
                outil.afficherHistoriques();
                System.out.println();
            }
        }
    }

    // Méthode pour récupérer les utilisateurs de l'organisation
    public List<Utilisateur> getOrgUtilsateurs(List<Utilisateur> utilisateurs, int idOrganisation) {
        return utilisateurs.stream()
                .filter(user -> user.getIdOrganisation() == idOrganisation)
                .collect(Collectors.toList());
    }

    // Méthode pour récupérer les outils de l'organisation
    public List<Outils> getOrgOutils(List<Outils> outils, int idOrganisation) {
        return outils.stream()
                .filter(tool -> tool.getIdOrganisation() == idOrganisation)
                .collect(Collectors.toList());
    }

    // Méthode pour récupérer un administrateur d'une organisation
    public Administrateur getAdministrateur(List<Utilisateur> utilisateurs) {
        for (Utilisateur user : utilisateurs) {
            if (user.getType().equals("Admin")) {
                if (user instanceof Administrateur) {
                    return (Administrateur) user; // Effectuer un cast sécurisé
                }
            }
        }
        return null; // Aucun administrateur trouvé
    }

    // pour récupérer les taches de l'organisation
    public List<TacheComponent> getOrgTaches(List<TacheComponent> taches, int idOrganisation) {
        return taches.stream()
                .filter(task -> task.getIdOrganisation() == idOrganisation)
                .collect(Collectors.toList());
    }

    // Méthodes pour afficher les informations de l'organisation
    public long getNombreMembres() {
        return utilisateurs.stream()
                .filter(u -> u instanceof Membre)
                // Filtrer les utilisateurs avec le rôle "Membre"
                .count();
    }

    public int getScoreTotal() {
        int scoreTotal = 0;
        for (Utilisateur utilisateur : utilisateurs) {
            if (utilisateur instanceof Membre) { // Si l'utilisateur est un membre
                for (Evaluation_Taches evaluation : evaluations) {
                    if (utilisateur.getId() == evaluation.getIdMember()) {
                        scoreTotal += evaluation.getScore(); // Ajouter le score de l'évaluation
                    }
                }
            }
        }
        return scoreTotal;
    }

    // Nombre de tâches effectuées (nombre d'évaluations)
    public int getNombreTaches() {
        return evaluations.size();
    }

    public void afficherInfos() {
        System.out.println("ID: " + id);
        System.out.println("Nom: " + nom);
        System.out.println("Nombre de Membres: " + getNombreMembres());
        System.out.println("Score Total: " + getScoreTotal());
        System.out.println("Nombre de Tâches Effectuées: " + getNombreTaches());
    }

    // Obtenir les évaluations de l'organisation
    public List<Evaluation_Taches> getEvaluationsMembre(List<Evaluation_Taches> evaluations, List<Membre> members) {
        List<Evaluation_Taches> evaluationsOrg = new ArrayList<>();
        for (Membre membre : members) {

            for (Evaluation_Taches evaluation : evaluations) {
                if (evaluation.getIdMember() == membre.getId()) {
                    evaluationsOrg.add(evaluation);
                }
            }
        }
        return evaluationsOrg;
    }
    // Obtenir les rapports de l'organisation

    public List<Rapport_Taches> getRapportMembre(List<Rapport_Taches> rapports, List<Membre> members) {
        List<Rapport_Taches> rapportOrg = new ArrayList<>();
        for (Membre membre : members) {

            for (Rapport_Taches rapport : rapports) {
                if (rapport.getIdMember() == membre.getId()) {
                    rapportOrg.add(rapport);
                }
            }
        }
        return rapportOrg;
    }

    @Override
    public String toString() {
        return "Organisation{id:" + id + " , nom: " + nom + "}";
    }
}
