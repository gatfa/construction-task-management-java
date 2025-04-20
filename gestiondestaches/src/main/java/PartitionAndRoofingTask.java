public class PartitionAndRoofingTask extends TacheComposite {

    public PartitionAndRoofingTask(int id, String nom, int score) {
        super(id, nom, score);
    }

    public PartitionAndRoofingTask() {
        super();
    }

    protected String getTaskName() {
        return "Cloisons, Fenêtres et Toiture";
    }

    protected int getEstimatedScore(TypeTache typeTache) {
        return typeTache == TypeTache.BASIC ? 7 : 25;
    }
}