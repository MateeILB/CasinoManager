package hu.casino.exception;

public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(long requested, long balance) {
        super("Nincs elég fedezet: kért " + requested+", egyenleg: "
                + balance);
    }
}
