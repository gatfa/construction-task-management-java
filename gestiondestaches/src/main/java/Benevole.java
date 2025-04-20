
public class Benevole extends Membre {

    public Benevole(int id, String name, String prenom, int idOrganisation, String date) {
        super(id, name, prenom, "Volontaire", idOrganisation, date);

    }

    @Override
    public String toString() {
        return "Benevole{id='" + this.getId() + "', nom='" + this.getNom() + "', id Organisation='"
                + this.getIdOrganisation() + "}";
    }
}
