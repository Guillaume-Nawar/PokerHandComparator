import org.junit.Test;
import poker.Card;
import poker.Hand;
import poker.HandEvaluator;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static poker.Combination.*;
import static poker.Rank.*;
import static poker.Suit.*;

public class HandEvaluatorTest {

    @Test
    public void highCard() {
        Hand highCard = new Hand(List.of(
                new Card(AS, PIQUE),
                new Card(DIX, COEUR),
                new Card(HUIT, TREFLE),
                new Card(QUATRE, CARREAU),
                new Card(DEUX, COEUR)
        ));
        assertEquals(HIGH_CARD, HandEvaluator.evaluate(highCard));
    }

    @Test
    public void pair() {
        Hand hand = new Hand(List.of(
                new Card(AS, PIQUE),
                new Card(AS, COEUR),
                new Card(HUIT, TREFLE),
                new Card(QUATRE, CARREAU),
                new Card(DEUX, COEUR)
        ));
        assertEquals(PAIR, HandEvaluator.evaluate(hand));
    }

    @Test
    public void twoPair() {
        Hand hand = new Hand(List.of(
                new Card(AS, PIQUE),
                new Card(AS, COEUR),
                new Card(QUATRE, TREFLE),
                new Card(QUATRE, COEUR),
                new Card(DEUX, CARREAU)
        ));
        assertEquals(TWO_PAIR, HandEvaluator.evaluate(hand));
    }

    @Test
    public void threeOfAKind() {
        Hand hand = new Hand(List.of(
                new Card(DAME, PIQUE),
                new Card(DAME, COEUR),
                new Card(DAME, TREFLE),
                new Card(NEUF, CARREAU),
                new Card(TROIS, COEUR)
        ));
        assertEquals(THREE_OF_A_KIND, HandEvaluator.evaluate(hand));
    }

    @Test
    public void straight() {
        Hand hand = new Hand(List.of(
                new Card(SIX, COEUR),
                new Card(SEPT, PIQUE),
                new Card(HUIT, TREFLE),
                new Card(NEUF, COEUR),
                new Card(DIX, CARREAU)
        ));
        assertEquals(STRAIGHT, HandEvaluator.evaluate(hand));
    }

    @Test
    public void flush() {
        Hand hand = new Hand(List.of(
                new Card(DEUX, COEUR),
                new Card(SIX, COEUR),
                new Card(HUIT, COEUR),
                new Card(ROI, COEUR),
                new Card(DIX, COEUR)
        ));
        assertEquals(FLUSH, HandEvaluator.evaluate(hand));
    }

    @Test
    public void fullHouse() {
        Hand hand = new Hand(List.of(
                new Card(ROI, COEUR),
                new Card(ROI, TREFLE),
                new Card(ROI, CARREAU),
                new Card(DIX, PIQUE),
                new Card(DIX, COEUR)
        ));
        assertEquals(FULL_HOUSE, HandEvaluator.evaluate(hand));
    }

    @Test
    public void fourOfAKind() {
        Hand hand = new Hand(List.of(
                new Card(NEUF, COEUR),
                new Card(NEUF, TREFLE),
                new Card(NEUF, CARREAU),
                new Card(NEUF, PIQUE),
                new Card(DAME, COEUR)
        ));
        assertEquals(FOUR_OF_A_KIND, HandEvaluator.evaluate(hand));
    }

    @Test
    public void straightFlush() {
        Hand hand = new Hand(List.of(
                new Card(QUATRE, PIQUE),
                new Card(CINQ, PIQUE),
                new Card(SIX, PIQUE),
                new Card(SEPT, PIQUE),
                new Card(HUIT, PIQUE)
        ));
        assertEquals(STRAIGHT_FLUSH, HandEvaluator.evaluate(hand));
    }

    @Test
    public void royalFlush() {
        Hand hand = new Hand(List.of(
                new Card(DIX, COEUR),
                new Card(VALET, COEUR),
                new Card(DAME, COEUR),
                new Card(ROI, COEUR),
                new Card(AS, COEUR)
        ));
        assertEquals(ROYAL_FLUSH, HandEvaluator.evaluate(hand));
    }
}
