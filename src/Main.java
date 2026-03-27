//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static Bank bank = new Bank("JavaBank");

    public static void main(String[] args) {
        printWelcome();

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = getIntInput("Enter choice: ");

            switch (choice) {
                case 1: createAccountMenu();   break;
                case 2: depositMenu();          break;
                case 3: withdrawMenu();         break;
                case 4: checkBalanceMenu();     break;
                case 5: viewStatementMenu();    break;
                case 6: addInterestMenu();      break;
                case 7: bank.listAllAccounts(); break;
                case 0:
                    System.out.println("\n  Thank you for using JavaBank. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("  [!] Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    static void printWelcome() {
        System.out.println("\n  ╔══════════════════════════════════╗");
        System.out.println("  ║     JAVABANK MANAGEMENT SYSTEM   ║");
        System.out.println("  ║       Console Banking App         ║");
        System.out.println("  ╚══════════════════════════════════╝");
    }

    static void printMainMenu() {
        System.out.println("\n  ====== MAIN MENU ======");
        System.out.println("  1. Create Account");
        System.out.println("  2. Deposit");
        System.out.println("  3. Withdraw");
        System.out.println("  4. Check Balance");
        System.out.println("  5. View Statement");
        System.out.println("  6. Add Interest (Savings only)");
        System.out.println("  7. List All Accounts");
        System.out.println("  0. Exit");
        System.out.println("  =======================");
    }

    static void createAccountMenu() {
        System.out.println("\n  -- Create Account --");
        System.out.println("  1. Savings Account");
        System.out.println("  2. Current Account");
        int type = getIntInput("  Choose type: ");

        System.out.print("  Enter owner name: ");
        String name = scanner.nextLine().trim();

        double deposit = getDoubleInput("  Initial deposit amount: Rs.");

        if (type == 1) {
            double rate = getDoubleInput("  Interest rate (%): ");
            String accNo = bank.createSavingsAccount(name, deposit, rate);
            System.out.println("\n  [+] Savings Account created!");
            System.out.println("      Account Number: " + accNo);
            System.out.println("      Save this number for future use.");

        } else if (type == 2) {
            double overdraft = getDoubleInput("  Overdraft limit: Rs.");
            String accNo = bank.createCurrentAccount(name, deposit, overdraft);
            System.out.println("\n  [+] Current Account created!");
            System.out.println("      Account Number: " + accNo);
            System.out.println("      Save this number for future use.");

        } else {
            System.out.println("  [!] Invalid account type.");
        }
    }

    static void depositMenu() {
        System.out.println("\n  -- Deposit --");
        Account acc = getAccountFromUser();
        if (acc == null) return;
        double amount = getDoubleInput("  Enter deposit amount: Rs.");
        acc.deposit(amount);
    }

    static void withdrawMenu() {
        System.out.println("\n  -- Withdraw --");
        Account acc = getAccountFromUser();
        if (acc == null) return;
        double amount = getDoubleInput("  Enter withdrawal amount: Rs.");
        acc.withdraw(amount);
    }

    static void checkBalanceMenu() {
        System.out.println("\n  -- Check Balance --");
        Account acc = getAccountFromUser();
        if (acc == null) return;
        System.out.println("\n  Account Details:");
        acc.printDetails();
    }

    static void viewStatementMenu() {
        System.out.println("\n  -- View Statement --");
        Account acc = getAccountFromUser();
        if (acc == null) return;
        acc.printStatement();
    }

    static void addInterestMenu() {
        System.out.println("\n  -- Add Interest --");
        Account acc = getAccountFromUser();
        if (acc == null) return;
        if (acc instanceof SavingsAccount) {
            ((SavingsAccount) acc).addInterest();
        } else {
            System.out.println("  [!] Interest only applies to Savings Accounts.");
        }
    }

    static Account getAccountFromUser() {
        System.out.print("  Enter account number: ");
        String accNo = scanner.nextLine().trim();
        Account acc = bank.findAccount(accNo);
        if (acc == null) {
            System.out.println("  [!] Account not found: " + accNo);
        }
        return acc;
    }

    static int getIntInput(String prompt) {
        while (true) {
            System.out.print("  " + prompt);
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid number.");
            }
        }
    }

    static double getDoubleInput(String prompt) {
        while (true) {
            System.out.print("  " + prompt);
            try {
                double val = Double.parseDouble(scanner.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid amount.");
            }
        }
    }
}
