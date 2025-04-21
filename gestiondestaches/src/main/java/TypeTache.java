enum TypeTache {
    BASIC(5),
    PROFESSIONNEL(18),
    MEDIUM(18);

    private final int points;

    TypeTache(int points) {
        this.points = points;

    }

    public int getPoints() {
        return points;
    }

}
