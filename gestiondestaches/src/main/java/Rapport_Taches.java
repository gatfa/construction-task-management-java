public class Rapport_Taches {
    private int id;
    private int idTache;
    private int idMember;
    private String datRapport;
    private String comment;
    private String etat;

    public Rapport_Taches(int id, int idTache, int idMember, String datRapport, String comment, String etat) {
        this.id = id;
        this.idTache = idTache;
        this.idMember = idMember;
        this.datRapport = datRapport;
        this.comment = comment;
        this.etat = etat;
    }

    public void setDatRapport(String datRapport) {
        this.datRapport = datRapport;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setEtat(String etat) {
        this.etat = etat;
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

    public String getDatRapport() {
        return datRapport;
    }

    public String getComment() {
        return comment;
    }

    public String getEtat() {
        return etat;
    }

    public void ajouterComment(String commentaire) {
        this.comment += commentaire;
    }

    @Override
    public String toString() {
        return "Rapport_Taches [id=" + id + ", idTache=" + idTache + ", idMember=" + idMember + ", datRapport="
                + datRapport + ", comment=" + comment + ", etat=" + etat + "]";
    }

}
