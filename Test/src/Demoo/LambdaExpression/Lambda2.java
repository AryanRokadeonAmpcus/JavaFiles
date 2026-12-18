package Demoo.LambdaExpression;
@FunctionalInterface
interface Greeting {
    void sayHello(String name); // The single abstract method

    default void sayGoodbye() { // Allowed; does not break the rule
        System.out.println("Goodbye!");
    }
}

public class Lambda2 {
    public static void main(String[] args) {
        // The lambda maps directly to sayHello()
        Greeting greet = (name) -> System.out.println("Hello, " + name);
        greet.sayHello("Alex");
    }
}

