import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single transaction (deposit/withdrawal) on an account.
 * Implements Serializable so it can be saved to disk along with Account data.
 */
public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String type;
    private final double amount;
    private final double balanceAfter;
    private final String timestamp;

    public Transaction(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    public String getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return String.format("[%s]  %-10s  Rs. %-12.2f  Balance: Rs. %.2f",
                timestamp, type, amount, balanceAfter);
    }
}
