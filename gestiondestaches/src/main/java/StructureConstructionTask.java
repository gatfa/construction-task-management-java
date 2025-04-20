public class StructureConstructionTask extends TacheComposite {

    public StructureConstructionTask(int id, String nom, int score) {
        super(id, nom, score);
    }

    public StructureConstructionTask() {
        super();
    }

    protected String getTaskName() {
        return "Construction de la Structure";
    }

    protected int getEstimatedScore(TypeTache typeTache) {
        return typeTache == TypeTache.BASIC ? 10 : 40;
    }
}