public abstract class Account {
    private String owner;
    private double balance;
    private String accountNumber;
    private java.util.ArrayList<String> transactionHistory;

    public Account(String owner, double balance, String accountNumber) {
        this.owner = owner;
        this.balance = balance;
        this.accountNumber = accountNumber;
        this.transactionHistory = new java.util.ArrayList<>();
        transactionHistory.add("Account created with balance: Rs." + balance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("  [!] Deposit amount must be positive.");
            return;
        }
        balance += amount;
        transactionHistory.add("Deposited: Rs." + amount + " | Balance: Rs." + balance);
        System.out.println("  [+] Rs." + amount + " deposited successfully.");
        System.out.println("      New Balance: Rs." + balance);
    }

    public abstract void withdraw(double amount);

    public void printStatement() {
        System.out.println("\n  --- Transaction History [" + accountNumber + "] ---");
        for (int i = 0; i < transactionHistory.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + transactionHistory.get(i));
        }
        System.out.println("  ----------------------------------------");
    }

    public double getBalance()          { return balance; }
    public String getOwner()            { return owner; }
    public String getAccountNumber()    { return accountNumber; }
    protected void setBalance(double b) { this.balance = b; }

    protected void addTransaction(String entry) {
        transactionHistory.add(entry);
    }

    public void printDetails() {
        System.out.println("  Account No : " + accountNumber);
        System.out.println("  Owner      : " + owner);
        System.out.println("  Balance    : Rs." + balance);
        System.out.println("  Type       : " + getClass().getSimpleName());
    }
}
