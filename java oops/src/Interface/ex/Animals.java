package Interface.ex;

interface Animal {
    abstract void sound();
}

interface Dog extends Animal {
    abstract void sound();
}

public class Animals {
    public static void main(String[] args) {
        Animal d = () -> {
            System.out.println("Dog barks");
        };
        d.sound();
        Animal c = () -> System.out.println("Cat Meows");
        c.sound();
        Dog d1 = () -> System.out.println("Dog Barks");
        d1.sound();
    }
}