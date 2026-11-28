package hu.casino.game;

import hu.casino.model.Bet;
import java.util.Objects;
import java.util.Random;

public class SlotMachine implements Game {
    private static final String[] SYMBOLS = {"CHERRY", "LEMON", "BELL", "SEVEN"};

    private final Random random;

    public SlotMachine(Random random) {
        this.random = Objects.requireNonNull(random, "A Random példány nem lehet null.");
    }

    @Override
    public String getName() {
        return "SlotMachine";
    }

    @Override
    public String getHelp() {
        return "Nincs választás (írj valamit). 3 egyforma: 10x, 2 egyforma: 2x";
    }

    @Override
    public GameResult play(Bet bet) {
        String first = spinSymbol();
        String second = spinSymbol();
        String third = spinSymbol();

        long multiplier = calculateMultiplier(first, second, third);
        long payout = bet.getAmount() * multiplier;
        String description = "[" + first + " | " + second + " | " + third + "]";

        return new GameResult(payout, description);
    }

    private String spinSymbol() {
        int index = random.nextInt(SYMBOLS.length);
        return SYMBOLS[index];
    }

    private long calculateMultiplier(String a, String b, String c) {
        if (a.equals(b) && b.equals(c)) {
            return 10;
        }
        if (a.equals(b) || b.equals(c) || a.equals(c)) {
            return 2;
        }
        return 0;
    }
}