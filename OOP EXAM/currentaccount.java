// CurrentAccount.java
public class CurrentAccount extends Account {
    private double overdraftLimit; // Stored as a positive number representing maximum debt

    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        // Allow withdrawal up to the negative overdraft limit
        if (this.balance - amount >= -overdraftLimit) {
            this.balance -= amount;
        } else {
            System.out.println("Withdrawal denied: Overdraft limit exceeded.");
        }
    }
}