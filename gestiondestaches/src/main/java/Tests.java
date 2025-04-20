import java.util.*;

public class Tests {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Construction BASIC ou PRO
        System.out.println("Choisissez le type de construction (1 - BASIC, 2 - PROFESSIONNEL) : ");
        int choixType = scanner.nextInt();
        scanner.nextLine();
        TypeTache typetTache = (choixType == 1) ? TypeTache.BASIC : TypeTache.PROFESSIONNEL;
        String type = typetTache.name();
        System.out.println("Choisissez le nombre de taches principales dans le prpojet (1 - 7) : ");
        int choixNombre = scanner.nextInt();
        List<TacheComponent> sequence = TacheSequenceFactory.creerSequencePrincipale(type, choixNombre);
        for (TacheComponent t : sequence) {
            t.setParentSequence(sequence);
        }
        // Crée un projet qui contient toute la séquence
        TacheComposite projet = new TacheComposite(0, "Projet de Construction", 0);
        for (TacheComponent tache : sequence) {
            projet.add(tache);
        }

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Voir score et avancement global");
            System.out.println("2. Lister toutes les tâches");
            System.out.println("3. Marquer une sous-tâche comme terminée");
            System.out.println("4. Ajouter une sous-tâche");
            System.out.println("5. Afficher score d'une tache");
            System.out.println("6. Afficher l'avancement d'une tache");
            System.out.println("7. consulter tache");
            System.out.println("0. Quitter");

            int choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    System.out.println("Score total : " + projet.getScore());
                    System.out.printf("Avancement : %.2f%%\n", projet.getAvancement());
                    break;

                case 2:
                    projet.afficherTaches(projet, "");
                    break;

                case 3:
                    System.out.println("Entrez  id 1de la tâche à marquer comme terminée :");
                    int id = scanner.nextInt();
                    TacheComponent tacheTrouvee = projet.rechercherTacheParId(projet, id);
                    if (tacheTrouvee != null) {
                        tacheTrouvee.changerEtat(EtatTache.DONE);
                        System.out.println("Tâche marquée comme terminée.");
                    } else {
                        System.out.println(" Tâche non trouvée.");
                    }
                    break;

                case 4:
                    System.out.println("Entrez l id de la tâche parente :");
                    int nomParent = scanner.nextInt();
                    scanner.nextLine();
                    TacheComponent parent = projet.rechercherTacheParId(projet, nomParent);
                    if (parent instanceof TacheComposite) {
                        System.out.print("Nom de la nouvelle sous-tâche : ");
                        String nomSousTache = scanner.nextLine();
                        System.out.print(" id de nouvelle sous-tâche : ");
                        int idSousTache = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Score de la nouvelle sous-tâche : ");
                        int score = scanner.nextInt();
                        scanner.nextLine(); // nettoyage
                        ((TacheComposite) parent).add(new TacheFeuille(idSousTache, nomSousTache, score));
                        System.out.println("✅ Sous-tâche ajoutée.");
                    } else {
                        System.out.println("❌ Tâche parente non trouvée ou n’est pas composite.");
                    }
                    break;

                case 5:
                    System.out.println("entrz l'id  de tache que vous voulez voir son score");
                    int idTacheScore = scanner.nextInt();
                    TacheComponent tacheScore = projet.rechercherTacheParId(projet, idTacheScore);
                    tacheScore.getScore();
                    break;
                case 6:
                    System.out.println("entrz l'id de tache que vous voulez voir son avancement");
                    int idTacheAvanc = scanner.nextInt();
                    TacheComponent tacheAvanc = projet.rechercherTacheParId(projet, idTacheAvanc);
                    System.out.print(
                            "l'avancement du tache " + tacheAvanc.getNom() + " est : " + tacheAvanc.getAvancement());

                    break;

                case 7:
                    // quand en consulte tache,si ses sous-taches sont toutes Done, la tâche parente
                    // passe automatiquement à Done.
                    System.out.println("entrz id tache que vous voulez la consulter son score");
                    int idT = scanner.nextInt();
                    TacheComponent task = projet.rechercherTacheParId(projet, idT);
                    task.refreshEtat();
                    break;

                case 0:
                    System.out.println("Au revoir !");
                    return;

                default:
                    System.out.println("Choix invalide.");
            }
        }
    }
}