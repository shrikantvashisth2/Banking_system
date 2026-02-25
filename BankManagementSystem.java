import java.io.*;
import java.util.*;

public class BankManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<BankAccount> accounts = new ArrayList<>();
    static final String FILE_NAME = "accounts.txt";

    public static void main(String[] args) {
        loadAccounts();

        while (true) {
            System.out.println("\n===== Bank Management System =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> depositMoney();
                case 3 -> withdrawMoney();
                case 4 -> viewAccount();
                case 5 -> {
                    saveAccounts();
                    System.out.println("Data Saved. Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid Choice!");
            }
        }
    }

    static void createAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        accounts.add(new BankAccount(accNo, name, balance));
        System.out.println("Account Created Successfully!");
    }

    static void depositMoney() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                System.out.print("Enter Amount: ");
                double amount = sc.nextDouble();
                acc.deposit(amount);
                return;
            }
        }
        System.out.println("Account Not Found!");
    }

    static void withdrawMoney() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                System.out.print("Enter Amount: ");
                double amount = sc.nextDouble();
                acc.withdraw(amount);
                return;
            }
        }
        System.out.println("Account Not Found!");
    }

    static void viewAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                System.out.println("Account Number: " + acc.getAccountNumber());
                System.out.println("Name: " + acc.getName());
                System.out.println("Balance: " + acc.getBalance());
                return;
            }
        }
        System.out.println("Account Not Found!");
    }

    static void saveAccounts() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (BankAccount acc : accounts) {
                bw.write(acc.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error Saving Data!");
        }
    }

    static void loadAccounts() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                accounts.add(BankAccount.fromString(line));
            }
        } catch (IOException e) {
            System.out.println("Error Loading Data!");
        }
    }
}