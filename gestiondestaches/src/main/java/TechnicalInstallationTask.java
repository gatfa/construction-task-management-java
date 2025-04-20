public class TechnicalInstallationTask extends TacheComposite {

    public TechnicalInstallationTask(int id, String nom, int score) {
        super(id, nom, score);
    }

    public TechnicalInstallationTask() {
        super();
    }

    protected String getTaskName() {
        return "Installation des Systèmes Techniques";
    }

    protected int getEstimatedScore(TypeTache typeTache) {
        return typeTache == TypeTache.BASIC ? 8 : 30;
    }
}