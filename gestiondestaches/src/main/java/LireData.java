import org.apache.commons.csv.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class LireData {

    public static List<Administrateur> lireAdministrateurs(Path filePath) throws IOException {
        List<Administrateur> administrateurs = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(filePath);
                CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withHeader())) {
            for (CSVRecord record : csvParser) {
                int id = Integer.parseInt(record.get("ID"));
                String nom = record.get("Nom");
                String prenom = record.get("Prénom");
                String type = record.get("Type");
                int idOrganisation = Integer.parseInt(record.get("Organisation ID"));
                String dateAdhesion = record.get("Date d'adhésion");
                if (type.equalsIgnoreCase("Admin")) {

                    Utilisateur admin = new Administrateur(id, type, prenom, idOrganisation, dateAdhesion);
                    administrateurs.add((Administrateur) admin);
                }

            }
            return administrateurs;
        }
    }

    public static List<Membre> lireMembres(Path filePath) throws IOException {
        List<Membre> membres = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(filePath);
                CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withHeader())) {
            for (CSVRecord record : csvParser) {
                int id = Integer.parseInt(record.get("ID"));
                String nom = record.get("Nom");
                String prenom = record.get("Prénom");
                String type = record.get("Type");
                int idOrganisation = Integer.parseInt(record.get("Organisation ID"));
                String dateAdhesion = record.get("Date d'adhésion");
                if (type.equalsIgnoreCase("Employé") || type.equalsIgnoreCase("Volontaire")) {

                    Utilisateur membre = new Membre(id, nom, prenom, type, idOrganisation, dateAdhesion);
                    membres.add((Membre) membre);

                }
            }
            return membres;
        }
    }

    public static List<Outils> lireOutils(Path cheminFichier) throws IOException {
        List<Outils> outils = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(cheminFichier);
                CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withHeader())) {
            for (CSVRecord record : csvParser) {
                int id = Integer.parseInt(record.get("ID"));
                String nom = record.get("Nom de l'Outil");
                String type = record.get("Type");
                int idOrganisation = Integer.parseInt(record.get("Organisation ID"));
                String disponibilité = record.get("Disponibilité");
                String dateAcht = record.get("Date d'Achat");
                int nombre = Integer.parseInt(record.get("Nombre d'Utilisations"));
                outils.add(new Outils(id, nom, type, idOrganisation, disponibilité, dateAcht, nombre));
            }
        }
        return outils;
    }

    public static List<Organisation> lireOrganisations(Path cheminFichier) throws IOException {
        List<Organisation> organisations = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(cheminFichier);
                CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withHeader())) {
            for (CSVRecord record : csvParser) {
                int id = Integer.parseInt(record.get("ID"));
                String nom = record.get("Nom de l'Organisation");
                organisations.add(new Organisation(id, nom));
            }
        }
        return organisations;
    }

    public static List<Evaluation_Taches> lireEvaluationtTaches(Path cheminFichier) throws IOException {
        List<Evaluation_Taches> evalutions = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(cheminFichier);
                CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withHeader())) {
            for (CSVRecord record : csvParser) {
                int id = Integer.parseInt(record.get("ID"));
                int idTache = Integer.parseInt(record.get("Tâche ID"));
                int idMember = Integer.parseInt(record.get("Membre ID"));
                int score = Integer.parseInt(record.get("Score"));
                String comment = record.get("Commentaire");

                evalutions.add(new Evaluation_Taches(id, idTache, idMember, score, comment));
            }
        }
        return evalutions;
    }

    public static List<Rapport_Taches> lireRapportTaches(Path cheminFichier) throws IOException {
        List<Rapport_Taches> rapports = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(cheminFichier);
                CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withHeader())) {
            for (CSVRecord record : csvParser) {
                int id = Integer.parseInt(record.get("ID"));
                int idTache = Integer.parseInt(record.get("Tâche ID"));
                int idMember = Integer.parseInt(record.get("Membre ID"));
                String dateRapport = record.get("Date de Rapport");
                String comment = record.get("Commentaire");
                String etat = record.get("Etat");

                rapports.add(new Rapport_Taches(id, idTache, idMember, dateRapport, comment, etat));
            }
        }
        return rapports;
    }

    public static List<TacheComponent> lireTaches(Path cheminFichier) throws IOException {
        List<TacheComponent> taches = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(cheminFichier);
                CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withHeader())) {
            for (CSVRecord record : csvParser) {
                int id = Integer.parseInt(record.get("ID"));
                String nom = record.get("Nom de la Tâche");
                String type = record.get("Type de Tâche");
                TypeTache typeTache = TypeTache.valueOf(type);
                String description = record.get("Description");
                int idOrganisation = Integer.parseInt(record.get("Organisation ID"));
                String duree = record.get("Durée Estimée (heures)");
                taches.add(new TacheFeuille(id, nom, typeTache, description, idOrganisation, duree));
            }
        }
        return taches;
    }

    public static List<OutilAssigne> lireOutilAssigne(Path cheminFichier) throws IOException {
        List<OutilAssigne> outilAssignes = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(cheminFichier);
                CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withHeader())) {
            for (CSVRecord record : csvParser) {
                int id = Integer.parseInt(record.get("ID"));
                int idTache = Integer.parseInt(record.get("Tâche ID"));

                int idOutil = Integer.parseInt(record.get("Outil ID"));
                outilAssignes.add(new OutilAssigne(id, idTache, idOutil));

            }
        }
        return outilAssignes;
    }
}
