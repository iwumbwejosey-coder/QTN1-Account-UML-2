// Customer.java
import java.util.ArrayList;
import java.util.List;

public class customer {
    private String name;
    private List<Account> accounts;

    public customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        this.accounts.add(account);
    }

    public double totalWorth() {
        double total = 0;
        for (Account acc : accounts) {
            total += acc.getBalance();
        }
        return total;
    }
}