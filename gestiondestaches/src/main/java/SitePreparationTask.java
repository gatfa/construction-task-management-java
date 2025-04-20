public class SitePreparationTask extends TacheComposite {

    public SitePreparationTask(int id, String nom, int score) {
        super(id, nom, score);
    }

    public SitePreparationTask() {
        super();
    }

    protected String getTaskName() {
        return "Préparation du Site";
    }

    protected int getEstimatedScore(TypeTache typeTache) {
        return typeTache == TypeTache.BASIC ? 5 : 18;
    }

    public int getSequence() {
        return 1;
    }
}
