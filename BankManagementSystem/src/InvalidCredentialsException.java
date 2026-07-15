/**
 * Custom checked exception thrown when login credentials
 * (account number / PIN) are invalid.
 */
public class InvalidCredentialsException extends Exception {
    public InvalidCredentialsException(String message) {
        super(message);
    }
}
