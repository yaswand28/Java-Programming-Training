
import java.util.Scanner;

class Bank {

    // Encapsulation (private variables)
    private String name;
    private int accountNo;
    private double balance;

    // Constructor
    Bank(String name, int accountNo, double balance) {
        this.name = name;
        this.accountNo = accountNo;
        this.balance = balance;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getAccountNo() {
        return accountNo;
    }

    public double getBalance() {
        return balance;
    }

    // Setter method
    public void setName(String name) {
        this.name = name;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited Successfully");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount Withdrawn Successfully");
        } else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }

    // Display details
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Account No: " + accountNo);
        System.out.println("Balance: " + balance);
    }
}

public class bankapp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank b = new Bank("Sanjay", 101, 5000);

        b.display();

        System.out.print("\nEnter deposit amount: ");
        double d = sc.nextDouble();
        b.deposit(d);

        System.out.print("Enter withdraw amount: ");
        double w = sc.nextDouble();
        b.withdraw(w);

        System.out.println("\nFinal Account Details:");
        b.display();

        sc.close();
    }
}