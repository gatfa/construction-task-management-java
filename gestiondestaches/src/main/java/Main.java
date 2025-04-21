import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import java.io.*;

public class Main {

    public static void main(String[] args) {
        List<Membre> membres = null;
        List<Outils> outils = null;
        List<TacheComponent> taches = new ArrayList<>();
        List<Organisation> organisations = null;
        List<Administrateur> administrateurs = null;
        List<Rapport_Taches> rapports = null;
        List<Utilisateur> utilisateurs = new ArrayList<>();
        List<Evaluation_Taches> evalutions = new ArrayList<>();
        List<OutilAssigne> outilAssignes = new ArrayList<>();

        // données tests

        try {
            // lire les fichiers CSV
            Path cheminMembres = Paths.get(
                    "C:/Users/user/Desktop/gestionDesTaches/gestiondestaches/src/main/ressources/data/members.csv");

            Path cheminAdmin = Paths.get(
                    "C:/Users/user/Desktop/gestionDesTaches/gestiondestaches/src/main/ressources/data/members.csv");

            Path cheminOutils = Paths.get(
                    "C:/Users/user/Desktop/gestionDesTaches/gestiondestaches/src/main/ressources/data/Outils.csv");
            Path cheminOrganisations = Paths.get(
                    "C:/Users/user/Desktop/gestionDesTaches/gestiondestaches/src/main/ressources/data/Organisation.csv");
            Path cheminTaches = Paths
                    .get("C:/Users/user/Desktop/gestionDesTaches/gestiondestaches/src/main/ressources/data/Tâche.csv");

            Path cheminRapport = Paths
                    .get("C:\\Users\\user\\Desktop\\gestionDesTaches\\gestiondestaches\\src\\main\\ressources\\data\\Rapport_Tâches.csv");
            Path cheminEvaluation = Paths
                    .get("C:\\Users\\user\\Desktop\\gestionDesTaches\\gestiondestaches\\src\\main\\ressources\\data\\Evaluation_Tâches.csv");
            Path cheminOutilAssigne = Paths
                    .get("C:\\Users\\user\\Desktop\\gestionDesTaches\\gestiondestaches\\src\\main\\ressources\\data\\Outils_assignés_aux_tâches.csv");
            // Charger les données
            membres = LireData.lireMembres(cheminMembres);
            outils = LireData.lireOutils(cheminOutils);
            taches = LireData.lireTaches(cheminTaches);
            organisations = LireData.lireOrganisations(cheminOrganisations);
            administrateurs = LireData.lireAdministrateurs(cheminAdmin);
            rapports = LireData.lireRapportTaches(cheminRapport);
            evalutions = LireData.lireEvaluationtTaches(cheminEvaluation);
            outilAssignes = LireData.lireOutilAssigne(cheminOutilAssigne);
            utilisateurs.addAll(membres);
            utilisateurs.addAll(administrateurs);

            /*
             * Afficher les données
             * System.out.println("Membres:");
             * utilisateurs.forEach(System.out::println);
             * 
             * System.out.println("\nOutils:");
             * outils.forEach(System.out::println);
             * 
             * System.out.println("\nOrganisations:");
             * organisations.forEach(System.out::println);
             */

        } catch (IOException e) {
            e.printStackTrace();

        }

        Scanner scan = new Scanner(System.in);
        // chosir une organisation, entre id et le nom d'orgganisation
        System.out.print("Entrez l'id d'organisation: ");
        int idOrg = scan.nextInt();
        scan.nextLine();
        Organisation organisation = Organisation.getOrganisation(idOrg, organisations);
        if (organisation != null) {

            List<Utilisateur> userorg = organisation.getOrgUtilsateurs(utilisateurs, idOrg);// recuperer la liste des//
                                                                                            // utilisateur de
                                                                                            // l'organisation
            List<Outils> outilsOrg = organisation.getOrgOutils(outils, idOrg);// recuperer la liste des outils de
                                                                              // l'organisation
            List<TacheComponent> tacheOrg = organisation.getOrgTaches(taches, idOrg);// recuperer la liste des taches de
            List<Membre> membreorg = organisation.getOrgMembre(membres, idOrg);
            List<Evaluation_Taches> evaluationOrg = organisation.getEvaluationsMembre(evalutions, membreorg);
            List<Rapport_Taches> rapportOrg = organisation.getRapportMembre(rapports, membreorg);
            organisation.ajouterUtilisateurs(userorg);
            organisation.ajouterOutils(outilsOrg);
            organisation.ajouterTaches(taches);
            organisation.ajouterEvalutions(evaluationOrg);

            // le cas organisation trouver
            // Connexion de l'utilisateur
            Utilisateur userConnecte = null;

            System.out.print("Entrez votre id: ");
            int id = scan.nextInt();
            scan.nextLine();
            userConnecte = organisation.getUtilisateur(id, utilisateurs);
            if (userConnecte != null && userorg.contains(userConnecte)) {

                boolean interagir = true;
                if (userConnecte.getType().equals("Admin")) {
                    Administrateur administrateur = (Administrateur) userConnecte;

                    while (interagir) {

                        administrateur.afficherMenu();

                        String choix = scan.nextLine();

                        switch (choix) {
                            case "1":

                                administrateur.afficherOutils(outilsOrg);
                                break;
                            case "2":
                                administrateur.afficherEmployes(membreorg);
                                ;
                                break;
                            case "3":

                                administrateur.afficherBenevoles(membreorg);
                                break;

                            case "4":
                                administrateur.afficherOutilsDisponibles(outilsOrg);
                                ;
                                break;
                            case "5":
                                /** Afficher les informations de l'organisation. */
                                administrateur.afficheInfosOrg(organisation);
                                ;
                                break;
                            case "6":
                                /** Chercher un Membre par ID. */
                                System.out.println("Entrer l'id de membre");
                                int idMembre = scan.nextInt();
                                scan.nextLine();
                                Membre membre = organisation.getMembre(idMembre, membreorg);
                                List<Evaluation_Taches> evaluationMember = organisation
                                        .getEvaluation(evaluationOrg, idMembre);
                                membre.ajouterEvalutions(evaluationMember);

                                administrateur.chercherMembre(idMembre, membreorg);

                                break;
                            case "7":
                                /** Lister les taches de l'organisation et leurs états") */
                                for (TacheComponent tache : tacheOrg) {
                                    tache.ajouterRapport(rapportOrg);
                                }

                                administrateur.listerTaches(tacheOrg);

                                break;
                            case "8":
                                /**
                                 * Chercher une tache par ID, afficher ses détails, outils utilisés dans cette
                                 * tâche.
                                 */
                                System.out.println("Entrer l'ID de tache");
                                int idTache = scan.nextInt();
                                administrateur.chercherTache(idTache, tacheOrg);
                                TacheComponent tache = Organisation.getTache(idTache, tacheOrg);
                                List<Outils> ouittache = tache.getOutilsTache(outilAssignes, outils,
                                        idTache);

                                System.out.print("L'outil : " + tache + " , a les outils suivant" + ouittache);

                                break;
                            case "9":
                                /** Chercher un outil par ID. */
                                System.out.println(" Entrer l'ID d'outil");
                                int idOutil = scan.nextInt();
                                administrateur.chercherOutil(idOutil, outilsOrg);

                                break;
                            case "10":
                                /** "Afficher listes des outils disponibles") */
                                administrateur.afficherOutilsDisponibles(outilsOrg);
                                break;
                            case "11":
                                // gestion des taches
                                afficherMenuTache(scan);
                                break;

                            case "12":
                                System.out.println("👋 Fermeture du programme.");
                                interagir = false;
                                break;

                            default:
                                System.out.println("Choix invalide. Essayez encore.");
                        }
                    }
                }

                else if (userConnecte.getType().equals("Employé")
                        || userConnecte.getType().equals("Volontaire")) {
                    Membre membre = (Membre) userConnecte;

                    while (interagir) {
                        membre.afficherMenu();
                        membre.ajouterEvalutions(evaluationOrg);
                        String choix = scan.nextLine();
                        switch (choix) {
                            case "1":
                                membre.afficherOutilsDisponibles(outilsOrg);
                                ;
                                break;

                            case "2":
                                System.out.println("Entrer l'Id d'outil que voulez l'emprunter");
                                Outils outilEmprunter = null;
                                int idOutil = scan.nextInt();
                                for (Outils outil : outilsOrg) {
                                    if (outil.getId() == idOutil) {
                                        outilEmprunter = outil;
                                        membre.emprunter(outilEmprunter);

                                    }
                                    outil.occupation(membre);
                                }

                                break;
                            case "3":
                                System.out.println("Entrer l'Id d'outil que voulez le retourner");
                                int idtool = scan.nextInt();

                                for (Outils outil : outilsOrg) {
                                    if (outil.getId() == idtool) {
                                        outilEmprunter = outil;
                                        membre.retourner(outilEmprunter);
                                        outil.liberation(membre);
                                    }
                                }
                                break;

                            case "4":

                                /** Lister les taches que vous avez effectuées. */

                                membre.afficherTachesMembre(evaluationOrg, tacheOrg);

                                break;
                            case "5":
                                /** Ajouter outil a une tache. */
                                System.out.println("Entrer Id de tache que vous chercher!");
                                int idTache = scan.nextInt();
                                scan.nextLine();
                                TacheComponent trouverTache = membre.chercherTacheParId(idTache, tacheOrg);
                                System.out.print(trouverTache);
                                System.out.println("Entrer Id de outil  que voulez l'ajouter!");
                                int idOut = scan.nextInt();
                                Outils trouverOutil = membre.chercherOutil(idOut, outilsOrg);
                                System.out.print(outilsOrg);
                                membre.ajouterOutil(trouverOutil, trouverTache, outilsOrg, tacheOrg, outilAssignes);

                                break;
                            case "6":
                                /** Voir la liste des outils utilisés dans une tâche */

                                System.out.println("Entrer l'ID de tache");
                                int idTach = scan.nextInt();
                                membre.chercherTacheParId(idTach, tacheOrg);
                                TacheComponent tache = Organisation.getTache(idTach, tacheOrg);
                                List<Outils> ouittache = tache.getOutilsTache(outilAssignes, outils,
                                        idTach);
                                System.out
                                        .print("La tache  : " + tache.getNom() + " , a les outils suivant" + ouittache);
                                break;
                            case "7":
                                /** Terminer une tâche */
                                System.out.println("Entrer Id de tache");
                                int idt = scan.nextInt();
                                membre.terminerTache(idt, rapportOrg);

                                break;

                            case "8":
                                /** Ajouter des commentaires à une tâche. */
                                System.out.println("Entrer Id de tache");
                                int idtach = scan.nextInt();
                                scan.nextLine();
                                System.out.println("Entrer le commentaire");
                                String comment = scan.nextLine();
                                membre.ajouterCommentATache(idtach, comment, rapportOrg);

                                break;
                            case "9":
                                /** Voir vos informations et votre score. */

                                membre.afficherInfos();
                                break;
                            case "10":
                                System.out.println("👋 Fermeture du programme.");
                                interagir = false;
                                break;
                            case "11":
                                // gestion des taches
                                afficherMenuTache(scan);
                                break;

                            default:
                                System.out.println("Choix invalide. Essayez encore.");
                        }
                    }

                }
            } else {
                System.out.println("Uitilisateur non trouvé.");
            }
        }

        scan.close();

    }

