public class OutilAssigne {
    private static int currentId = 0;
    private int idOutilAssigne;
    private int idTache;
    private int idOutil;

    // Constructeur
    public OutilAssigne(int id, int idTache, int idOutil) {
        this.idTache = idTache;
        this.idOutil = idOutil;
        this.idOutilAssigne = id;
    }

    public OutilAssigne(int idTache, int idOutil) {
        this.idTache = idTache;
        this.idOutil = idOutil;
        this.idOutilAssigne = ++currentId;
    }

    public int getIdOutilAssigne() {
        return idOutilAssigne;
    }

    // Getters et Setters
    public int getIdTache() {
        return idTache;
    }

    public void setIdOutilAssigne(int idOutilAssigne) {
        this.idOutilAssigne = idOutilAssigne;
    }

    public void setIdTache(int idTache) {
        this.idTache = idTache;
    }

    public int getIdOutil() {
        return idOutil;
    }

    public void setIdOutil(int idOutil) {
        this.idOutil = idOutil;
    }

    @Override
    public String toString() {
        return "OutilAssigne{idTache=" + idTache + ", idOutil=" + idOutil + '}';
    }
}
