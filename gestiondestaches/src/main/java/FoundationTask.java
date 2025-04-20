public class FoundationTask extends TacheComposite {

    public FoundationTask(int id, String nom, int score) {
        super(id, nom, score);
    }

    public FoundationTask() {
        super();
    }

    protected String getTaskName() {
        return "Fondations ";
    }

    protected int getEstimatedScore(TypeTache typeTache) {
        return typeTache == TypeTache.BASIC ? 9 : 30;
    }
}