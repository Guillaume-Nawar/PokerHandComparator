import org.junit.Test;
import poker.Card;

import static org.junit.Assert.assertEquals;
import static poker.Rank.*;
import static poker.Rank.SEPT;
import static poker.Suit.*;
import static poker.Suit.CARREAU;

public class CardTest {

    @Test
    public void testCard() {

        Card card1 = new Card(AS, PIQUE);
        Card card2 = new Card(DEUX, TREFLE);
        Card card3 = new Card(DAME, COEUR);
        Card card4 = new Card(SEPT, CARREAU);

        System.out.println(card1);
        System.out.println(card2);
        System.out.println(card3);
        System.out.println(card4);
    }

}
