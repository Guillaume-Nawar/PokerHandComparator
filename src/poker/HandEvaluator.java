package poker;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static poker.Combination.*;
import static poker.Rank.*;

public class HandEvaluator {
    public static Combination evaluate(Hand hand) {
        if (isRoyalFlush(hand)) return ROYAL_FLUSH;
        if (isStraightFlush(hand)) return STRAIGHT_FLUSH;
        if (isFourOfAKind(hand)) return FOUR_OF_A_KIND;
        if (isFullHouse(hand)) return FULL_HOUSE;
        if (isFlush(hand)) return FLUSH;
        if (isStraight(hand)) return STRAIGHT;
        if (isThreeOfAKind(hand)) return THREE_OF_A_KIND;
        if (isTwoPair(hand)) return TWO_PAIR;
        if (isPair(hand)) return PAIR;
        return HIGH_CARD;
    }

    public static boolean isRoyalFlush(Hand hand) {
        return isFlush(hand)
                && hand.cards().stream()
                .map(Card::rank)
                .sorted()
                .toList()
                .equals(List.of(DIX, VALET, DAME, ROI, AS));
    }

    public static boolean isStraightFlush(Hand hand) {
        return isFlush(hand) && isStraight(hand);
    }

    public static boolean isFourOfAKind(Hand hand) {
        return countRanks(hand).containsValue(4L);
    }

    public static boolean isFullHouse(Hand hand) {
        var counts = countRanks(hand).values();
        return counts.contains(3L) && counts.stream().filter(v -> v == 2L).count() == 1;
    }

    public static boolean isFlush(Hand hand) {
        return hand.cards().stream().allMatch(c -> c.suit() == hand.cards().getFirst().suit());
    }

    public static boolean isStraight(Hand hand) {
        List<Integer> values = hand.cards().stream()
                .map(card -> card.rank().getIntRank())
                .distinct()
                .sorted()
                .toList();
        int first = values.getFirst();
        return values.equals(List.of(first, first + 1, first + 2, first + 3, first + 4));
    }

    public static boolean isThreeOfAKind(Hand hand) {
        var values = countRanks(hand).values();
        return values.contains(3L) && values.stream().noneMatch(v -> v == 2L);
    }

    public static boolean isTwoPair(Hand hand) {
        return countRanks(hand).values().stream().filter(v -> v == 2).count() == 2;
    }

    public static boolean isPair(Hand hand) {
        var values = countRanks(hand).values();
        return values.stream().filter(v -> v == 2L).count() == 1;
    }

    private static Map<Rank, Long> countRanks(Hand hand) {
        return hand.cards().stream()
                .collect(Collectors.groupingBy(Card::rank, Collectors.counting()));
    }

}

