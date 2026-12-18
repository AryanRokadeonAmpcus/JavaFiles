package javaSyntax;

public class BlockDemo {
    public static void main(String[] args) {

    int a = 100;

    {
        int b = 200;

        System.out.println("A: " + a);
        System.out.println("B: " + b);
    }

    System.out.println("A outside block: " + a);

}
}
