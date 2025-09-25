package poker;

public enum Rank {
    DEUX(2, "2"),
    TROIS(3, "3"),
    QUATRE(4, "4"),
    CINQ(5, "5"),
    SIX(6, "6"),
    SEPT(7, "7"),
    HUIT(8, "8"),
    NEUF(9, "9"),
    DIX(10, "10"),
    VALET(11, "V"),
    DAME(12, "D"),
    ROI(13, "R"),
    AS(14, "A");

    private final int intRank;
    private final String stringRank;

    Rank(int intRank, String stringRank) {
        this.intRank = intRank;
        this.stringRank = stringRank;
    }

    public int getIntRank() {
        return intRank;
    }

    public String toString() {
        return stringRank;
    }
}


