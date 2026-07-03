// SavingsAccount.java
public class SavingsAccount extends Account {
    private double interestRate; // e.g., 0.05 for 5%

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {
        // Refuse withdrawal if it takes balance below zero
        if (this.balance - amount >= 0) {
            this.balance -= amount;
        } else {
            System.out.println("Withdrawal denied: Insufficient savings balance.");
        }
    }

    public void addInterest() {
        this.balance += (this.balance * (this.interestRate / 100));
    }
}