package poker;

public enum Suit {
    COEUR("♥︎", "\u001B[31m"),
    CARREAU("♦︎", "\u001B[33m"),
    TREFLE("♣︎", "\u001B[32m"),
    PIQUE("♠︎", "\u001B[34m");

    private String stringSuit;
    private String colorSuit;

    Suit(String stringSuit, String colorSuit) {
        this.stringSuit = stringSuit;
        this.colorSuit = colorSuit;
    }

    public String toString() {
        return stringSuit;
    }

    public String getColorSuit() {
        return colorSuit;
    }
}
