package Demoo.LambdaExpression;


interface Jangoo{
    abstract void eight();
}

public class Lambaa1 {
    public static void main(String[] args) {


        Jangoo j2 = () -> System.out.println("Hello");

//        Jangoo j2 = new Jangoo() {
//            @Override
//            public void eight() {
//                System.out.println("Hello");
//            }
//        };

        j2.eight();
    }
}