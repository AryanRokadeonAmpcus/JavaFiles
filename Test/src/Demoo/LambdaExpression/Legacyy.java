package Demoo.LambdaExpression;

interface Lola {
    void sayHello(String name); // The single abstract method

    default void sayGoodbye() { // Allowed; does not break the rule
        System.out.println("Goodbye!");

    }

    public class Legacyy {
        public static void main(String[] args) {
            Greeting greet = (name) -> System.out.println("Hello, " + name);
            greet.sayHello("Alex");

        }

    }
}