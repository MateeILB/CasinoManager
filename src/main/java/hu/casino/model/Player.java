package hu.casino.model;

import hu.casino.exception.InvalidNameException;

import java.io.Serializable;

public class Player implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String name;
    private final Wallet wallet;

    public Player(String name, long startBalance) {
        this.name = name;
        this.wallet = new Wallet(startBalance);
        if(this.name == null || this.name.isBlank()) throw new InvalidNameException(this.name);
    }

    public String getName() { return name; }
    public Wallet getWallet() { return wallet; }
    public long getBalance() { return wallet.getBalance(); }

    @Override
    public String toString() { return name + " (" + getBalance() + ")"; }
}