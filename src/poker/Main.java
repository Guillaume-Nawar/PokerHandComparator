package poker;

import java.util.*;

import static poker.Rank.*;
import static poker.Suit.*;


public class Main {
    /*
    public static void main(String[] args) {
        System.out.println("\n" + "-".repeat(175));

        Scanner scanner = new Scanner(System.in);
        System.out.print("Saisir main : ");
        String line = scanner.nextLine();
        scanner.close();

        String[] tokens = line.split("\\s+");
        List<Card> cards = new ArrayList<>();
        for (String token : tokens) {
            Card card = parseCard(token);
            if (cards.contains(card)) {
                throw new IllegalArgumentException("Carte dupliquée détectée : " + card);
            }
            cards.add(card);
        }

        if (cards.size() != 5) {
            throw new IllegalArgumentException("La main doit contenir exactement 5 cartes");
        }
        Hand hand = new Hand(cards);
        System.out.println("La main " + hand + " est " + HandEvaluator.evaluate(hand).getName());

        System.out.println("-".repeat(175));
    }*/

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n" + "-".repeat(175));

        // Saisie de la première main
        System.out.print("Saisir première main : ");
        Hand hand1 = lireMain(scanner);

        // Saisie de la deuxième main
        System.out.print("Saisir deuxième main : ");
        Hand hand2 = lireMain(scanner);

        // Fermeture du scanner
        scanner.close();

        // Affichage des combinaisons
        System.out.println("Main 1 : " + hand1 + " → " + HandEvaluator.evaluate(hand1).getName());
        System.out.println("Main 2 : " + hand2 + " → " + HandEvaluator.evaluate(hand2).getName());

        // Comparaison des deux mains
        int comparaison = HandEvaluator.evaluate(hand1).compareTo(HandEvaluator.evaluate(hand2));
        if (comparaison > 0) {
            System.out.println("→ La main 1 gagne !");
        } else if (comparaison < 0) {
            System.out.println("→ La main 2 gagne !");
        } else {
            System.out.println("→ Égalité !");
        }

        System.out.println("-".repeat(175));
    }

    private static Hand lireMain(Scanner scanner) {
        String line = scanner.nextLine();
        String[] tokens = line.trim().split("\\s+");

        if (tokens.length != 5) {
            throw new IllegalArgumentException("La main doit contenir exactement 5 cartes");
        }

        List<Card> cards = new ArrayList<>();
        Set<String> uniqueTokens = new HashSet<>();

        for (String token : tokens) {
            if (!uniqueTokens.add(token.toUpperCase())) {
                throw new IllegalArgumentException("Carte dupliquée détectée : " + token);
            }
            cards.add(parseCard(token));
        }

        return new Hand(cards);
    }


    private static Card parseCard(String token) {
        String rankPart = token.substring(0, token.length() - 2);
        String suitPart = token.substring(token.length() - 2);

        Rank rank = switch (rankPart.toUpperCase()) {
            case "2" -> DEUX;
            case "3" -> TROIS;
            case "4" -> QUATRE;
            case "5" -> CINQ;
            case "6" -> SIX;
            case "7" -> SEPT;
            case "8" -> HUIT;
            case "9" -> NEUF;
            case "10" -> DIX;
            case "V" -> VALET;
            case "D" -> DAME;
            case "R" -> ROI;
            case "A" -> AS;
            default -> throw new IllegalArgumentException("Rang inconnu : " + rankPart);
        };

        Suit suit = switch (suitPart.toUpperCase()) {
            case "PI" -> PIQUE;
            case "CO" -> COEUR;
            case "TR" -> TREFLE;
            case "CA" -> CARREAU;
            default -> throw new IllegalArgumentException("Couleur inconnue : " + suitPart);
        };

        return new Card(rank, suit);
    }
}