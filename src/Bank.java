import java.util.ArrayList;

public class Bank {
    private String bankName;
    private ArrayList<Account> accounts;
    private int accountCounter;

    public Bank(String bankName) {
        this.bankName = bankName;
        this.accounts = new ArrayList<>();
        this.accountCounter = 1001;
    }

    public String createSavingsAccount(String owner, double initialDeposit, double interestRate) {
        String accNo = "SAV" + accountCounter++;
        SavingsAccount acc = new SavingsAccount(owner, initialDeposit, accNo, interestRate);
        accounts.add(acc);
        return accNo;
    }

    public String createCurrentAccount(String owner, double initialDeposit, double overdraftLimit) {
        String accNo = "CUR" + accountCounter++;
        CurrentAccount acc = new CurrentAccount(owner, initialDeposit, accNo, overdraftLimit);
        accounts.add(acc);
        return accNo;
    }

    public Account findAccount(String accNo) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equalsIgnoreCase(accNo)) {
                return acc;
            }
        }
        return null;
    }

    public void listAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("  No accounts found.");
            return;
        }
        System.out.println("\n  All Accounts in " + bankName + ":");
        System.out.println("  " + "-".repeat(50));
        for (Account acc : accounts) {
            System.out.printf("  %-10s | %-15s | Rs.%-10.2f | %s%n",
                    acc.getAccountNumber(),
                    acc.getOwner(),
                    acc.getBalance(),
                    acc.getClass().getSimpleName());
        }
        System.out.println("  " + "-".repeat(50));
    }

    public String getBankName() { return bankName; }
    public int getTotalAccounts() { return accounts.size(); }
}
