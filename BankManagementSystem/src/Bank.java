import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Core banking engine. Manages the collection of accounts, handles
 * account creation, authentication, deposits/withdrawals, and
 * persists account data to disk so it survives between program runs.
 */
public class Bank {

    private Map<String, Account> accounts;
    private int nextAccountNumber;

    private static final String DATA_FILE = "bank_data.ser";
    private static final int STARTING_ACCOUNT_NUMBER = 10001;

    public Bank() {
        accounts = new HashMap<>();
        nextAccountNumber = STARTING_ACCOUNT_NUMBER;
        loadData();
    }

    /** Creates a new account and returns it. Automatically persists to disk. */
    public Account createAccount(String name, String pin, double initialDeposit) {
        String accountNumber = "ACC" + nextAccountNumber;
        nextAccountNumber++;

        Account account = new Account(accountNumber, name, pin, initialDeposit);
        accounts.put(accountNumber, account);
        saveData();
        return account;
    }

    /** Authenticates a user by account number and PIN. */
    public Account authenticate(String accountNumber, String pin)
            throws AccountNotFoundException, InvalidCredentialsException {

        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new AccountNotFoundException("No account found with number: " + accountNumber);
        }
        if (!account.verifyPin(pin)) {
            throw new InvalidCredentialsException("Incorrect PIN. Access denied.");
        }
        return account;
    }

    /** Deposits money into the given account and persists the change. */
    public void deposit(Account account, double amount) {
        account.deposit(amount);
        saveData();
    }

    /** Withdraws money from the given account and persists the change. */
    public void withdraw(Account account, double amount) throws InsufficientFundsException {
        account.withdraw(amount);
        saveData();
    }

    /** Updates an account's PIN and persists the change. */
    public void changePin(Account account, String newPin) {
        account.changePin(newPin);
        saveData();
    }

    public boolean accountExists(String accountNumber) {
        return accounts.containsKey(accountNumber);
    }

    public int getTotalAccounts() {
        return accounts.size();
    }

    // ---------- Persistence ----------

    @SuppressWarnings("unchecked")
    private void loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            accounts = (Map<String, Account>) ois.readObject();
            nextAccountNumber = (Integer) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Warning: Could not load existing account data. Starting fresh.");
            accounts = new HashMap<>();
            nextAccountNumber = STARTING_ACCOUNT_NUMBER;
        }
    }

    private void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(accounts);
            oos.writeObject(nextAccountNumber);
        } catch (IOException e) {
            System.out.println("Error saving account data: " + e.getMessage());
        }
    }
}
