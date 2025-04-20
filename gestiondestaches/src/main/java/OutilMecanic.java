public class OutilMecanic extends Outils {

    public OutilMecanic(int id, String nom, int idOrganisation) {
        super(id, nom, "Mécanique", idOrganisation);
    }

    @Override
    public String toString() {
        return "OutilMecanic" + getNom() + " ,Type : " + getType();
    }
}
