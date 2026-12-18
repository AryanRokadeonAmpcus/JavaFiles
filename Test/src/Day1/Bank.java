package Day1;

public class Bank {
    String AccountHolder;
    int Amount;
    int balance;


    void deposit (){
       balance += Amount;
        System.out.println(balance);
    }

    void withdrawl(){
        if (balance == 0){
            System.out.println("Ensufficient balance");
        }else
            balance -= Amount;
        System.out.println(balance);
    }

    public static void main(String[] args) {

        Bank b1 = new Bank();
        b1.Amount = 200;
        b1.AccountHolder = "Aryan Rokade";
        b1.balance = 23000;

//        b1.deposit();
   b1.withdrawl();

    }

}
