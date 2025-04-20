public enum Sequence {
    PREPARATION("Préparation du Site", 5, 18),
    FONDATIONS("Fondations", 9, 30),
    STRUCTURE("Construction de la Structure", 10, 40),
    CLOISONS("Cloisons, Fenêtres et Toiture", 7, 25),
    INSTALLATION("Installation des Systèmes Techniques", 8, 30),
    FINITION("Finitions et Sécurisation", 6, 22),
    NETTOYAGE("Nettoyage et Réception", 4, 15);

    private final String libelle;
    private final int scoreBasic, scorePro;

    Sequence(String libelle, int basic, int pro) {
        this.libelle = libelle;
        this.scoreBasic = basic;
        this.scorePro = pro;
    }

    public String getLibelle() {
        return libelle;
    }

    public int getScore(boolean pro) {
        return pro ? scorePro : scoreBasic;
    }

    public boolean hasNext() {
        return this.ordinal() < values().length - 1;
    }

    public Sequence next() {
        return values()[this.ordinal() + 1];
    }
}
