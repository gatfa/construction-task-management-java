
public class Employe extends Membre {

    public Employe(int id, String name, String prenom, int idOrganisation, String date) {
        super(id, name, prenom, "Employé", idOrganisation, date);
    }

    @Override
    public String toString() {
        return "Employe{id='" + this.getId() + "', nom='" + this.getNom() + "', id Organisation='"
                + this.getIdOrganisation() + "}";
    }
}
