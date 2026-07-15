import java.util.List;
import java.util.Scanner;

/**
 * Entry point of the Bank Management System.
 * Provides a simple, menu-driven console interface for:
 *   - Creating new accounts
 *   - Logging in with account number + PIN
 *   - Depositing / withdrawing money
 *   - Checking balance
 *   - Viewing a mini statement (transaction history)
 *   - Changing PIN
 */
public class BankManagementSystem {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Bank bank = new Bank();

    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("      WELCOME TO JAVA BANK MANAGEMENT SYSTEM     ");
        System.out.println("=================================================");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    running = false;
                    System.out.println("\nThank you for using our Bank Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n----------------- MAIN MENU -----------------");
        System.out.println("1. Create New Account");
        System.out.println("2. Login to Existing Account");
        System.out.println("3. Exit");
        System.out.println("----------------------------------------------");
    }

    // ---------- Account creation ----------

    private static void createAccount() {
        System.out.println("\n--- Create New Account ---");
        System.out.print("Enter your full name: ");
        String name = scanner.nextLine().trim();

        String pin = readPin("Set a 4-digit PIN: ");
        double initialDeposit = readDouble("Enter initial deposit amount (min Rs. 500): ");

        while (initialDeposit < 500) {
            System.out.println("Initial deposit must be at least Rs. 500.");
            initialDeposit = readDouble("Enter initial deposit amount (min Rs. 500): ");
        }

        Account account = bank.createAccount(name, pin, initialDeposit);
        System.out.println("\nAccount created successfully!");
        System.out.println("Your Account Number is: " + account.getAccountNumber());
        System.out.println("Please save this number — you'll need it to log in.");
    }

    // ---------- Login & session ----------

    private static void login() {
        System.out.println("\n--- Login ---");
        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine().trim();
        String pin = readPin("Enter PIN: ");

        try {
            Account account = bank.authenticate(accNo, pin);
            System.out.println("\nLogin successful. Welcome, " + account.getAccountHolderName() + "!");
            sessionMenu(account);
        } catch (AccountNotFoundException | InvalidCredentialsException e) {
            System.out.println("Login failed: " + e.getMessage());
        }
    }

    private static void sessionMenu(Account account) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n------------- ACCOUNT MENU -------------");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Mini Statement (Last Transactions)");
            System.out.println("5. Change PIN");
            System.out.println("6. Logout");
            System.out.println("-----------------------------------------");

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    System.out.printf("Current Balance: Rs. %.2f%n", account.getBalance());
                    break;
                case 2:
                    depositMoney(account);
                    break;
                case 3:
                    withdrawMoney(account);
                    break;
                case 4:
                    printStatement(account);
                    break;
                case 5:
                    changePin(account);
                    break;
                case 6:
                    loggedIn = false;
                    System.out.println("Logged out successfully.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void depositMoney(Account account) {
        double amount = readDouble("Enter amount to deposit: ");
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        bank.deposit(account, amount);
        System.out.printf("Deposit successful. New balance: Rs. %.2f%n", account.getBalance());
    }

    private static void withdrawMoney(Account account) {
        double amount = readDouble("Enter amount to withdraw: ");
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        try {
            bank.withdraw(account, amount);
            System.out.printf("Withdrawal successful. New balance: Rs. %.2f%n", account.getBalance());
        } catch (InsufficientFundsException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }
    }

    private static void printStatement(Account account) {
        List<Transaction> history = account.getTransactionHistory();
        System.out.println("\n--- Mini Statement for " + account.getAccountNumber() + " ---");
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        int start = Math.max(0, history.size() - 10);
        for (int i = start; i < history.size(); i++) {
            System.out.println(history.get(i));
        }
    }

    private static void changePin(Account account) {
        String currentPin = readPin("Enter current PIN: ");
        if (!account.verifyPin(currentPin)) {
            System.out.println("Incorrect current PIN. PIN not changed.");
            return;
        }
        String newPin = readPin("Enter new 4-digit PIN: ");
        bank.changePin(account, newPin);
        System.out.println("PIN changed successfully.");
    }

    // ---------- Input helpers ----------

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    private static String readPin(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.matches("\\d{4}")) {
                return input;
            }
            System.out.println("PIN must be exactly 4 digits.");
        }
    }
}
