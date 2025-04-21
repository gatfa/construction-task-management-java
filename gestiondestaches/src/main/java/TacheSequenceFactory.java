import java.util.ArrayList;
import java.util.List;

public class TacheSequenceFactory {

    public static List<TacheComponent> creerSequencePrincipale(String type, int nombreTaches) {
        List<TacheComponent> sequence = new ArrayList<>();

        List<String> nomsTaches = List.of(
                "Préparation du Site",
                "Fondations",
                "Construction de la Structure",
                "Cloisons, Fenêtres et Toiture",
                "Installation des Systèmes Techniques",
                "Finitions et Sécurisation",
                "Nettoyage et Réception");

        int maxTaches = Math.min(nombreTaches, nomsTaches.size());

        for (int i = 0; i < maxTaches; i++) {
            String nom = nomsTaches.get(i);
            sequence.add(new TacheComposite(i + 1, nom, Score(nom, type)));
        }

        // Lier la séquence à chaque tâche (utile pour activer la suivante)
        for (TacheComponent t : sequence) {
            t.setParentSequence(sequence);
        }

        // Activer la première tâche
        if (!sequence.isEmpty()) {
            sequence.get(0).setEtat(EtatTache.PLANNED);
        }

        return sequence;
    }

    private static int Score(String nom, String type) {
        boolean pro = type.equalsIgnoreCase("Professionnel");
        return switch (nom) {
            case "Préparation du Site" -> pro ? 18 : 5;
            case "Fondations" -> pro ? 30 : 9;
            case "Construction de la Structure" -> pro ? 40 : 10;
            case "Cloisons, Fenêtres et Toiture" -> pro ? 25 : 7;
            case "Installation des Systèmes Techniques" -> pro ? 30 : 8;
            case "Finitions et Sécurisation" -> pro ? 22 : 6;
            case "Nettoyage et Réception" -> pro ? 15 : 4;
            default -> 0;
        };
    }

    // pour automatiser les taches, changement d'états automatiquement

    public static void activerTacheSuivante(List<TacheComponent> sequence, TacheComponent tacheTerminee) {
        int index = sequence.indexOf(tacheTerminee);
        if (index != -1 && index + 1 < sequence.size()) {
            TacheComponent suivante = sequence.get(index + 1);
            if (suivante.getEtat() == EtatTache.PLANNED) {
                suivante.changerEtat(EtatTache.IN_PROGRESS);
                System.out.println("Tâche suivante activée : " + suivante.nom);
            }
        }
    }
}
