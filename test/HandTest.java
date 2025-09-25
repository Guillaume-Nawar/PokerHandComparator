import org.junit.Test;
import poker.Card;
import poker.Hand;

import java.util.ArrayList;
import java.util.List;

import static poker.Rank.*;
import static poker.Rank.SEPT;
import static poker.Suit.*;
import static poker.Suit.CARREAU;

public class HandTest {

    @Test
    public void testHand() {
        Card card1 = new Card(AS, PIQUE);
        Card card2 = new Card(DEUX, TREFLE);
        Card card3 = new Card(DAME, COEUR);
        Card card4 = new Card(SEPT, CARREAU);
        Card card5 = new Card(SEPT, PIQUE);

        List<Card> cards = new ArrayList<>();
        cards.add(card1);
        cards.add(card2);
        cards.add(card3);
        cards.add(card4);
        cards.add(card5);
        Hand hand = new Hand(cards);

        System.out.println(hand);

    }
}
