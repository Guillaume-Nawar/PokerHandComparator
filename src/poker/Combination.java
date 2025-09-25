package poker;

public enum Combination {
        HIGH_CARD("une Carte Haute"),
        PAIR("une Paire"),
        TWO_PAIR("une Double Paire"),
        THREE_OF_A_KIND("un Brelan"),
        STRAIGHT("une Quinte"),
        FLUSH("un Flush"),
        FULL_HOUSE("un Full"),
        FOUR_OF_A_KIND("un Carré"),
        STRAIGHT_FLUSH("une Quinte Flush"),
        ROYAL_FLUSH("une Quinte Flush Royale");

        private final String name;

        Combination(String name) {
                this.name = name;
        }

        public String getName() {
                return name;
        }
}
