import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a bank account belonging to a customer.
 * Encapsulates balance, PIN-based authentication, and transaction history.
 */
public class Account implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String accountNumber;
    private final String accountHolderName;
    private String pin;
    private double balance;
    private final List<Transaction> transactionHistory;

    public Account(String accountNumber, String accountHolderName, String pin, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.balance = initialDeposit;
        this.transactionHistory = new ArrayList<>();

        if (initialDeposit > 0) {
            transactionHistory.add(new Transaction("OPENING", initialDeposit, initialDeposit));
        }
    }

    // ---------- Getters ----------

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    // ---------- Authentication ----------

    public boolean verifyPin(String enteredPin) {
        return this.pin.equals(enteredPin);
    }

    public void changePin(String newPin) {
        this.pin = newPin;
    }

    // ---------- Core banking operations ----------

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add(new Transaction("DEPOSIT", amount, balance));
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient balance. Available balance: Rs. " + String.format("%.2f", balance));
        }
        balance -= amount;
        transactionHistory.add(new Transaction("WITHDRAW", amount, balance));
    }

    @Override
    public String toString() {
        return "Account No: " + accountNumber
                + " | Holder: " + accountHolderName
                + " | Balance: Rs. " + String.format("%.2f", balance);
    }
}
