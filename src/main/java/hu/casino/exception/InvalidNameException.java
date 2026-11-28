package hu.casino.exception;

public class InvalidNameException extends RuntimeException {
    public InvalidNameException(String name) {
        super("Nem megfelelő név: " + name);
    }
}
