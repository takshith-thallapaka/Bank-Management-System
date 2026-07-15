/**
 * Custom checked exception thrown when a withdrawal amount
 * exceeds the available account balance.
 */
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
