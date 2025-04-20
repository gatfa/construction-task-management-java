enum TypeTache {
    BASIC(5, 5), // Pour Basic : score pour la première tâche en mode Basic
    PROFESSIONNEL(18, 18), // Pour Professionnel
    MEDIUM(18, 0);

    private final int points;
    private final int pointsSequence;

    TypeTache(int points, int pointsSequence) {
        this.points = points;
        this.pointsSequence = pointsSequence;
    }

    public int getPoints() {
        return points;
    }

    public int getPointsSequence() {
        return pointsSequence;
    }

}
