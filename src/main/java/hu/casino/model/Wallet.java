package hu.casino.model;
import hu.casino.exception.InsufficientFundsException;
import hu.casino.exception.InvalidBetAmountException;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Wallet implements Serializable
{

    private long balance;
    private final List<Transaction> history = new ArrayList<>();

    public Wallet(long initialBalance) {
        if (initialBalance < 0) throw new
                InvalidBetAmountException(initialBalance);
        this.balance = initialBalance;
        if (initialBalance > 0) record("befizetés", initialBalance, "Kezdő egyenleg");
    }
    public long getBalance() { return balance; }

    //befizetés
    public void deposit(long amount, String description) {
        if (amount <= 0) throw new InvalidBetAmountException(amount);
        balance += amount;
        record("befizetés", amount, description);
    }
    //kifiz
    public void withdraw(long amount, String description) {
        if (amount <= 0) throw new InvalidBetAmountException(amount);
        if (amount > balance) throw new InsufficientFundsException(amount, balance);
        balance -= amount;
        record("kifizetés", -amount, description);
    }

    //kivulrol nem modosithato
    public List<Transaction> getHistory() { return Collections.unmodifiableList(history); }

    //uj Transactiont hoz letre es berakja a listaba
    private void record(String type, long amount, String description) {
        history.add(new Transaction(LocalDateTime.now(), type, amount, description));
    }
}


