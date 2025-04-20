public class CleaningAndInspectionTask extends TacheComposite {

    public CleaningAndInspectionTask(int id, String nom, int score) {
        super(id, nom, score);
    }

    public CleaningAndInspectionTask() {
        super();
    }

    protected String getTaskName() {
        return "Nettoyage et Réception ";
    }

    protected int getEstimatedScore(TypeTache typeTache) {
        return typeTache == TypeTache.BASIC ? 4 : 15;
    }
}