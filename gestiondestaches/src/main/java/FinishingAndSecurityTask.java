public class FinishingAndSecurityTask extends TacheComposite {

    public FinishingAndSecurityTask(int id, String nom, int score) {
        super(id, nom, score);
    }

    public FinishingAndSecurityTask() {
        super();
    }

    protected String getTaskName() {
        return "Finitions et Sécurisation ";
    }

    protected int getEstimatedScore(TypeTache typeTache) {
        return typeTache == TypeTache.BASIC ? 6 : 22;
    }
}