package Day1.E;

public class BankAccount {
    private String accountholder;
    private int accountNumber;
    private double balance;

    BankAccount(int accountNumber, double balance, String accountholder) {
        this.balance = balance;
        this.accountNumber = accountNumber;
        this.accountholder = accountholder;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        balance -= amount;
    }

    void getBankBalance() {
        System.out.println("AccountNumber : " + accountNumber);
        System.out.println("Account Holder : " + accountholder);
        System.out.println("Balance : " + balance);
    }

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(100, 20000, "Aryan");

        b1.deposit(2000);
        b1.getBankBalance();
    }
}
