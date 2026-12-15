/**
 * Constructors.java
 * Demonstrates default, parameterized, and copy constructors using the 'this' keyword.
 */
class BankAccount {
    String accountHolder;
    String accountNumber;
    double balance;

    // Default constructor
    BankAccount() {
        this("Guest User", "0000", 0.0);
    }

    // Parameterized constructor
    BankAccount(String accountHolder, String accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Copy constructor
    BankAccount(BankAccount other) {
        this.accountHolder = other.accountHolder;
        this.accountNumber = other.accountNumber + "-COPY";
        this.balance = other.balance;
    }

    void printDetails() {
        System.out.printf("Holder: %-12s | Acc: %-10s | Balance: %.2f%n",
                accountHolder, accountNumber, balance);
    }
}

public class Constructors {
    public static void main(String[] args) {
        BankAccount defaultAcc = new BankAccount();
        BankAccount primaryAcc = new BankAccount("Meera", "ACC101", 15000.0);
        BankAccount backupAcc = new BankAccount(primaryAcc);

        defaultAcc.printDetails();
        primaryAcc.printDetails();
        backupAcc.printDetails();
    }
}
