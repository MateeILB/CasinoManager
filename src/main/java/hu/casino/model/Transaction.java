package hu.casino.model;

import java.io.Serializable;
import java.time.LocalDateTime;


public class Transaction implements Serializable {
    private final LocalDateTime time;
    private final String type;
    private final long amount;
    private final String description;

    public Transaction(LocalDateTime time, String type, long amount, String description) {
        this.time = time;
        this.type = type;
        this.amount = amount;
        this.description = description;
    }
    public LocalDateTime getTime() {
        return time;
    }
    public String getType() {
        return type;
    }
    public long getAmount() {
        return amount;
    }
    public String getDescription() {
        return description;
    }
    @Override
    public String toString() {
        return String.format("%s | %-8s | %+d | %s",
                time.withNano(0), type, amount, description);
    }
}


