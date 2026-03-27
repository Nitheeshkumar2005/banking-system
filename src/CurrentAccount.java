public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String owner, double balance, String accNo, double overdraftLimit) {
        super(owner, balance, accNo);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("  [!] Withdrawal amount must be positive.");
            return;
        }
        if (amount > getBalance() + overdraftLimit) {
            System.out.println("  [!] Exceeds overdraft limit!");
            System.out.println("      Available (with overdraft): Rs." + (getBalance() + overdraftLimit));
            return;
        }
        setBalance(getBalance() - amount);
        addTransaction("Withdrawn: Rs." + amount + " | Balance: Rs." + getBalance());
        System.out.println("  [-] Rs." + amount + " withdrawn successfully.");
        System.out.println("      New Balance: Rs." + getBalance());
        if (getBalance() < 0) {
            System.out.println("      [!] Warning: You are using overdraft.");
        }
    }

    public double getOverdraftLimit() { return overdraftLimit; }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("  Overdraft  : Rs." + overdraftLimit + " limit");
    }
}

