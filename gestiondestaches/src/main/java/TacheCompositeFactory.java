public class TacheCompositeFactory implements TacheFactory {

    @Override
    public TacheComponent creerTache(int id, String nom, TypeTache type, String description, int idOrganisation,
            String date) {
        return new TacheFeuille(id, nom, type, description, idOrganisation, date);
    }

}
