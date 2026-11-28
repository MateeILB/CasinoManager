package hu.casino.game;

import java.util.Objects;

// A payout a tárcába visszautalt teljes összeg (0 = veszteség, tét = döntetlen).
public class GameResult {
    private final long payout;
    private final String description;

    public GameResult(long payout, String description) {
        this.payout = payout;
        this.description = Objects.requireNonNull(description, "A leírás nem lehet null.");
    }

    public long getPayout() {
        return payout;
    }

    public String getDescription() {
        return description;
    }

    public boolean won(long stake) {
        return payout > stake;
    }
}