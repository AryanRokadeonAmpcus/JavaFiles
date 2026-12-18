import java.util.Scanner;

public class Demo12 {

    interface Calculator {
        int calculate(int a, int b);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        Calculator add = (a, b) -> a + b;
        Calculator multiply = (a, b) -> a * b;
        Calculator subtract = (a, b) -> a - b;

        System.out.println("Addition = " + add.calculate(num1, num2));
        System.out.println("Multiplication = " + multiply.calculate(num1, num2));
        System.out.println("Subtraction = " + subtract.calculate(num1, num2));

        sc.close();
    }
}