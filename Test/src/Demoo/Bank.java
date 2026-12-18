package Demoo;

public class Bank {

    private double bankBalance;

    public double getBankBalance() {
        return bankBalance;
    }

    public void setBankBalance(double bankBalance) {
        this.bankBalance = bankBalance;
    }
//    void setBankBalance(double bankBalance) {
//        this.bankBalance = bankBalance;
//    }
//
    void deposit(double amount) {
        bankBalance += amount;
    }

    void withdraw(double amount) {
        if (amount <= bankBalance) {
            bankBalance -= amount;
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
//
//    double getBankBalance() {
//        return bankBalance;
//    }

    public static void main(String[] args) {

        Bank b1 = new Bank();

        b1.setBankBalance(10000); // Initial balance

        b1.deposit(2000);         // Deposit 2000
        b1.withdraw(200);         // Withdraw 200

        System.out.println("Current Balance: " + b1.getBankBalance());
    }
}