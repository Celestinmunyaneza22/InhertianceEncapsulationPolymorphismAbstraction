class BankAccount {
    private double balance;

    // Setter
    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
        }
    }

    // Getter
    public double getBalance() {
        return balance;
    }
}

public class encapsulate {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.setBalance(1000.50);
        System.out.println("Balance: $" + account.getBalance());
    }
}
