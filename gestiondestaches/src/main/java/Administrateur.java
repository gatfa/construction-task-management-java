import java.util.List;

public class Administrateur extends Utilisateur {

    public Administrateur(int id, String name, String prenom, int idOrganisation, String date) {
        super(id, name, prenom, "Admin", idOrganisation, date);

    }

    // Afficher les informations de l'organisation par administrateur
    public void afficheInfosOrg(Organisation organisation) {
        organisation.afficherInfos();
    }

    // chercher um membre par id et affiche ses informations

    public void chercherMembre(int idMemb, List<Membre> membres) {
        Membre member = membres.stream()
                .filter(user -> user.getId() == idMemb)
                .findFirst()
                .orElse(null);

        if (member != null) {
            System.out.println("Membre trouvé :  " + member);

        } else {
            System.out.println("Membre non trouvé.");
        }
    }

    // afichage des outils
    public void afficherOutils(List<Outils> outils) {
        if (outils.isEmpty()) {

            System.out.println("aucun outil :");
        } else {
            System.out.println("Liste des outils de l'organisation :");
            for (Outils outil : outils) {
                System.out.println(outil.getNom() + " (ID :" + outil.getId() + " )");
            }
        }

    }

    // Méthode récupérer toutes les tâches et leurs etats
    public void listerTaches(List<TacheComponent> taches) {
        if (taches.isEmpty()) {
            System.out.println("Aucune tâche effectuées dans l'organisation.");
        } else {
            System.out.println("Liste des tâches effectuées dans l'organisation :");
            for (TacheComponent tache : taches) {
                System.out.println(tache);
            }
        }
    }

    // chercher un outil par id et affiche ses informations

    public void chercherOutil(int idOutil, List<Outils> outils) {
        Outils outil = outils.stream()
                .filter(tool -> tool.getId() == idOutil)
                .findFirst()
                .orElse(null);

        if (outil != null) {
            System.out.println("Outil trouvé :  " + outil);

        } else {
            System.out.println("Outil non trouvé.");
        }
    }
    // chercher un outil par id et affiche ses informations

    public void chercherTache(int idTache, List<TacheComponent> taches) {
        TacheComponent tache = taches.stream()
                .filter(task -> task.getId() == idTache)
                .findFirst()
                .orElse(null);

        if (tache != null) {
            System.out.println("Tache trouvé :  " + tache);

        } else {
            System.out.println("Tache non trouvé.");
        }
    }

    // Afficher des employés
    public void afficherEmployes(List<Membre> membres) {
        if (membres.isEmpty()) {
            System.out.println("Aucun employe.");
        } else {
            System.out.println("les employes de l'entreprise sont :");
            for (Membre member : membres) {
                if (member.getType().equals("Employe"))
                    System.out.println(member);
            }
        }
    }

    // Afficher des bénévoles
    // Afficher des employés
    public void afficherBenevoles(List<Membre> membres) {
        if (membres.isEmpty()) {
            System.out.println("Aucun benevole.");
        } else {
            System.out.println("les benevoles de l'entreprise sont :");
            for (Membre member : membres) {
                if (member.getType().equals("Benevole"))
                    System.out.println(member);
            }
        }
    }

    @Override
    public void voirAvancement(TacheComponent tache) {
        System.out.println("Admin " + getNom() + " - Avancement: " + tache.getAvancement() + "%");
    }

    @Override
    public void consulterEtat(TacheComponent tache) {
        System.out.println("Admin " + getNom() + " - État: " + tache.getEtat());
    }

    @Override
    public void ajouterSousTache(TacheComposite parent, TacheComponent sousTache) {
        parent.add(sousTache);
        System.out.println("Admin " + getNom() + " a ajouté une sous-tâche à : " + parent.nom);
    }

    @Override
    public String toString() {
        return "Aministrateur{id='" + this.getId() + "', nom='" + this.getNom() + "', id Organisation='"
                + this.getIdOrganisation() + "}";
    }

    @Override
    public void afficherMenu() {
        System.out.println("\nBienvenue,  dans menu Administrateur!");
        System.out.println("1. Afficher listes des outils ");
        System.out.println("2. Afficher liste des employe");
        System.out.println("3. Afficher listes des benevoles");
        System.out.println("4. Afficher listes des outils disponibles");
        System.out.println("5. Afficher les informations de l'organisation. ");
        System.out.println("6. Chercher un membre,et afficher ses informations");
        System.out.println("7. Lister les taches de l'organisation et leurs états");
        System.out.println("8. Chercher une tache,et afficher ses détails");
        System.out.println("9. Chercher un outil,et afficher ses détails");
        System.out.println("10. Afficher listes des outils disponibles");
        System.out.println("11. retour au menu principal");
        System.out.println("12. voir l'avancememt d'une tâche");
        System.out.println("13. Quitter");
    }

}
