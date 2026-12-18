package Demoo;

public class Colle123 {

    static String college = "JSPM Narhe Technical Campus";

    String name;

    Colle123(String name) {
        this.name = name;
    }

    void display() {
        System.out.println(name + " " + college);
    }

    public static void main(String[] args) {

        Colle123 s1 = new Colle123("Aryan");
        Colle123 s2 = new Colle123("Parth");

        s1.display();
        s2.display();
    }
}
