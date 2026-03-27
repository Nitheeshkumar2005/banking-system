public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String owner, double balance, String accNo, double interestRate) {
        super(owner, balance, accNo);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("  [!] Withdrawal amount must be positive.");
            return;
        }
        if (amount > getBalance()) {
            System.out.println("  [!] Insufficient funds! Available: Rs." + getBalance());
            return;
        }
        setBalance(getBalance() - amount);
        addTransaction("Withdrawn: Rs." + amount + " | Balance: Rs." + getBalance());
        System.out.println("  [-] Rs." + amount + " withdrawn successfully.");
        System.out.println("      New Balance: Rs." + getBalance());
    }

    public void addInterest() {
        double interest = getBalance() * interestRate / 100;
        setBalance(getBalance() + interest);
        addTransaction("Interest added: Rs." + interest + " @ " + interestRate + "% | Balance: Rs." + getBalance());
        System.out.println("  [*] Interest added: Rs." + interest + " (" + interestRate + "%)");
        System.out.println("      New Balance: Rs." + getBalance());
    }

    public double getInterestRate() { return interestRate; }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("  Interest   : " + interestRate + "% per year");
    }
}
