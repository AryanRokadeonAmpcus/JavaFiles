package javaVariables;

public class Student {

    public static void main(String[] args) {

        String name = "Amit";
        int rollNo = 101;

        int java = 85;
        int sql = 90;
        int html = 80;

        int total = java + sql + html;

        double percentage = total / 3.0;

        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNo);

        System.out.println("Java Marks: " + java);
        System.out.println("SQL Marks: " + sql);
        System.out.println("HTML Marks: " + html);

        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage);
    }
}
