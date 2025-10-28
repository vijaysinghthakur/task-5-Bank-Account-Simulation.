import java.util.ArrayList;
import java.util.Scanner;

// Represents a single bank account
class Account {
    private int accountNumber;
    private String holderName;
    private double balance;
    private ArrayList<String> transactions = new ArrayList<>();

    // Constructor
    public Account(int accountNumber, String holderName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialDeposit;
        transactions.add("Account created with initial deposit: $" + initialDeposit);
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited: $" + amount);
            System.out.println("✅ Amount deposited successfully!");
        } else {
            System.out.println("❌ Invalid deposit amount!");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add("Withdrew: $" + amount);
            System.out.println("✅ Withdrawal successful!");
        } else {
            System.out.println("❌ Insufficient balance or invalid amount!");
        }
    }

    // Show current balance
    public void viewBalance() {
        System.out.println("💰 Current Balance: $" + balance);
    }

    // Show all transactions
    public void viewTransactions() {
        System.out.println("\n--- Transaction History for " + holderName + " ---");
        for (String t : transactions) {
            System.out.println(t);
        }
    }

    public int getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
}

// Main class - manages multiple accounts
public class BankSystem {
    private static ArrayList<Account> accounts = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Bank Account Simulation =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. View Balance");
            System.out.println("5. View Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> depositMoney();
                case 3 -> withdrawMoney();
                case 4 -> viewBalance();
                case 5 -> viewTransactions();
                case 6 -> System.out.println("Exiting... Thank you for using our bank!");
                default -> System.out.println("Invalid choice. Try again!");
            }
        } while (choice != 6);
    }

    // Create a new account
    private static void createAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Initial Deposit: ");
        double deposit = sc.nextDouble();

        accounts.add(new Account(accNo, name, deposit));
        System.out.println("✅ Account created successfully for " + name + "!");
    }

    // Find account by number
    private static Account findAccount(int accNo) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accNo)
                return acc;
        }
        return null;
    }

    // Deposit money
    private static void depositMoney() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        Account acc = findAccount(accNo);
        if (acc != null) {
            System.out.print("Enter Deposit Amount: ");
            double amount = sc.nextDouble();
            acc.deposit(amount);
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    // Withdraw money
    private static void withdrawMoney() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        Account acc = findAccount(accNo);
        if (acc != null) {
            System.out.print("Enter Withdrawal Amount: ");
            double amount = sc.nextDouble();
            acc.withdraw(amount);
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    // View balance
    private static void viewBalance() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        Account acc = findAccount(accNo);
        if (acc != null) {
            acc.viewBalance();
        } else {
            System.out.println("❌ Account not found!");
        }
    }

    // View transaction history
    private static void viewTransactions() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        Account acc = findAccount(accNo);
        if (acc != null) {
            acc.viewTransactions();
        } else {
            System.out.println("❌ Account not found!");
        }
    }
}
