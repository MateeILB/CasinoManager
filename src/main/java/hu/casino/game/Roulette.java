package hu.casino.game;

import hu.casino.model.Bet;
import java.util.Objects;
import java.util.Random;
import java.util.Set;

public class Roulette implements Game {
    private static final Set<Integer> RED_NUMBERS = Set.of(
            1, 3, 5, 7, 9, 12, 14, 16, 18, 19, 21, 23, 25, 27, 30, 32, 34, 36
    );
    private static final Set<String> OUTSIDE_BETS = Set.of("PIROS", "FEKETE", "PAROS", "PARATLAN");

    private final Random random;

    public Roulette(Random random) {
        this.random = Objects.requireNonNull(random, "A Random példány nem lehet null.");
    }

    @Override
    public String getName() {
        return "Rulett";
    }

    @Override
    public String getHelp() {
        return "Válassz: PIROS, FEKETE, PAROS, PARATLAN (2x) vagy 0-36 közti szám (36x)";
    }

    @Override
    public GameResult play(Bet bet) {
        String choice = bet.getChoice();
        int chosenNumber = parseRouletteNumber(choice);

        if (chosenNumber < 0 && !OUTSIDE_BETS.contains(choice)) {
            throw new IllegalArgumentException("Érvénytelen választás: " + choice);
        }

        int drawnNumber = random.nextInt(37);
        String color = getColor(drawnNumber);

        boolean won;
        long multiplier;

        if (chosenNumber >= 0) {
            multiplier = 36;
            won = drawnNumber == chosenNumber;
        } else {
            multiplier = 2;
            won = drawnNumber != 0 && isOutsideBetWinning(choice, drawnNumber, color);
        }

        long payout = won ? bet.getAmount() * multiplier : 0;
        return new GameResult(payout, "Kiesett: " + drawnNumber + " (" + color + ")");
    }

    private int parseRouletteNumber(String choice) {
        if (choice == null || choice.isBlank()) {
            return -1;
        }

        try {
            int number = Integer.parseInt(choice.trim());
            if (number >= 0 && number <= 36) {
                return number;
            }
            return -1;
        } catch (NumberFormatException ex) {
            return -1;
        }
    }

    private String getColor(int number) {
        if (number == 0) {
            return "ZOLD";
        }
        if (RED_NUMBERS.contains(number)) {
            return "PIROS";
        }
        return "FEKETE";
    }

    private boolean isOutsideBetWinning(String choice, int number, String color) {
        return switch (choice) {
            case "PIROS", "FEKETE" -> color.equals(choice);
            case "PAROS" -> number % 2 == 0;
            case "PARATLAN" -> number % 2 == 1;
            default -> false;
        };
    }
}