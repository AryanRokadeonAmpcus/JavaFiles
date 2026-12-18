package javaOutput;

public class FromattedOutput {
    public static void main(String[] args) {

        String name = "Rahul";
        int age = 23;
        double salary = 35000.75;
        char grade = 'A';

        System.out.printf("Name: %s%n", name);
        System.out.printf("Age: %d%n", age);
        System.out.printf("Salary: %.2f%n", salary);
        System.out.printf("Grade: %c%n", grade);

    }
}
