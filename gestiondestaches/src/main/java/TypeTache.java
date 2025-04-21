enum TypeTache {
    BASIC(5), // Pour Basic : score pour la première tâche en mode Basic
    PROFESSIONNEL(18), // Pour Professionnel
    MEDIUM(18);

    private final int points;

    TypeTache(int points) {
        this.points = points;

    }

    public int getPoints() {
        return points;
    }

}
