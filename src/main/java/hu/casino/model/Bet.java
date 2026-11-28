package hu.casino.model;

import hu.casino.exception.InvalidBetAmountException;

// Tét: összeg + a játékos választása (pl. "PIROS", "17", "FEJ").
public class Bet {
    private final long amount;
    private final String choice;

    public Bet(long amount, String choice) {
        if (amount <= 0) {
            throw new InvalidBetAmountException(amount);
        }
        this.amount = amount;

        if (choice == null) {
            this.choice = "";
        } else {
            this.choice = choice.trim().toUpperCase();
        }
    }

    public long getAmount() {
        return amount;
    }

    public String getChoice() {
        return choice;
    }
}