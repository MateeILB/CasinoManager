package hu.casino.exception;

public class InvalidBetAmountException extends RuntimeException {
    public InvalidBetAmountException(long amount) {
        super("Érvénytelen összeg: " + amount + "(pozitívnak kell lennie");
    }
}
