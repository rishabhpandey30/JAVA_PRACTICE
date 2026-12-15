/**
 * Encapsulation.java
 * Demonstrates data hiding using private fields, validation in setters, and getters.
 */
class SecureWallet {
    private final String ownerName;
    private double balance;

    SecureWallet(String ownerName, double initialBalance) {
        this.ownerName = ownerName;
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        }
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit failed: amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposited " + amount + ". New balance: " + balance);
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Withdrawal failed: insufficient funds or invalid amount.");
            return false;
        }
        balance -= amount;
        System.out.println("Withdrew " + amount + ". Remaining balance: " + balance);
        return true;
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        SecureWallet wallet = new SecureWallet("Neha", 1000.0);
        System.out.println("Wallet Owner: " + wallet.getOwnerName());
        System.out.println("Initial Balance: " + wallet.getBalance());

        wallet.deposit(500.0);
        wallet.withdraw(300.0);
        wallet.withdraw(5000.0);
    }
}
