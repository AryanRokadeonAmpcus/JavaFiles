package Day1.E;

interface Payment{
    void pay(double amount);
}
class Google implements Payment{

    @Override
    public void pay(double amount){
        System.out.println("Google pay amount : "+ amount);
    }
}
class PhonePe implements Payment{
    public void pay(double amount){
        System.out.println("PhonePe pay amount : "+ amount);
    }
}
class CreditCard implements Payment {
    public void pay(double amount){
        System.out.println("Credit card amount: "+ amount);
    }
}
public class OnlineShoppingPayment {
    public static void main(String[] args) {
        Payment p1 = new Google() ;
        Payment p2 = new PhonePe();
        Payment p3 = new CreditCard();

        p1.pay(2134425.45);
        p2.pay(243554.5346);
        p3.pay(645456.456);

        }
    }
