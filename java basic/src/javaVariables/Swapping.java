package javaVariables;

public class Swapping {
    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        System.out.println("Before Swapping");
        System.out.println("A: " + a);
        System.out.println("B: " + b);

        int temp = a;

        a = b;

        b = temp;

        System.out.println("\nAfter Swapping");

        System.out.println("A: " + a);
        System.out.println("B: " + b);
    }
}
