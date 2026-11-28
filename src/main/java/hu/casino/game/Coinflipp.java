package hu.casino.game;

import hu.casino.model.Bet;
import java.util.Objects;
import java.util.Random;

public class Coinflipp implements Game {
    private final Random random;

    public Coinflipp(Random random) {
        this.random = Objects.requireNonNull(random, "A Random példány nem lehet null.");
    }

    @Override
    public String getName() {
        return "COINFLIP";
    }

    @Override
    public String getHelp() {
        return "Válassz: FEJ vagy IRAS (2-es szorzó)";
    }

    @Override
    public GameResult play(Bet bet) {
        String choice = bet.getChoice();
        if (!"FEJ".equals(choice) && !"IRAS".equals(choice)) {
            throw new IllegalArgumentException("Csak FEJ vagy IRAS választható.");
        }

        String result = random.nextBoolean() ? "FEJ" : "IRAS";
        boolean won = result.equals(choice);
        long payout = won ? bet.getAmount() * 2 : 0;

        return new GameResult(payout, "Dobás: " + result);
    }
}