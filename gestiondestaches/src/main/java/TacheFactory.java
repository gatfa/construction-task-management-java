public interface TacheFactory {
    TacheComponent creerTache(int id, String nom, TypeTache type, String description, int idOrganisation, String date);
}
