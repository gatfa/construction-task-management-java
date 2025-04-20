public class Evaluation_Taches {
    private int id;
    private int idTache;
    private int idMember;
    private int score;
    private String commentaire;

    public Evaluation_Taches(int id, int idTache, int idMember, int score, String comment) {
        this.id = id;
        this.idTache = idTache;
        this.idMember = idMember;
        this.score = score;
        this.commentaire = comment;
    }

    @Override
    public String toString() {
        return "Evaluation_Taches [id=" + id + ", idTache=" + idTache + ", idMember=" + idMember + ", score=" + score
                + ", commentaire=" + commentaire + "]";
    }

    public int getId() {
        return id;
    }

    public int getIdTache() {
        return idTache;
    }

    public int getIdMember() {
        return idMember;
    }

    public int getScore() {
        return score;
    }

    public String getCommentaire() {
        return commentaire;
    }

}