    // menu pour la gestion des taches

    public static void afficherMenuTache(Scanner scanner) {
        boolean retour = false;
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

        while (retour) {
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
                    System.out.println("Entrez l'id de la tâche parente :");
                    int nomParent = scanner.nextInt();
                    scanner.nextLine(); // flush
                    TacheComponent parent = projet.rechercherTacheParId(projet, nomParent);

                    if (parent instanceof TacheComposite) {
                        // Demander le nom de la nouvelle sous-tâche
                        System.out.print("Nom de la nouvelle sous-tâche : ");
                        String nomSousTache = scanner.nextLine();

                        // Demander l'ID de la nouvelle sous-tâche
                        System.out.print("ID de la nouvelle sous-tâche : ");
                        int idSousTache = scanner.nextInt();
                        scanner.nextLine(); // flush

                        // Choisir le type de la sous-tâche (simple ou composite)
                        System.out.println("Choisissez le type de la sous-tâche :");
                        System.out.println("1 - Tache Simple (TacheFeuille)");
                        System.out.println("2 - Tache Composite (TacheComposite)");

                        int choixSousTache = scanner.nextInt();
                        scanner.nextLine(); // flush

                        // Choisir le type de tâche (BASIC, PROFESSIONNEL, MEDIUM)
                        System.out.println("Choisissez le type de tâche :");
                        System.out.println("1 - BASIC");
                        System.out.println("2 - PROFESSIONNEL");
                        System.out.println("3 - MEDIUM");

                        int choixT = scanner.nextInt();
                        scanner.nextLine(); // flush
                        TypeTache typeChoisi;
                        switch (choixT) {
                            case 1 -> typeChoisi = TypeTache.BASIC;
                            case 2 -> typeChoisi = TypeTache.PROFESSIONNEL;
                            case 3 -> typeChoisi = TypeTache.MEDIUM;
                            default -> {
                                System.out.println("Choix invalide, BASIC sélectionné par défaut.");
                                typeChoisi = TypeTache.BASIC;
                            }
                        }

                        int score = typeChoisi.getPoints();

                        // Créer la sous-tâche selon le type choisi (simple ou composite)
                        if (choixSousTache == 1) {
                            // Ajouter une sous-tâche simple (TacheFeuille)
                            TacheFeuille nouvelleSousTache = new TacheFeuille(idSousTache, nomSousTache, score,
                                    typeChoisi);
                            ((TacheComposite) parent).add(nouvelleSousTache);
                            System.out.println("Sous-tâche simple ajoutée.");
                        } else if (choixSousTache == 2) {
                            // Ajouter une sous-tâche composite (TacheComposite)
                            TacheComposite nouvelleTacheComposite = new TacheComposite(idSousTache, nomSousTache, score,
                                    typeChoisi);
                            ((TacheComposite) parent).add(nouvelleTacheComposite);
                            System.out.println("Sous-tâche composite ajoutée.");
                        } else {
                            System.out.println("Choix invalide, aucune sous-tâche ajoutée.");
                        }

                    } else {
                        System.out.println("Tâche parente non trouvée ou n’est pas composite.");
                    }
                    break;

                case 5:
                    System.out.println("entrz l'id  de tache que vous voulez voir son score");
                    int idTacheScore = scanner.nextInt();
                    TacheComponent tacheScore = projet.rechercherTacheParId(projet, idTacheScore);
                    if (tacheScore != null) {
                        System.out.println("Tâche : " + tacheScore.getNom());
                        System.out.println("Score : " + tacheScore.getScore());
                    } else {
                        System.out.println("Tâche introuvable.");
                    }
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
                    // passe automatiquement à Done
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