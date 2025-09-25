package poker;

import java.util.List;

public record Hand(List<Card> cards) {

    public String toString() {
        return cards.toString();
    }

    public int compareTo(Hand other) {
        return HandEvaluator.evaluate(this).compareTo(HandEvaluator.evaluate(other));
    }
}
