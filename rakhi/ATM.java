import java.util.Scanner;

// Class representing the user's bank account with balance and authentication
class BankAccount {
    private double balance;
    private final int pin;

    public BankAccount(double initialBalance, int pin) {
        this.balance = initialBalance;
        this.pin = pin;
    }

    public boolean verifyPin(int enteredPin) { return this.pin == enteredPin; }
    public double getBalance() { return balance; }

    // Deposits funds and validates amount
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraws funds, ensuring sufficient balance
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
            return true;
        } else {
            System.out.println("Insufficient funds or invalid amount.");
            return false;
        }
    }
}

// Class for ATM UI and menu options
public class ATM {
    private static final Scanner scanner = new Scanner(System.in);
    private BankAccount currentAccount;

    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000.0, 1234);
        ATM atm = new ATM();
        System.out.println("\nWelcome to the Bank ATM");
        if (atm.authenticateUser(account)) atm.showMenu();
        System.out.println("Thank you for using the Bank ATM.");
    }

    // Authenticates user via PIN
    private boolean authenticateUser(BankAccount account) {
        System.out.print("Enter PIN: ");
        int enteredPin = scanner.nextInt();
        if (account.verifyPin(enteredPin)) {
            this.currentAccount = account;
            return true;
        }
        System.out.println("Authentication failed.");
        return false;
    }

    // Displays menu and handles user input
    public void showMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n1. Balance | 2. Deposit | 3. Withdraw | 4. Exit");
            int option = scanner.nextInt();
            switch (option) {
                case 1 -> System.out.println("Balance: $" + currentAccount.getBalance());
                case 2 -> {
                    System.out.print("Deposit amount: ");
                    currentAccount.deposit(scanner.nextDouble());
                }
                case 3 -> {
                    System.out.print("Withdraw amount: ");
                    currentAccount.withdraw(scanner.nextDouble());
                }
                case 4 -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
    }
}