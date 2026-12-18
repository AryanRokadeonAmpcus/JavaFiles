package javaSyntax;

public class MultipleStatements {
    public static void main(String[] args) {

        int a = 10;
        int b = 20;
        int c = 30;

        int sum = a + b + c;

        int average = sum / 3;

        System.out.println("First Number: " + a);
        System.out.println("Second Number: " + b);
        System.out.println("Third Number: " + c);

        System.out.println("Total: " + sum);
        System.out.println("Average: " + average);
    }
}
