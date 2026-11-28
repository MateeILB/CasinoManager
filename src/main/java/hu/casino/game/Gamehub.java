package hu.casino.game;

import hu.casino.exception.InvalidNameException;

import java.util.Objects;
import java.util.Random;

// hub a jatekok peldanyositasara, hogy ne kelljen mindenhol randomozni
public class Gamehub {
    private final Random random;

    public Gamehub() {
        this(new Random());
    }

    public Gamehub(Random random) {
        this.random = Objects.requireNonNull(random, "A Random példány nem lehet null.");
    }

    public Game createGame(String type) {
        if (type == null || type.isBlank()) {
            throw new InvalidNameException(type);
        }

        String normalizedType = type.trim().toUpperCase();
        return switch (normalizedType) {
            case "COINFLIPP", "COINFLIP"  -> new Coinflipp(random);
            case "ROULETTE", "RULETT" -> new Roulette(random);
            case "BLACKJACK" -> new BlackJack(random);
            case "SLOT", "SLOTMACHINE" -> new SlotMachine(random);
            default -> throw new IllegalArgumentException("Ismeretlen játék: " + type);
        };
    }
}