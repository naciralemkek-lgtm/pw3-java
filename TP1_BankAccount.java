public class BankAccount {

    // Attributes
    private String ownerName;
    private double balance;

    // Constructor
    public BankAccount(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

    // Deposit method
    public void deposit(double amount) {
        balance += amount;
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Getters
    public double getBalance() {
        return balance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    // Setters
    public void setOwnerName(String name) {
        ownerName = name;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // toString
    public String toString() {
        return "Owner: " + ownerName + "\nBalance: " + balance;
    }
}

public class TestBankAccount {

    public static void main(String[] args) {

        // Create object
        BankAccount acc1 = new BankAccount("Nacira", 5000);

        // Deposit
        acc1.deposit(2000);

        // Withdraw
        acc1.withdraw(1000);

        // Setters
        acc1.setOwnerName("Sara");
        acc1.setBalance(10000);

        // Display information
        System.out.println(acc1);
    }
}
