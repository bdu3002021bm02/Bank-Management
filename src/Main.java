//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Account acc = new Account("MSD", 2000);

        acc.deposit(500);
        acc.withdraw(300);
        acc.withdraw(4000);

        System.out.println("Current Balance: " + acc.getBalance());
        acc.printTransactionHistory();

    }
}