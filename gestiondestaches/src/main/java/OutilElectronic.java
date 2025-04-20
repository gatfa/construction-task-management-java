public class OutilElectronic extends Outils {

    public OutilElectronic(int id, String nom, int idoOrganisation) {
        super(id, nom, "Électrique", idoOrganisation);
    }

    @Override
    public String toString() {
        return "OutilElectroni" + getNom() + " ,Type : " + getType();
    }

}
