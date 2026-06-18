public class BankAccount {

    // Private instance variables
    private int accountNumber;
    private String accountHolderName;
    private int pin;
    private double balance;

    // Parameterized Constructor
    public BankAccount(int accountNumber, String accountHolderName, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.balance = balance;
    }

    // Login Method
    public boolean login(int enteredPin) {
        return enteredPin == pin;
    }

    // Check Balance
    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    // Deposit Amount
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount Deposited Successfully");
            System.out.println("Updated Balance: " + balance);
        } else {
            System.out.println("Invalid Deposit Amount");
        }
    }

    // Withdraw Amount
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid Withdrawal Amount");
        } else if (amount > balance) {
            System.out.println("Insufficient Balance");
        } else {
            balance -= amount;
            System.out.println("Amount Withdrawn Successfully");
            System.out.println("Updated Balance: " + balance);
        }
    }

    // Display Account Details
    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
    }
}