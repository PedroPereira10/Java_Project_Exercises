package model;

public class BankAccount {

    private String accountHolder;
    private double accountBalance;
    private int accountNumber;

    // Constructor
    public BankAccount(String holder, double balance, int number) {
        this.accountHolder = holder;
        this.accountBalance = balance;
        this.accountNumber = number;
    }

    // Getters
    public String getAccountHolder() {
        return accountHolder;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            this.accountBalance += amount;
            System.out.println("Deposit: " + amount);
        } else {
            System.out.println("Invalid deposit!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= accountBalance) {
            this.accountBalance -= amount;
            System.out.println("Withdrawal: " + amount);
        } else {
            System.out.println("Insufficient funds!");
        }
    }

    public void transfer(BankAccount receiver, double amount){
        if (receiver == null){
            System.out.println("Cannot transfer, account doesn't exist");
            return;
        }
        if(receiver == this){
            System.out.println("Cannot transfer to yourself");
            return;
        }
        if(amount <= 0){
            System.out.println("Insuficient amount");
            return;
        }
        if(amount > accountBalance){
            System.out.println("Insuficient balance");
            return;
        }
        this.accountBalance -= amount;
        receiver.accountBalance += amount;

        System.out.println("Transfer successful!");
        System.out.println("Transferred: " + amount +  "\n");
    }

    public void displayAccountInfo() {
        System.out.println("Account holder: " + accountHolder);
        System.out.println("Balance: " + accountBalance);
        System.out.println("Account number: " + accountNumber + "\n");
    }
}
