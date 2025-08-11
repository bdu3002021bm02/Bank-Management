import java.util.ArrayList;
import java.util.List;

 class Account {
    private String personName;
    private double balance;
    private List<String> transactionHistory;


    public Account(String personName, double initialBalance) {
        this.personName = personName;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with balance: " + initialBalance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: " + amount + " | Balance: " + balance);
            System.out.println("Successfully deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }


    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrew: " + amount + " | Balance: " + balance);
            System.out.println("Successfully withdrew: " + amount);
        } else {
            System.out.println("Invalid withdraw amount or insufficient balance.");
        }
    }

    public double getBalance() {
        return balance;
    }

  
    public void printTransactionHistory() {
        System.out.println("Transaction History for " + personName + ":");
        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }
}
