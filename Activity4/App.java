import java.io.*;
import java.util.*;

public class App {

    private static final String FILE_NAME = "accounts.csv";
    private static ArrayList<BankAccount> accounts = new ArrayList<>();

    public static void main(String[] args) {
        loadAccounts();
        beginTransaction();
    }

    // =============================
    // Transaction Menu Loop
    // =============================
    public static void beginTransaction() {

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. View Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1 -> viewBalance();

                case 2 -> {
                    System.out.print("Enter deposit amount: ");
                    double amount = scanner.nextDouble();
                    getFirstAccount().deposit(amount);
                    System.out.println("Deposit successful!");
                    System.out.println("New Balance: " + getFirstAccount().getBalance());
                }

                case 3 -> {
                    System.out.print("Enter withdrawal amount: ");
                    double amount = scanner.nextDouble();

                    boolean success = getFirstAccount().withdraw(amount);

                    if (success) {
                        System.out.println("Withdrawal successful!");
                        System.out.println("New Balance: " + getFirstAccount().getBalance());
                    } else {
                        System.out.println("Withdrawal failed (insufficient funds or invalid amount).");
                    }
                }

                case 0 -> {
                    saveAccounts();
                    System.out.println("Data saved. Goodbye!");
                }

                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        scanner.close();
    }

    // =============================
    // Helper Methods
    // =============================

    private static BankAccount getFirstAccount() {
        return accounts.get(0);
    }

    private static void viewBalance() {
        System.out.println("Current Balance: " +
                getFirstAccount().getBalance());
    }

    // =============================
    // Persistence Layer
    // =============================

    // Load CSV file
    private static void loadAccounts() {

    File file = new File(FILE_NAME);

    // If file does not exist → create default account
    if (!file.exists()) {
        System.out.println("No existing data file. Starting fresh.");

        accounts.add(new BankAccount(
                "0001",
                "Default User",
                1000
        ));

        return;
    }

    try (BufferedReader br = new BufferedReader(new FileReader(file))) {

        String line;
        while ((line = br.readLine()) != null) {

            String[] parts = line.split(",");

            if (parts.length == 3) {
                accounts.add(new BankAccount(
                        parts[0],
                        parts[1],
                        Double.parseDouble(parts[2])
                ));
            }
        }

        // ⭐ Important safety check
        if (accounts.isEmpty()) {
            accounts.add(new BankAccount("0001", "Default User", 1000));
        }

        System.out.println("Accounts loaded successfully.");

    } catch (Exception e) {
        System.out.println("Error loading accounts.");
    }
}

    // Save CSV file on exit
    private static void saveAccounts() {

        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (BankAccount acc : accounts) {
                pw.println(acc.toCSV());
            }

        } catch (Exception e) {
            System.out.println("Error saving accounts.");
        }
    }
}